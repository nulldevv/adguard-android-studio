package f1;

/** VpnSettingsManagerImpl.kt */
public final class b implements f1.a {
    public final t1.Y c;
    public final f1.a$a d;

    public b(t1.Y storage) {
        kotlin.jvm.internal.p.f((Object) storage, "storage");
        this.c = storage;
        f1.a$a item = new f1.a$a(9000, "172.18.11.218", true, false, false, "2001:db8:ad:0:ff::", false);
        this.d = item;
    }

    public void G1(boolean flag) {
        t1.Y item = this.c;
        Boolean item2 = Boolean.valueOf(flag);
        item.b(item2);
    }

    public boolean O0() {
        t1.Y item = this.c;
        Boolean item2 = item.a();
        if (item2 == null) {
            f1.a$a item3 = this.d;
            return item3.a();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public Object P1() {
        e0.a item = this.z0();
        return item;
    }

    public boolean R1() {
        t1.Y item = this.c;
        Boolean item2 = item.f();
        if (item2 == null) {
            f1.a$a item3 = this.d;
            return item3.b();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public String S1() {
        t1.Y item = this.c;
        String text = item.e();
        if (text != null) {
            return text;
        }
        f1.a$a item2 = this.d;
        return item2.d();
    }

    public String T1() {
        t1.Y item = this.c;
        String text = item.d();
        if (text != null) {
            return text;
        }
        f1.a$a item2 = this.d;
        return item2.e();
    }

    public int U1() {
        t1.Y item = this.c;
        Integer integer = item.c();
        if (integer == null) {
            f1.a$a item2 = this.d;
            return item2.f();
        }
        int value = integer.intValue();
        return value;
    }

    public boolean X() {
        t1.Y item = this.c;
        Boolean item2 = item.X();
        if (item2 == null) {
            f1.a$a item3 = this.d;
            return item3.g();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public void f1(boolean flag) {
        t1.Y item = this.c;
        Boolean item2 = Boolean.valueOf(flag);
        item.g(item2);
    }

    public boolean n() {
        t1.Y item = this.c;
        Boolean item2 = item.n();
        if (item2 == null) {
            f1.a$a item3 = this.d;
            return item3.c();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public e0.a z0() {
        int value = this.U1();
        Integer integer = Integer.valueOf(value);
        String text = this.S1();
        boolean flag = this.n();
        Boolean item = Boolean.valueOf(flag);
        boolean flag2 = this.R1();
        Boolean item2 = Boolean.valueOf(flag2);
        boolean flag3 = this.O0();
        Boolean item3 = Boolean.valueOf(flag3);
        String text2 = this.T1();
        boolean flag4 = this.X();
        Boolean item4 = Boolean.valueOf(flag4);
        e0.a item5 = new e0.a(integer, text, item, item2, item3, text2, item4);
        return item5;
    }

    public f1.a$a z1(com.adguard.android.storage.RoutingMode routingMode) {
        kotlin.jvm.internal.p.f((Object) routingMode, "routingMode");
        int value = this.U1();
        String text = this.S1();
        boolean flag = this.n();
        boolean flag2 = this.R1();
        boolean flag3 = this.O0();
        String text2 = this.T1();
        boolean flag4 = this.X();
        f1.a$a item = new f1.a$a(value, text, flag, flag2, flag3, text2, flag4);
        com.adguard.android.storage.RoutingMode routingMode2 = com.adguard.android.storage.RoutingMode.LocalVpn;
        if (routingMode != routingMode2) {
            return null;
        }
        return item;
    }
}
