package at.ac.uibk.sesdp.sheet04.mail;

import java.util.ArrayList;
import java.util.List;

// Stand-in for the shop's mail module from the sheet: keeps the messages instead of sending them.
public class MailSession {

    private final List<MailMessage> sent = new ArrayList<>();
    private boolean loggedIn = false;

    public MailSession(String host, int port) {
    }

    public void setTls(boolean tls) {
    }

    public void login(String user, String password) {
        loggedIn = true;
    }

    public void send(MailMessage message) {
        if (!loggedIn) {
            throw new IllegalStateException("login() must be called before send()");
        }
        sent.add(message);
    }

    public void logout() {
        loggedIn = false;
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    public List<MailMessage> getSent() {
        return sent;
    }
}
