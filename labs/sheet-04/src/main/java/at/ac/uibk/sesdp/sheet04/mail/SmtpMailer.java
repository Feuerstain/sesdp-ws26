package at.ac.uibk.sesdp.sheet04.mail;

public class SmtpMailer implements Mailer {

    private final MailSession session;

    public SmtpMailer(MailSession session) {
        this.session = session;
    }

    @Override
    public void send(String to, String subject, String template, Object data) {
        session.setTls(true);
        session.login("shop", System.getenv("MAIL_PASSWORD"));
        try {
            MailMessage message = new MailMessage(session);
            message.setHeader("Content-Type", "text/plain; charset=UTF-8");
            message.setFrom("noreply@shop.at");
            message.setTo(to);
            message.setSubject(subject);
            message.setBody(TemplateEngine.render(template + ".txt", data));
            session.send(message);
        } finally {
            session.logout();
        }
    }
}
