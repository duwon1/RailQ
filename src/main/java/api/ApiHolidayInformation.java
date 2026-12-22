package api;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import utill.Env;

public class ApiHolidayInformation {
	// 해당 월의 공휴일 목록을 공공데이터포털이 준 XML 그대로 돌려준다.
	public static String getHoliday(int year, int month) throws IOException {
		String url = "http://apis.data.go.kr/B090041/openapi/service/SpcdeInfoService/getRestDeInfo"
				+ "?serviceKey=" + Env.get("DATA_GO_KR_KEY")
				+ "&solYear=" + year
				+ "&solMonth=" + String.format("%02d", month);
		try (InputStream in = new URL(url).openStream()) {
			return new String(in.readAllBytes(), StandardCharsets.UTF_8);
		}
	}
}
