package o2;

/** SettingBehavior.kt */
public final class t0$d extends o2.t0 {
    public final o2.B0 a;

    public t0$d(o2.B0 route) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) route, "route");
        this.a = route;
    }

    public final o2.B0 a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.t0$d;
            if (flag) {
                o2.t0$d item = (o2.t0$d) object;
                o2.B0 item2 = this.a;
                o2.B0 item3 = item.a;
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

    public int hashCode() {
        o2.B0 item = this.a;
        return item.hashCode();
    }

    public String toString() {
        o2.B0 item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Navigation(route=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
