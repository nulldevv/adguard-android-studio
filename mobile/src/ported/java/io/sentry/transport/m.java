package io.sentry.transport;

/** AuthenticatorWrapper.java */
public final class m {
    public static final io.sentry.transport.m a;

    static {
        io.sentry.transport.m item = new io.sentry.transport.m();
        a = item;
    }

    public m() {}

    public static io.sentry.transport.m a() {
        return io.sentry.transport.m.a;
    }

    public void b(java.net.Authenticator authenticator) {
        java.net.Authenticator.setDefault(authenticator);
    }
}
