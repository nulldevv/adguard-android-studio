package N0;

/** PlusState.kt */
public final class k$l$d implements N0.k$l {
    public final java.util.Date e;

    public k$l$d(java.util.Date date) {
        kotlin.jvm.internal.p.g((Object) date, "date");
        this.e = date;
    }

    public final java.util.Date a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof N0.k$l$d;
            if (flag) {
                N0.k$l$d item = (N0.k$l$d) object;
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
        return date.hashCode();
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        N0.k$l$d$a item = new N0.k$l$d$a(this);
        view.b("withNextBillingDate", (kotlin.jvm.functions.Function1) item);
    }

    public String toString() {
        java.util.Date date = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WithNextBillingDate(date=");
        stringBuilder.append((Object) date);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
