package o2;

/** SettingBehavior.kt */
public final class t0$b extends o2.t0 {
    public final o2.t0$f a;
    public final o2.t0$c b;

    public t0$b(o2.t0$f item, o2.t0$c bodyAction) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) item, "switch");
        kotlin.jvm.internal.p.g((Object) bodyAction, "bodyAction");
        this.a = item;
        this.b = bodyAction;
    }

    public final o2.t0$c a() {
        return this.b;
    }

    public final o2.t0$f b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.t0$b;
            if (flag) {
                o2.t0$b item = (o2.t0$b) object;
                o2.t0$f item2 = this.a;
                o2.t0$f item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    o2.t0$c item4 = this.b;
                    o2.t0$c item5 = item.b;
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
        o2.t0$f item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        o2.t0$c item2 = this.b;
        int value3 = item2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        o2.t0$f item = this.a;
        o2.t0$c item2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ActionWithToggle(switch=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", bodyAction=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
