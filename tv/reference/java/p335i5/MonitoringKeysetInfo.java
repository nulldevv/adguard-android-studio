package p335i5;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import p212X4.KeyStatus;

/* JADX INFO: renamed from: i5.c, reason: use source file name */
/* JADX INFO: compiled from: MonitoringKeysetInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MonitoringKeysetInfo {

    /* JADX INFO: renamed from: a */
    public final MonitoringAnnotations f13921a;

    /* JADX INFO: renamed from: b */
    public final List<c> f13922b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final Integer f13923c;

    /* JADX INFO: renamed from: i5.c$b */
    /* JADX INFO: compiled from: MonitoringKeysetInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public ArrayList<c> f13924a = new ArrayList<>();

        /* JADX INFO: renamed from: b */
        public MonitoringAnnotations f13925b = MonitoringAnnotations.f13918b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public Integer f13926c = null;

        /* JADX INFO: renamed from: a */
        public b m15624a(KeyStatus keyStatus, int i9, String str, String str2) {
            ArrayList<c> arrayList = this.f13924a;
            if (arrayList == null) {
                throw new IllegalStateException("addEntry cannot be called after build()");
            }
            arrayList.add(new c(keyStatus, i9, str, str2));
            return this;
        }

        /* JADX INFO: renamed from: b */
        public MonitoringKeysetInfo m15625b() throws GeneralSecurityException {
            if (this.f13924a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            Integer num = this.f13926c;
            if (num != null && !m15626c(num.intValue())) {
                throw new GeneralSecurityException("primary key ID is not present in entries");
            }
            MonitoringKeysetInfo monitoringKeysetInfo = new MonitoringKeysetInfo(this.f13925b, Collections.unmodifiableList(this.f13924a), this.f13926c);
            this.f13924a = null;
            return monitoringKeysetInfo;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m15626c(int i9) {
            Iterator<c> it = this.f13924a.iterator();
            while (it.hasNext()) {
                if (it.next().m15629a() == i9) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public b m15627d(MonitoringAnnotations monitoringAnnotations) {
            if (this.f13924a == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build()");
            }
            this.f13925b = monitoringAnnotations;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m15628e(int i9) {
            if (this.f13924a == null) {
                throw new IllegalStateException("setPrimaryKeyId cannot be called after build()");
            }
            this.f13926c = Integer.valueOf(i9);
            return this;
        }
    }

    /* JADX INFO: renamed from: i5.c$c */
    /* JADX INFO: compiled from: MonitoringKeysetInfo.java */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final KeyStatus f13927a;

        /* JADX INFO: renamed from: b */
        public final int f13928b;

        /* JADX INFO: renamed from: c */
        public final String f13929c;

        /* JADX INFO: renamed from: d */
        public final String f13930d;

        /* JADX INFO: renamed from: a */
        public int m15629a() {
            return this.f13928b;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f13927a == cVar.f13927a && this.f13928b == cVar.f13928b && this.f13929c.equals(cVar.f13929c) && this.f13930d.equals(cVar.f13930d);
        }

        public int hashCode() {
            return Objects.hash(this.f13927a, Integer.valueOf(this.f13928b), this.f13929c, this.f13930d);
        }

        public String toString() {
            return String.format("(status=%s, keyId=%s, keyType='%s', keyPrefix='%s')", this.f13927a, Integer.valueOf(this.f13928b), this.f13929c, this.f13930d);
        }

        public c(KeyStatus keyStatus, int i9, String str, String str2) {
            this.f13927a = keyStatus;
            this.f13928b = i9;
            this.f13929c = str;
            this.f13930d = str2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m15623a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof MonitoringKeysetInfo)) {
            return false;
        }
        MonitoringKeysetInfo monitoringKeysetInfo = (MonitoringKeysetInfo) obj;
        return this.f13921a.equals(monitoringKeysetInfo.f13921a) && this.f13922b.equals(monitoringKeysetInfo.f13922b) && Objects.equals(this.f13923c, monitoringKeysetInfo.f13923c);
    }

    public int hashCode() {
        return Objects.hash(this.f13921a, this.f13922b);
    }

    public String toString() {
        return String.format("(annotations=%s, entries=%s, primaryKeyId=%s)", this.f13921a, this.f13922b, this.f13923c);
    }

    public MonitoringKeysetInfo(MonitoringAnnotations monitoringAnnotations, List<c> list, Integer num) {
        this.f13921a = monitoringAnnotations;
        this.f13922b = list;
        this.f13923c = num;
    }
}
