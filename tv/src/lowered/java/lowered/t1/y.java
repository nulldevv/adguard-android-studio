package lowered.t1;

/** t1.y */
public final class y {
    /** Lr3/b; */
    public Object a;
    /** Lr3/b; */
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

    /** <init>(Lr3/b;Lr3/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "prefsAdapter";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "secretsAdapter";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.t1.y) self).a = arg1;
        ((api.t1.y) self).b = arg2;
        return;
    }

    /** A(Ljava/lang/Integer;)V */
    public static void A(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.CouponId;
        ((api.r3.b) o0).n(o1, arg1);
        return;
    }

    /** B()Ljava/lang/Boolean; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.AutoUpdateEnabled;
        o2 = ((api.t1.y) self).s;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** C()Ljava/lang/Boolean; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.HighContrastTheme;
        o2 = ((api.t1.y) self).n;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** F()Lcom/adguard/android/storage/LogLevel; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o1.p.LogLevel;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.t1.y) self).a;
                        o2 = api.com.adguard.android.storage.LogLevel.Companion;
                        o1 = ((api.r3.b) o1).j(o0, o2);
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

    /** J()Ljava/lang/Integer; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.WatchdogPeriod;
        o2 = ((api.t1.y) self).o;
        o0 = ((api.r3.b) o0).p(o1, o2);
        return o0;
    }

    /** M()Ljava/lang/String; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.UserEmail;
        o2 = ((api.t1.y) self).l;
        o0 = ((api.r3.b) o0).c(o1, o2);
        return o0;
    }

    /** P()Ljava/lang/Integer; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.CouponId;
        o2 = ((api.t1.y) self).d;
        o0 = ((api.r3.b) o0).p(o1, o2);
        return o0;
    }

    /** Q()Ljava/lang/String; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.y) self).a;
                    o1 = api.o1.p.EventsSyntheticId;
                    o2 = ((api.t1.y) self).x;
                    o0 = ((api.r3.b) o0).c(o1, o2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.A2.u.e(o0);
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

    /** T()Ljava/lang/Boolean; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.PrivacyPolicy;
        o2 = ((api.t1.y) self).e;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** V()Lcom/adguard/android/storage/UpdateChannel; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t1.y) self).t();
        o0 = ((api.h3.a) o0).a();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.UpdateChannel.class);
        return o0;
    }

    /** W()Lcom/adguard/android/storage/AutoUpdatePeriod; */
    public static Object W(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.AutoUpdatePeriod;
        o2 = api.com.adguard.android.storage.AutoUpdatePeriod.Companion;
        o0 = ((api.r3.b) o0).j(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.AutoUpdatePeriod.class);
        return o0;
    }

    /** Y()Ljava/lang/String; */
    public static Object Y(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.LanguageAgreedWithSystem;
        o2 = ((api.t1.y) self).r;
        o0 = ((api.r3.b) o0).c(o1, o2);
        return o0;
    }

    /** a(Ljava/lang/String;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.UserEmail;
        ((api.r3.b) o0).r(o1, arg1);
        return;
    }

    /** a0()Ljava/lang/String; */
    public static Object a0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.LanguageCode;
        o2 = ((api.t1.y) self).q;
        o0 = ((api.r3.b) o0).c(o1, o2);
        return o0;
    }

    /** b()Ljava/lang/Long; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.FirstOpenTimeInMs;
        o2 = ((api.t1.y) self).y;
        o0 = ((api.r3.b) o0).e(o1, o2);
        return o0;
    }

    /** c()Ljava/lang/Boolean; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.UpdateBadgeActive;
        o2 = ((api.t1.y) self).u;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** c0()Ljava/lang/Integer; */
    public static Object c0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.UpdateNotificationShowsCount;
        o2 = ((api.t1.y) self).t;
        o0 = ((api.r3.b) o0).p(o1, o2);
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).b;
        o1 = api.o1.p.DeviceFallbackId;
        o2 = ((api.t1.y) self).k;
        o0 = ((api.r3.b) o0).c(o1, o2);
        return o0;
    }

    /** d0()Ljava/lang/Boolean; */
    public static Object d0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.WatchdogEnabled;
        o2 = ((api.t1.y) self).p;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** e()Lcom/adguard/android/storage/Theme; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.Theme;
        o2 = api.com.adguard.android.storage.Theme.Companion;
        o0 = ((api.r3.b) o0).j(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.Theme.class);
        return o0;
    }

    /** f()Ljava/lang/Boolean; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.AutomaticCrashReporting;
        o2 = ((api.t1.y) self).f;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** f0()Lcom/adguard/android/management/protection/PauseDuration; */
    public static Object f0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.PauseProtectionDuration;
        o2 = api.com.adguard.android.management.protection.PauseDuration.Companion;
        o0 = ((api.r3.b) o0).j(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.protection.PauseDuration.class);
        return o0;
    }

    /** g(Ljava/lang/Boolean;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.AutoStart;
        ((api.r3.b) o0).q(o1, arg1);
        return;
    }

    /** h(Ljava/lang/String;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.LastSeenUpdateVersion;
        ((api.r3.b) o0).r(o1, arg1);
        return;
    }

    /** i(Ljava/lang/String;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.EventsSyntheticId;
        ((api.r3.b) o0).r(o1, arg1);
        return;
    }

    /** i0()Ljava/lang/Boolean; */
    public static Object i0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.AutoStart;
        o2 = ((api.t1.y) self).m;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** j(Ljava/lang/Boolean;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.OnboardingFirstShown;
        ((api.r3.b) o0).q(o1, arg1);
        return;
    }

    /** k()Ljava/lang/String; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.LastSeenUpdateVersion;
        o2 = ((api.t1.y) self).v;
        o0 = ((api.r3.b) o0).c(o1, o2);
        return o0;
    }

    /** l()Ljava/lang/Boolean; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.ProtectionHasBeenStartedOnce;
        o2 = ((api.t1.y) self).j;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** m()Ljava/lang/Boolean; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.TechnicalAndInteractionData;
        o2 = ((api.t1.y) self).g;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** n()Ljava/lang/String; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.WebmasterId;
        o2 = ((api.t1.y) self).c;
        o0 = ((api.r3.b) o0).c(o1, o2);
        return o0;
    }

    /** n0(Ljava/lang/String;)V */
    public static void n0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.LanguageCode;
        ((api.r3.b) o0).r(o1, arg1);
        return;
    }

    /** o(Ljava/lang/Integer;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.UpdateNotificationShowsCount;
        ((api.r3.b) o0).n(o1, arg1);
        return;
    }

    /** o0()Ljava/lang/Boolean; */
    public static Object o0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.UpdateViaWiFiOnly;
        o2 = ((api.t1.y) self).w;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** p(Ljava/lang/Boolean;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.TechnicalAndInteractionData;
        ((api.r3.b) o0).q(o1, arg1);
        return;
    }

    /** q(Ljava/lang/String;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.WebmasterId;
        ((api.r3.b) o0).r(o1, arg1);
        return;
    }

    /** r(Ljava/lang/Boolean;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.UpdateBadgeActive;
        ((api.r3.b) o0).q(o1, arg1);
        return;
    }

    /** s(Ljava/lang/String;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.y) self).b;
        o1 = api.o1.p.DeviceFallbackId;
        ((api.r3.b) o0).r(o1, arg1);
        return;
    }

    /** s0()Ljava/lang/Boolean; */
    public static Object s0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.OnboardingFirstShown;
        o2 = ((api.t1.y) self).h;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** t()Lh3/a; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.UpdateChannel;
        o2 = api.com.adguard.android.storage.UpdateChannel.Companion;
        o0 = ((api.r3.b) o0).k(o1, o2);
        return o0;
    }

    /** t0(Lcom/adguard/android/storage/LogLevel;)V */
    public static void t0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o1.p.LogLevel;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.t1.y) self).a;
                        ((api.r3.b) o1).t(o0, arg1);
                        arg1 = api.m6.E.a;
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

    /** u()Ljava/lang/Boolean; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.OnboardingSecondShown;
        o2 = ((api.t1.y) self).i;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** v(Lcom/adguard/android/storage/UpdateChannel;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.UpdateChannel;
        ((api.r3.b) o0).t(o1, arg1);
        return;
    }

    /** w(Ljava/lang/Boolean;)V */
    public static void w(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.PrivacyPolicy;
        ((api.r3.b) o0).q(o1, arg1);
        return;
    }

    /** x(Ljava/lang/String;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.LanguageAgreedWithSystem;
        ((api.r3.b) o0).r(o1, arg1);
        return;
    }

    /** y()Lcom/adguard/android/storage/TVTheme; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.TVTheme;
        o2 = api.com.adguard.android.storage.TVTheme.Companion;
        o0 = ((api.r3.b) o0).j(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.TVTheme.class);
        return o0;
    }

    /** z(Ljava/lang/Boolean;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.y) self).a;
        o1 = api.o1.p.AutomaticCrashReporting;
        ((api.r3.b) o0).q(o1, arg1);
        return;
    }
}
