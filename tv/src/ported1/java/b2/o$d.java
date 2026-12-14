package b2;

/** TvDialogDnsServersListViewModel.kt */
public final class o$d {
    public final L2.b a;
    public final boolean b;

    public o$d(L2.b server, boolean flag) {
        kotlin.jvm.internal.p.f((Object) server, "server");
        this.a = server;
        this.b = flag;
    }

    public final boolean a() {
        return this.b;
    }

    public final L2.b b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.o$d;
            if (flag) {
                b2.o$d item = (b2.o$d) object;
                L2.b item2 = this.a;
                L2.b item3 = item.a;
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
        L2.b item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        return (value2 + value3);
    }

    public String toString() {
        L2.b item = this.a;
        boolean flag = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DnsServerItem(server=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", selected=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
