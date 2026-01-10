package domain;



public class ResponseCodes {
    private Integer code;
    private String description;
    private Long totalResponsesCount;

    public ResponseCodes(Integer code, String description, Long totalResponsesCount) {
        this.code = code;
        this.description = description;
        this.totalResponsesCount = totalResponsesCount;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getTotalResponsesCount() {
        return totalResponsesCount;
    }

    public void setTotalResponsesCount(Long totalResponsesCount) {
        this.totalResponsesCount = totalResponsesCount;
    }

    @Override
    public String toString() {
        return "ResponseCodes{" +
            "code=" + code +
            ", description='" + description + '\'' +
            ", totalResponsesCount=" + totalResponsesCount +
            '}';
    }
}
