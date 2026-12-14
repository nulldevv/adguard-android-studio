package o2;

/** SettingBehavior.kt */
public final class t0$g extends o2.t0 {
    public final o2.t0$f a;

    public t0$g(o2.t0$f item) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) item, "switch");
        this.a = item;
    }

    public final o2.t0$f a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.t0$g;
            if (flag) {
                o2.t0$g item = (o2.t0$g) object;
                o2.t0$f item2 = this.a;
                o2.t0$f item3 = item.a;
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
        o2.t0$f item = this.a;
        return item.hashCode();
    }

    public String toString() {
        o2.t0$f item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Toggle(switch=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
