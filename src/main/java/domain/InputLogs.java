package domain;


import java.time.LocalDate;
import java.time.OffsetDateTime;

//$remote_addr - IP Адрес
// $remote_user Пользователь (везде в логах прочерк)
// [$time_local] время запроса, пишут что надо ставить offsetDateTime чтоб видел from и to
// '"$request" здесь request, resource и protocol
// $status ответ сервера в виде кода из 3 цифр
// $body_bytes_sent количество байт отправленных пользователю
// '"$http_referer" откуда пришел пользователь, везде прочерк
// "$http_user_agent" информация о браузере и операционной системе клиента


public class InputLogs {
    private String IP;

    private String ID;

    private LocalDate createdAT;

    private String request;

    private String method;

    private String resource;

    private String protocol;

    private int status;

    private int bodyBytesSent;

    private String httpReferer;

    private String httpUserAgent;

    public InputLogs(String IP, String ID, LocalDate createdAT, String request, String method, String resource, String protocol, int status, int bodyBytesSent, String httpReferer, String httpUserAgent) {
        this.IP = IP;
        this.ID = ID;
        this.createdAT = createdAT;
        this.request = request;
        this.method = method;
        this.resource = resource;
        this.protocol = protocol;
        this.status = status;
        this.bodyBytesSent = bodyBytesSent;
        this.httpReferer = httpReferer;
        this.httpUserAgent = httpUserAgent;
    }

    public String getIP() {
        return IP;
    }

    public void setIP(String IP) {
        this.IP = IP;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public LocalDate getCreatedAT() {
        return createdAT;
    }

    public void setCreatedAT(LocalDate createdAT) {
        this.createdAT = createdAT;
    }

    public String getRequest() {
        return request;
    }

    public void setRequest(String request) {
        this.request = request;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getResource() {
        return resource;
    }

    public void setResource(String resource) {
        this.resource = resource;
    }

    public String getProtocol() {
        return protocol;
    }

    public void setProtocol(String protocol) {
        this.protocol = protocol;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getBodyBytesSent() {
        return bodyBytesSent;
    }

    public void setBodyBytesSent(int bodyBytesSent) {
        this.bodyBytesSent = bodyBytesSent;
    }

    public String getHttpReferer() {
        return httpReferer;
    }

    public void setHttpReferer(String httpReferer) {
        this.httpReferer = httpReferer;
    }

    public String getHttpUserAgent() {
        return httpUserAgent;
    }

    public void setHttpUserAgent(String httpUserAgent) {
        this.httpUserAgent = httpUserAgent;
    }

    @Override
    public String toString() {
        return "InputLogs{" +
            "IP='" + IP + '\'' +
            ", ID='" + ID + '\'' +
            ", createdAT=" + createdAT +
            ", request='" + request + '\'' +
            ", method='" + method + '\'' +
            ", resource='" + resource + '\'' +
            ", protocol='" + protocol + '\'' +
            ", status=" + status +
            ", bodyBytesSent=" + bodyBytesSent +
            ", httpReferer='" + httpReferer + '\'' +
            ", httpUserAgent='" + httpUserAgent + '\'' +
            '}';
    }
}
