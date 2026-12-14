package z;

/** AdGuardEventsDataSource.kt */
public final class a implements J3.s {
    public final a1.a a;
    public final F5.f b;
    public final String c;
    public final String d;

    public a(a1.a settingsManager, F5.f localization, D1.a configurations) {
        kotlin.jvm.internal.p.g((Object) settingsManager, "settingsManager");
        kotlin.jvm.internal.p.g((Object) localization, "localization");
        kotlin.jvm.internal.p.g((Object) configurations, "configurations");
        this.a = settingsManager;
        this.b = localization;
        this.c = "ANDROID";
        String text = configurations.c();
        this.d = text;
    }

    public String a() {
        F5.f item = this.b;
        F5.e item2 = item.a();
        return item2.c();
    }

    public String b() {
        F5.f item = this.b;
        F5.e item2 = item.b();
        return item2.c();
    }

    public String c() {
        a1.a item = this.a;
        return item.a2();
    }

    public J3.o d() {
        x5.j item = x5.j.a;
        String text = item.a();
        String text2 = android.os.Build.MODEL;
        kotlin.jvm.internal.p.f((Object) text2, "MODEL");
        J3.p item2 = new J3.p(text, text2);
        x5.o item3 = x5.o.a;
        String text3 = item3.b();
        String text4 = item3.a();
        String text5 = item3.c();
        J3.q item4 = new J3.q(text3, text4, text5);
        return new J3.o(item2, item4);
    }

    public J3.n e() {
        a1.a item = this.a;
        com.adguard.android.storage.Theme theme = item.e();
        int[] array = z.a$a.a;
        int value = ((Enum) theme).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return J3.n.Light;
        }
        if (value2 == 2) {
            J3.n item2 = J3.n.Dark;
            return item2;
        }
        if (value2 == 3) {
            g5.t item3 = g5.t.a;
            boolean flag = item3.a();
            if (!flag) {
                J3.n item4 = J3.n.System_Light;
                return item4;
            }
            J3.n item5 = J3.n.System_Dark;
            return item5;
        }
        if (value2 != 4) {
            e7.l item6 = new e7.l();
            throw item6;
        }
        g5.t item7 = g5.t.a;
        boolean flag2 = item7.a();
        if (!flag2) {
            J3.n item8 = J3.n.System_Light;
            return item8;
        }
        J3.n item9 = J3.n.System_Dark;
        return item9;
    }

    public boolean f() {
        a1.a item = this.a;
        return item.N();
    }

    public String g() {
        return this.c;
    }

    public String getVersion() {
        return this.d;
    }
}
