package kr.swdl.foodingredientmanagement.security;
public interface JwtProperties {
    String AT_SECRET_KEY = "3ndSprint_AT_SECRET_KEY";
    String RT_SECRET_KEY = "3ndSprint_RT_SECRET_KEY";
    int AT_EX_TIME = 1000 * 30; // 30초
    int RT_EX_TIME = 1000 * 60; // 60초
    String PRE_TOKEN = "Bearer "; // 공백 필수
    String AT_HEADER_TITLE = "Authorization";
    String RT_HEADER_TITLE = "Refresh";
}
