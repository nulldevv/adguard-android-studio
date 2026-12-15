package lowered.q2;

/** SettingsSearchOverlay.kt (q2.d) */
public final class SettingsSearchOverlay {
    /** Ljava/util/Map; */
    public Object byKey;

    /** <init>(LD1/a;)V */
    public static void initialize(Object self, Object configurations) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configurations";
                    o1 = configurations;
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
                    ((api.java.lang.Object) self).$init();
                    o0 = api.o2.SettingKey$d.$allocate();
                    o2 = api.o2.StaticSettingId.GeneralColorTheme;
                    ((api.o2.SettingKey$d) o0).$init(o2);
                    o2 = api.com.adguard.android.storage.Theme.getEntries();
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i5 = api.f7.q.x(o2, i4);
                    ((api.java.util.ArrayList) o3).$init(i5);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    if (i5 == 0) { block = 3; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.android.storage.Theme.class);
                    o8 = api.o2.SettingText$g.$allocate();
                    o9 = api.o2.GeneralSettingActions.a;
                    i5 = ((api.o2.GeneralSettingActions) o9).e(o5);
                    ((api.o2.SettingText$g) o8).$init(i5, o7, i6, o7);
                    ((api.java.util.Collection) o3).add(o8);
                    block = 1; continue;
                case 3:
                    o9 = api.e7.Tuples$t.a(o0, o3);
                    o0 = api.o2.SettingKey$d.$allocate();
                    o2 = api.o2.StaticSettingId.GeneralLanguage;
                    ((api.o2.SettingKey$d) o0).$init(o2);
                    o1 = ((api.D1.Configurations) configurations).q();
                    o1 = ((api.java.util.Map) o1).values();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    i8 = api.e.l.V1;
                    if (i5 == i8) { block = 4; continue; }
                case 6:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 4; continue;
                case 7:
                    o1 = api.java.util.ArrayList.$allocate();
                    i3 = api.f7.q.x(o2, i4);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o5 = api.o2.SettingText$g.$allocate();
                    ((api.o2.SettingText$g) o5).$init(i3, o7, i6, o7);
                    ((api.java.util.Collection) o1).add(o5);
                    block = 8; continue;
                case 10:
                    o10 = api.e7.Tuples$t.a(o0, o1);
                    o0 = api.o2.SettingKey$d.$allocate();
                    o1 = api.o2.StaticSettingId.UpdatesAutoUpdateFilters;
                    ((api.o2.SettingKey$d) o0).$init(o1);
                    o1 = api.com.adguard.android.storage.AutoUpdatePeriod.getEntries();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = api.f7.q.x(o1, i4);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 11:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.android.storage.AutoUpdatePeriod.class);
                    o4 = api.o2.SettingText$g.$allocate();
                    i3 = api.o2.UpdatesSettingsCatalog$P0.a(o3);
                    ((api.o2.SettingText$g) o4).$init(i3, o7, i6, o7);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 11; continue;
                case 13:
                    o11 = api.e7.Tuples$t.a(o0, o2);
                    o0 = api.o2.SettingKey$d.$allocate();
                    o1 = api.o2.StaticSettingId.UpdatesChannel;
                    ((api.o2.SettingKey$d) o0).$init(o1);
                    o1 = api.com.adguard.android.storage.UpdateChannel.getEntries();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 14:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.android.storage.UpdateChannel.class);
                    o4 = api.o2.SettingText$g.$allocate();
                    i5 = api.o2.UpdatesSettingsCatalog$P0.c(o3);
                    ((api.o2.SettingText$g) o4).$init(i5, o7, i6, o7);
                    o5 = api.o2.SettingText$g.$allocate();
                    i3 = api.o2.UpdatesSettingsCatalog$P0.b(o3);
                    ((api.o2.SettingText$g) o5).$init(i3, o7, i6, o7);
                    o3 = new api.o2.SettingText$g[] {(api.o2.SettingText$g) o4, (api.o2.SettingText$g) o5};
                    o3 = api.f7.q.p(o3);
                    api.f7.q.C(o2, o3);
                    block = 14; continue;
                case 16:
                    o12 = api.e7.Tuples$t.a(o0, o2);
                    o0 = api.o2.SettingKey$d.$allocate();
                    o1 = api.o2.StaticSettingId.AdvancedWatchdog;
                    ((api.o2.SettingKey$d) o0).$init(o1);
                    o1 = api.o2.SettingText$g.$allocate();
                    i2 = api.e.l.Js;
                    ((api.o2.SettingText$g) o1).$init(i2, o7, i6, o7);
                    o1 = api.f7.q.e(o1);
                    o13 = api.e7.Tuples$t.a(o0, o1);
                    o0 = api.o2.SettingKey$d.$allocate();
                    o1 = api.o2.StaticSettingId.LowLevelDnsFallbackUpstreams;
                    ((api.o2.SettingKey$d) o0).$init(o1);
                    o1 = api.o2.SettingText$g.$allocate();
                    i2 = api.e.l.Rn;
                    ((api.o2.SettingText$g) o1).$init(i2, o7, i6, o7);
                    o2 = api.o2.SettingText$g.$allocate();
                    i3 = api.e.l.Wn;
                    ((api.o2.SettingText$g) o2).$init(i3, o7, i6, o7);
                    o3 = api.o2.SettingText$g.$allocate();
                    i4 = api.e.l.Sn;
                    ((api.o2.SettingText$g) o3).$init(i4, o7, i6, o7);
                    o1 = new api.o2.SettingText$g[] {(api.o2.SettingText$g) o1, (api.o2.SettingText$g) o2, (api.o2.SettingText$g) o3};
                    o1 = api.f7.q.p(o1);
                    o14 = api.e7.Tuples$t.a(o0, o1);
                    o0 = api.o2.SettingKey$d.$allocate();
                    o1 = api.o2.StaticSettingId.LowLevelDnsBootstrapUpstreams;
                    ((api.o2.SettingKey$d) o0).$init(o1);
                    o1 = api.o2.SettingText$g.$allocate();
                    i2 = api.e.l.En;
                    ((api.o2.SettingText$g) o1).$init(i2, o7, i6, o7);
                    o2 = api.o2.SettingText$g.$allocate();
                    i3 = api.e.l.Sn;
                    ((api.o2.SettingText$g) o2).$init(i3, o7, i6, o7);
                    o1 = new api.o2.SettingText$g[] {(api.o2.SettingText$g) o1, (api.o2.SettingText$g) o2};
                    o1 = api.f7.q.p(o1);
                    o15 = api.e7.Tuples$t.a(o0, o1);
                    o0 = api.o2.SettingKey$d.$allocate();
                    o1 = api.o2.StaticSettingId.LowLevelDnsAdBlockRulesBlockingMode;
                    ((api.o2.SettingKey$d) o0).$init(o1);
                    o1 = api.o2.SettingText$g.$allocate();
                    i2 = api.e.l.Lm;
                    ((api.o2.SettingText$g) o1).$init(i2, o7, i6, o7);
                    o2 = api.o2.SettingText$g.$allocate();
                    i3 = api.e.l.Km;
                    ((api.o2.SettingText$g) o2).$init(i3, o7, i6, o7);
                    o3 = api.o2.SettingText$g.$allocate();
                    i4 = api.e.l.Om;
                    ((api.o2.SettingText$g) o3).$init(i4, o7, i6, o7);
                    o4 = api.o2.SettingText$g.$allocate();
                    i5 = api.e.l.Im;
                    ((api.o2.SettingText$g) o4).$init(i5, o7, i6, o7);
                    o1 = new api.o2.SettingText$g[] {(api.o2.SettingText$g) o1, (api.o2.SettingText$g) o2, (api.o2.SettingText$g) o3, (api.o2.SettingText$g) o4};
                    o1 = api.f7.q.p(o1);
                    o16 = api.e7.Tuples$t.a(o0, o1);
                    o0 = api.o2.SettingKey$d.$allocate();
                    o1 = api.o2.StaticSettingId.LowLevelDnsHostsRulesBlockingMode;
                    ((api.o2.SettingKey$d) o0).$init(o1);
                    o1 = api.o2.SettingText$g.$allocate();
                    i2 = api.e.l.Lm;
                    ((api.o2.SettingText$g) o1).$init(i2, o7, i6, o7);
                    o2 = api.o2.SettingText$g.$allocate();
                    i3 = api.e.l.Km;
                    ((api.o2.SettingText$g) o2).$init(i3, o7, i6, o7);
                    o3 = api.o2.SettingText$g.$allocate();
                    i4 = api.e.l.Om;
                    ((api.o2.SettingText$g) o3).$init(i4, o7, i6, o7);
                    o4 = api.o2.SettingText$g.$allocate();
                    i5 = api.e.l.Im;
                    ((api.o2.SettingText$g) o4).$init(i5, o7, i6, o7);
                    o1 = new api.o2.SettingText$g[] {(api.o2.SettingText$g) o1, (api.o2.SettingText$g) o2, (api.o2.SettingText$g) o3, (api.o2.SettingText$g) o4};
                    o1 = api.f7.q.p(o1);
                    o17 = api.e7.Tuples$t.a(o0, o1);
                    o0 = api.o2.SettingKey$d.$allocate();
                    o1 = api.o2.StaticSettingId.LowLevelDnsFilterSecureDns;
                    ((api.o2.SettingKey$d) o0).$init(o1);
                    o1 = api.o2.SettingText$g.$allocate();
                    i2 = api.e.l.bo;
                    ((api.o2.SettingText$g) o1).$init(i2, o7, i6, o7);
                    o2 = api.o2.SettingText$g.$allocate();
                    i3 = api.e.l.Xo;
                    ((api.o2.SettingText$g) o2).$init(i3, o7, i6, o7);
                    o3 = api.o2.SettingText$g.$allocate();
                    i4 = api.e.l.co;
                    ((api.o2.SettingText$g) o3).$init(i4, o7, i6, o7);
                    o4 = api.o2.SettingText$g.$allocate();
                    i5 = api.e.l.bp;
                    ((api.o2.SettingText$g) o4).$init(i5, o7, i6, o7);
                    o1 = new api.o2.SettingText$g[] {(api.o2.SettingText$g) o1, (api.o2.SettingText$g) o2, (api.o2.SettingText$g) o3, (api.o2.SettingText$g) o4};
                    o1 = api.f7.q.p(o1);
                    o18 = api.e7.Tuples$t.a(o0, o1);
                    o0 = api.o2.SettingKey$d.$allocate();
                    o1 = api.o2.StaticSettingId.LowLevelDnsRequestTimeout;
                    ((api.o2.SettingKey$d) o0).$init(o1);
                    o1 = api.o2.SettingText$g.$allocate();
                    i2 = api.e.l.jo;
                    ((api.o2.SettingText$g) o1).$init(i2, o7, i6, o7);
                    o1 = api.f7.q.e(o1);
                    o19 = api.e7.Tuples$t.a(o0, o1);
                    o0 = api.o2.SettingKey$d.$allocate();
                    o1 = api.o2.StaticSettingId.LowLevelProtectionTcpKeepAlive;
                    ((api.o2.SettingKey$d) o0).$init(o1);
                    o1 = api.o2.SettingText$g.$allocate();
                    i2 = api.e.l.Bp;
                    ((api.o2.SettingText$g) o1).$init(i2, o7, i6, o7);
                    o2 = api.o2.SettingText$g.$allocate();
                    i3 = api.e.l.Fp;
                    ((api.o2.SettingText$g) o2).$init(i3, o7, i6, o7);
                    o1 = new api.o2.SettingText$g[] {(api.o2.SettingText$g) o1, (api.o2.SettingText$g) o2};
                    o1 = api.f7.q.p(o1);
                    o20 = api.e7.Tuples$t.a(o0, o1);
                    o0 = api.o2.SettingKey$d.$allocate();
                    o1 = api.o2.StaticSettingId.AdvancedLoggingLevel;
                    ((api.o2.SettingKey$d) o0).$init(o1);
                    o1 = api.o2.SettingText$g.$allocate();
                    i2 = api.e.l.rh;
                    ((api.o2.SettingText$g) o1).$init(i2, o7, i6, o7);
                    o2 = api.o2.SettingText$g.$allocate();
                    i3 = api.e.l.qh;
                    ((api.o2.SettingText$g) o2).$init(i3, o7, i6, o7);
                    o3 = api.o2.SettingText$g.$allocate();
                    i4 = api.e.l.oh;
                    ((api.o2.SettingText$g) o3).$init(i4, o7, i6, o7);
                    o4 = api.o2.SettingText$g.$allocate();
                    i5 = api.e.l.nh;
                    o8 = "";
                    o8 = api.f7.q.e(o8);
                    ((api.o2.SettingText$g) o4).$init(i5, o8);
                    o1 = new api.o2.SettingText$g[] {(api.o2.SettingText$g) o1, (api.o2.SettingText$g) o2, (api.o2.SettingText$g) o3, (api.o2.SettingText$g) o4};
                    o1 = api.f7.q.p(o1);
                    o21 = api.e7.Tuples$t.a(o0, o1);
                    o0 = api.o2.SettingKey$d.$allocate();
                    o1 = api.o2.StaticSettingId.NetworkRoutingMode;
                    ((api.o2.SettingKey$d) o0).$init(o1);
                    o1 = api.o2.SettingText$g.$allocate();
                    i2 = api.e.l.Gy;
                    ((api.o2.SettingText$g) o1).$init(i2, o7, i6, o7);
                    o2 = api.o2.SettingText$g.$allocate();
                    i3 = api.e.l.Hy;
                    ((api.o2.SettingText$g) o2).$init(i3, o7, i6, o7);
                    o3 = api.o2.SettingText$g.$allocate();
                    i4 = api.e.l.Dy;
                    ((api.o2.SettingText$g) o3).$init(i4, o7, i6, o7);
                    o4 = api.o2.SettingText$g.$allocate();
                    i5 = api.e.l.Fy;
                    ((api.o2.SettingText$g) o4).$init(i5, o7, i6, o7);
                    o5 = api.o2.SettingText$g.$allocate();
                    i8 = api.e.l.Iy;
                    ((api.o2.SettingText$g) o5).$init(i8, o7, i6, o7);
                    o8 = api.o2.SettingText$g.$allocate();
                    configurations = o15;
                    i15 = api.e.l.Ly;
                    ((api.o2.SettingText$g) o8).$init(i15, o7, i6, o7);
                    o15 = api.o2.SettingText$g.$allocate();
                    o29 = o14;
                    i14 = api.e.l.My;
                    ((api.o2.SettingText$g) o15).$init(i14, o7, i6, o7);
                    o22 = o1;
                    o23 = o2;
                    o24 = o3;
                    o25 = o4;
                    o26 = o5;
                    o27 = o8;
                    o28 = o15;
                    o1 = new api.o2.SettingText$g[] {(api.o2.SettingText$g) o22, (api.o2.SettingText$g) o23, (api.o2.SettingText$g) o24, (api.o2.SettingText$g) o25, (api.o2.SettingText$g) o26, (api.o2.SettingText$g) o27, (api.o2.SettingText$g) o28};
                    o1 = api.f7.q.p(o1);
                    o22 = api.e7.Tuples$t.a(o0, o1);
                    o14 = o29;
                    o15 = configurations;
                    o0 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o9, (api.e7.Tuples$n) o10, (api.e7.Tuples$n) o11, (api.e7.Tuples$n) o12, (api.e7.Tuples$n) o13, (api.e7.Tuples$n) o14, (api.e7.Tuples$n) o15, (api.e7.Tuples$n) o16, (api.e7.Tuples$n) o17, (api.e7.Tuples$n) o18, (api.e7.Tuples$n) o19, (api.e7.Tuples$n) o20, (api.e7.Tuples$n) o21, (api.e7.Tuples$n) o22};
                    o0 = api.f7.L.k(o0);
                    o1 = self;
                    ((api.q2.SettingsSearchOverlay) o1).byKey = o0;
                    return;
            }
        }
    }

    /** a()Ljava/util/Map; */
    public static Object getByKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q2.SettingsSearchOverlay) self).byKey;
        return o0;
    }
}
