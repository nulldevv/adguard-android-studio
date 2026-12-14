package I2;

/** ConnectivityStateChanged.kt */
public final class g {
    public final I2.f a;
    public final I2.f b;

    public g(I2.f oldConnectivityState, I2.f newConnectivityState) {
        kotlin.jvm.internal.p.f((Object) oldConnectivityState, "oldConnectivityState");
        kotlin.jvm.internal.p.f((Object) newConnectivityState, "newConnectivityState");
        this.a = oldConnectivityState;
        this.b = newConnectivityState;
    }

    public final I2.f a() {
        return this.b;
    }

    public final I2.f b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.g;
            if (flag) {
                I2.g item = (I2.g) object;
                I2.f item2 = this.a;
                I2.f item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    I2.f item4 = this.b;
                    I2.f item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) item4, (Object) item5);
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
        I2.f item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        I2.f item2 = this.b;
        int value3 = item2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        I2.f item = this.a;
        I2.f item2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConnectivityStateChanged(oldConnectivityState=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", newConnectivityState=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
