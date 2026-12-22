package utill;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// API 키처럼 코드에 적으면 안 되는 값을 읽는다. 운영체제 환경변수를 먼저 보고, 없으면 .env 를 본다.
public final class Env {

	private static final Map<String, String> FILE = load();

	private Env() {
	}

	public static String get(String name) {
		String value = System.getenv(name);
		if (value == null || value.trim().isEmpty())
			value = FILE.get(name);
		if (value == null || value.isEmpty())
			throw new IllegalStateException(name + " 값이 없습니다. .env.example 을 src/main/java/.env 로 복사하고 값을 넣어 주세요.");
		return value.trim();
	}

	static Map<String, String> parse(List<String> lines) {
		Map<String, String> env = new HashMap<String, String>();
		for (String line : lines) {
			line = line.replace("\uFEFF", "").trim();
			int eq = line.indexOf('=');
			if (line.startsWith("#") || eq < 1)
				continue;
			env.put(line.substring(0, eq).trim(), line.substring(eq + 1).trim());
		}
		return env;
	}

	// 이클립스로 톰캣을 실행하면 작업 폴더가 프로젝트가 아니므로, 배포된 클래스 폴더(WEB-INF/classes)의 .env 를 읽는다.
	private static Map<String, String> load() {
		try (InputStream in = Env.class.getResourceAsStream("/.env")) {
			if (in == null)
				return Collections.emptyMap();
			return parse(new String(in.readAllBytes(), StandardCharsets.UTF_8).lines().toList());
		} catch (IOException e) {
			throw new IllegalStateException(".env 파일을 읽지 못했습니다.", e);
		}
	}
}
