package lowered.E1;

/** E1.y */
public final class y {
    /** Lo4/b; */
    public Object a;
    /** Lo4/b; */
    public Object b;
    public String c;
    /** Ljava/lang/Integer; */
    public Object d;
    /** Ljava/lang/Boolean; */
    public Object e;
    /** Ljava/lang/Boolean; */
    public Object f;
    /** Ljava/lang/Boolean; */
    public Object g;
    /** Ljava/lang/Boolean; */
    public Object h;
    /** Ljava/lang/Boolean; */
    public Object i;
    /** Ljava/lang/Boolean; */
    public Object j;
    public String k;
    public String l;
    /** Ljava/lang/Boolean; */
    public Object m;
    /** Ljava/lang/Boolean; */
    public Object n;
    /** Ljava/lang/Integer; */
    public Object o;
    /** Ljava/lang/Boolean; */
    public Object p;
    public String q;
    public String r;
    /** Ljava/lang/Boolean; */
    public Object s;
    /** Ljava/lang/Integer; */
    public Object t;
    /** Ljava/lang/Boolean; */
    public Object u;
    public String v;
    /** Ljava/lang/Boolean; */
    public Object w;
    public String x;
    /** Ljava/lang/Long; */
    public Object y;

    /** <init>(Lo4/b;Lo4/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "prefsAdapter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "secretsAdapter";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E1.y) self).a = arg1;
        ((api.E1.y) self).b = arg2;
        return;
    }

    /** C2()Ljava/lang/String; */
    public static Object C2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.LanguageCode;
        o2 = ((api.E1.y) self).q;
        o0 = ((api.o4.b) o0).n(o1, o2);
        return o0;
    }

    /** C3(Lcom/adguard/android/storage/LogLevel;)V */
    public static void C3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.z1.p.LogLevel;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.E1.y) self).a;
                        ((api.o4.b) o1).d(o0, arg1);
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** E2(Lcom/adguard/android/storage/AutoUpdatePeriod;)V */
    public static void E2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.AutoUpdatePeriod;
        ((api.o4.b) o0).d(o1, arg1);
        return;
    }

    /** F0(Lcom/adguard/android/management/protection/PauseDuration;)V */
    public static void F0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.PauseProtectionDuration;
        ((api.o4.b) o0).d(o1, arg1);
        return;
    }

    /** I()Ljava/lang/String; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.LastSeenUpdateVersion;
        o2 = ((api.E1.y) self).v;
        o0 = ((api.o4.b) o0).n(o1, o2);
        return o0;
    }

    /** I0(Ljava/lang/String;)V */
    public static void I0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.LanguageAgreedWithSystem;
        ((api.o4.b) o0).j(o1, arg1);
        return;
    }

    /** I1()Ljava/lang/Integer; */
    public static Object I1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.WatchdogPeriod;
        o2 = ((api.E1.y) self).o;
        o0 = ((api.o4.b) o0).h(o1, o2);
        return o0;
    }

    /** J3()Ljava/lang/Boolean; */
    public static Object J3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.HighContrastTheme;
        o2 = ((api.E1.y) self).n;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** K2()Ljava/lang/Integer; */
    public static Object K2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.UpdateNotificationShowsCount;
        o2 = ((api.E1.y) self).t;
        o0 = ((api.o4.b) o0).h(o1, o2);
        return o0;
    }

    /** K3(Ljava/lang/Boolean;)V */
    public static void K3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.AutoUpdateEnabled;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** L3(Ljava/lang/String;)V */
    public static void L3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.UserEmail;
        ((api.o4.b) o0).j(o1, arg1);
        return;
    }

    /** M3(Ljava/lang/Boolean;)V */
    public static void M3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.HighContrastTheme;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** N()Ljava/lang/Boolean; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.TechnicalAndInteractionData;
        o2 = ((api.E1.y) self).g;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** N3()Ljava/lang/Long; */
    public static Object N3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.FirstOpenTimeInMs;
        o2 = ((api.E1.y) self).y;
        o0 = ((api.o4.b) o0).g(o1, o2);
        return o0;
    }

    /** O3()Ljava/lang/String; */
    public static Object O3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).b;
        o1 = api.z1.p.DeviceFallbackId;
        o2 = ((api.E1.y) self).k;
        o0 = ((api.o4.b) o0).n(o1, o2);
        return o0;
    }

    /** P1()Ljava/lang/String; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.UserEmail;
        o2 = ((api.E1.y) self).l;
        o0 = ((api.o4.b) o0).n(o1, o2);
        return o0;
    }

    /** P2()Ljava/lang/Boolean; */
    public static Object P2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.WatchdogEnabled;
        o2 = ((api.E1.y) self).p;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** P3(Ljava/lang/Boolean;)V */
    public static void P3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.AutoStart;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** Q3(Ljava/lang/Boolean;)V */
    public static void Q3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.OnboardingSecondShown;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** R3(Ljava/lang/Boolean;)V */
    public static void R3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.UpdateViaWiFiOnly;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** S3()Lcom/adguard/android/storage/TVTheme; */
    public static Object S3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.TVTheme;
        o2 = api.com.adguard.android.storage.TVTheme.Companion;
        o0 = ((api.o4.b) o0).p(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.TVTheme.class);
        return o0;
    }

    /** T2()Lcom/adguard/android/management/protection/PauseDuration; */
    public static Object T2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.PauseProtectionDuration;
        o2 = api.com.adguard.android.management.protection.PauseDuration.Companion;
        o0 = ((api.o4.b) o0).p(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.protection.PauseDuration.class);
        return o0;
    }

    /** T3(Ljava/lang/Boolean;)V */
    public static void T3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.WatchdogEnabled;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** U3(Ljava/lang/String;)V */
    public static void U3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.EventsSyntheticId;
        ((api.o4.b) o0).j(o1, arg1);
        return;
    }

    /** V3(Ljava/lang/Boolean;)V */
    public static void V3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.OnboardingFirstShown;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** W3()Ljava/lang/String; */
    public static Object W3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.WebmasterId;
        o2 = ((api.E1.y) self).c;
        o0 = ((api.o4.b) o0).n(o1, o2);
        return o0;
    }

    /** X3(Ljava/lang/Integer;)V */
    public static void X3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.UpdateNotificationShowsCount;
        ((api.o4.b) o0).t(o1, arg1);
        return;
    }

    /** Y3(Ljava/lang/Boolean;)V */
    public static void Y3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.TechnicalAndInteractionData;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** Z1()Ljava/lang/Integer; */
    public static Object Z1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.CouponId;
        o2 = ((api.E1.y) self).d;
        o0 = ((api.o4.b) o0).h(o1, o2);
        return o0;
    }

    /** Z3(Ljava/lang/String;)V */
    public static void Z3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.WebmasterId;
        ((api.o4.b) o0).j(o1, arg1);
        return;
    }

    /** a0()Ljava/lang/Boolean; */
    public static Object a0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.UpdateBadgeActive;
        o2 = ((api.E1.y) self).u;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** a2()Ljava/lang/String; */
    public static Object a2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.y) self).a;
                    o1 = api.z1.p.EventsSyntheticId;
                    o2 = ((api.E1.y) self).x;
                    o0 = ((api.o4.b) o0).n(o1, o2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.x3.v.e(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** a4(Ljava/lang/Boolean;)V */
    public static void a4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.ProtectionHasBeenStartedOnce;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** b4(Ljava/lang/Boolean;)V */
    public static void b4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.UpdateBadgeActive;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** c1()Ljava/lang/Boolean; */
    public static Object c1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.AutoUpdateEnabled;
        o2 = ((api.E1.y) self).s;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** c3(Ljava/lang/Integer;)V */
    public static void c3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.WatchdogPeriod;
        ((api.o4.b) o0).t(o1, arg1);
        return;
    }

    /** c4(Ljava/lang/String;)V */
    public static void c4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).b;
        o1 = api.z1.p.DeviceFallbackId;
        ((api.o4.b) o0).j(o1, arg1);
        return;
    }

    /** d4()Le4/a; */
    public static Object d4(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.UpdateChannel;
        o2 = api.com.adguard.android.storage.UpdateChannel.Companion;
        o0 = ((api.o4.b) o0).q(o1, o2);
        return o0;
    }

    /** e()Lcom/adguard/android/storage/Theme; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.Theme;
        o2 = api.com.adguard.android.storage.Theme.Companion;
        o0 = ((api.o4.b) o0).p(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.Theme.class);
        return o0;
    }

    /** e3()Ljava/lang/Boolean; */
    public static Object e3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.AutoStart;
        o2 = ((api.E1.y) self).m;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** e4()Ljava/lang/Boolean; */
    public static Object e4(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.OnboardingSecondShown;
        o2 = ((api.E1.y) self).i;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** f()Ljava/lang/Boolean; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.AutomaticCrashReporting;
        o2 = ((api.E1.y) self).f;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** f4(Ljava/lang/Boolean;)V */
    public static void f4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.PrivacyPolicy;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** g2()Ljava/lang/Boolean; */
    public static Object g2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.ProtectionHasBeenStartedOnce;
        o2 = ((api.E1.y) self).j;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** g4(Ljava/lang/Boolean;)V */
    public static void g4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.AutomaticCrashReporting;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** h2()Ljava/lang/Boolean; */
    public static Object h2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.PrivacyPolicy;
        o2 = ((api.E1.y) self).e;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** h4(Ljava/lang/Integer;)V */
    public static void h4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.CouponId;
        ((api.o4.b) o0).t(o1, arg1);
        return;
    }

    /** k2()Lcom/adguard/android/storage/UpdateChannel; */
    public static Object k2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E1.y) self).d4();
        o0 = ((api.e4.a) o0).a();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.UpdateChannel.class);
        return o0;
    }

    /** l1()Lcom/adguard/android/storage/LogLevel; */
    public static Object l1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.z1.p.LogLevel;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.E1.y) self).a;
                        o2 = api.com.adguard.android.storage.LogLevel.Companion;
                        o1 = ((api.o4.b) o1).p(o0, o2);
                        o1 = bridge.Runtime.cast(o1, api.com.adguard.android.storage.LogLevel.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** l3(Ljava/lang/String;)V */
    public static void l3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.LanguageCode;
        ((api.o4.b) o0).j(o1, arg1);
        return;
    }

    /** p(Ljava/lang/String;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.LastSeenUpdateVersion;
        ((api.o4.b) o0).j(o1, arg1);
        return;
    }

    /** q2()Lcom/adguard/android/storage/AutoUpdatePeriod; */
    public static Object q2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.AutoUpdatePeriod;
        o2 = api.com.adguard.android.storage.AutoUpdatePeriod.Companion;
        o0 = ((api.o4.b) o0).p(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.AutoUpdatePeriod.class);
        return o0;
    }

    /** q3(Lcom/adguard/android/storage/UpdateChannel;)V */
    public static void q3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.UpdateChannel;
        ((api.o4.b) o0).d(o1, arg1);
        return;
    }

    /** r2(Lcom/adguard/android/storage/Theme;)V */
    public static void r2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.Theme;
        ((api.o4.b) o0).d(o1, arg1);
        return;
    }

    /** s3()Ljava/lang/Boolean; */
    public static Object s3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.UpdateViaWiFiOnly;
        o2 = ((api.E1.y) self).w;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** y2()Ljava/lang/String; */
    public static Object y2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.LanguageAgreedWithSystem;
        o2 = ((api.E1.y) self).r;
        o0 = ((api.o4.b) o0).n(o1, o2);
        return o0;
    }

    /** z3()Ljava/lang/Boolean; */
    public static Object z3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.y) self).a;
        o1 = api.z1.p.OnboardingFirstShown;
        o2 = ((api.E1.y) self).h;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }
}
