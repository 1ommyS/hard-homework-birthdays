package domain;

import java.util.List;


public class OutputLogs {
    private List<String> files;

    private Integer totalRequestsCount;

    private ResponceSizeInBytes responceSizeInBytes;

    private List<Resources> resources;

    private List<ResponseCodes> responseCodes;

    private List<RequestPerDate> requestPerDate;

    private List<String> uniqueProtocols;

    public OutputLogs(List<String> files, Integer totalRequestsCount, ResponceSizeInBytes responceSizeInBytes, List<Resources> resources, List<ResponseCodes> responseCodes, List<RequestPerDate> requestPerDate, List<String> uniqueProtocols) {
        this.files = files;
        this.totalRequestsCount = totalRequestsCount;
        this.responceSizeInBytes = responceSizeInBytes;
        this.resources = resources;
        this.responseCodes = responseCodes;
        this.requestPerDate = requestPerDate;
        this.uniqueProtocols = uniqueProtocols;
    }

    public List<String> getFiles() {
        return files;
    }

    public void setFiles(List<String> files) {
        this.files = files;
    }

    public Integer getTotalRequestsCount() {
        return totalRequestsCount;
    }

    public void setTotalRequestsCount(Integer totalRequestsCount) {
        this.totalRequestsCount = totalRequestsCount;
    }

    public ResponceSizeInBytes getResponceSizeInBytes() {
        return responceSizeInBytes;
    }

    public void setResponceSizeInBytes(ResponceSizeInBytes responceSizeInBytes) {
        this.responceSizeInBytes = responceSizeInBytes;
    }

    public List<Resources> getResources() {
        return resources;
    }

    public void setResources(List<Resources> resources) {
        this.resources = resources;
    }

    public List<ResponseCodes> getResponseCodes() {
        return responseCodes;
    }

    public void setResponseCodes(List<ResponseCodes> responseCodes) {
        this.responseCodes = responseCodes;
    }

    public List<RequestPerDate> getRequestPerDate() {
        return requestPerDate;
    }

    public void setRequestPerDate(List<RequestPerDate> requestPerDate) {
        this.requestPerDate = requestPerDate;
    }

    public List<String> getUniqueProtocols() {
        return uniqueProtocols;
    }

    public void setUniqueProtocols(List<String> uniqueProtocols) {
        this.uniqueProtocols = uniqueProtocols;
    }

    @Override
    public String toString() {
        return "OutputLogs{" +
            "files=" + files +
            ", totalRequestsCount=" + totalRequestsCount +
            ", responceSizeInBytes=" + responceSizeInBytes +
            ", resources=" + resources +
            ", responseCodes=" + responseCodes +
            ", requestPerDate=" + requestPerDate +
            ", uniqueProtocols=" + uniqueProtocols +
            '}';
    }
}
