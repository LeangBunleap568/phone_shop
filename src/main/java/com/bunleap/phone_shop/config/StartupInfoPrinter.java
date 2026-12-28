package com.bunleap.phone_shop.config;

import java.lang.management.ManagementFactory;
import java.net.InetAddress;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.BeansException;
import org.springframework.boot.ansi.AnsiColor;
import org.springframework.boot.ansi.AnsiElement;
import org.springframework.boot.ansi.AnsiOutput;
import org.springframework.boot.ansi.AnsiStyle;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.boot.web.context.WebServerApplicationContext;
import org.springframework.boot.web.server.WebServer;
import org.springframework.context.ApplicationListener;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

/**
 * Prints a readable summary panel in the terminal once the application is up:
 * URLs, datasource, and every endpoint this project exposes.
 *
 * Purely cosmetic - it only reads the context and writes to System.out.
 */
@Component
public class StartupInfoPrinter implements ApplicationListener<ApplicationReadyEvent> {

	/** Inner width of the panel (the box itself is WIDTH + 2 wide). */
	private static final int WIDTH = 76;
	private static final int LABEL = 12;
	private static final String PAD = "  ";
	private static final String BASE_PACKAGE = "com.bunleap";

	private final StringBuilder out = new StringBuilder();

	@Override
	public void onApplicationEvent(ApplicationReadyEvent event) {
		ConfigurableApplicationContext ctx = event.getApplicationContext();
		Environment env = ctx.getEnvironment();

		String port = port(ctx, env);
		String contextPath = contextPath(env);
		String host = hostAddress();

		out.setLength(0);
		out.append('\n');

		rule('=');
		header("APPLICATION READY", timeTaken(event));
		rule('=');

		kv("App", env.getProperty("app.name", ctx.getId()) + "  v" + env.getProperty("app.version", "unknown"));
		kv("Profiles", profiles(env));
		kv("Java", System.getProperty("java.version") + "  (" + System.getProperty("java.vm.name", "JVM") + ")");
		kv("Process", "PID " + ProcessHandle.current().pid() + "   uptime "
				+ seconds(Duration.ofMillis(ManagementFactory.getRuntimeMXBean().getUptime())));

		rule('-');
		kv("Local", "http://localhost:" + port + contextPath);
		kv("Network", "http://" + host + ":" + port + contextPath);
		if (hasSwagger(ctx)) {
			kv("Swagger UI", "http://localhost:" + port + contextPath + "/swagger-ui/index.html");
			kv("API Docs", "http://localhost:" + port + contextPath + "/v2/api-docs");
		}

		String datasource = env.getProperty("spring.datasource.url");
		if (datasource != null) {
			rule('-');
			kv("Database", datasource);
			kv("Schema", "ddl-auto=" + env.getProperty("spring.jpa.hibernate.ddl-auto", "none")
					+ "   show-sql=" + env.getProperty("spring.jpa.show-sql", "false"));
			kv("Log file", env.getProperty("logging.file.name", "console only"));
		}

		List<String[]> endpoints = endpoints(ctx);
		if (!endpoints.isEmpty()) {
			rule('-');
			header("ENDPOINTS", endpoints.size() + " mapped");
			rule('-');
			for (String[] endpoint : endpoints) {
				endpoint(endpoint[0], contextPath + endpoint[1]);
			}
		}

		rule('=');
		out.append(PAD).append(paint(AnsiColor.BRIGHT_BLACK, "Press Ctrl+C to stop.")).append('\n');

		System.out.println(out);
		System.out.flush();
	}

	// ------------------------------------------------------------------ rows

	private void rule(char fill) {
		out.append(PAD)
				.append(paint(AnsiColor.BRIGHT_BLACK, "+" + repeat(fill, WIDTH) + "+"))
				.append('\n');
	}

	/** A section title on the left, a dimmed note right-aligned. */
	private void header(String title, String note) {
		String left = "  " + title;
		int free = WIDTH - left.length() - note.length() - 2;
		if (free < 1) {
			free = 1;
		}
		body(paint(AnsiStyle.BOLD, AnsiColor.BRIGHT_WHITE, left) + repeat(' ', free)
				+ paint(AnsiColor.BRIGHT_BLACK, note) + "  ",
				left.length() + free + note.length() + 2);
	}

	private void kv(String label, String value) {
		String left = "  " + fit(label, LABEL);
		String right = fit(value, WIDTH - left.length() - 2);
		body(paint(AnsiColor.BRIGHT_CYAN, left) + paint(AnsiColor.BRIGHT_WHITE, right),
				left.length() + right.length());
	}

	private void endpoint(String method, String path) {
		String left = "    " + fit(method, 8);
		String right = fit(path, WIDTH - left.length() - 2);
		body(paint(verbColor(method), left) + paint(AnsiColor.BRIGHT_WHITE, right),
				left.length() + right.length());
	}

	/** Writes one bordered line; {@code visible} is the printable length of {@code content}. */
	private void body(String content, int visible) {
		String bar = paint(AnsiColor.BRIGHT_BLACK, "|");
		out.append(PAD).append(bar).append(content)
				.append(repeat(' ', Math.max(0, WIDTH - visible)))
				.append(bar).append('\n');
	}

	// --------------------------------------------------------------- helpers

	private static AnsiColor verbColor(String method) {
		switch (method) {
			case "GET":
				return AnsiColor.BRIGHT_GREEN;
			case "POST":
				return AnsiColor.BRIGHT_YELLOW;
			case "PUT":
				return AnsiColor.BRIGHT_BLUE;
			case "PATCH":
				return AnsiColor.BRIGHT_MAGENTA;
			case "DELETE":
				return AnsiColor.BRIGHT_RED;
			default:
				return AnsiColor.BRIGHT_BLACK;
		}
	}

	/** Honours {@code spring.output.ansi.enabled}: returns plain text when ANSI is off. */
	private static String paint(AnsiElement color, String text) {
		return AnsiOutput.toString(color, text, AnsiStyle.NORMAL);
	}

	private static String paint(AnsiElement style, AnsiElement color, String text) {
		return AnsiOutput.toString(style, color, text, AnsiStyle.NORMAL);
	}

	/** Pads to {@code width}, or truncates with an ellipsis so the box never breaks. */
	private static String fit(String text, int width) {
		String value = (text == null || text.isEmpty()) ? "-" : text;
		if (width <= 1) {
			return "";
		}
		if (value.length() > width) {
			return value.substring(0, width - 2) + ".." ;
		}
		return value + repeat(' ', width - value.length());
	}

	private static String repeat(char c, int times) {
		return times <= 0 ? "" : String.valueOf(c).repeat(times);
	}

	private static String seconds(Duration duration) {
		return String.format("%.3f s", duration.toMillis() / 1000.0);
	}

	private static String timeTaken(ApplicationReadyEvent event) {
		Duration taken = event.getTimeTaken();
		return taken == null ? "" : "started in " + seconds(taken);
	}

	private static String profiles(Environment env) {
		String[] active = env.getActiveProfiles();
		return active.length == 0 ? "default" : String.join(", ", active);
	}

	private static String contextPath(Environment env) {
		String path = env.getProperty("server.servlet.context-path", "");
		return "/".equals(path) ? "" : path;
	}

	private static String port(ConfigurableApplicationContext ctx, Environment env) {
		if (ctx instanceof WebServerApplicationContext) {
			WebServer server = ((WebServerApplicationContext) ctx).getWebServer();
			if (server != null && server.getPort() > 0) {
				return String.valueOf(server.getPort());
			}
		}
		return env.getProperty("server.port", "8080");
	}

	private static String hostAddress() {
		try {
			return InetAddress.getLocalHost().getHostAddress();
		}
		catch (Exception ex) {
			return "127.0.0.1";
		}
	}

	private static boolean hasSwagger(ConfigurableApplicationContext ctx) {
		return ctx.getBeanNamesForType(springfox.documentation.spring.web.plugins.Docket.class).length > 0;
	}

	/** Every {@code com.bunleap} request mapping, as {method, path} pairs. */
	private static List<String[]> endpoints(ConfigurableApplicationContext ctx) {
		List<String[]> rows = new ArrayList<>();
		try {
			RequestMappingHandlerMapping mapping = ctx.getBean("requestMappingHandlerMapping",
					RequestMappingHandlerMapping.class);
			for (Map.Entry<RequestMappingInfo, HandlerMethod> entry : mapping.getHandlerMethods().entrySet()) {
				if (!entry.getValue().getBeanType().getPackageName().startsWith(BASE_PACKAGE)) {
					continue;
				}
				Set<RequestMethod> verbs = entry.getKey().getMethodsCondition().getMethods();
				for (String pattern : patterns(entry.getKey())) {
					if (verbs.isEmpty()) {
						rows.add(new String[] { "ANY", pattern });
					}
					else {
						for (RequestMethod verb : verbs) {
							rows.add(new String[] { verb.name(), pattern });
						}
					}
				}
			}
		}
		catch (BeansException ex) {
			return rows;
		}
		rows.sort(Comparator.<String[], String>comparing(row -> row[1]).thenComparing(row -> row[0]));
		return rows;
	}

	private static Set<String> patterns(RequestMappingInfo info) {
		if (info.getPatternsCondition() != null) {
			return info.getPatternsCondition().getPatterns();
		}
		if (info.getPathPatternsCondition() != null) {
			return info.getPathPatternsCondition().getPatternValues();
		}
		return Collections.emptySet();
	}
}
