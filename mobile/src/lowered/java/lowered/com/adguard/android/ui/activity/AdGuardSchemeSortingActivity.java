package lowered.com.adguard.android.ui.activity;

/** AdGuardSchemeSortingActivity.kt (com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) */
public final class AdGuardSchemeSortingActivity {
    /** LC3/n; */
    public static Object A;
    /** Lcom/adguard/android/ui/activity/AdGuardSchemeSortingActivity$a; */
    public static Object z;
    /** Le7/g; */
    public Object settingsManager;
    /** Le7/g; */
    public Object experimentManager;
    /** Le7/g; */
    public Object deepLinkHandler;
    /** Le7/g; */
    public Object homeBasicLevelExperiment;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$a) o0).$init(o1);
        api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.z = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "scheme-sorting-activity";
        ((api.N1.RoutingActivity) self).$init(o0);
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$b) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).settingsManager = o0;
        o0 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$c.$allocate();
        ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$c) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).experimentManager = o0;
        o0 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$d.$allocate();
        ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$d) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).deepLinkHandler = o0;
        o0 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$e.$allocate();
        ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).homeBasicLevelExperiment = o0;
        return;
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.app.Activity) self).getIntent();
                    o0 = ((api.android.content.Intent) o0).getData();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).X(o0);
                case 2:
                    ((api.android.app.Activity) self).finish();
                    return;
            }
        }
    }

    /** O(Landroid/net/Uri;)Ljava/lang/String; */
    public static Object O(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.net.Uri) arg1).$toString();
                    o1 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o2 = "adguard://";
                    i3 = 0;
                    o3 = null;
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i0 = api.N8.o.K(o0, o2, i3, i4, o5);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = ((api.android.net.Uri) arg1).$toString();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o2 = "adguard:";
                    i0 = api.N8.o.K(o0, o2, i3, i4, o5);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.android.net.Uri) arg1).$toString();
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    arg1 = api.N8.o.Q0(arg1, o2, o5, i4, o5);
                    return arg1;
                case 4:
                    return o5;
            }
        }
    }

    /** P(Landroid/net/Uri;)Ljava/util/Map; */
    public static Object P(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    arg1 = ((api.android.net.Uri) arg1).$toString();
                    o1 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    o2 = "?";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    i1 = api.N8.o.c0(o1, o2, i3, i4, i5, o6);
                    if (i1 >= 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i2 = 1;
                    i1 = i1 + i2;
                    o3 = ((api.java.lang.String) arg1).substring(i1);
                    arg1 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, arg1);
                    arg1 = "&";
                    o4 = new api.java.lang.String[] {(api.java.lang.String) arg1};
                    i7 = 6;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    arg1 = api.N8.o.D0(o3, o4, i5, i6, i7, o8);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o1 = "=";
                    o4 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    i7 = 6;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = api.N8.o.D0(o3, o4, i5, i6, i7, o8);
                    i3 = ((api.java.util.List) o1).size();
                    i4 = 2;
                    if (i3 == i4) { block = 8; continue; }
                case 5:
                    o3 = ((api.java.util.List) o1).get(i5);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.CharSequence.class);
                    i3 = api.N8.o.y(o3);
                    if (i3 != 0) { block = 3; continue; }
                case 6:
                    o3 = ((api.java.util.List) o1).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.CharSequence.class);
                    i3 = api.N8.o.y(o3);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    block = 3; continue;
                case 8:
                    o3 = api.x5.Urlizer.a;
                    o4 = ((api.java.util.List) o1).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o3 = ((api.x5.Urlizer) o3).e(o4);
                    if (o3 == null) { block = 3; continue; }
                case 9:
                    o1 = ((api.java.util.List) o1).get(i5);
                    ((api.java.util.Map) o0).put(o1, o3);
                    block = 3; continue;
                case 10:
                    return o0;
            }
        }
    }

    /** Q()Ly2/f; */
    public static Object getDeepLinkHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).deepLinkHandler;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.y2.DeepLinkHandler.class);
        return o0;
    }

    /** R()LK3/b; */
    public static Object getExperimentManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).experimentManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.K3.ExperimentManager.class);
        return o0;
    }

    /** S()LB/a; */
    public static Object getHomeBasicLevelExperiment(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).homeBasicLevelExperiment;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.B.HomeBasicLevelExperiment.class);
        return o0;
    }

    /** T()La1/a; */
    public static Object getSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).settingsManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.a1.SettingsManager.class);
        return o0;
    }

    /** U()V */
    public static void U(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        o0 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).getDeepLinkHandler();
        o2 = api.y2.DeepLinkAction$i.a;
        o5 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
        i6 = 12;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        api.y2.DeepLinkDispatcher.b(o0, o1, o2, o3, i4, o5, i6, o7);
        return;
    }

    /** V()V */
    public static void V(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        o0 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).getDeepLinkHandler();
        o2 = api.y2.DeepLinkAction$j.a;
        o5 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
        i6 = 12;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        api.y2.DeepLinkDispatcher.b(o0, o1, o2, o3, i4, o5, i6, o7);
        return;
    }

    /** W()V */
    public static void W(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null;
        int i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
        o1 = "Onboarding don\'t shown, navigate to splash activity";
        ((api.C3.Logger) o0).warn(o1);
        o2 = api.g5.Navigation.a;
        o0 = ((api.android.app.Activity) self).getIntent();
        o7 = ((api.android.content.Intent) o0).getData();
        i9 = 8;
        i10 = 0;
        o10 = null;
        o4 = api.com.adguard.android.ui.activity.SplashActivity.class;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i8 = 0x4000000;
        o3 = self;
        api.g5.Navigation.x(o2, o3, o4, o5, o6, o7, i8, i9, o10);
        return;
    }

    /** X(Landroid/net/Uri;)V */
    public static void X(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o5 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Start processing uri: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) o5).info(o0);
                    o0 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).O(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = "apply_settings";
                    i2 = 1;
                    i1 = api.N8.o.I(o0, o1, i2);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).c0(arg1);
                    return;
                case 4:
                    o1 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).getSettingsManager();
                    i1 = ((api.a1.SettingsManager) o1).r7();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).W();
                    return;
                case 6:
                    o1 = "check_license_activation";
                    i1 = api.N8.o.I(o0, o1, i2);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.w2.ActivationStrategy.License;
                    ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).d0(arg1, o0);
                    block = 30; continue;
                case 8:
                    o1 = "check_trial_activation";
                    i1 = api.N8.o.I(o0, o1, i2);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.w2.ActivationStrategy.Trial;
                    ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).d0(arg1, o0);
                    block = 30; continue;
                case 10:
                    o1 = "apps_management";
                    i1 = api.N8.o.I(o0, o1, i2);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).U();
                    block = 30; continue;
                case 12:
                    o1 = "apps_operating_through_proxy";
                    i1 = api.N8.o.I(o0, o1, i2);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).V();
                    block = 30; continue;
                case 14:
                    o1 = "add_dns_server";
                    i1 = api.N8.o.I(o0, o1, i2);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).Z(arg1);
                    block = 30; continue;
                case 16:
                    o1 = "subscribe";
                    i1 = api.N8.o.I(o0, o1, i2);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).Y(arg1);
                    block = 30; continue;
                case 18:
                    o1 = "license=";
                    i1 = api.N8.o.I(o0, o1, i2);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).b0(arg1);
                    block = 30; continue;
                case 20:
                    o1 = "license";
                    i1 = api.N8.o.I(o0, o1, i2);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o0 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).getDeepLinkHandler();
                    o2 = api.y2.DeepLinkAction$l.a;
                    i6 = 12;
                    i7 = 0;
                    o7 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    api.y2.DeepLinkDispatcher.b(o0, o1, o2, o3, i4, o5, i6, o7);
                    block = 30; continue;
                case 22:
                    o1 = "firewall_quick_actions";
                    i1 = api.N8.o.I(o0, o1, i2);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    o0 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).getDeepLinkHandler();
                    o2 = api.y2.DeepLinkAction$k.a;
                    i6 = 12;
                    i7 = 0;
                    o7 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    api.y2.DeepLinkDispatcher.b(o0, o1, o2, o3, i4, o5, i6, o7);
                    block = 30; continue;
                case 24:
                    o1 = "userscript";
                    i1 = api.N8.o.I(o0, o1, i2);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).a0(arg1);
                    block = 30; continue;
                case 26:
                    o1 = "import_user_configuration";
                    i1 = api.N8.o.I(o0, o1, i2);
                    if (i1 == 0) { block = 28; continue; }
                case 27:
                    ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).f0(arg1);
                    block = 30; continue;
                case 28:
                    o1 = "force_experiment_variant";
                    i0 = api.N8.o.I(o0, o1, i2);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).e0(arg1);
                case 30:
                    return;
            }
        }
    }

    /** Y(Landroid/net/Uri;)V */
    public static void Y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.Urlizer.a;
                    o1 = ((api.android.net.Uri) arg1).$toString();
                    o2 = "location=";
                    o0 = ((api.x5.Urlizer) o0).g(o2, o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i2 = ((api.java.lang.CharSequence) o0).length();
                    if (i2 <= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.android.net.Uri.decode(o0);
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o0 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Location field is missing for uri: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).error(arg1);
                    return;
                case 8:
                    o6 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Receive custom filter location to add: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.Logger) o6).info(arg1);
                    arg1 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).getDeepLinkHandler();
                    o3 = api.y2.DeepLinkAction$b.$allocate();
                    ((api.y2.DeepLinkAction$b) o3).$init(o1);
                    i7 = 12;
                    i8 = 0;
                    o8 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = arg1;
                    o2 = self;
                    api.y2.DeepLinkDispatcher.b(o1, o2, o3, o4, i5, o6, i7, o8);
                    return;
            }
        }
    }

    /** Z(Landroid/net/Uri;)V */
    public static void Z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i2 = 0, i3 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.Urlizer.a;
                    o1 = ((api.android.net.Uri) arg1).$toString();
                    o2 = "address=";
                    o1 = ((api.x5.Urlizer) o0).g(o2, o1);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 6; continue; }
                case 1:
                    i3 = ((api.java.lang.CharSequence) o1).length();
                    if (i3 <= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = o2;
                case 4:
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o1 = api.android.net.Uri.decode(o1);
                    block = 7; continue;
                case 6:
                    o1 = o2;
                case 7:
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o0 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Address field is missing for uri: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).error(arg1);
                    return;
                case 9:
                    o3 = "name=";
                    arg1 = ((api.android.net.Uri) arg1).$toString();
                    arg1 = ((api.x5.Urlizer) o0).g(o3, arg1);
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    o2 = api.android.net.Uri.decode(arg1);
                case 11:
                    o8 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Receive DNS server address to add: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.Logger) o8).info(arg1);
                    o3 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).getDeepLinkHandler();
                    o5 = api.y2.DeepLinkAction$c.$allocate();
                    ((api.y2.DeepLinkAction$c) o5).$init(o1, o2);
                    i9 = 12;
                    i10 = 0;
                    o10 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o4 = self;
                    api.y2.DeepLinkDispatcher.b(o3, o4, o5, o6, i7, o8, i9, o10);
                    return;
            }
        }
    }

    /** a0(Landroid/net/Uri;)V */
    public static void a0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.Urlizer.a;
                    o1 = ((api.android.net.Uri) arg1).$toString();
                    o2 = "location=";
                    o0 = ((api.x5.Urlizer) o0).g(o2, o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i2 = ((api.java.lang.CharSequence) o0).length();
                    if (i2 <= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.android.net.Uri.decode(o0);
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o0 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Location field is missing for uri: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).error(arg1);
                    return;
                case 8:
                    o6 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Receive extension location to add: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.Logger) o6).info(arg1);
                    arg1 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).getDeepLinkHandler();
                    o3 = api.y2.DeepLinkAction$e.$allocate();
                    ((api.y2.DeepLinkAction$e) o3).$init(o1);
                    i7 = 12;
                    i8 = 0;
                    o8 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = arg1;
                    o2 = self;
                    api.y2.DeepLinkDispatcher.b(o1, o2, o3, o4, i5, o6, i7, o8);
                    return;
            }
        }
    }

    /** b0(Landroid/net/Uri;)V */
    public static void b0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.Urlizer.a;
                    o1 = ((api.android.net.Uri) arg1).$toString();
                    o2 = "license=";
                    o0 = ((api.x5.Urlizer) o0).g(o2, o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i2 = ((api.java.lang.CharSequence) o0).length();
                    if (i2 <= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.android.net.Uri.decode(o0);
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o0 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "license missing for uri: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).error(arg1);
                    return;
                case 8:
                    o6 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Receive license key: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.Logger) o6).info(arg1);
                    arg1 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).getDeepLinkHandler();
                    o3 = api.y2.DeepLinkAction$a.$allocate();
                    ((api.y2.DeepLinkAction$a) o3).$init(o1);
                    i7 = 12;
                    i8 = 0;
                    o8 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = arg1;
                    o2 = self;
                    api.y2.DeepLinkDispatcher.b(o1, o2, o3, o4, i5, o6, i7, o8);
                    return;
            }
        }
    }

    /** c0(Landroid/net/Uri;)V */
    public static void c0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.Urlizer.a;
                    o1 = ((api.android.net.Uri) arg1).$toString();
                    o2 = "json=";
                    o0 = ((api.x5.Urlizer) o0).g(o2, o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i2 = ((api.java.lang.CharSequence) o0).length();
                    if (i2 <= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.android.net.Uri.decode(o0);
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o0 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Settings json is missing for uri: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).error(arg1);
                    return;
                case 8:
                    o6 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Receive settings configuration to apply: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.Logger) o6).info(arg1);
                    arg1 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).getDeepLinkHandler();
                    o3 = api.y2.DeepLinkAction$f.$allocate();
                    ((api.y2.DeepLinkAction$f) o3).$init(o1);
                    i7 = 12;
                    i8 = 0;
                    o8 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = arg1;
                    o2 = self;
                    api.y2.DeepLinkDispatcher.b(o1, o2, o3, o4, i5, o6, i7, o8);
                    return;
            }
        }
    }

    /** d0(Landroid/net/Uri;Lw2/b;)V */
    public static void d0(Object self, Object arg1, Object strategy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.Urlizer.a;
                    o1 = ((api.android.net.Uri) arg1).$toString();
                    o2 = "return_screen=";
                    o0 = ((api.x5.Urlizer) o0).g(o2, o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i2 = ((api.java.lang.CharSequence) o0).length();
                    if (i2 <= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.android.net.Uri.decode(o0);
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    strategy = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Address field is missing for uri: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) strategy).error(arg1);
                    return;
                case 8:
                    o5 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Receive license activation return place: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.Logger) o5).info(arg1);
                    arg1 = "license";
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg1);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.y2.ActivationReturnTarget.License;
                    block = 12; continue;
                case 10:
                    arg1 = "promo";
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg1);
                    if (iA1 == 0) { block = 13; continue; }
                case 11:
                    arg1 = api.y2.ActivationReturnTarget.Promo;
                case 12:
                    o0 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).getDeepLinkHandler();
                    o2 = api.y2.DeepLinkAction$g.$allocate();
                    ((api.y2.DeepLinkAction$g) o2).$init(strategy, arg1);
                    i6 = 12;
                    i7 = 0;
                    o7 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    api.y2.DeepLinkDispatcher.b(o0, o1, o2, o3, i4, o5, i6, o7);
                    return;
                case 13:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    strategy = "Can\'t use return url, wrong return place: ";
                    ((api.java.lang.StringBuilder) arg1).append(strategy);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.Logger) o5).error(arg1);
                    return;
            }
        }
    }

    /** e0(Landroid/net/Uri;)V */
    public static void e0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.Urlizer.a;
                    o1 = ((api.android.net.Uri) arg1).$toString();
                    o2 = "value=";
                    o0 = ((api.x5.Urlizer) o0).g(o2, o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i2 = ((api.java.lang.CharSequence) o0).length();
                    if (i2 <= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.android.net.Uri.decode(o0);
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o0 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Variant value is missing for uri: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).error(arg1);
                    return;
                case 8:
                    arg1 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Force-pinning home basic-level variant: ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) arg1).info(o0);
                    arg1 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).getExperimentManager();
                    o0 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).getHomeBasicLevelExperiment();
                    o0 = ((api.B.HomeBasicLevelExperiment) o0).d();
                    ((api.K3.ExperimentManager) arg1).d(o0, o1);
                    return;
            }
        }
    }

    /** f0(Landroid/net/Uri;)V */
    public static void f0(Object self, Object uri) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        uri = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).P(uri);
        o5 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.A;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Receive settings configuration to import: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(uri);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.C3.Logger) o5).info(o0);
        o0 = ((api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity) self).getDeepLinkHandler();
        o2 = api.y2.DeepLinkAction$h.$allocate();
        ((api.y2.DeepLinkAction$h) o2).$init(uri);
        i6 = 12;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        api.y2.DeepLinkDispatcher.b(o0, o1, o2, o3, i4, o5, i6, o7);
        return;
    }
}
