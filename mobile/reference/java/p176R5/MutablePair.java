package p176R5;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;

/* JADX INFO: renamed from: R5.i, reason: use source file name */
/* JADX INFO: compiled from: MutablePair.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MutablePair<T> {

    /* JADX INFO: renamed from: a */
    @Nullable
    public T f8885a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public T f8886b;

    /* JADX INFO: renamed from: a */
    public static boolean m10363a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: renamed from: b */
    public void m10364b(T t10, T t11) {
        this.f8885a = t10;
        this.f8886b = t11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return m10363a(pair.first, this.f8885a) && m10363a(pair.second, this.f8886b);
    }

    public int hashCode() {
        T t10 = this.f8885a;
        int iHashCode = t10 == null ? 0 : t10.hashCode();
        T t11 = this.f8886b;
        return iHashCode ^ (t11 != null ? t11.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f8885a + " " + this.f8886b + "}";
    }
}
