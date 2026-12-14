package g5;

/** MarketRedirectFallback.kt */
public final class d$c implements g5.d {
    public final t7.a a;

    public d$c() {
        this((t7.a) null, 1, (kotlin.jvm.internal.h) null);
    }

    public d$c(t7.a item) {
        this.a = item;
    }

    public d$c(t7.a item, int value, kotlin.jvm.internal.h item2) {
        this(((value & 1) != 0 ? null : item));
    }

    public final t7.a a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof g5.d$c;
            if (flag) {
                g5.d$c item = (g5.d$c) object;
                t7.a item2 = this.a;
                t7.a item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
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
        t7.a item = this.a;
        if (item != null) {
            return item.hashCode();
        }
        return 0;
    }

    public String toString() {
        t7.a item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WebStore(onFailure=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
