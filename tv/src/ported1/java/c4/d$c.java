package c4;

/** MarketRedirectFallback.kt */
public final class d$c implements c4.d {
    public final B6.a a;

    public d$c() {
        this((B6.a) null, 1, (kotlin.jvm.internal.h) null);
    }

    public d$c(B6.a item) {
        this.a = item;
    }

    public d$c(B6.a item, int value, kotlin.jvm.internal.h item2) {
        this(((value & 1) != 0 ? null : item));
    }

    public final B6.a a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof c4.d$c;
            if (flag) {
                c4.d$c item = (c4.d$c) object;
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
        if (item != null) {
            return item.hashCode();
        }
        return 0;
    }

    public String toString() {
        B6.a item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WebStore(onFailure=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
