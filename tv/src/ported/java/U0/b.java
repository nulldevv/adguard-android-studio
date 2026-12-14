package U0;

/** SettingsManagerImpl.kt */
public final class b implements U0.a {
    public final t1.x c;
    public final v.a d;
    public final B4.f e;
    public final H2.a f;
    public final t4.c g;
    public final a3.c h;
    public final m6.g i;
    public final m6.g j;

    public b(t1.x storage, s1.a configurations, v.a distributionManager, B4.f localization, H2.a resolveApplicationId, t4.c buildAuthenticity, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) storage, "storage");
        kotlin.jvm.internal.p.f((Object) configurations, "configurations");
        kotlin.jvm.internal.p.f((Object) distributionManager, "distributionManager");
        kotlin.jvm.internal.p.f((Object) localization, "localization");
        kotlin.jvm.internal.p.f((Object) resolveApplicationId, "resolveApplicationId");
        kotlin.jvm.internal.p.f((Object) buildAuthenticity, "buildAuthenticity");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.c = storage;
        this.d = distributionManager;
        this.e = localization;
        this.f = resolveApplicationId;
        this.g = buildAuthenticity;
        this.h = jsonSerializer;
        U0.b$d item = new U0.b$d(configurations);
        m6.g item2 = m6.h.a((B6.a) item);
        this.i = item2;
        U0.b$e item3 = new U0.b$e(this);
        m6.g item4 = m6.h.a((B6.a) item3);
        this.j = item4;
    }

    public static final t4.c O0(U0.b item) {
        return item.g;
    }

    public static final a3.c R1(U0.b item) {
        return item.h;
    }

    public static final t1.x S1(U0.b item) {
        return item.c;
    }

    public String A0() {
        H2.a item = this.f;
        U0.b$b item2 = new U0.b$b(this);
        U0.b$c item3 = new U0.b$c(this);
        return item.a((B6.a) item2, (kotlin.jvm.functions.Function1) item3);
    }

    public boolean B() {
        t1.x item = this.c;
        Boolean item2 = item.B();
        if (item2 == null) {
            U0.b$a item3 = this.U1();
            return item3.b();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public void C0(boolean flag) {
        t1.x item = this.c;
        Boolean item2 = Boolean.valueOf(flag);
        item.r(item2);
    }

    public com.adguard.android.storage.LogLevel F() {
        t1.x item = this.c;
        com.adguard.android.storage.LogLevel logLevel = item.F();
        if (logLevel != null) {
            return logLevel;
        }
        U0.b$a item2 = this.U1();
        return item2.h();
    }

    public int J() {
        t1.x item = this.c;
        Integer integer = item.J();
        if (integer == null) {
            U0.b$a item2 = this.U1();
            return item2.v();
        }
        int value = integer.intValue();
        return value;
    }

    public void K1(boolean flag) {
        t1.x item = this.c;
        Boolean item2 = Boolean.valueOf(flag);
        item.g(item2);
    }

    public String M() {
        t1.x item = this.c;
        String text = item.M();
        if (text != null) {
            return text;
        }
        U0.b$a item2 = this.U1();
        return item2.t();
    }

    public String N1() {
        V0.a item = this.Y1();
        return item.a();
    }

    public Integer P() {
        t1.x item = this.c;
        Integer integer = item.P();
        if (integer != null) {
            return integer;
        }
        t4.b item2 = t4.b.a;
        o1.s$a item3 = o1.s.j;
        a3.c item4 = this.h;
        String text = item2.d("/install.id");
        if (text != null) {
            Object object = item4.a(text, (a3.a) item3);
            o1.s item5 = (o1.s) object;
            if (item5 == null) {
                return null;
            }
            Integer integer2 = item5.b();
            if (integer2 == null) {
                return null;
            }
            int value = ((Number) integer2).intValue();
            t1.x item6 = this.c;
            Integer integer3 = Integer.valueOf(value);
            item6.A(integer3);
            return integer2;
        }
        o1.s item7 = (o1.s) null;
        if (item7 == null) {
            return null;
        }
        Integer integer4 = item7.b();
        if (integer4 == null) {
            return null;
        }
        int value2 = ((Number) integer4).intValue();
        t1.x item8 = this.c;
        Integer integer5 = Integer.valueOf(value2);
        item8.A(integer5);
        return integer4;
    }

    public void P0() {
        t1.x item = this.c;
        item.n0((String) null);
    }

    public Object P1() {
        c0.a item = this.T1();
        return item;
    }

    public String Q() {
        t1.x item = this.c;
        String text = item.Q();
        if (text != null) {
            return text;
        }
        M2.x item2 = M2.x.a;
        String text2 = item2.a();
        t1.x item3 = this.c;
        item3.i(text2);
        return text2;
    }

    public void Q0(boolean flag) {
        t1.x item = this.c;
        Boolean item2 = Boolean.valueOf(flag);
        item.p(item2);
    }

    public void S0(int value) {
        t1.x item = this.c;
        Integer integer = Integer.valueOf(value);
        item.o(integer);
    }

    public boolean T() {
        t1.x item = this.c;
        Boolean item2 = item.T();
        if (item2 == null) {
            U0.b$a item3 = this.U1();
            return item3.l();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public c0.a T1() {
        com.adguard.android.storage.LogLevel logLevel = this.F();
        boolean flag = this.T();
        Boolean item = Boolean.valueOf(flag);
        boolean flag2 = this.f();
        Boolean item2 = Boolean.valueOf(flag2);
        boolean flag3 = this.m();
        Boolean item3 = Boolean.valueOf(flag3);
        boolean flag4 = this.s0();
        Boolean item4 = Boolean.valueOf(flag4);
        boolean flag5 = this.W1();
        Boolean item5 = Boolean.valueOf(flag5);
        boolean flag6 = this.X1();
        Boolean item6 = Boolean.valueOf(flag6);
        String text = this.M();
        boolean flag7 = this.i0();
        Boolean item7 = Boolean.valueOf(flag7);
        boolean flag8 = this.V1();
        Boolean item8 = Boolean.valueOf(flag8);
        com.adguard.android.storage.Theme theme = this.e();
        int value = this.J();
        Integer integer = Integer.valueOf(value);
        boolean flag9 = this.d0();
        Boolean item9 = Boolean.valueOf(flag9);
        String text2 = this.a0();
        com.adguard.android.storage.AutoUpdatePeriod autoUpdatePeriod = this.W();
        com.adguard.android.storage.UpdateChannel updateChannel = this.V();
        boolean flag10 = this.B();
        Boolean item10 = Boolean.valueOf(flag10);
        int value2 = this.c0();
        Integer integer2 = Integer.valueOf(value2);
        boolean flag11 = this.o0();
        Boolean item11 = Boolean.valueOf(flag11);
        v.a item12 = this.d;
        boolean flag12 = item12.a();
        Boolean item13 = Boolean.valueOf(flag12);
        com.adguard.android.management.protection.PauseDuration pauseDuration = this.f0();
        c0.a item14 = new c0.a(logLevel, item, item2, item3, item4, item5, item6, text, item7, item8, theme, integer, item9, text2, autoUpdatePeriod, updateChannel, item10, integer2, item11, item13, pauseDuration);
        return item14;
    }

    public final U0.b$a U1() {
        m6.g item = this.i;
        Object object = item.getValue();
        return (U0.b$a) object;
    }

    public com.adguard.android.storage.UpdateChannel V() {
        t1.x item = this.c;
        h3.a item2 = item.t();
        boolean flag = item2 instanceof h3.a$b;
        if (!flag) {
            boolean flag2 = item2 instanceof h3.a$c;
            if (!flag2) {
                h3.a$a item3 = h3.a$a.a;
                boolean flag3 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (!flag3) {
                    m6.l item4 = new m6.l();
                    throw item4;
                }
                U0.b$a item5 = this.U1();
                com.adguard.android.storage.UpdateChannel updateChannel = item5.q();
                t1.x item6 = this.c;
                item6.v(updateChannel);
                return updateChannel;
            }
            U0.b$a item7 = this.U1();
            com.adguard.android.storage.UpdateChannel updateChannel2 = item7.w();
            return updateChannel2;
        }
        h3.a$b item8 = (h3.a$b) item2;
        Object object = item8.b();
        com.adguard.android.storage.UpdateChannel updateChannel3 = (com.adguard.android.storage.UpdateChannel) object;
        return updateChannel3;
    }

    public boolean V1() {
        t1.x item = this.c;
        Boolean item2 = item.C();
        if (item2 == null) {
            U0.b$a item3 = this.U1();
            return item3.e();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public com.adguard.android.storage.AutoUpdatePeriod W() {
        t1.x item = this.c;
        com.adguard.android.storage.AutoUpdatePeriod autoUpdatePeriod = item.W();
        if (autoUpdatePeriod != null) {
            return autoUpdatePeriod;
        }
        U0.b$a item2 = this.U1();
        return item2.c();
    }

    public boolean W1() {
        t1.x item = this.c;
        Boolean item2 = item.u();
        if (item2 == null) {
            U0.b$a item3 = this.U1();
            return item3.j();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public boolean X1() {
        t1.x item = this.c;
        Boolean item2 = item.l();
        if (item2 == null) {
            U0.b$a item3 = this.U1();
            return item3.m();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public String Y() {
        t1.x item = this.c;
        return item.Y();
    }

    public final V0.a Y1() {
        m6.g item = this.j;
        Object object = item.getValue();
        return (V0.a) object;
    }

    public String a0() {
        t1.x item = this.c;
        String text = item.a0();
        if (text != null) {
            return text;
        }
        U0.b$a item2 = this.U1();
        return item2.f();
    }

    public void b1(boolean flag) {
        t1.x item = this.c;
        Boolean item2 = Boolean.valueOf(flag);
        item.z(item2);
    }

    public int c0() {
        t1.x item = this.c;
        Integer integer = item.c0();
        if (integer == null) {
            U0.b$a item2 = this.U1();
            return item2.r();
        }
        int value = integer.intValue();
        return value;
    }

    public boolean d0() {
        t1.x item = this.c;
        Boolean item2 = item.d0();
        if (item2 == null) {
            U0.b$a item3 = this.U1();
            return item3.u();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public com.adguard.android.storage.Theme e() {
        t1.x item = this.c;
        com.adguard.android.storage.Theme theme = item.e();
        if (theme != null) {
            return theme;
        }
        U0.b$a item2 = this.U1();
        return item2.o();
    }

    public boolean e1() {
        return this.s0();
    }

    public boolean f() {
        t1.x item = this.c;
        Boolean item2 = item.f();
        if (item2 == null) {
            U0.b$a item3 = this.U1();
            return item3.d();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public com.adguard.android.management.protection.PauseDuration f0() {
        t1.x item = this.c;
        com.adguard.android.management.protection.PauseDuration pauseDuration = item.f0();
        if (pauseDuration != null) {
            return pauseDuration;
        }
        U0.b$a item2 = this.U1();
        return item2.k();
    }

    public void h(String text) {
        t1.x item = this.c;
        item.h(text);
    }

    public boolean i0() {
        t1.x item = this.c;
        Boolean item2 = item.i0();
        if (item2 == null) {
            U0.b$a item3 = this.U1();
            return item3.a();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public String k() {
        t1.x item = this.c;
        String text = item.k();
        if (text != null) {
            return text;
        }
        U0.b$a item2 = this.U1();
        return item2.g();
    }

    public boolean m() {
        t1.x item = this.c;
        Boolean item2 = item.m();
        if (item2 == null) {
            U0.b$a item3 = this.U1();
            return item3.n();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public void n0(String value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        t1.x item = this.c;
        item.n0(value);
    }

    public boolean o0() {
        t1.x item = this.c;
        Boolean item2 = item.o0();
        if (item2 == null) {
            U0.b$a item3 = this.U1();
            return item3.s();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public void o1(boolean flag) {
        t1.x item = this.c;
        Boolean item2 = Boolean.valueOf(flag);
        item.j(item2);
    }

    public boolean s0() {
        t1.x item = this.c;
        Boolean item2 = item.s0();
        if (item2 == null) {
            U0.b$a item3 = this.U1();
            return item3.i();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public void t0(com.adguard.android.storage.LogLevel value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        t1.x item = this.c;
        item.t0(value);
    }

    public boolean v0() {
        V0.a item = this.Y1();
        return item.b();
    }

    public void w0(boolean flag) {
        t1.x item = this.c;
        Boolean item2 = Boolean.valueOf(flag);
        item.w(item2);
    }

    public void x(String text) {
        t1.x item = this.c;
        item.x(text);
    }

    public com.adguard.android.storage.TVTheme y() {
        t1.x item = this.c;
        com.adguard.android.storage.TVTheme tVTheme = item.y();
        if (tVTheme != null) {
            return tVTheme;
        }
        U0.b$a item2 = this.U1();
        return item2.p();
    }

    public void z0() {
        t1.x item = this.c;
        item.a((String) null);
    }
}
