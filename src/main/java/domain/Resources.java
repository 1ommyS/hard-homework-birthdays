package domain;



public class Resources {
    private String resource;
    private Long totalRequestCount;

    public Resources(String resource, Long totalRequestCount) {
        this.resource = resource;
        this.totalRequestCount = totalRequestCount;
    }

    public String getResource() {
        return resource;
    }

    public void setResource(String resource) {
        this.resource = resource;
    }

    public Long getTotalRequestCount() {
        return totalRequestCount;
    }

    public void setTotalRequestCount(Long totalRequestCount) {
        this.totalRequestCount = totalRequestCount;
    }

    @Override
    public String toString() {
        return "Resources{" +
            "resource='" + resource + '\'' +
            ", totalRequestCount=" + totalRequestCount +
            '}';
    }
}
