package io.sentry;

import io.sentry.protocol.SentryPackage;
import io.sentry.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: io.sentry.f2, reason: use source file name */
/* JADX INFO: compiled from: SentryIntegrationPackageStorage.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryIntegrationPackageStorage {

    /* JADX INFO: renamed from: c */
    public static volatile SentryIntegrationPackageStorage f15435c;

    /* JADX INFO: renamed from: a */
    public final Set<String> f15436a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b */
    public final Set<SentryPackage> f15437b = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: c */
    public static SentryIntegrationPackageStorage m17551c() {
        if (f15435c == null) {
            synchronized (SentryIntegrationPackageStorage.class) {
                try {
                    if (f15435c == null) {
                        f15435c = new SentryIntegrationPackageStorage();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f15435c;
    }

    /* JADX INFO: renamed from: a */
    public void m17552a(String str) {
        Objects.m18574c(str, "integration is required.");
        this.f15436a.add(str);
    }

    /* JADX INFO: renamed from: b */
    public void m17553b(String str, String str2) {
        Objects.m18574c(str, "name is required.");
        Objects.m18574c(str2, "version is required.");
        this.f15437b.add(new SentryPackage(str, str2));
    }

    /* JADX INFO: renamed from: d */
    public Set<String> m17554d() {
        return this.f15436a;
    }

    /* JADX INFO: renamed from: e */
    public Set<SentryPackage> m17555e() {
        return this.f15437b;
    }
}
