package o2;

/** SettingRoute.kt */
public final class B0 {
    public final int a;
    public final kotlin.jvm.functions.Function1 b;

    public B0(int value, kotlin.jvm.functions.Function1 function1) {
        this.a = value;
        this.b = function1;
    }

    public B0(int value, kotlin.jvm.functions.Function1 function1, int value2, kotlin.jvm.internal.h item) {
        this(value, ((value2 & 2) != 0 ? null : function1));
    }

    public final kotlin.jvm.functions.Function1 a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.B0;
            if (flag) {
                o2.B0 item = (o2.B0) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    kotlin.jvm.functions.Function1 function1 = this.b;
                    kotlin.jvm.functions.Function1 function12 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) function1, (Object) function12);
                    if (flag2) {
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
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        kotlin.jvm.functions.Function1 function1 = this.b;
        if (function1 != null) {
            int value4 = function1.hashCode();
            return (value3 + value4);
        }
        return (value3 + 0);
    }

    public String toString() {
        int value = this.a;
        kotlin.jvm.functions.Function1 function1 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SettingRoute(destination=");
        stringBuilder.append(value);
        stringBuilder.append(", arguments=");
        stringBuilder.append((Object) function1);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
