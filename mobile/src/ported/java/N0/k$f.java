package N0;

/** PlusState.kt */
public final class k$f implements N0.k {
    public final java.util.Date e;

    public k$f() {
        this((java.util.Date) null, 1, (kotlin.jvm.internal.h) null);
    }

    public k$f(java.util.Date date) {
        this.e = date;
    }

    public k$f(java.util.Date date, int value, kotlin.jvm.internal.h item) {
        this(((value & 1) != 0 ? null : date));
    }

    public final java.util.Date a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof N0.k$f;
            if (flag) {
                N0.k$f item = (N0.k$f) object;
                java.util.Date date = this.e;
                java.util.Date date2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) date, (Object) date2);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        java.util.Date date = this.e;
        if (date != null) {
            return date.hashCode();
        }
        return 0;
    }

    public void serialize(c4.b item) {
        N0.k$h.a((N0.k) this, item);
    }

    public String toString() {
        java.util.Date date = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CachedTrial(expirationDate=");
        stringBuilder.append((Object) date);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
