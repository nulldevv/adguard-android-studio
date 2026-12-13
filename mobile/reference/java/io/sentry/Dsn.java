package io.sentry;

import io.sentry.util.Objects;
import java.net.URI;

/* JADX INFO: renamed from: io.sentry.r, reason: use source file name */
/* JADX INFO: compiled from: Dsn.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Dsn {

    /* JADX INFO: renamed from: a */
    public final String f35678a;

    /* JADX INFO: renamed from: b */
    public final String f35679b;

    /* JADX INFO: renamed from: c */
    public final String f35680c;

    /* JADX INFO: renamed from: d */
    public final String f35681d;

    /* JADX INFO: renamed from: e */
    public final URI f35682e;

    public Dsn(String str) {
        try {
            Objects.m32754c(str, "The DSN is required.");
            URI uriNormalize = new URI(str).normalize();
            String scheme = uriNormalize.getScheme();
            if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
                throw new IllegalArgumentException("Invalid DSN scheme: " + scheme);
            }
            String userInfo = uriNormalize.getUserInfo();
            if (userInfo == null || userInfo.isEmpty()) {
                throw new IllegalArgumentException("Invalid DSN: No public key provided.");
            }
            String[] strArrSplit = userInfo.split(":", -1);
            String str2 = strArrSplit[0];
            this.f35681d = str2;
            if (str2 == null || str2.isEmpty()) {
                throw new IllegalArgumentException("Invalid DSN: No public key provided.");
            }
            this.f35680c = strArrSplit.length > 1 ? strArrSplit[1] : null;
            String path = uriNormalize.getPath();
            path = path.endsWith("/") ? path.substring(0, path.length() - 1) : path;
            int iLastIndexOf = path.lastIndexOf("/") + 1;
            String strSubstring = path.substring(0, iLastIndexOf);
            if (!strSubstring.endsWith("/")) {
                strSubstring = strSubstring + "/";
            }
            this.f35679b = strSubstring;
            String strSubstring2 = path.substring(iLastIndexOf);
            this.f35678a = strSubstring2;
            if (strSubstring2.isEmpty()) {
                throw new IllegalArgumentException("Invalid DSN: A Project Id is required.");
            }
            this.f35682e = new URI(scheme, null, uriNormalize.getHost(), uriNormalize.getPort(), strSubstring + "api/" + strSubstring2, null, null);
        } catch (Throwable th) {
            throw new IllegalArgumentException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public String m32319a() {
        return this.f35681d;
    }

    /* JADX INFO: renamed from: b */
    public String m32320b() {
        return this.f35680c;
    }

    /* JADX INFO: renamed from: c */
    public URI m32321c() {
        return this.f35682e;
    }
}
