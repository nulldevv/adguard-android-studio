package io.sentry.transport;

import java.net.Authenticator;

/* JADX INFO: renamed from: io.sentry.transport.m, reason: use source file name */
/* JADX INFO: compiled from: AuthenticatorWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AuthenticatorWrapper {

    /* JADX INFO: renamed from: a */
    public static final AuthenticatorWrapper f15968a = new AuthenticatorWrapper();

    /* JADX INFO: renamed from: a */
    public static AuthenticatorWrapper m18426a() {
        return f15968a;
    }

    /* JADX INFO: renamed from: b */
    public void m18427b(Authenticator authenticator) {
        Authenticator.setDefault(authenticator);
    }
}
