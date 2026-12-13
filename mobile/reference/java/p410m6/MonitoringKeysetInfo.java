package p410m6;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import p282b6.KeyStatus;

/* JADX INFO: renamed from: m6.c, reason: use source file name */
/* JADX INFO: compiled from: MonitoringKeysetInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public final class MonitoringKeysetInfo {

    /* JADX INFO: renamed from: a */
    public final MonitoringAnnotations f37424a;

    /* JADX INFO: renamed from: b */
    public final List<c> f37425b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final Integer f37426c;

    /* JADX INFO: renamed from: m6.c$b */
    /* JADX INFO: compiled from: MonitoringKeysetInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public ArrayList<c> f37427a = new ArrayList<>();

        /* JADX INFO: renamed from: b */
        public MonitoringAnnotations f37428b = MonitoringAnnotations.f37421b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public Integer f37429c = null;

        /* JADX INFO: renamed from: a */
        public b m35119a(KeyStatus keyStatus, int i10, String str, String str2) {
            ArrayList<c> arrayList = this.f37427a;
            if (arrayList == null) {
                throw new IllegalStateException("addEntry cannot be called after build()");
            }
            arrayList.add(new c(keyStatus, i10, str, str2));
            return this;
        }

        /* JADX INFO: renamed from: b */
        public MonitoringKeysetInfo m35120b() throws GeneralSecurityException {
            if (this.f37427a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            Integer num = this.f37429c;
            if (num != null && !m35121c(num.intValue())) {
                throw new GeneralSecurityException("primary key ID is not present in entries");
            }
            MonitoringKeysetInfo monitoringKeysetInfo = new MonitoringKeysetInfo(this.f37428b, Collections.unmodifiableList(this.f37427a), this.f37429c);
            this.f37427a = null;
            return monitoringKeysetInfo;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m35121c(int i10) {
            Iterator<c> it = this.f37427a.iterator();
            while (it.hasNext()) {
                if (it.next().m35124a() == i10) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public b m35122d(MonitoringAnnotations monitoringAnnotations) {
            if (this.f37427a == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build()");
            }
            this.f37428b = monitoringAnnotations;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m35123e(int i10) {
            if (this.f37427a == null) {
                throw new IllegalStateException("setPrimaryKeyId cannot be called after build()");
            }
            this.f37429c = Integer.valueOf(i10);
            return this;
        }
    }

    /* JADX INFO: renamed from: m6.c$c */
    /* JADX INFO: compiled from: MonitoringKeysetInfo.java */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final KeyStatus f37430a;

        /* JADX INFO: renamed from: b */
        public final int f37431b;

        /* JADX INFO: renamed from: c */
        public final String f37432c;

        /* JADX INFO: renamed from: d */
        public final String f37433d;

        /* JADX INFO: renamed from: a */
        public int m35124a() {
            return this.f37431b;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f37430a == cVar.f37430a && this.f37431b == cVar.f37431b && this.f37432c.equals(cVar.f37432c) && this.f37433d.equals(cVar.f37433d);
        }

        public int hashCode() {
            return Objects.hash(this.f37430a, Integer.valueOf(this.f37431b), this.f37432c, this.f37433d);
        }

        public String toString() {
            return String.format("(status=%s, keyId=%s, keyType='%s', keyPrefix='%s')", this.f37430a, Integer.valueOf(this.f37431b), this.f37432c, this.f37433d);
        }

        public c(KeyStatus keyStatus, int i10, String str, String str2) {
            this.f37430a = keyStatus;
            this.f37431b = i10;
            this.f37432c = str;
            this.f37433d = str2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m35118a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof MonitoringKeysetInfo)) {
            return false;
        }
        MonitoringKeysetInfo monitoringKeysetInfo = (MonitoringKeysetInfo) obj;
        return this.f37424a.equals(monitoringKeysetInfo.f37424a) && this.f37425b.equals(monitoringKeysetInfo.f37425b) && Objects.equals(this.f37426c, monitoringKeysetInfo.f37426c);
    }

    public int hashCode() {
        return Objects.hash(this.f37424a, this.f37425b);
    }

    public String toString() {
        return String.format("(annotations=%s, entries=%s, primaryKeyId=%s)", this.f37424a, this.f37425b, this.f37426c);
    }

    public MonitoringKeysetInfo(MonitoringAnnotations monitoringAnnotations, List<c> list, Integer num) {
        this.f37424a = monitoringAnnotations;
        this.f37425b = list;
        this.f37426c = num;
    }
}
