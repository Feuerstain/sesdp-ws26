package at.ac.uibk.sesdp.sheet04.mail;

import java.util.HashMap;
import java.util.Map;

// Stand-in for the shop's mail module from the sheet.
public class MailMessage {

    private final Map<String, String> headers = new HashMap<>();
    private String from;
    private String to;
    private String subject;
    private String body;

    public MailMessage(MailSession session) {
    }

    public void setHeader(String name, String value) {
        headers.put(name, value);
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getHeader(String name) {
        return headers.get(name);
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public String getSubject() {
        return subject;
    }

    public String getBody() {
        return body;
    }
}
