package N0;

/** LicenseActivationState.kt */
public final class f$e implements N0.f {
    public final w2.b a;

    public f$e(w2.b strategy) {
        kotlin.jvm.internal.p.g((Object) strategy, "strategy");
        this.a = strategy;
    }

    public final w2.b a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof N0.f$e;
            if (flag) {
                N0.f$e item = (N0.f$e) object;
                w2.b item2 = this.a;
                w2.b item3 = item.a;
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
        w2.b item = this.a;
        return item.hashCode();
    }

    public String toString() {
        w2.b item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Success(strategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
