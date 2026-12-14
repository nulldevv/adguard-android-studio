package H0;

/** LicenseActivationState.kt */
public final class d$e implements H0.d {
    public final P1.a a;

    public d$e(P1.a strategy) {
        kotlin.jvm.internal.p.f((Object) strategy, "strategy");
        this.a = strategy;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H0.d$e;
            if (flag) {
                H0.d$e item = (H0.d$e) object;
                P1.a item2 = this.a;
                P1.a item3 = item.a;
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
        P1.a item = this.a;
        return item.hashCode();
    }

    public String toString() {
        P1.a item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Success(strategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
