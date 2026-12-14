package o2;

/** SettingBehavior.kt */
public final class t0$e extends o2.t0 {
    public final o2.B0 a;
    public final o2.t0$f b;

    public t0$e(o2.B0 route, o2.t0$f item) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) route, "route");
        kotlin.jvm.internal.p.g((Object) item, "switch");
        this.a = route;
        this.b = item;
    }

    public final o2.B0 a() {
        return this.a;
    }

    public final o2.t0$f b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.t0$e;
            if (flag) {
                o2.t0$e item = (o2.t0$e) object;
                o2.B0 item2 = this.a;
                o2.B0 item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    o2.t0$f item4 = this.b;
                    o2.t0$f item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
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
        o2.B0 item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        o2.t0$f item2 = this.b;
        int value3 = item2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        o2.B0 item = this.a;
        o2.t0$f item2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NavigationWithToggle(route=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", switch=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
