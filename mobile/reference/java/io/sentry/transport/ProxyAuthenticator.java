package io.sentry.transport;

import io.sentry.util.Objects;
import java.net.Authenticator;
import java.net.PasswordAuthentication;

/* JADX INFO: renamed from: io.sentry.transport.v, reason: use source file name */
/* JADX INFO: compiled from: ProxyAuthenticator.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ProxyAuthenticator extends Authenticator {

    /* JADX INFO: renamed from: a */
    public final String f35830a;

    /* JADX INFO: renamed from: b */
    public final String f35831b;

    public ProxyAuthenticator(String str, String str2) {
        this.f35830a = (String) Objects.m32754c(str, "user is required");
        this.f35831b = (String) Objects.m32754c(str2, "password is required");
    }

    @Override // java.net.Authenticator
    public PasswordAuthentication getPasswordAuthentication() {
        if (getRequestorType() == Authenticator.RequestorType.PROXY) {
            return new PasswordAuthentication(this.f35830a, this.f35831b.toCharArray());
        }
        return null;
    }
}
