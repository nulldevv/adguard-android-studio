package lowered.V2;

/** V2.a */
public abstract class a {
    /** LF2/a; */
    public Object e;

    /** c(Z)V */
    public abstract void c(boolean arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        ((api.android.net.VpnService) self).$init();
        o0 = api.F2.a.$allocate();
        o1 = api.F2.q.a;
        o2 = api.V2.a.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o1 = ((api.F2.q) o1).b(o2);
        ((api.F2.a) o0).$init(o1);
        ((api.V2.a) self).e = o0;
        return;
    }

    /** b(Landroid/content/Intent;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.V2.a) self).e;
                    o0 = "Received a null intent, doing nothing";
                    ((api.F2.a) arg1).warn(o0);
                    ((api.android.app.Service) self).stopSelf();
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "newConfig";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.V2.a) self).e;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "On configuration changed to ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(arg1);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.F2.a) o0).debug(o1);
        ((api.android.app.Service) self).$parent$onConfigurationChanged(arg1);
        return;
    }

    /** onCreate()V */
    public static void onCreate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.V2.a) self).e;
        o1 = "Creating the VpnService instance";
        ((api.F2.a) o0).info(o1);
        ((api.android.app.Service) self).$parent$onCreate();
        return;
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.V2.a) self).e;
        o1 = "The VPN service was destroyed";
        ((api.F2.a) o0).info(o1);
        i0 = 1;
        ((api.V2.a) self).c(i0);
        ((api.android.app.Service) self).$parent$onDestroy();
        o0 = ((api.V2.a) self).e;
        o1 = "Finished destroying the VPN service";
        ((api.F2.a) o0).info(o1);
        return;
    }

    /** onRebind(Landroid/content/Intent;)V */
    public static void onRebind(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.V2.a) self).e;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "On rebind to ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(arg1);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.F2.a) o0).debug(o1);
        ((api.android.app.Service) self).$parent$onRebind(arg1);
        return;
    }

    /** onRevoke()V */
    public static void onRevoke(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.V2.a) self).e;
        o1 = "Revoking the VPN service";
        ((api.F2.a) o0).info(o1);
        i0 = 1;
        ((api.V2.a) self).c(i0);
        ((api.android.net.VpnService) self).$parent$onRevoke();
        o0 = ((api.V2.a) self).e;
        o1 = "Finished revoking the VPN service";
        ((api.F2.a) o0).info(o1);
        return;
    }

    /** onTrimMemory(I)V */
    public static void onTrimMemory(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.V2.a) self).e;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "On trim memory to ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.F2.a) o0).debug(o1);
        ((api.android.app.Service) self).$parent$onTrimMemory(arg1);
        return;
    }

    /** onUnbind(Landroid/content/Intent;)Z */
    public static int onUnbind(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        o0 = ((api.V2.a) self).e;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "On unbind from ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(arg1);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.F2.a) o0).debug(o1);
        iA1 = ((api.android.app.Service) self).$parent$onUnbind(arg1);
        return iA1;
    }
}
