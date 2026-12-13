package io.sentry.clientreport;

import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.clientreport.d, reason: use source file name */
/* JADX INFO: compiled from: ClientReportKey.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ClientReportKey {

    /* JADX INFO: renamed from: a */
    public final String f15360a;

    /* JADX INFO: renamed from: b */
    public final String f15361b;

    public ClientReportKey(String str, String str2) {
        this.f15360a = str;
        this.f15361b = str2;
    }

    /* JADX INFO: renamed from: a */
    public String m17443a() {
        return this.f15361b;
    }

    /* JADX INFO: renamed from: b */
    public String m17444b() {
        return this.f15360a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientReportKey)) {
            return false;
        }
        ClientReportKey clientReportKey = (ClientReportKey) obj;
        return Objects.m18572a(m17444b(), clientReportKey.m17444b()) && Objects.m18572a(m17443a(), clientReportKey.m17443a());
    }

    public int hashCode() {
        return Objects.m18573b(m17444b(), m17443a());
    }
}
