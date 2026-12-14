package K2;

/** TabConfiguration.kt */
public final class h$d extends K2.h {
    public final v2.c$c a;
    public final boolean b;

    public h$d(v2.c$c bundle, boolean flag) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) bundle, "bundle");
        this.a = bundle;
        this.b = flag;
    }

    public final v2.c$c d() {
        return this.a;
    }

    public final boolean e() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof K2.h$d;
            if (flag) {
                K2.h$d item = (K2.h$d) object;
                v2.c$c item2 = this.a;
                v2.c$c item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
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
        v2.c$c item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        return (value2 + value3);
    }

    public String toString() {
        v2.c$c item = this.a;
        boolean flag = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Reconfiguration(bundle=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", isDarkTheme=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
