package domain;

public enum Code {
    OK(200, "OK"),
    NOT_FOUND(404, "Not found"),
    NOT_MODIFIED(304, "Not modified"),
    ACCESS_DENIED(403, "Access denied"),
    PARTIAL_CONTENT(206, "Partial Content");

    private final int code;
    private final String s;

    Code(int code, String s) {
        this.code = code;
        this.s = s;
    }

    public static String getCodeName(int code) {
        for (Code status : values()) {
            if (status.code == code) return status.s;
        }
        return "Unknown Code";
    }
}
