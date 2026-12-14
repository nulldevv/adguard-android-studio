package c1;

/** RoutingManager.kt */
public final class h$b {
    public final c1.g a;

    public h$b(c1.g strategy) {
        kotlin.jvm.internal.p.f((Object) strategy, "strategy");
        this.a = strategy;
    }

    public final c1.g a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof c1.h$b;
            if (flag) {
                c1.h$b item = (c1.h$b) object;
                c1.g item2 = this.a;
                c1.g item3 = item.a;
                if (item2 == item3) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        c1.g item = this.a;
        return item.hashCode();
    }

    public String toString() {
        c1.g item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ParamsForProtection(strategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
