package I2;

/** ConnectivityManager.kt */
public final class e$c {
    public final I2.f a;

    public e$c(I2.f connectivityState) {
        kotlin.jvm.internal.p.f((Object) connectivityState, "connectivityState");
        this.a = connectivityState;
    }

    public final I2.f a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.e$c;
            if (flag) {
                I2.e$c item = (I2.e$c) object;
                I2.f item2 = this.a;
                I2.f item3 = item.a;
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
        I2.f item = this.a;
        return item.hashCode();
    }

    public String toString() {
        I2.f item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ParamsForNetworkEnvironment(connectivityState=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
