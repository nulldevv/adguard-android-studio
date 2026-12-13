package p122N4;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;

/* JADX INFO: renamed from: N4.i, reason: use source file name */
/* JADX INFO: compiled from: MutablePair.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MutablePair<T> {

    /* JADX INFO: renamed from: a */
    @Nullable
    public T f3834a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public T f3835b;

    /* JADX INFO: renamed from: a */
    public static boolean m4567a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: renamed from: b */
    public void m4568b(T t9, T t10) {
        this.f3834a = t9;
        this.f3835b = t10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return m4567a(pair.first, this.f3834a) && m4567a(pair.second, this.f3835b);
    }

    public int hashCode() {
        T t9 = this.f3834a;
        int iHashCode = t9 == null ? 0 : t9.hashCode();
        T t10 = this.f3835b;
        return iHashCode ^ (t10 != null ? t10.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f3834a + " " + this.f3835b + "}";
    }
}
