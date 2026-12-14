package H;

/** HttpsFilteringManager.kt */
public final class g$b {
    public final H.i a;

    public g$b(H.i httpsFilteringState) {
        kotlin.jvm.internal.p.f((Object) httpsFilteringState, "httpsFilteringState");
        this.a = httpsFilteringState;
    }

    public final H.i a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H.g$b;
            if (flag) {
                H.g$b item = (H.g$b) object;
                H.i item2 = this.a;
                H.i item3 = item.a;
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
        H.i item = this.a;
        return item.hashCode();
    }

    public String toString() {
        H.i item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ParamsForNetworkEnvironment(httpsFilteringState=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
