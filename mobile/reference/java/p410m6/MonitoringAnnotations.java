package p410m6;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: m6.a, reason: use source file name */
/* JADX INFO: compiled from: MonitoringAnnotations.java */
/* JADX INFO: loaded from: classes3.dex */
public final class MonitoringAnnotations {

    /* JADX INFO: renamed from: b */
    public static final MonitoringAnnotations f37421b = m35115a().m35117a();

    /* JADX INFO: renamed from: a */
    public final Map<String, String> f37422a;

    /* JADX INFO: renamed from: m6.a$b */
    /* JADX INFO: compiled from: MonitoringAnnotations.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public HashMap<String, String> f37423a = new HashMap<>();

        /* JADX INFO: renamed from: a */
        public MonitoringAnnotations m35117a() {
            if (this.f37423a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            MonitoringAnnotations monitoringAnnotations = new MonitoringAnnotations(Collections.unmodifiableMap(this.f37423a));
            this.f37423a = null;
            return monitoringAnnotations;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m35115a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public Map<String, String> m35116b() {
        return this.f37422a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof MonitoringAnnotations) {
            return this.f37422a.equals(((MonitoringAnnotations) obj).f37422a);
        }
        return false;
    }

    public int hashCode() {
        return this.f37422a.hashCode();
    }

    public String toString() {
        return this.f37422a.toString();
    }

    public MonitoringAnnotations(Map<String, String> map) {
        this.f37422a = map;
    }
}
