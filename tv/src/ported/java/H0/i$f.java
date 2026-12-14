package H0;

/** PlusState.kt */
public final class i$f implements H0.i {
    public final java.util.Date e;

    public i$f() {
        this((java.util.Date) null, 1, (kotlin.jvm.internal.h) null);
    }

    public i$f(java.util.Date date) {
        this.e = date;
    }

    public i$f(java.util.Date date, int value, kotlin.jvm.internal.h item) {
        this(((value & 1) != 0 ? null : date));
    }

    public final java.util.Date a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H0.i$f;
            if (flag) {
                H0.i$f item = (H0.i$f) object;
                java.util.Date date = this.e;
                java.util.Date date2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) date, (Object) date2);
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

    public void serialize(f3.b item) {
        H0.i$h.a((H0.i) this, item);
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
