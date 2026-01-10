package domain;


import java.time.DayOfWeek;


public class RequestPerDate {
    private String date;
    private String weekday;
    private Long totalRequestCount;
    private Double totalRequestPercentage;

    public RequestPerDate(String date, String weekday, Long totalRequestCount, Double totalRequestPercentage) {
        this.date = date;
        this.weekday = weekday;
        this.totalRequestCount = totalRequestCount;
        this.totalRequestPercentage = totalRequestPercentage;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getWeekday() {
        return weekday;
    }

    public void setWeekday(String weekday) {
        this.weekday = weekday;
    }

    public Long getTotalRequestCount() {
        return totalRequestCount;
    }

    public void setTotalRequestCount(Long totalRequestCount) {
        this.totalRequestCount = totalRequestCount;
    }

    public Double getTotalRequestPercentage() {
        return totalRequestPercentage;
    }

    public void setTotalRequestPercentage(Double totalRequestPercentage) {
        this.totalRequestPercentage = totalRequestPercentage;
    }

    @Override
    public String toString() {
        return "RequestPerDate{" +
            "date='" + date + '\'' +
            ", weekday='" + weekday + '\'' +
            ", totalRequestCount=" + totalRequestCount +
            ", totalRequestPercentage=" + totalRequestPercentage +
            '}';
    }
}
