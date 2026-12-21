package kr.swdl.foodingredientmanagement.exception;

public class InvalidRefreshTokenException extends BusinessException {
    private static final String DEFAULT_MESSAGE = "InvalidRefreshToken";
    public InvalidRefreshTokenException(ErrorDomain domain) {
        this(domain, DEFAULT_MESSAGE);
    }
    public InvalidRefreshTokenException(ErrorDomain domain, String message) {
        super(domain, message);
    }
    public InvalidRefreshTokenException(ErrorDomain domain, String message, Throwable cause) {
        super(domain, message, cause);
    }
}
