package o2;

/** SettingBehavior.kt */
public final class t0$f {
    public final t7.a a;
    public final kotlin.jvm.functions.Function2 b;

    public t0$f(t7.a state, kotlin.jvm.functions.Function2 apply) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        kotlin.jvm.internal.p.g((Object) apply, "apply");
        this.a = state;
        this.b = apply;
    }

    public final kotlin.jvm.functions.Function2 a() {
        return this.b;
    }

    public final t7.a b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.t0$f;
            if (flag) {
                o2.t0$f item = (o2.t0$f) object;
                t7.a item2 = this.a;
                t7.a item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    kotlin.jvm.functions.Function2 function2 = this.b;
                    kotlin.jvm.functions.Function2 function22 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) function2, (Object) function22);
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
        t7.a item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        kotlin.jvm.functions.Function2 function2 = this.b;
        int value3 = function2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        t7.a item = this.a;
        kotlin.jvm.functions.Function2 function2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Switch(state=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", apply=");
        stringBuilder.append((Object) function2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
