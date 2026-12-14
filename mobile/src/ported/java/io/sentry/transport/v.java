package io.sentry.transport;

/** ProxyAuthenticator.java */
public final class v extends java.net.Authenticator {
    public final String a;
    public final String b;

    public v(String text, String text2) {
        super();
        Object object = io.sentry.util.p.c((Object) text, "user is required");
        String text3 = (String) object;
        this.a = text3;
        Object object2 = io.sentry.util.p.c((Object) text2, "password is required");
        String text4 = (String) object2;
        this.b = text4;
    }

    public java.net.PasswordAuthentication getPasswordAuthentication() {
        java.net.Authenticator.RequestorType requestorType = this.getRequestorType();
        java.net.Authenticator.RequestorType requestorType2 = java.net.Authenticator.RequestorType.PROXY;
        if (requestorType != requestorType2) {
            return null;
        }
        String text = this.a;
        String text2 = this.b;
        char[] array = text2.toCharArray();
        return new java.net.PasswordAuthentication(text, array);
    }
}
