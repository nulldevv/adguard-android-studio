package io.sentry;

import io.sentry.protocol.SentryPackage;
import io.sentry.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: io.sentry.f2, reason: use source file name */
/* JADX INFO: compiled from: SentryIntegrationPackageStorage.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryIntegrationPackageStorage {

    /* JADX INFO: renamed from: c */
    public static volatile SentryIntegrationPackageStorage f35287c;

    /* JADX INFO: renamed from: a */
    public final Set<String> f35288a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b */
    public final Set<SentryPackage> f35289b = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: c */
    public static SentryIntegrationPackageStorage m31731c() {
        if (f35287c == null) {
            synchronized (SentryIntegrationPackageStorage.class) {
                try {
                    if (f35287c == null) {
                        f35287c = new SentryIntegrationPackageStorage();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f35287c;
    }

    /* JADX INFO: renamed from: a */
    public void m31732a(String str) {
        Objects.m32754c(str, "integration is required.");
        this.f35288a.add(str);
    }

    /* JADX INFO: renamed from: b */
    public void m31733b(String str, String str2) {
        Objects.m32754c(str, "name is required.");
        Objects.m32754c(str2, "version is required.");
        this.f35289b.add(new SentryPackage(str, str2));
    }

    /* JADX INFO: renamed from: d */
    public Set<String> m31734d() {
        return this.f35288a;
    }

    /* JADX INFO: renamed from: e */
    public Set<SentryPackage> m31735e() {
        return this.f35289b;
    }
}
