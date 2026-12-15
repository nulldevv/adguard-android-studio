package lowered.o2;

/** ProxySettingActions.kt (o2.f0) */
public final class ProxySettingActions$f0 {
    /** Lo2/f0; */
    public static Object a;
    /** Le7/g; */
    public static Object outboundProxyManager;
    /** Le7/g; */
    public static Object bus;
    /** Le7/g; */
    public static Object threading;
    /** Ljava/lang/ref/WeakReference; */
    public static Object pendingStarter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.o2.ProxySettingActions$f0.$allocate();
        ((api.o2.ProxySettingActions$f0) o0).$init();
        api.o2.ProxySettingActions$f0.a = o0;
        o0 = api.v3.d.a;
        o0 = api.o2.f0$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o2.f0$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        api.o2.ProxySettingActions$f0.outboundProxyManager = o0;
        o0 = api.o2.f0$f.$allocate();
        ((api.o2.f0$f) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        api.o2.ProxySettingActions$f0.bus = o0;
        o0 = api.o2.f0$g.$allocate();
        ((api.o2.f0$g) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        api.o2.ProxySettingActions$f0.threading = o0;
        o0 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) o0).$init(o1);
        api.o2.ProxySettingActions$f0.pendingStarter = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lo2/f0;)Lm3/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.o2.ProxySettingActions$f0) arg1).getBus();
        return arg1;
    }

    /** b(Lo2/f0;)LI0/d; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.o2.ProxySettingActions$f0) arg1).getOutboundProxyManager();
        return arg1;
    }

    /** c(Lo2/f0;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.o2.ProxySettingActions$f0) arg1).l(arg2);
        return;
    }

    /** d(Lo2/f0;Lo2/z0;LI0/b$b;)V */
    public static void d(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.o2.ProxySettingActions$f0) arg1).m(arg2, arg3);
        return;
    }

    /** e(Ljava/lang/ref/WeakReference;)V */
    public static void e(Object arg1) throws Throwable {
        api.o2.ProxySettingActions$f0.pendingStarter = arg1;
        return;
    }

    /** f(Lo2/f0;Lo2/z0;I)V */
    public static void f(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.o2.ProxySettingActions$f0) arg1).p(arg2, arg3);
        return;
    }

    /** g()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.ProxySettingActions$f0.bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** h()LI0/d; */
    public static Object getOutboundProxyManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.ProxySettingActions$f0.outboundProxyManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I0.OutboundProxyManager.class);
        return o0;
    }

    /** i()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.ProxySettingActions$f0.threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** j(Lo2/z0;Landroid/view/View;)V */
    public static void j(Object self, Object host, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    api.kotlin.jvm.internal.Intrinsics.g(host, o0);
                    o0 = ((api.o2.SettingHost) host).k();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.o2.SettingHost) host).a();
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    o1 = ((api.p2.SettingFlows) o1).a();
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o2 = api.o2.SettingKey$d.$allocate();
                    o3 = api.o2.StaticSettingId.ProxyIntegrateWithTor;
                    ((api.o2.SettingKey$d) o2).$init(o3);
                    ((api.o2.ActionRowProgress) o1).e(o2, sourceView);
                case 5:
                    sourceView = ((api.o2.ProxySettingActions$f0) self).getThreading();
                    sourceView = ((api.m3.Threading) sourceView).getBackground();
                    o1 = api.o2.ProxySettingActions$a.$allocate();
                    ((api.o2.ProxySettingActions$a) o1).$init(sourceView, o0, host);
                    ((api.m3.WorkExecutor$P) sourceView).d(o1);
                    return;
            }
        }
    }

    /** k(Lo2/z0;ZLandroid/view/View;)V */
    public static void k(Object self, Object host, int orbotInstalled, Object sourceView) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    api.kotlin.jvm.internal.Intrinsics.g(host, o0);
                    if (orbotInstalled == 0) { block = 2; continue; }
                case 1:
                    ((api.o2.ProxySettingActions$f0) self).j(host, sourceView);
                    block = 3; continue;
                case 2:
                    ((api.o2.ProxySettingActions$f0) self).n(host, sourceView);
                case 3:
                    return;
            }
        }
    }

    /** l(Landroid/view/View;)V */
    public static void l(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.android.view.View) view).getContext();
                        o0 = ((api.android.content.Context) o0).getPackageManager();
                        o1 = "org.torproject.android";
                        o0 = ((api.android.content.pm.PackageManager) o0).getLaunchIntentForPackage(o1);
                        if (o0 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        view = ((api.android.view.View) view).getContext();
                        ((api.android.content.Context) view).startActivity(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    view = caughtError;
                    o0 = api.o2.ProxySettingActions$h0.a();
                    o1 = "Failed to redirect user to Orbot application";
                    ((api.C3.AsyncLoggerDecorator) o0).error(o1, view);
                case 4:
                    return;
            }
        }
    }

    /** m(Lo2/z0;LI0/b$b;)V */
    public static void m(Object self, Object host, Object settings) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.OrbotSupporter$b) settings).c();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.I0.OrbotSupporter$b) settings).b();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    settings = ((api.I0.OrbotSupporter$b) settings).d();
                    if (settings == null) { block = 6; continue; }
                case 5:
                    iA2 = ((api.java.lang.Integer) settings).intValue();
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$d) o2).$init(o0, o1, iA2);
                    settings = api.o2.SettingRoute.$allocate();
                    i0 = api.e.f.D4;
                    o1 = api.o2.ProxySettingActions$b.$allocate();
                    ((api.o2.ProxySettingActions$b) o1).$init(o2);
                    ((api.o2.SettingRoute) settings).$init(i0, o1);
                    ((api.o2.SettingHost) host).f(settings);
                case 6:
                    return;
            }
        }
    }

    /** n(Lo2/z0;Landroid/view/View;)V */
    public static void n(Object self, Object host, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.SettingHost) host).k();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.o2.SettingHost) host).i();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    if (sourceView != null) { block = 6; continue; }
                case 5:
                    o3 = o1;
                    block = 7; continue;
                case 6:
                    o3 = sourceView;
                case 7:
                    o4 = api.o2.ProxySettingActions$c.$allocate();
                    ((api.o2.ProxySettingActions$c) o4).$init(host, o1);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Propose Orbot installation";
                    i2 = 0;
                    o2 = null;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** o(Lo2/z0;Z)V */
    public static void o(Object self, Object host, int orbotInstalled) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    api.kotlin.jvm.internal.Intrinsics.g(host, o0);
                    o0 = api.o2.ProxySettingActions$f0.pendingStarter;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    if (o0 == host) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.o2.ProxySettingActions$f0.pendingStarter;
                    ((api.java.lang.ref.Reference) o0).clear();
                    if (orbotInstalled != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    orbotInstalled = 0;
                    oA2 = null;
                    ((api.o2.ProxySettingActions$f0) self).j(host, oA2);
                    return;
            }
        }
    }

    /** p(Lo2/z0;I)V */
    public static void p(Object self, Object host, int messageRes) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    host = ((api.o2.SettingHost) host).i();
                    if (host != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o0).$init(host);
                    oA2 = ((api.a5.AbstractSnackBuilder) o0).r(messageRes);
                    oA2 = bridge.Runtime.cast(oA2, api.a5.Snack$h.class);
                    i0 = api.e.l.Yq;
                    o1 = api.o2.ProxySettingActions$d.$allocate();
                    ((api.o2.ProxySettingActions$d) o1).$init(host);
                    host = ((api.a5.DefaultSnackBuilder) oA2).D(i0, o1);
                    host = bridge.Runtime.cast(host, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) host).y();
                    return;
            }
        }
    }
}
