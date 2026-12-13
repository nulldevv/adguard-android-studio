package io.sentry.transport;

import java.net.Authenticator;

/* JADX INFO: renamed from: io.sentry.transport.m, reason: use source file name */
/* JADX INFO: compiled from: AuthenticatorWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AuthenticatorWrapper {

    /* JADX INFO: renamed from: a */
    public static final AuthenticatorWrapper f35820a = new AuthenticatorWrapper();

    /* JADX INFO: renamed from: a */
    public static AuthenticatorWrapper m32606a() {
        return f35820a;
    }

    /* JADX INFO: renamed from: b */
    public void m32607b(Authenticator authenticator) {
        Authenticator.setDefault(authenticator);
    }
}
