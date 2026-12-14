package z2;

/** PrivateDnsConflict.kt */
public final class c$b implements z2.c {
    public final z2.j a;

    public c$b(z2.j state) {
        kotlin.jvm.internal.p.f((Object) state, "state");
        this.a = state;
    }

    public boolean a(z2.c item) {
        return z2.c$a.a((z2.c) this, item);
    }

    public final z2.j b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof z2.c$b;
            if (flag) {
                z2.c$b item = (z2.c$b) object;
                z2.j item2 = this.a;
                z2.j item3 = item.a;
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

    public String getMessage() {
        z2.j item = this.a;
        boolean flag = item instanceof z2.j$c;
        if (!flag) {
            boolean flag2 = item instanceof z2.j$b;
            if (!flag2) {
                boolean flag3 = item instanceof z2.j$a;
                if (!flag3) {
                    m6.l item2 = new m6.l();
                    throw item2;
                }
                return "Private DNS is disabled";
            }
            return "Private DNS is in \'Automatic\' mode";
        }
        z2.j$c item3 = (z2.j$c) item;
        String text = item3.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Private DNS is in \'Custom\' mode, selected DNS server is \'");
        stringBuilder.append(text);
        stringBuilder.append("\'");
        String text2 = stringBuilder.toString();
        return text2;
    }

    public int hashCode() {
        z2.j item = this.a;
        return item.hashCode();
    }

    public String toString() {
        z2.j item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Detected(state=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
