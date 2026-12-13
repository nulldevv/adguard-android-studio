package io.sentry.clientreport;

import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.clientreport.d, reason: use source file name */
/* JADX INFO: compiled from: ClientReportKey.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ClientReportKey {

    /* JADX INFO: renamed from: a */
    public final String f35212a;

    /* JADX INFO: renamed from: b */
    public final String f35213b;

    public ClientReportKey(String str, String str2) {
        this.f35212a = str;
        this.f35213b = str2;
    }

    /* JADX INFO: renamed from: a */
    public String m31623a() {
        return this.f35213b;
    }

    /* JADX INFO: renamed from: b */
    public String m31624b() {
        return this.f35212a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientReportKey)) {
            return false;
        }
        ClientReportKey clientReportKey = (ClientReportKey) obj;
        return Objects.m32752a(m31624b(), clientReportKey.m31624b()) && Objects.m32752a(m31623a(), clientReportKey.m31623a());
    }

    public int hashCode() {
        return Objects.m32753b(m31624b(), m31623a());
    }
}
