package lowered.k;

/** AutomationManagerImpl.kt (k.c) */
public final class AutomationManagerImpl {
    /** Lk/c$b; */
    public static Object i;
    /** LF2/n; */
    public static Object j;
    /** Landroid/content/Context; */
    public Object context;
    /** LB0/c; */
    public Object notificationManager;
    /** Lt1/a; */
    public Object storage;
    /** Lk/c$a; */
    public Object assistant;
    /** Lp2/K; */
    public Object singleThread;
    /** Ljava/util/HashMap; */
    public Object automatableModules;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k.AutomationManagerImpl$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k.AutomationManagerImpl$b) o0).$init(o1);
        api.k.AutomationManagerImpl.i = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.k.AutomationManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.k.AutomationManagerImpl.j = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LB0/c;Lt1/a;Lp2/M;)V */
    public static void initialize(Object self, Object context, Object notificationManager, Object storage, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "notificationManager";
        api.kotlin.jvm.internal.Intrinsics.f(notificationManager, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.f(storage, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.k.AutomationManagerImpl) self).context = context;
        ((api.k.AutomationManagerImpl) self).notificationManager = notificationManager;
        ((api.k.AutomationManagerImpl) self).storage = storage;
        context = api.k.AutomationManagerImpl$a.$allocate();
        ((api.k.AutomationManagerImpl$a) context).$init();
        ((api.k.AutomationManagerImpl) self).assistant = context;
        context = "automation-manager";
        context = ((api.p2.Threading) threading).b(context);
        ((api.k.AutomationManagerImpl) self).singleThread = context;
        context = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) context).$init();
        ((api.k.AutomationManagerImpl) self).automatableModules = context;
        return;
    }

    /** O0(Lk/c;)Landroid/content/Context; */
    public static Object O0(Object arg1) throws Throwable {
        arg1 = ((api.k.AutomationManagerImpl) arg1).context;
        return arg1;
    }

    /** R1()LF2/n; */
    public static Object R1() throws Throwable {
        Object o0 = null;
        o0 = api.k.AutomationManagerImpl.j;
        return o0;
    }

    /** S1(Lk/c;)LB0/c; */
    public static Object S1(Object arg1) throws Throwable {
        arg1 = ((api.k.AutomationManagerImpl) arg1).notificationManager;
        return arg1;
    }

    /** z0(Lk/c;)Ljava/util/HashMap; */
    public static Object z0(Object arg1) throws Throwable {
        arg1 = ((api.k.AutomationManagerImpl) arg1).automatableModules;
        return arg1;
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.AutomationManagerImpl) self).T1();
        return o0;
    }

    /** T0(Ljava/lang/String;Lk/a;)V */
    public static void T0(Object self, Object action, Object moduleAction) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "action";
        api.kotlin.jvm.internal.Intrinsics.f(action, o0);
        o0 = "moduleAction";
        api.kotlin.jvm.internal.Intrinsics.f(moduleAction, o0);
        o0 = ((api.k.AutomationManagerImpl) self).singleThread;
        o1 = api.k.AutomationManagerImpl$d.$allocate();
        ((api.k.AutomationManagerImpl$d) o1).$init(self, action, moduleAction);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** T1()LN/a; */
    public static Object T1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.N.AutomationSettingsImpExData.$allocate();
        i1 = ((api.k.AutomationManagerImpl) self).getAutomationEnabled();
        o1 = api.java.lang.Boolean.valueOf(i1);
        o2 = ((api.k.AutomationManagerImpl) self).getAutomationPinCode();
        ((api.N.AutomationSettingsImpExData) o0).$init(o1, o2);
        return o0;
    }

    /** U1()Z */
    public static int getAutomationEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k.AutomationManagerImpl) self).storage;
                    o0 = ((api.t1.AutomationSettingsStorage) o0).c();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.k.AutomationManagerImpl) self).assistant;
                    i0 = ((api.k.AutomationManagerImpl$a) o0).getDefaultAutomationEnabled();
                case 3:
                    return i0;
            }
        }
    }

    /** V1()Ljava/lang/String; */
    public static Object getAutomationPinCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k.AutomationManagerImpl) self).storage;
                    o0 = ((api.t1.AutomationSettingsStorage) o0).b();
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.k.AutomationManagerImpl) self).assistant;
                    o0 = ((api.k.AutomationManagerImpl$a) o0).getDefaultAutomationPinCode();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 4; continue;
                case 3:
                    o0 = api.d2.RandomTextUtils.a;
                    o0 = ((api.d2.RandomTextUtils) o0).a();
                    o1 = ((api.k.AutomationManagerImpl) self).storage;
                    ((api.t1.AutomationSettingsStorage) o1).a(o0);
                case 4:
                    return o0;
            }
        }
    }

    /** X0(Ljava/lang/String;Ljava/lang/String;ZLl/b;)V */
    public static void X0(Object self, Object action, Object password, int quiet, Object suitableOptions) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i4 = 0;
        o0 = "action";
        api.kotlin.jvm.internal.Intrinsics.f(action, o0);
        o0 = "password";
        api.kotlin.jvm.internal.Intrinsics.f(password, o0);
        o0 = ((api.k.AutomationManagerImpl) self).singleThread;
        o7 = api.k.AutomationManagerImpl$c.$allocate();
        o1 = o7;
        o2 = self;
        o3 = password;
        i4 = quiet;
        o5 = action;
        o6 = suitableOptions;
        ((api.k.AutomationManagerImpl$c) o1).$init(o2, o3, i4, o5, o6);
        ((api.p2.WorkExecutor$O) o0).a(o7);
        return;
    }
}
