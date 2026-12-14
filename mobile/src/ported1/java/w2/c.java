package w2;

/** LicenseNavigationEvents.kt */
public final class c {
    public final w2.b a;

    public c(w2.b strategy) {
        kotlin.jvm.internal.p.g((Object) strategy, "strategy");
        this.a = strategy;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof w2.c;
            if (flag) {
                w2.c item = (w2.c) object;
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
        stringBuilder.append("CheckActivationEvent(strategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
