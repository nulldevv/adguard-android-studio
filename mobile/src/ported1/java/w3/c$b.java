package w3;

/** PrivateDnsConflict.kt */
public final class c$b implements w3.c {
    public final w3.j a;

    public c$b(w3.j state) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        this.a = state;
    }

    public boolean a(w3.c item) {
        return w3.c$a.a((w3.c) this, item);
    }

    public final w3.j b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof w3.c$b;
            if (flag) {
                w3.c$b item = (w3.c$b) object;
                w3.j item2 = this.a;
                w3.j item3 = item.a;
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

    public String getMessage() {
        w3.j item = this.a;
        boolean flag = item instanceof w3.j$c;
        if (!flag) {
            boolean flag2 = item instanceof w3.j$b;
            if (!flag2) {
                boolean flag3 = item instanceof w3.j$a;
                if (!flag3) {
                    e7.l item2 = new e7.l();
                    throw item2;
                }
                return "Private DNS is disabled";
            }
            return "Private DNS is in \'Automatic\' mode";
        }
        w3.j$c item3 = (w3.j$c) item;
        String text = item3.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Private DNS is in \'Custom\' mode, selected DNS server is \'");
        stringBuilder.append(text);
        stringBuilder.append("\'");
        String text2 = stringBuilder.toString();
        return text2;
    }

    public int hashCode() {
        w3.j item = this.a;
        return item.hashCode();
    }

    public String toString() {
        w3.j item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Detected(state=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
