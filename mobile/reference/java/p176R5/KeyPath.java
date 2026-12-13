package p176R5;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: R5.e, reason: use source file name */
/* JADX INFO: compiled from: KeyPath.java */
/* JADX INFO: loaded from: classes2.dex */
public class KeyPath {

    /* JADX INFO: renamed from: c */
    public static final KeyPath f8877c = new KeyPath("COMPOSITION");

    /* JADX INFO: renamed from: a */
    public final List<String> f8878a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public KeyPathElement f8879b;

    public KeyPath(String... strArr) {
        this.f8878a = Arrays.asList(strArr);
    }

    @CheckResult
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: a */
    public KeyPath m10350a(String str) {
        KeyPath keyPath = new KeyPath(this);
        keyPath.f8878a.add(str);
        return keyPath;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m10351b() {
        List<String> list = this.f8878a;
        return list.get(list.size() - 1).equals("**");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: c */
    public boolean m10352c(String str, int i10) {
        if (i10 >= this.f8878a.size()) {
            return false;
        }
        boolean z9 = i10 == this.f8878a.size() - 1;
        String str2 = this.f8878a.get(i10);
        if (!str2.equals("**")) {
            return (z9 || (i10 == this.f8878a.size() + (-2) && m10351b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z9 && this.f8878a.get(i10 + 1).equals(str)) {
            return i10 == this.f8878a.size() + (-2) || (i10 == this.f8878a.size() + (-3) && m10351b());
        }
        if (z9) {
            return true;
        }
        int i11 = i10 + 1;
        if (i11 < this.f8878a.size() - 1) {
            return false;
        }
        return this.f8878a.get(i11).equals(str);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: d */
    public KeyPathElement m10353d() {
        return this.f8879b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: e */
    public int m10354e(String str, int i10) {
        if (m10355f(str)) {
            return 0;
        }
        if (this.f8878a.get(i10).equals("**")) {
            return (i10 != this.f8878a.size() - 1 && this.f8878a.get(i10 + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        KeyPath keyPath = (KeyPath) obj;
        if (!this.f8878a.equals(keyPath.f8878a)) {
            return false;
        }
        KeyPathElement keyPathElement = this.f8879b;
        KeyPathElement keyPathElement2 = keyPath.f8879b;
        if (keyPathElement != null) {
            return keyPathElement.equals(keyPathElement2);
        }
        return keyPathElement2 == null;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m10355f(String str) {
        return "__container".equals(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: g */
    public boolean m10356g(String str, int i10) {
        if (m10355f(str)) {
            return true;
        }
        if (i10 >= this.f8878a.size()) {
            return false;
        }
        return this.f8878a.get(i10).equals(str) || this.f8878a.get(i10).equals("**") || this.f8878a.get(i10).equals("*");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: h */
    public boolean m10357h(String str, int i10) {
        return "__container".equals(str) || i10 < this.f8878a.size() - 1 || this.f8878a.get(i10).equals("**");
    }

    public int hashCode() {
        int iHashCode = this.f8878a.hashCode() * 31;
        KeyPathElement keyPathElement = this.f8879b;
        return iHashCode + (keyPathElement != null ? keyPathElement.hashCode() : 0);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: i */
    public KeyPath m10358i(KeyPathElement keyPathElement) {
        KeyPath keyPath = new KeyPath(this);
        keyPath.f8879b = keyPathElement;
        return keyPath;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPath{keys=");
        sb.append(this.f8878a);
        sb.append(",resolved=");
        sb.append(this.f8879b != null);
        sb.append(CoreConstants.CURLY_RIGHT);
        return sb.toString();
    }

    public KeyPath(KeyPath keyPath) {
        this.f8878a = new ArrayList(keyPath.f8878a);
        this.f8879b = keyPath.f8879b;
    }
}
