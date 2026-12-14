package b2;

/** TvAdGuardVpnViewModel.kt */
public final class c$c$b implements b2.c$c {
    public final boolean a;
    public final b2.c$d b;

    public c$c$b(boolean flag, b2.c$d note) {
        kotlin.jvm.internal.p.f((Object) note, "note");
        this.a = flag;
        this.b = note;
    }

    public final boolean a() {
        return this.a;
    }

    public final b2.c$d b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.c$c$b;
            if (flag) {
                b2.c$c$b item = (b2.c$c$b) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    b2.c$d item2 = this.b;
                    b2.c$d item3 = item.b;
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
        b2.c$d item = this.b;
        int value3 = item.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        boolean flag = this.a;
        b2.c$d item = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Integration(checked=");
        stringBuilder.append(flag);
        stringBuilder.append(", note=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
