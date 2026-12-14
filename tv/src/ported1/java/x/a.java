package x;

/** AdGuardEventsDataSource.kt */
public final class a implements M2.r {
    public final U0.a a;
    public final B4.f b;
    public final String c;
    public final String d;

    public a(U0.a settingsManager, B4.f localization, s1.a configurations) {
        kotlin.jvm.internal.p.f((Object) settingsManager, "settingsManager");
        kotlin.jvm.internal.p.f((Object) localization, "localization");
        kotlin.jvm.internal.p.f((Object) configurations, "configurations");
        this.a = settingsManager;
        this.b = localization;
        this.c = "ANDROID";
        String text = configurations.c();
        this.d = text;
    }

    public String a() {
        B4.f item = this.b;
        B4.e item2 = item.a();
        return item2.c();
    }

    public String b() {
        B4.f item = this.b;
        B4.e item2 = item.b();
        return item2.c();
    }

    public M2.m e() {
        U0.a item = this.a;
        com.adguard.android.storage.Theme theme = item.e();
        int[] array = x.a$a.a;
        int value = ((Enum) theme).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return M2.m.Light;
        }
        if (value2 == 2) {
            M2.m item2 = M2.m.Dark;
            return item2;
        }
        if (value2 == 3) {
            c4.j item3 = c4.j.a;
            boolean flag = item3.a();
            if (!flag) {
                M2.m item4 = M2.m.System_Light;
                return item4;
            }
            M2.m item5 = M2.m.System_Dark;
            return item5;
        }
        if (value2 != 4) {
            m6.l item6 = new m6.l();
            throw item6;
        }
        c4.j item7 = c4.j.a;
        boolean flag2 = item7.a();
        if (!flag2) {
            M2.m item8 = M2.m.System_Light;
            return item8;
        }
        M2.m item9 = M2.m.System_Dark;
        return item9;
    }

    public String f() {
        U0.a item = this.a;
        return item.Q();
    }

    public M2.n g() {
        t4.j item = t4.j.a;
        String text = item.a();
        String text2 = android.os.Build.MODEL;
        kotlin.jvm.internal.p.e((Object) text2, "MODEL");
        M2.o item2 = new M2.o(text, text2);
        t4.o item3 = t4.o.a;
        String text3 = item3.b();
        String text4 = item3.a();
        String text5 = item3.c();
        M2.p item4 = new M2.p(text3, text4, text5);
        return new M2.n(item2, item4);
    }

    public String getVersion() {
        return this.d;
    }

    public boolean h() {
        U0.a item = this.a;
        return item.m();
    }

    public String i() {
        return this.c;
    }
}
