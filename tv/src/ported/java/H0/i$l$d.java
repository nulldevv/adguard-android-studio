package H0;

/** PlusState.kt */
public final class i$l$d implements H0.i$l {
    public final java.util.Date e;

    public i$l$d(java.util.Date date) {
        kotlin.jvm.internal.p.f((Object) date, "date");
        this.e = date;
    }

    public final java.util.Date a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H0.i$l$d;
            if (flag) {
                H0.i$l$d item = (H0.i$l$d) object;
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
        return date.hashCode();
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        H0.i$l$d$a item = new H0.i$l$d$a(this);
        view.a("withNextBillingDate", (kotlin.jvm.functions.Function1) item);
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
