package F3;

/** ConnectivityStateChanged.kt */
public final class g {
    public final F3.f a;
    public final F3.f b;

    public g(F3.f oldConnectivityState, F3.f newConnectivityState) {
        kotlin.jvm.internal.p.g((Object) oldConnectivityState, "oldConnectivityState");
        kotlin.jvm.internal.p.g((Object) newConnectivityState, "newConnectivityState");
        this.a = oldConnectivityState;
        this.b = newConnectivityState;
    }

    public final F3.f a() {
        return this.b;
    }

    public final F3.f b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof F3.g;
            if (flag) {
                F3.g item = (F3.g) object;
                F3.f item2 = this.a;
                F3.f item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    F3.f item4 = this.b;
                    F3.f item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                    if (flag3) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        F3.f item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        F3.f item2 = this.b;
        int value3 = item2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        F3.f item = this.a;
        F3.f item2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConnectivityStateChanged(oldConnectivityState=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", newConnectivityState=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
