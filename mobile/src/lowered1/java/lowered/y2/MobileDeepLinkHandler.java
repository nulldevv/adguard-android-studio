package lowered.y2;

/** MobileDeepLinkHandler.kt (y2.h) */
public final class MobileDeepLinkHandler {
    /** Lm3/e; */
    public Object bus;
    /** Ly2/d; */
    public Object launcher;

    /** <init>(Lm3/e;Ly2/d;)V */
    public static void initialize(Object self, Object bus, Object launcher) throws Throwable {
        Object o0 = null;
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "launcher";
        api.kotlin.jvm.internal.Intrinsics.g(launcher, o0);
        ((api.java.lang.Object) self).$init();
        ((api.y2.MobileDeepLinkHandler) self).bus = bus;
        ((api.y2.MobileDeepLinkHandler) self).launcher = launcher;
        return;
    }

    /** <init>(Lm3/e;Ly2/d;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.y2.AndroidDeepLinkActivityLauncher.a;
                case 2:
                    ((api.y2.MobileDeepLinkHandler) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** b(Ly2/h;)Ly2/d; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.y2.MobileDeepLinkHandler) arg1).launcher;
        return arg1;
    }

    /** a(Landroid/content/Context;Ly2/c;Landroid/net/Uri;I)Ly2/g; */
    public static Object a(Object self, Object context, Object action, Object sourceUri, int flags) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "action";
                    api.kotlin.jvm.internal.Intrinsics.g(action, o0);
                    o0 = api.y2.DeepLinkAction$i.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o4 = "navigate to apps management";
                    o1 = api.y2.MobileDeepLinkHandler.b(self);
                    o3 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o2 = context;
                    o5 = sourceUri;
                    i6 = flags;
                    ((api.y2.DeepLinkActivityLauncher) o1).a(o2, o3, o4, o5, i6);
                    context = api.y2.DeepLinkHandlingResult$a.a;
                    block = 28; continue;
                case 2:
                    o0 = api.y2.DeepLinkAction$j.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o4 = "navigate to apps operating through proxy";
                    o1 = api.y2.MobileDeepLinkHandler.b(self);
                    o3 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o2 = context;
                    o5 = sourceUri;
                    i6 = flags;
                    ((api.y2.DeepLinkActivityLauncher) o1).a(o2, o3, o4, o5, i6);
                    context = api.y2.DeepLinkHandlingResult$a.a;
                    block = 28; continue;
                case 4:
                    i0 = (action instanceof api.y2.DeepLinkAction$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.y2.MobileDeepLinkHandler) self).bus;
                    o1 = api.h2.DnsServerNavigationEvents$a.$allocate();
                    action = bridge.Runtime.cast(action, api.y2.DeepLinkAction$c.class);
                    o2 = ((api.y2.DeepLinkAction$c) action).a();
                    action = ((api.y2.DeepLinkAction$c) action).b();
                    ((api.h2.DnsServerNavigationEvents$a) o1).$init(o2, action);
                    action = api.h2.DnsServerNavigationEvents$a.class;
                    action = api.kotlin.jvm.internal.Reflection.b(action);
                    ((api.m3.Bus$e) o0).a(action, o1);
                    o2 = api.y2.MobileDeepLinkHandler.b(self);
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o5 = "navigate to dns servers";
                    o3 = context;
                    o6 = sourceUri;
                    i7 = flags;
                    ((api.y2.DeepLinkActivityLauncher) o2).a(o3, o4, o5, o6, i7);
                    context = api.y2.DeepLinkHandlingResult$a.a;
                    block = 28; continue;
                case 6:
                    i0 = (action instanceof api.y2.DeepLinkAction$d ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.y2.MobileDeepLinkHandler) self).bus;
                    o1 = api.h2.DnsServerNavigationEvents$b.$allocate();
                    action = bridge.Runtime.cast(action, api.y2.DeepLinkAction$d.class);
                    action = ((api.y2.DeepLinkAction$d) action).a();
                    ((api.h2.DnsServerNavigationEvents$b) o1).$init(action);
                    action = api.h2.DnsServerNavigationEvents$b.class;
                    action = api.kotlin.jvm.internal.Reflection.b(action);
                    ((api.m3.Bus$e) o0).a(action, o1);
                    o2 = api.y2.MobileDeepLinkHandler.b(self);
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o5 = "navigate to dns servers";
                    o3 = context;
                    o6 = sourceUri;
                    i7 = flags;
                    ((api.y2.DeepLinkActivityLauncher) o2).a(o3, o4, o5, o6, i7);
                    context = api.y2.DeepLinkHandlingResult$a.a;
                    block = 28; continue;
                case 8:
                    i0 = (action instanceof api.y2.DeepLinkAction$b ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.y2.MobileDeepLinkHandler) self).bus;
                    o1 = api.X1.FilterNavigationEvents.$allocate();
                    action = bridge.Runtime.cast(action, api.y2.DeepLinkAction$b.class);
                    action = ((api.y2.DeepLinkAction$b) action).a();
                    ((api.X1.FilterNavigationEvents) o1).$init(action);
                    action = api.X1.FilterNavigationEvents.class;
                    action = api.kotlin.jvm.internal.Reflection.b(action);
                    ((api.m3.Bus$e) o0).a(action, o1);
                    o2 = api.y2.MobileDeepLinkHandler.b(self);
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o5 = "navigate to custom filter group";
                    o3 = context;
                    o6 = sourceUri;
                    i7 = flags;
                    ((api.y2.DeepLinkActivityLauncher) o2).a(o3, o4, o5, o6, i7);
                    context = api.y2.DeepLinkHandlingResult$a.a;
                    block = 28; continue;
                case 10:
                    i0 = (action instanceof api.y2.DeepLinkAction$f ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.y2.MobileDeepLinkHandler) self).bus;
                    o1 = api.P1.SettingsNavigationEvents$a.$allocate();
                    action = bridge.Runtime.cast(action, api.y2.DeepLinkAction$f.class);
                    action = ((api.y2.DeepLinkAction$f) action).a();
                    ((api.P1.SettingsNavigationEvents$a) o1).$init(action);
                    action = api.P1.SettingsNavigationEvents$a.class;
                    action = api.kotlin.jvm.internal.Reflection.b(action);
                    ((api.m3.Bus$e) o0).a(action, o1);
                    o2 = api.y2.MobileDeepLinkHandler.b(self);
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o5 = "navigate to apply settings fragment";
                    o3 = context;
                    o6 = sourceUri;
                    i7 = flags;
                    ((api.y2.DeepLinkActivityLauncher) o2).a(o3, o4, o5, o6, i7);
                    context = api.y2.DeepLinkHandlingResult$a.a;
                    block = 28; continue;
                case 12:
                    o0 = api.y2.DeepLinkAction$l.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o4 = "navigate to about license";
                    o1 = api.y2.MobileDeepLinkHandler.b(self);
                    o3 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o2 = context;
                    o5 = sourceUri;
                    i6 = flags;
                    ((api.y2.DeepLinkActivityLauncher) o1).a(o2, o3, o4, o5, i6);
                    context = api.y2.DeepLinkHandlingResult$a.a;
                    block = 28; continue;
                case 14:
                    i0 = (action instanceof api.y2.DeepLinkAction$a ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = ((api.y2.MobileDeepLinkHandler) self).bus;
                    o1 = api.w2.LicenseNavigationEvents$a.$allocate();
                    action = bridge.Runtime.cast(action, api.y2.DeepLinkAction$a.class);
                    action = ((api.y2.DeepLinkAction$a) action).a();
                    ((api.w2.LicenseNavigationEvents$a) o1).$init(action);
                    action = api.w2.LicenseNavigationEvents$a.class;
                    action = api.kotlin.jvm.internal.Reflection.b(action);
                    ((api.m3.Bus$e) o0).a(action, o1);
                    o2 = api.y2.MobileDeepLinkHandler.b(self);
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o5 = "navigate to about license";
                    o3 = context;
                    o6 = sourceUri;
                    i7 = flags;
                    ((api.y2.DeepLinkActivityLauncher) o2).a(o3, o4, o5, o6, i7);
                    context = api.y2.DeepLinkHandlingResult$a.a;
                    block = 28; continue;
                case 16:
                    i0 = (action instanceof api.y2.DeepLinkAction$g ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 17:
                    action = bridge.Runtime.cast(action, api.y2.DeepLinkAction$g.class);
                    o0 = ((api.y2.DeepLinkAction$g) action).a();
                    o1 = api.y2.MobileDeepLinkHandler$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    o2 = api.w2.LicenseNavigationEvents$c.class;
                    if (i0 == i1) { block = 21; continue; }
                case 18:
                    i1 = 2;
                    if (i0 != i1) { block = 20; continue; }
                case 19:
                    o0 = ((api.y2.MobileDeepLinkHandler) self).bus;
                    o1 = api.w2.LicenseNavigationEvents$c.$allocate();
                    action = ((api.y2.DeepLinkAction$g) action).b();
                    ((api.w2.LicenseNavigationEvents$c) o1).$init(action);
                    action = api.kotlin.jvm.internal.Reflection.b(o2);
                    ((api.m3.Bus$e) o0).a(action, o1);
                    o2 = api.y2.MobileDeepLinkHandler.b(self);
                    o4 = api.com.adguard.android.ui.activity.PromoActivity.class;
                    i5 = 0;
                    o5 = null;
                    o3 = context;
                    o6 = sourceUri;
                    i7 = flags;
                    ((api.y2.DeepLinkActivityLauncher) o2).a(o3, o4, o5, o6, i7);
                    context = api.y2.DeepLinkHandlingResult$a.a;
                    block = 28; continue;
                case 20:
                    context = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) context).$init();
                    throw (Throwable) context;
                case 21:
                    o0 = ((api.y2.MobileDeepLinkHandler) self).bus;
                    o1 = api.w2.LicenseNavigationEvents$c.$allocate();
                    action = ((api.y2.DeepLinkAction$g) action).b();
                    ((api.w2.LicenseNavigationEvents$c) o1).$init(action);
                    action = api.kotlin.jvm.internal.Reflection.b(o2);
                    ((api.m3.Bus$e) o0).a(action, o1);
                    o2 = api.y2.MobileDeepLinkHandler.b(self);
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o5 = "navigate to about license";
                    o3 = context;
                    o6 = sourceUri;
                    i7 = flags;
                    ((api.y2.DeepLinkActivityLauncher) o2).a(o3, o4, o5, o6, i7);
                    context = api.y2.DeepLinkHandlingResult$a.a;
                    block = 28; continue;
                case 22:
                    o0 = api.y2.DeepLinkAction$k.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    o4 = "navigate to firewall quick actions";
                    o1 = api.y2.MobileDeepLinkHandler.b(self);
                    o3 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o2 = context;
                    o5 = sourceUri;
                    i6 = flags;
                    ((api.y2.DeepLinkActivityLauncher) o1).a(o2, o3, o4, o5, i6);
                    context = api.y2.DeepLinkHandlingResult$a.a;
                    block = 28; continue;
                case 24:
                    i0 = (action instanceof api.y2.DeepLinkAction$e ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    o0 = ((api.y2.MobileDeepLinkHandler) self).bus;
                    o1 = api.W1.ExtensionNavigationEvents.$allocate();
                    action = bridge.Runtime.cast(action, api.y2.DeepLinkAction$e.class);
                    action = ((api.y2.DeepLinkAction$e) action).a();
                    ((api.W1.ExtensionNavigationEvents) o1).$init(action);
                    action = api.W1.ExtensionNavigationEvents.class;
                    action = api.kotlin.jvm.internal.Reflection.b(action);
                    ((api.m3.Bus$e) o0).a(action, o1);
                    o2 = api.y2.MobileDeepLinkHandler.b(self);
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o5 = "navigate to extensions";
                    o3 = context;
                    o6 = sourceUri;
                    i7 = flags;
                    ((api.y2.DeepLinkActivityLauncher) o2).a(o3, o4, o5, o6, i7);
                    context = api.y2.DeepLinkHandlingResult$a.a;
                    block = 28; continue;
                case 26:
                    i0 = (action instanceof api.y2.DeepLinkAction$h ? 1 : 0);
                    if (i0 == 0) { block = 29; continue; }
                case 27:
                    o0 = ((api.y2.MobileDeepLinkHandler) self).bus;
                    o1 = api.P1.SettingsNavigationEvents$v0.$allocate();
                    action = bridge.Runtime.cast(action, api.y2.DeepLinkAction$h.class);
                    action = ((api.y2.DeepLinkAction$h) action).a();
                    ((api.P1.SettingsNavigationEvents$v0) o1).$init(action);
                    action = api.P1.SettingsNavigationEvents$v0.class;
                    action = api.kotlin.jvm.internal.Reflection.b(action);
                    ((api.m3.Bus$e) o0).a(action, o1);
                    o2 = api.y2.MobileDeepLinkHandler.b(self);
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o5 = "navigate to import settings by link";
                    o3 = context;
                    o6 = sourceUri;
                    i7 = flags;
                    ((api.y2.DeepLinkActivityLauncher) o2).a(o3, o4, o5, o6, i7);
                    context = api.y2.DeepLinkHandlingResult$a.a;
                case 28:
                    return context;
                case 29:
                    context = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) context).$init();
                    throw (Throwable) context;
            }
        }
    }
}
