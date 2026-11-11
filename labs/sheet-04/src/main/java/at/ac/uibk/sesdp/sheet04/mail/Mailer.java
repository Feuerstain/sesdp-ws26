package at.ac.uibk.sesdp.sheet04.mail;

public interface Mailer {

    void send(String to, String subject, String template, Object data);
}
