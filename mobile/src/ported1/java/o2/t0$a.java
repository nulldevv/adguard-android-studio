package o2;

/** SettingBehavior.kt */
public final class t0$a extends o2.t0 {
    public final o2.t0$c a;

    public t0$a(o2.t0$c bodyAction) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) bodyAction, "bodyAction");
        this.a = bodyAction;
    }

    public final o2.t0$c a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.t0$a;
            if (flag) {
                o2.t0$a item = (o2.t0$a) object;
                o2.t0$c item2 = this.a;
                o2.t0$c item3 = item.a;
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
        o2.t0$c item = this.a;
        return item.hashCode();
    }

    public String toString() {
        o2.t0$c item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Action(bodyAction=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
