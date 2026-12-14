package i1;

/** RoutingManager.kt */
public final class h$b {
    public final i1.g a;

    public h$b(i1.g strategy) {
        kotlin.jvm.internal.p.g((Object) strategy, "strategy");
        this.a = strategy;
    }

    public final i1.g a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof i1.h$b;
            if (flag) {
                i1.h$b item = (i1.h$b) object;
                i1.g item2 = this.a;
                i1.g item3 = item.a;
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
        i1.g item = this.a;
        return item.hashCode();
    }

    public String toString() {
        i1.g item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ParamsForProtection(strategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
