package b2;

/** TvDnsProtectionViewModel.kt */
public final class v$b {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final b2.v$c d;

    public v$b(boolean flag, boolean flag2, boolean flag3, b2.v$c selectedServer) {
        kotlin.jvm.internal.p.f((Object) selectedServer, "selectedServer");
        this.a = flag;
        this.b = flag2;
        this.c = flag3;
        this.d = selectedServer;
    }

    public final boolean a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public final boolean c() {
        return this.c;
    }

    public final b2.v$c d() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.v$b;
            if (flag) {
                b2.v$b item = (b2.v$b) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    boolean flag4 = this.b;
                    boolean flag5 = item.b;
                    if (flag4 == flag5) {
                        boolean flag6 = this.c;
                        boolean flag7 = item.c;
                        if (flag6 == flag7) {
                            b2.v$c item2 = this.d;
                            b2.v$c item3 = item.d;
                            boolean flag8 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                            if (flag8) {
                                return true;
                            }
                            return false;
                        }
                        return false;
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
        boolean flag2 = this.b;
        int value3 = Boolean.hashCode(flag2);
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        boolean flag3 = this.c;
        int value6 = Boolean.hashCode(flag3);
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        b2.v$c item = this.d;
        int value9 = item.hashCode();
        return (value8 + value9);
    }

    public String toString() {
        boolean flag = this.a;
        boolean flag2 = this.b;
        boolean flag3 = this.c;
        b2.v$c item = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(dnsProtectionEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", basicDnsProtectionEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", dnsUserRulesEnabled=");
        stringBuilder.append(flag3);
        stringBuilder.append(", selectedServer=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
