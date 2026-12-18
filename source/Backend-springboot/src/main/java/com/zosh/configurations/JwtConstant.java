package com.zosh.configurations;

public class JwtConstant {

	private static final String DEFAULT_SECRET_KEY = "asdfghjklpoiuytrewqzxcvbnmlkjhglpouhggfdsawqwertyyuiioplmnbvcxzasdfgh";
	public static final String SECRET_KEY = resolveSecretKey();
	public static final String JWT_HEADER = "Authorization";

	private static String resolveSecretKey() {
		String envSecret = System.getenv("JWT_SECRET");
		if (envSecret != null && envSecret.trim().length() >= 32) {
			return envSecret.trim();
		}
		return DEFAULT_SECRET_KEY;
	}
}
