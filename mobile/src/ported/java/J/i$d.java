package J;

/** HttpsFilteringManager.kt */
public final class i$d {
    public final J.l a;

    public i$d(J.l httpsFilteringState) {
        kotlin.jvm.internal.p.g((Object) httpsFilteringState, "httpsFilteringState");
        this.a = httpsFilteringState;
    }

    public final J.l a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof J.i$d;
            if (flag) {
                J.i$d item = (J.i$d) object;
                J.l item2 = this.a;
                J.l item3 = item.a;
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
        J.l item = this.a;
        return item.hashCode();
    }

    public String toString() {
        J.l item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ParamsForNetworkEnvironment(httpsFilteringState=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
