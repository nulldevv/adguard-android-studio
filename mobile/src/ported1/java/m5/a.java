package m5;

/** Points.kt */
public abstract class a {
    public Number a;
    public Number b;

    public a(Number x, Number y) {
        kotlin.jvm.internal.p.g((Object) x, "x");
        kotlin.jvm.internal.p.g((Object) y, "y");
        this.a = x;
        this.b = y;
    }

    public final Number a() {
        return this.a;
    }

    public final Number b() {
        return this.b;
    }

    public final void c(Number number) {
        kotlin.jvm.internal.p.g((Object) number, "<set-?>");
        this.a = number;
    }

    public final void d(Number number) {
        kotlin.jvm.internal.p.g((Object) number, "<set-?>");
        this.b = number;
    }

    public boolean equals(Object object) {
        if (this != object) {
            Class type = this.getClass();
            if (object == null) {
                boolean flag = kotlin.jvm.internal.p.b((Object) type, (Object) null);
                if (flag) {
                    kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.view.chart.AbstractPoint<*, *>");
                    m5.a item = (m5.a) object;
                    Number number = this.a;
                    Number number2 = item.a;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) number, (Object) number2);
                    if (flag2) {
                        Number number3 = this.b;
                        Number number4 = item.b;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) number3, (Object) number4);
                        if (flag3) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            Class type2 = object.getClass();
            boolean flag4 = kotlin.jvm.internal.p.b((Object) type, (Object) type2);
            if (flag4) {
                kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.view.chart.AbstractPoint<*, *>");
                m5.a item2 = (m5.a) object;
                Number number5 = this.a;
                Number number6 = item2.a;
                boolean flag5 = kotlin.jvm.internal.p.b((Object) number5, (Object) number6);
                if (flag5) {
                    Number number7 = this.b;
                    Number number8 = item2.b;
                    boolean flag6 = kotlin.jvm.internal.p.b((Object) number7, (Object) number8);
                    if (flag6) {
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
        Number number = this.a;
        int value = number.hashCode();
        int value2 = (value * 31);
        Number number2 = this.b;
        int value3 = number2.hashCode();
        return (value2 + value3);
    }
}
