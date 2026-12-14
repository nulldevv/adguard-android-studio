package c4;

/** MarketRedirectFallback.kt */
public final class d$b implements c4.d {
    public final B6.a a;

    public d$b(B6.a action) {
        kotlin.jvm.internal.p.f((Object) action, "action");
        this.a = action;
    }

    public final B6.a a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof c4.d$b;
            if (flag) {
                c4.d$b item = (c4.d$b) object;
                B6.a item2 = this.a;
                B6.a item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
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
        B6.a item = this.a;
        return item.hashCode();
    }

    public String toString() {
        B6.a item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Direct(action=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
