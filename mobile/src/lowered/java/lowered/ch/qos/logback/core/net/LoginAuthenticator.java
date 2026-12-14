package lowered.ch.qos.logback.core.net;

/** ch.qos.logback.core.net.LoginAuthenticator */
public final class LoginAuthenticator {
    public String password;
    public String username;

    /** <init>(Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.javax.mail.Authenticator) self).$init();
        ((api.ch.qos.logback.core.net.LoginAuthenticator) self).username = arg1;
        ((api.ch.qos.logback.core.net.LoginAuthenticator) self).password = arg2;
        return;
    }

    /** getPasswordAuthentication()Ljavax/mail/PasswordAuthentication; */
    public static Object getPasswordAuthentication(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.javax.mail.PasswordAuthentication.$allocate();
        o1 = ((api.ch.qos.logback.core.net.LoginAuthenticator) self).username;
        o2 = ((api.ch.qos.logback.core.net.LoginAuthenticator) self).password;
        ((api.javax.mail.PasswordAuthentication) o0).$init(o1, o2);
        return o0;
    }
}
