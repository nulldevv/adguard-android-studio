package io.sentry.transport;

import io.sentry.util.Objects;
import java.net.Authenticator;
import java.net.PasswordAuthentication;

/* JADX INFO: renamed from: io.sentry.transport.v, reason: use source file name */
/* JADX INFO: compiled from: ProxyAuthenticator.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ProxyAuthenticator extends Authenticator {

    /* JADX INFO: renamed from: a */
    public final String f15978a;

    /* JADX INFO: renamed from: b */
    public final String f15979b;

    public ProxyAuthenticator(String str, String str2) {
        this.f15978a = (String) Objects.m18574c(str, "user is required");
        this.f15979b = (String) Objects.m18574c(str2, "password is required");
    }

    @Override // java.net.Authenticator
    public PasswordAuthentication getPasswordAuthentication() {
        if (getRequestorType() == Authenticator.RequestorType.PROXY) {
            return new PasswordAuthentication(this.f15978a, this.f15979b.toCharArray());
        }
        return null;
    }
}
