package lowered.com.adguard.kit.integration;

/** MegazordConnection.kt (com.adguard.kit.integration.b) */
public final class MegazordConnection {
    /** Lcom/adguard/kit/integration/b$b; */
    public static Object i;
    /** LF2/a; */
    public static Object j;
    /** Landroid/content/Context; */
    public Object context;
    /** Lp2/e; */
    public Object bus;
    /** LB6/a; */
    public Object createListener;
    /** Lp2/K; */
    public Object singleThreadToProvide;
    /** Lp2/K; */
    public Object singleThreadToConfigure;
    /** Lp2/O; */
    public Object background;
    /** Lcom/adguard/kit/integration/Megazord; */
    public Object megazord;
    /** Lcom/adguard/kit/integration/c; */
    public Object listener;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.kit.integration.MegazordConnection$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.kit.integration.MegazordConnection$b) o0).$init(o1);
        api.com.adguard.kit.integration.MegazordConnection.i = o0;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.com.adguard.kit.integration.MegazordConnection.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.kit.integration.MegazordConnection.j = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lp2/e;LB6/a;Lp2/K;Lp2/K;Lp2/O;)V */
    public static void initialize(Object self, Object context, Object bus, Object createListener, Object singleThreadToProvide, Object singleThreadToConfigure, Object background) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.kit.integration.MegazordConnection) self).context = context;
        ((api.com.adguard.kit.integration.MegazordConnection) self).bus = bus;
        ((api.com.adguard.kit.integration.MegazordConnection) self).createListener = createListener;
        ((api.com.adguard.kit.integration.MegazordConnection) self).singleThreadToProvide = singleThreadToProvide;
        ((api.com.adguard.kit.integration.MegazordConnection) self).singleThreadToConfigure = singleThreadToConfigure;
        ((api.com.adguard.kit.integration.MegazordConnection) self).background = background;
        return;
    }

    /** <init>(Landroid/content/Context;Lp2/e;LB6/a;Lp2/M;)V */
    public static void initialize$2(Object self, Object context, Object bus, Object createListener, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "createListener";
        api.kotlin.jvm.internal.Intrinsics.f(createListener, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = "megazord-connection-provide";
        o5 = ((api.p2.Threading) threading).b(o0);
        o0 = "megazord-connection-configure";
        o6 = ((api.p2.Threading) threading).b(o0);
        o7 = ((api.p2.Threading) threading).getBackground();
        o1 = self;
        o2 = context;
        o3 = bus;
        o4 = createListener;
        ((api.com.adguard.kit.integration.MegazordConnection) o1).$init(o2, o3, o4, o5, o6, o7);
        return;
    }

    /** a(Lcom/adguard/kit/integration/b;)Ljava/lang/Boolean; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.kit.integration.MegazordConnection) arg1).k();
        return arg1;
    }

    /** b(Lcom/adguard/kit/integration/b;)Lp2/O; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.kit.integration.MegazordConnection) arg1).background;
        return arg1;
    }

    /** c(Lcom/adguard/kit/integration/b;)Lp2/e; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.kit.integration.MegazordConnection) arg1).bus;
        return arg1;
    }

    /** d(Lcom/adguard/kit/integration/b;)LB6/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.kit.integration.MegazordConnection) arg1).createListener;
        return arg1;
    }

    /** e()LF2/a; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.kit.integration.MegazordConnection.j;
        return o0;
    }

    /** f(Lcom/adguard/kit/integration/b;)Lcom/adguard/kit/integration/c; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.kit.integration.MegazordConnection) arg1).listener;
        return arg1;
    }

    /** g(Lcom/adguard/kit/integration/b;)Lcom/adguard/kit/integration/Megazord; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.kit.integration.MegazordConnection) arg1).megazord;
        return arg1;
    }

    /** h(Lcom/adguard/kit/integration/b;)Lcom/adguard/kit/integration/Megazord; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.kit.integration.MegazordConnection) arg1).l();
        return arg1;
    }

    /** i(Lcom/adguard/kit/integration/b;Lcom/adguard/kit/integration/c;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.kit.integration.MegazordConnection) arg1).listener = arg2;
        return;
    }

    /** j(Lcom/adguard/kit/integration/b;Lcom/adguard/kit/integration/Megazord;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.kit.integration.MegazordConnection) arg1).megazord = arg2;
        return;
    }

    /** k()Ljava/lang/Boolean; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.kit.integration.MegazordConnection.j;
                case 1:
                    try {
                        o1 = api.android.content.Intent.$allocate();
                        o2 = api.com.adguard.kit.integration.Megazord.class;
                        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                        o2 = ((api.kotlin.reflect.KClass) o2).getQualifiedName();
                        ((api.android.content.Intent) o1).$init(o2);
                        o2 = api.android.content.ComponentName.$allocate();
                        o3 = "com.adguard.vpn";
                        o4 = "com.adguard.vpn.service.megazord.MegazordService";
                        ((api.android.content.ComponentName) o2).$init$3(o3, o4);
                        o1 = ((api.android.content.Intent) o1).setComponent(o2);
                        o2 = "setComponent(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                        o2 = ((api.com.adguard.kit.integration.MegazordConnection) self).context;
                        i3 = 1;
                        i1 = ((api.android.content.Context) o2).bindService(o1, self, i3);
                        o0 = api.java.lang.Boolean.valueOf(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = "The error occurred while binding a connection to Megazord";
                    ((api.F2.Logger) o0).error(o2, o1);
                    i0 = 0;
                    o0 = null;
                case 4:
                    return o0;
            }
        }
    }

    /** l()Lcom/adguard/kit/integration/Megazord; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.kit.integration.MegazordConnection.j;
        o1 = "Request \'provide actual megazord synchronously\' received";
        ((api.F2.AsyncLoggerDecorator) o0).info(o1);
        o0 = ((api.com.adguard.kit.integration.MegazordConnection) self).singleThreadToConfigure;
        o1 = api.com.adguard.kit.integration.MegazordConnection$f.$allocate();
        ((api.com.adguard.kit.integration.MegazordConnection$f) o1).$init(self);
        o0 = api.p2.KitReportingExecution.a(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.y4.OptionalHolder.class);
        o0 = ((api.y4.OptionalHolder) o0).a();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.kit.integration.Megazord.class);
        return o0;
    }

    /** m()Lcom/adguard/kit/integration/Megazord; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.kit.integration.MegazordConnection.j;
        o1 = "Request \'provide Megazord synchronously\' received";
        ((api.F2.AsyncLoggerDecorator) o0).info(o1);
        o0 = ((api.com.adguard.kit.integration.MegazordConnection) self).singleThreadToProvide;
        o1 = api.com.adguard.kit.integration.MegazordConnection$g.$allocate();
        ((api.com.adguard.kit.integration.MegazordConnection$g) o1).$init(self);
        o0 = api.p2.KitReportingExecution.a(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.y4.OptionalHolder.class);
        o0 = ((api.y4.OptionalHolder) o0).a();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.kit.integration.Megazord.class);
        return o0;
    }

    /** onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V */
    public static void onServiceConnected(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.kit.integration.MegazordConnection.j;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Request \'react to service connected\' received, name: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = "; service is null: ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append$3(i1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.AsyncLoggerDecorator) o0).info(arg1);
                    arg1 = ((api.com.adguard.kit.integration.MegazordConnection) self).singleThreadToConfigure;
                    o0 = api.com.adguard.kit.integration.MegazordConnection$d.$allocate();
                    ((api.com.adguard.kit.integration.MegazordConnection$d) o0).$init(arg2, self);
                    ((api.p2.WorkExecutor$O) arg1).a(o0);
                    return;
            }
        }
    }

    /** onServiceDisconnected(Landroid/content/ComponentName;)V */
    public static void onServiceDisconnected(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.adguard.kit.integration.MegazordConnection.j;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Request \'react to service disconnected\' received, name: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.F2.AsyncLoggerDecorator) o0).info(arg1);
        arg1 = ((api.com.adguard.kit.integration.MegazordConnection) self).singleThreadToConfigure;
        o0 = api.com.adguard.kit.integration.MegazordConnection$e.$allocate();
        ((api.com.adguard.kit.integration.MegazordConnection$e) o0).$init(self);
        ((api.p2.WorkExecutor$O) arg1).a(o0);
        return;
    }
}
