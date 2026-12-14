package F3;

/** ConnectivityManager.kt */
public final class e$c {
    public final F3.f a;

    public e$c(F3.f connectivityState) {
        kotlin.jvm.internal.p.g((Object) connectivityState, "connectivityState");
        this.a = connectivityState;
    }

    public final F3.f a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof F3.e$c;
            if (flag) {
                F3.e$c item = (F3.e$c) object;
                F3.f item2 = this.a;
                F3.f item3 = item.a;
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
        F3.f item = this.a;
        return item.hashCode();
    }

    public String toString() {
        F3.f item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ParamsForNetworkEnvironment(connectivityState=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
