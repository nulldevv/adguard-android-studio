package H;

/** GlobalFirewallRule.kt */
public final class B implements X3.b {
    public static final H.B$a m;
    public boolean e;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    static {
        H.B$a item = new H.B$a((kotlin.jvm.internal.h) null);
        m = item;
    }

    public B(boolean flag, boolean flag2, boolean flag3, boolean flag4, boolean flag5) {
        this.e = flag;
        this.i = flag2;
        this.j = flag3;
        this.k = flag4;
        this.l = flag5;
    }

    public final boolean a() {
        return this.e;
    }

    public final boolean b() {
        return this.i;
    }

    public final boolean c() {
        return this.j;
    }

    public final boolean d() {
        return this.k;
    }

    public final boolean e() {
        return this.l;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H.B;
            if (flag) {
                H.B item = (H.B) object;
                boolean flag2 = this.e;
                boolean flag3 = item.e;
                if (flag2 == flag3) {
                    boolean flag4 = this.i;
                    boolean flag5 = item.i;
                    if (flag4 == flag5) {
                        boolean flag6 = this.j;
                        boolean flag7 = item.j;
                        if (flag6 == flag7) {
                            boolean flag8 = this.k;
                            boolean flag9 = item.k;
                            if (flag8 == flag9) {
                                boolean flag10 = this.l;
                                boolean flag11 = item.l;
                                if (flag10 == flag11) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void f(boolean flag) {
        this.e = flag;
    }

    public final void g(boolean flag) {
        this.i = flag;
    }

    public final void h(boolean flag) {
        this.j = flag;
    }

    public int hashCode() {
        boolean flag = this.e;
        int value = Boolean.hashCode(flag);
        int value2 = (value * 31);
        boolean flag2 = this.i;
        int value3 = Boolean.hashCode(flag2);
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        boolean flag3 = this.j;
        int value6 = Boolean.hashCode(flag3);
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        boolean flag4 = this.k;
        int value9 = Boolean.hashCode(flag4);
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        boolean flag5 = this.l;
        int value12 = Boolean.hashCode(flag5);
        return (value11 + value12);
    }

    public final void i(boolean flag) {
        this.k = flag;
    }

    public final void j(boolean flag) {
        this.l = flag;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        boolean flag = this.e;
        Boolean item = Boolean.valueOf(flag);
        view.o("internetOnCellularIsAllowed", item);
        boolean flag2 = this.i;
        Boolean item2 = Boolean.valueOf(flag2);
        view.o("internetOnCellularIsAllowedWhenScreenTurnedOff", item2);
        boolean flag3 = this.j;
        Boolean item3 = Boolean.valueOf(flag3);
        view.o("internetOnWiFiIsAllowed", item3);
        boolean flag4 = this.k;
        Boolean item4 = Boolean.valueOf(flag4);
        view.o("internetOnWiFiIsAllowedWhenScreenTurnedOff", item4);
        boolean flag5 = this.l;
        Boolean item5 = Boolean.valueOf(flag5);
        view.o("internetRoamingState", item5);
    }

    public String toString() {
        boolean flag = this.e;
        boolean flag2 = this.i;
        boolean flag3 = this.j;
        boolean flag4 = this.k;
        boolean flag5 = this.l;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GlobalFirewallRule(internetOnCellularIsAllowed=");
        stringBuilder.append(flag);
        stringBuilder.append(", internetOnCellularIsAllowedWhenScreenTurnedOff=");
        stringBuilder.append(flag2);
        stringBuilder.append(", internetOnWiFiIsAllowed=");
        stringBuilder.append(flag3);
        stringBuilder.append(", internetOnWiFiIsAllowedWhenScreenTurnedOff=");
        stringBuilder.append(flag4);
        stringBuilder.append(", internetRoamingState=");
        stringBuilder.append(flag5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
