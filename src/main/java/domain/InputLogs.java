package domain;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

//$remote_addr - IP Адрес
// $remote_user Пользователь (везде в логах прочерк)
// [$time_local] время запроса, пишут что надо ставить offsetDateTime чтоб видел from и to
// '"$request" здесь request, resource и protocol
// $status ответ сервера в виде кода из 3 цифр
// $body_bytes_sent количество байт отправленных пользователю
// '"$http_referer" откуда пришел пользователь, везде прочерк
// "$http_user_agent" информация о браузере и операционной системе клиента
public class Log {
    private String IP;
    private String ID;
    private OffsetDateTime createdAT;
    private String request;
    private String method;
    private String resource;
    private String protocol;
    private int status;
    private long bodyBytesSent;
    private String httpReferer;
    private String httpUserAgent;

    public Log(String IP, String ID, OffsetDateTime createdAT, String request, String method, String resource, String protocol, int status, long bodyBytesSent, String httpReferer, String httpUserAgent) {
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

    public String getIP() {
        return IP;
    }

    public String getID() {
        return ID;
    }

    public OffsetDateTime getCreatedAT() {
        return createdAT;
    }

    public String getRequest() {
        return request;
    }

    public int getStatus() {
        return status;
    }

    public long getBodyBytesSent() {
        return bodyBytesSent;
    }

    public String getHttpReferer() {
        return httpReferer;
    }

    public String getHttpUserAgent() {
        return httpUserAgent;
    }

    public void setIP(String IP) {
        this.IP = IP;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public void setCreatedAT(OffsetDateTime createdAT) {
        this.createdAT = createdAT;
    }

    public void setRequest(String request) {
        this.request = request;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setBodyBytesSent(long bodyBytesSent) {
        this.bodyBytesSent = bodyBytesSent;
    }

    public void setHttpReferer(String httpReferer) {
        this.httpReferer = httpReferer;
    }

    public void setHttpUserAgent(String httpUserAgent) {
        this.httpUserAgent = httpUserAgent;
    }

    @Override
    public String toString() {
        return "Log{" +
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
