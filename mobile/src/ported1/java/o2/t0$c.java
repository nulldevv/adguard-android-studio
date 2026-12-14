package o2;

/** SettingBehavior.kt */
public final class t0$c {
    public final kotlin.jvm.functions.Function2 a;

    public t0$c(kotlin.jvm.functions.Function2 execute) {
        kotlin.jvm.internal.p.g((Object) execute, "execute");
        this.a = execute;
    }

    public final kotlin.jvm.functions.Function2 a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.t0$c;
            if (flag) {
                o2.t0$c item = (o2.t0$c) object;
                kotlin.jvm.functions.Function2 function2 = this.a;
                kotlin.jvm.functions.Function2 function22 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) function2, (Object) function22);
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
        kotlin.jvm.functions.Function2 function2 = this.a;
        return function2.hashCode();
    }

    public String toString() {
        kotlin.jvm.functions.Function2 function2 = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BodyAction(execute=");
        stringBuilder.append((Object) function2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
