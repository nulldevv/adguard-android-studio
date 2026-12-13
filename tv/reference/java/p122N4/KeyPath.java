package p122N4;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: N4.e, reason: use source file name */
/* JADX INFO: compiled from: KeyPath.java */
/* JADX INFO: loaded from: classes2.dex */
public class KeyPath {

    /* JADX INFO: renamed from: c */
    public static final KeyPath f3826c = new KeyPath("COMPOSITION");

    /* JADX INFO: renamed from: a */
    public final List<String> f3827a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public KeyPathElement f3828b;

    public KeyPath(String... strArr) {
        this.f3827a = Arrays.asList(strArr);
    }

    @CheckResult
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: a */
    public KeyPath m4554a(String str) {
        KeyPath keyPath = new KeyPath(this);
        keyPath.f3827a.add(str);
        return keyPath;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4555b() {
        List<String> list = this.f3827a;
        return list.get(list.size() - 1).equals("**");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: c */
    public boolean m4556c(String str, int i9) {
        if (i9 >= this.f3827a.size()) {
            return false;
        }
        boolean z9 = i9 == this.f3827a.size() - 1;
        String str2 = this.f3827a.get(i9);
        if (!str2.equals("**")) {
            return (z9 || (i9 == this.f3827a.size() + (-2) && m4555b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z9 && this.f3827a.get(i9 + 1).equals(str)) {
            return i9 == this.f3827a.size() + (-2) || (i9 == this.f3827a.size() + (-3) && m4555b());
        }
        if (z9) {
            return true;
        }
        int i10 = i9 + 1;
        if (i10 < this.f3827a.size() - 1) {
            return false;
        }
        return this.f3827a.get(i10).equals(str);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: d */
    public KeyPathElement m4557d() {
        return this.f3828b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: e */
    public int m4558e(String str, int i9) {
        if (m4559f(str)) {
            return 0;
        }
        if (this.f3827a.get(i9).equals("**")) {
            return (i9 != this.f3827a.size() - 1 && this.f3827a.get(i9 + 1).equals(str)) ? 2 : 0;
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
        if (!this.f3827a.equals(keyPath.f3827a)) {
            return false;
        }
        KeyPathElement keyPathElement = this.f3828b;
        KeyPathElement keyPathElement2 = keyPath.f3828b;
        if (keyPathElement != null) {
            return keyPathElement.equals(keyPathElement2);
        }
        return keyPathElement2 == null;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m4559f(String str) {
        return "__container".equals(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: g */
    public boolean m4560g(String str, int i9) {
        if (m4559f(str)) {
            return true;
        }
        if (i9 >= this.f3827a.size()) {
            return false;
        }
        return this.f3827a.get(i9).equals(str) || this.f3827a.get(i9).equals("**") || this.f3827a.get(i9).equals("*");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: h */
    public boolean m4561h(String str, int i9) {
        return "__container".equals(str) || i9 < this.f3827a.size() - 1 || this.f3827a.get(i9).equals("**");
    }

    public int hashCode() {
        int iHashCode = this.f3827a.hashCode() * 31;
        KeyPathElement keyPathElement = this.f3828b;
        return iHashCode + (keyPathElement != null ? keyPathElement.hashCode() : 0);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: i */
    public KeyPath m4562i(KeyPathElement keyPathElement) {
        KeyPath keyPath = new KeyPath(this);
        keyPath.f3828b = keyPathElement;
        return keyPath;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPath{keys=");
        sb.append(this.f3827a);
        sb.append(",resolved=");
        sb.append(this.f3828b != null);
        sb.append(CoreConstants.CURLY_RIGHT);
        return sb.toString();
    }

    public KeyPath(KeyPath keyPath) {
        this.f3827a = new ArrayList(keyPath.f3827a);
        this.f3828b = keyPath.f3828b;
    }
}
