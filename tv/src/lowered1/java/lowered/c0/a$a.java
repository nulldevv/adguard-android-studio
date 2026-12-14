package lowered.c0;

/** c0.a$a */
public final class a$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.c0.a$a) self).$init();
        return;
    }

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.c0.a$a) self).b(arg1);
        return arg1;
    }

    /** b(Lf3/a;)Lc0/a; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = "view";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o1 = api.J.b.LogLevel;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o1 = ((api.f3.a) o0).o(o1);
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (o1 == null) { block = 8; continue; }
                case 1:
                    o4 = api.com.adguard.android.storage.LogLevel.values();
                    i5 = java.lang.reflect.Array.getLength(o4);
                    i6 = i2;
                case 2:
                    if (i6 >= i5) { block = 6; continue; }
                case 3:
                    o7 = ((Object[]) o4)[i6];
                    o8 = ((api.java.lang.Enum) o7).name();
                    i8 = api.kotlin.jvm.internal.p.a(o8, o1);
                    if (i8 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i6 = i6 + 1;
                    block = 2; continue;
                case 6:
                    o7 = o3;
                case 7:
                    o9 = o7;
                    block = 9; continue;
                case 8:
                    o9 = o3;
                case 9:
                    o1 = api.J.b.PrivacyPolicy;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o10 = ((api.f3.a) o0).g(o1);
                    o1 = api.J.b.AutomaticCrashReporting;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o11 = ((api.f3.a) o0).g(o1);
                    o1 = api.J.b.TechnicalAndInteractionData;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o12 = ((api.f3.a) o0).g(o1);
                    o1 = api.J.b.OnboardingFirstShown;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o13 = ((api.f3.a) o0).g(o1);
                    o1 = api.J.b.OnboardingSecondShown;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o14 = ((api.f3.a) o0).g(o1);
                    o1 = api.J.b.ProtectionHasBeenStartedOnce;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o15 = ((api.f3.a) o0).g(o1);
                    o1 = api.J.b.UserEmail;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o16 = ((api.f3.a) o0).o(o1);
                    o1 = api.J.b.AutoStart;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o17 = ((api.f3.a) o0).g(o1);
                    o1 = api.J.b.HighContrastTheme;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o18 = ((api.f3.a) o0).g(o1);
                    o1 = api.J.b.Theme;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o1 = ((api.f3.a) o0).o(o1);
                    if (o1 == null) { block = 17; continue; }
                case 10:
                    o4 = api.com.adguard.android.storage.Theme.values();
                    i5 = java.lang.reflect.Array.getLength(o4);
                    i6 = i2;
                case 11:
                    if (i6 >= i5) { block = 15; continue; }
                case 12:
                    o7 = ((Object[]) o4)[i6];
                    o8 = ((api.java.lang.Enum) o7).name();
                    i8 = api.kotlin.jvm.internal.p.a(o8, o1);
                    if (i8 == 0) { block = 14; continue; }
                case 13:
                    block = 16; continue;
                case 14:
                    i6 = i6 + 1;
                    block = 11; continue;
                case 15:
                    o7 = o3;
                case 16:
                    o19 = o7;
                    block = 18; continue;
                case 17:
                    o19 = o3;
                case 18:
                    o1 = api.J.b.WatchdogPeriod;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o20 = ((api.f3.a) o0).b(o1);
                    o1 = api.J.b.WatchdogEnabled;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o21 = ((api.f3.a) o0).g(o1);
                    o1 = api.J.b.LanguageCode;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o22 = ((api.f3.a) o0).o(o1);
                    o1 = api.J.b.AutoUpdatePeriod;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o1 = ((api.f3.a) o0).o(o1);
                    if (o1 == null) { block = 26; continue; }
                case 19:
                    o4 = api.com.adguard.android.storage.AutoUpdatePeriod.values();
                    i5 = java.lang.reflect.Array.getLength(o4);
                    i6 = i2;
                case 20:
                    if (i6 >= i5) { block = 24; continue; }
                case 21:
                    o7 = ((Object[]) o4)[i6];
                    o8 = ((api.java.lang.Enum) o7).name();
                    i8 = api.kotlin.jvm.internal.p.a(o8, o1);
                    if (i8 == 0) { block = 23; continue; }
                case 22:
                    block = 25; continue;
                case 23:
                    i6 = i6 + 1;
                    block = 20; continue;
                case 24:
                    o7 = o3;
                case 25:
                    o23 = o7;
                    block = 27; continue;
                case 26:
                    o23 = o3;
                case 27:
                    o1 = api.J.b.UpdateChannel;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o1 = ((api.f3.a) o0).o(o1);
                    if (o1 == null) { block = 35; continue; }
                case 28:
                    o4 = api.com.adguard.android.storage.UpdateChannel.values();
                    i5 = java.lang.reflect.Array.getLength(o4);
                    i6 = i2;
                case 29:
                    if (i6 >= i5) { block = 33; continue; }
                case 30:
                    o7 = ((Object[]) o4)[i6];
                    o8 = ((api.java.lang.Enum) o7).name();
                    i8 = api.kotlin.jvm.internal.p.a(o8, o1);
                    if (i8 == 0) { block = 32; continue; }
                case 31:
                    block = 34; continue;
                case 32:
                    i6 = i6 + 1;
                    block = 29; continue;
                case 33:
                    o7 = o3;
                case 34:
                    o24 = o7;
                    block = 36; continue;
                case 35:
                    o24 = o3;
                case 36:
                    o1 = api.J.b.AutoUpdateEnabled;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o25 = ((api.f3.a) o0).g(o1);
                    o1 = api.J.b.UpdateNotificationShowsCount;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o26 = ((api.f3.a) o0).b(o1);
                    o1 = api.J.b.UpdateOnlyViaWiFi;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o27 = ((api.f3.a) o0).g(o1);
                    o1 = api.J.b.UseSimplifiedUiMode;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o28 = ((api.f3.a) o0).g(o1);
                    o1 = api.J.b.PauseProtectionDuration;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o0 = ((api.f3.a) o0).o(o1);
                    if (o0 == null) { block = 42; continue; }
                case 37:
                    o1 = api.com.adguard.android.management.protection.PauseDuration.values();
                    i4 = java.lang.reflect.Array.getLength(o1);
                case 38:
                    if (i2 >= i4) { block = 42; continue; }
                case 39:
                    o5 = ((Object[]) o1)[i2];
                    o6 = ((api.java.lang.Enum) o5).name();
                    i6 = api.kotlin.jvm.internal.p.a(o6, o0);
                    if (i6 == 0) { block = 41; continue; }
                case 40:
                    o3 = o5;
                    block = 42; continue;
                case 41:
                    i2 = i2 + 1;
                    block = 38; continue;
                case 42:
                    o29 = o3;
                    o0 = api.c0.a.$allocate();
                    o8 = o0;
                    ((api.c0.a) o8).$init(o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29);
                    return o0;
            }
        }
    }

    /** c()Lc0/a; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0;
        o22 = api.c0.a.$allocate();
        o0 = o22;
        i20 = 0;
        o20 = null;
        i21 = 0;
        o21 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        i12 = 0;
        o12 = null;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        i15 = 0;
        o15 = null;
        i16 = 0;
        o16 = null;
        i17 = 0;
        o17 = null;
        i18 = 0;
        o18 = null;
        i19 = 0;
        o19 = null;
        ((api.c0.a) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21);
        return o22;
    }
}
