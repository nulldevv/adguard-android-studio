package lowered.I2;

/** I2.F$b */
public final class F$b {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public String l;
    /** LX4/a; */
    public Object m;
    /** LX4/a; */
    public Object n;
    /** LX4/a; */
    public Object o;
    /** LX4/a; */
    public Object p;
    /** Li2/j; */
    public Object q;
    /** Li2/j; */
    public Object r;
    /** Li2/j; */
    public Object s;
    /** Li2/j; */
    public Object t;
    /** Li2/j; */
    public Object u;

    /** <init>(ZZZZZZZZZZZLjava/lang/String;LX4/a;LX4/a;LX4/a;LX4/a;Li2/j;Li2/j;Li2/j;Li2/j;Li2/j;)V */
    public static void initialize(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17, Object arg18, Object arg19, Object arg20, Object arg21) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i11 = 0;
        o0 = self;
        o1 = arg12;
        o2 = arg13;
        o3 = arg14;
        o4 = arg15;
        o5 = arg16;
        o6 = arg17;
        o7 = arg18;
        o8 = arg19;
        o9 = arg20;
        o10 = arg21;
        o11 = "privacyUrl";
        api.kotlin.jvm.internal.p.g(o1, o11);
        o11 = "globalRulesColorStrategy";
        api.kotlin.jvm.internal.p.g(o2, o11);
        o11 = "customRulesColorStrategy";
        api.kotlin.jvm.internal.p.g(o3, o11);
        o11 = "quickActionColorStrategy";
        api.kotlin.jvm.internal.p.g(o4, o11);
        o11 = "notificationsColorStrategy";
        api.kotlin.jvm.internal.p.g(o5, o11);
        o11 = "iconForWifiInternetAccessState";
        api.kotlin.jvm.internal.p.g(o6, o11);
        o11 = "iconForCellularInternetAccessState";
        api.kotlin.jvm.internal.p.g(o7, o11);
        o11 = "iconForWifiInternetAccessWhenScreenTurnedOffState";
        api.kotlin.jvm.internal.p.g(o8, o11);
        o11 = "iconForCellularInternetAccessWhenScreenTurnedOffState";
        api.kotlin.jvm.internal.p.g(o9, o11);
        o11 = "iconForRoamingInternetState";
        api.kotlin.jvm.internal.p.g(o10, o11);
        ((api.java.lang.Object) self).$init();
        i11 = arg1;
        ((api.I2.F$b) o0).a = i11;
        i11 = arg2;
        ((api.I2.F$b) o0).b = i11;
        i11 = arg3;
        ((api.I2.F$b) o0).c = i11;
        i11 = arg4;
        ((api.I2.F$b) o0).d = i11;
        i11 = arg5;
        ((api.I2.F$b) o0).e = i11;
        i11 = arg6;
        ((api.I2.F$b) o0).f = i11;
        i11 = arg7;
        ((api.I2.F$b) o0).g = i11;
        i11 = arg8;
        ((api.I2.F$b) o0).h = i11;
        i11 = arg9;
        ((api.I2.F$b) o0).i = i11;
        i11 = arg10;
        ((api.I2.F$b) o0).j = i11;
        i11 = arg11;
        ((api.I2.F$b) o0).k = i11;
        ((api.I2.F$b) o0).l = o1;
        ((api.I2.F$b) o0).m = o2;
        ((api.I2.F$b) o0).n = o3;
        ((api.I2.F$b) o0).o = o4;
        ((api.I2.F$b) o0).p = o5;
        ((api.I2.F$b) o0).q = o6;
        ((api.I2.F$b) o0).r = o7;
        ((api.I2.F$b) o0).s = o8;
        ((api.I2.F$b) o0).t = o9;
        ((api.I2.F$b) o0).u = o10;
        return;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.F$b) self).h;
        return i0;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.F$b) self).i;
        return i0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.F$b) self).d;
        return i0;
    }

    /** d()LX4/a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.F$b) self).n;
        return o0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.F$b) self).b;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.I2.F$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.I2.F$b.class);
                    i1 = ((api.I2.F$b) self).a;
                    i3 = ((api.I2.F$b) arg1).a;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.I2.F$b) self).b;
                    i3 = ((api.I2.F$b) arg1).b;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.I2.F$b) self).c;
                    i3 = ((api.I2.F$b) arg1).c;
                    if (i1 == i3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.I2.F$b) self).d;
                    i3 = ((api.I2.F$b) arg1).d;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.I2.F$b) self).e;
                    i3 = ((api.I2.F$b) arg1).e;
                    if (i1 == i3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.I2.F$b) self).f;
                    i3 = ((api.I2.F$b) arg1).f;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.I2.F$b) self).g;
                    i3 = ((api.I2.F$b) arg1).g;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.I2.F$b) self).h;
                    i3 = ((api.I2.F$b) arg1).h;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i1 = ((api.I2.F$b) self).i;
                    i3 = ((api.I2.F$b) arg1).i;
                    if (i1 == i3) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    i1 = ((api.I2.F$b) self).j;
                    i3 = ((api.I2.F$b) arg1).j;
                    if (i1 == i3) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    i1 = ((api.I2.F$b) self).k;
                    i3 = ((api.I2.F$b) arg1).k;
                    if (i1 == i3) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.I2.F$b) self).l;
                    o3 = ((api.I2.F$b) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    o1 = ((api.I2.F$b) self).m;
                    o3 = ((api.I2.F$b) arg1).m;
                    if (o1 == o3) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    o1 = ((api.I2.F$b) self).n;
                    o3 = ((api.I2.F$b) arg1).n;
                    if (o1 == o3) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    o1 = ((api.I2.F$b) self).o;
                    o3 = ((api.I2.F$b) arg1).o;
                    if (o1 == o3) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    o1 = ((api.I2.F$b) self).p;
                    o3 = ((api.I2.F$b) arg1).p;
                    if (o1 == o3) { block = 36; continue; }
                case 35:
                    return i2;
                case 36:
                    o1 = ((api.I2.F$b) self).q;
                    o3 = ((api.I2.F$b) arg1).q;
                    if (o1 == o3) { block = 38; continue; }
                case 37:
                    return i2;
                case 38:
                    o1 = ((api.I2.F$b) self).r;
                    o3 = ((api.I2.F$b) arg1).r;
                    if (o1 == o3) { block = 40; continue; }
                case 39:
                    return i2;
                case 40:
                    o1 = ((api.I2.F$b) self).s;
                    o3 = ((api.I2.F$b) arg1).s;
                    if (o1 == o3) { block = 42; continue; }
                case 41:
                    return i2;
                case 42:
                    o1 = ((api.I2.F$b) self).t;
                    o3 = ((api.I2.F$b) arg1).t;
                    if (o1 == o3) { block = 44; continue; }
                case 43:
                    return i2;
                case 44:
                    o1 = ((api.I2.F$b) self).u;
                    arg1 = ((api.I2.F$b) arg1).u;
                    if (o1 == arg1) { block = 46; continue; }
                case 45:
                    return i2;
                case 46:
                    return i0;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.F$b) self).c;
        return i0;
    }

    /** g()LX4/a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.F$b) self).m;
        return o0;
    }

    /** h()Li2/j; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.F$b) self).r;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.I2.F$b) self).a;
        i0 = api.java.lang.Boolean.$hashCode(i0);
        i0 = i0 * 31;
        i1 = ((api.I2.F$b) self).b;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.F$b) self).c;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.F$b) self).d;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.F$b) self).e;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.F$b) self).f;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.F$b) self).g;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.F$b) self).h;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.F$b) self).i;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.F$b) self).j;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.F$b) self).k;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.F$b) self).l;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.F$b) self).m;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.F$b) self).n;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.F$b) self).o;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.F$b) self).p;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.F$b) self).q;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.F$b) self).r;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.F$b) self).s;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.F$b) self).t;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.F$b) self).u;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** i()Li2/j; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.F$b) self).t;
        return o0;
    }

    /** j()Li2/j; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.F$b) self).u;
        return o0;
    }

    /** k()Li2/j; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.F$b) self).q;
        return o0;
    }

    /** l()Li2/j; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.F$b) self).s;
        return o0;
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.F$b) self).e;
        return i0;
    }

    /** n()LX4/a; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.F$b) self).p;
        return o0;
    }

    /** o()Ljava/lang/String; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.F$b) self).l;
        return o0;
    }

    /** p()LX4/a; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.F$b) self).o;
        return o0;
    }

    /** q()Z */
    public static int q(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.F$b) self).j;
        return i0;
    }

    /** r()Z */
    public static int r(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.F$b) self).a;
        return i0;
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.F$b) self).f;
        return i0;
    }

    /** t()Z */
    public static int t(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.F$b) self).g;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        o0 = self;
        i1 = ((api.I2.F$b) o0).a;
        i2 = ((api.I2.F$b) o0).b;
        i3 = ((api.I2.F$b) o0).c;
        i4 = ((api.I2.F$b) o0).d;
        i5 = ((api.I2.F$b) o0).e;
        i6 = ((api.I2.F$b) o0).f;
        i7 = ((api.I2.F$b) o0).g;
        i8 = ((api.I2.F$b) o0).h;
        i9 = ((api.I2.F$b) o0).i;
        i10 = ((api.I2.F$b) o0).j;
        i11 = ((api.I2.F$b) o0).k;
        o12 = ((api.I2.F$b) o0).l;
        o13 = ((api.I2.F$b) o0).m;
        o14 = ((api.I2.F$b) o0).n;
        o15 = ((api.I2.F$b) o0).o;
        o16 = o15;
        o15 = ((api.I2.F$b) o0).p;
        o17 = o15;
        o15 = ((api.I2.F$b) o0).q;
        o18 = o15;
        o15 = ((api.I2.F$b) o0).r;
        o19 = o15;
        o15 = ((api.I2.F$b) o0).s;
        o20 = o15;
        o15 = ((api.I2.F$b) o0).t;
        o21 = o15;
        o15 = ((api.I2.F$b) o0).u;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o22 = o15;
        o15 = "Configuration(usageStatsAccess=";
        ((api.java.lang.StringBuilder) o0).append(o15);
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", firewallEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i2);
        o1 = ", globalFirewallRuleEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i3);
        o1 = ", customFirewallRuleEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i4);
        o1 = ", notificationEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i5);
        o1 = ", wifiInternetAccessAllowed=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i6);
        o1 = ", wifiInternetAccessAllowedWhenDeviceScreenTurnedOff=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i7);
        o1 = ", cellularInternetAccessAllowed=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i8);
        o1 = ", cellularInternetAccessAllowedWhenDeviceScreenTurnedOff=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i9);
        o1 = ", roamingInternetState=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i10);
        o1 = ", customFirewallRulesExists=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i11);
        o1 = ", privacyUrl=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o12);
        o1 = ", globalRulesColorStrategy=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o13);
        o1 = ", customRulesColorStrategy=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o14);
        o1 = ", quickActionColorStrategy=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o16;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", notificationsColorStrategy=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o17;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", iconForWifiInternetAccessState=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o18;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", iconForCellularInternetAccessState=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o19;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", iconForWifiInternetAccessWhenScreenTurnedOffState=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o20;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", iconForCellularInternetAccessWhenScreenTurnedOffState=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o21;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", iconForRoamingInternetState=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o22;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
