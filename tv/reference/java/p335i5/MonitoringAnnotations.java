package p335i5;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: i5.a, reason: use source file name */
/* JADX INFO: compiled from: MonitoringAnnotations.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MonitoringAnnotations {

    /* JADX INFO: renamed from: b */
    public static final MonitoringAnnotations f13918b = m15620a().m15622a();

    /* JADX INFO: renamed from: a */
    public final Map<String, String> f13919a;

    /* JADX INFO: renamed from: i5.a$b */
    /* JADX INFO: compiled from: MonitoringAnnotations.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public HashMap<String, String> f13920a = new HashMap<>();

        /* JADX INFO: renamed from: a */
        public MonitoringAnnotations m15622a() {
            if (this.f13920a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            MonitoringAnnotations monitoringAnnotations = new MonitoringAnnotations(Collections.unmodifiableMap(this.f13920a));
            this.f13920a = null;
            return monitoringAnnotations;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m15620a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public Map<String, String> m15621b() {
        return this.f13919a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof MonitoringAnnotations) {
            return this.f13919a.equals(((MonitoringAnnotations) obj).f13919a);
        }
        return false;
    }

    public int hashCode() {
        return this.f13919a.hashCode();
    }

    public String toString() {
        return this.f13919a.toString();
    }

    public MonitoringAnnotations(Map<String, String> map) {
        this.f13919a = map;
    }
}
