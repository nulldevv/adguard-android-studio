package b2;

/** TvDialogDnsServersListViewModel.kt */
public final class o$e {
    public final L2.a a;
    public final boolean b;

    public o$e(L2.a provider, boolean flag) {
        kotlin.jvm.internal.p.f((Object) provider, "provider");
        this.a = provider;
        this.b = flag;
    }

    public final L2.a a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.o$e;
            if (flag) {
                b2.o$e item = (b2.o$e) object;
                L2.a item2 = this.a;
                L2.a item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    boolean flag3 = this.b;
                    boolean flag4 = item.b;
                    if (flag3 == flag4) {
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
        L2.a item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        return (value2 + value3);
    }

    public String toString() {
        L2.a item = this.a;
        boolean flag = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ProviderItem(provider=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", selected=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
