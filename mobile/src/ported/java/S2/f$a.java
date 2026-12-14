package S2;

/** ProxyServerEditViewModel.kt */
public final class f$a {
    public final boolean a;
    public final X4.a b;

    public f$a(boolean flag, X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = flag;
        this.b = colorStrategy;
    }

    public final X4.a a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof S2.f$a;
            if (flag) {
                S2.f$a item = (S2.f$a) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    X4.a item2 = this.b;
                    X4.a item3 = item.b;
                    if (item2 == item3) {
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
        boolean flag = this.a;
        int value = Boolean.hashCode(flag);
        int value2 = (value * 31);
        X4.a item = this.b;
        int value3 = item.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        boolean flag = this.a;
        X4.a item = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(outboundProxyEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", colorStrategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
