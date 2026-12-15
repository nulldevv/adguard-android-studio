package lowered.m;

/** AutomationManagerImpl.kt (m.c) */
public final class AutomationManagerImpl {
    /** Lm/c$b; */
    public static Object i;
    /** LC3/n; */
    public static Object j;
    /** Landroid/content/Context; */
    public Object context;
    /** LG0/c; */
    public Object notificationManager;
    /** LE1/a; */
    public Object storage;
    /** Lm/c$a; */
    public Object assistant;
    /** Lm3/L; */
    public Object singleThread;
    /** Ljava/util/HashMap; */
    public Object automatableModules;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.m.AutomationManagerImpl$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m.AutomationManagerImpl$b) o0).$init(o1);
        api.m.AutomationManagerImpl.i = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.m.AutomationManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.m.AutomationManagerImpl.j = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LG0/c;LE1/a;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object notificationManager, Object storage, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "notificationManager";
        api.kotlin.jvm.internal.Intrinsics.g(notificationManager, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.m.AutomationManagerImpl) self).context = context;
        ((api.m.AutomationManagerImpl) self).notificationManager = notificationManager;
        ((api.m.AutomationManagerImpl) self).storage = storage;
        context = api.m.AutomationManagerImpl$a.$allocate();
        ((api.m.AutomationManagerImpl$a) context).$init();
        ((api.m.AutomationManagerImpl) self).assistant = context;
        context = "automation-manager";
        context = ((api.m3.Threading) threading).b(context);
        ((api.m.AutomationManagerImpl) self).singleThread = context;
        context = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) context).$init();
        ((api.m.AutomationManagerImpl) self).automatableModules = context;
        return;
    }

    /** D(Lm/c;)Landroid/content/Context; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.m.AutomationManagerImpl) arg1).context;
        return arg1;
    }

    /** R0()LC3/n; */
    public static Object R0() throws Throwable {
        Object o0 = null;
        o0 = api.m.AutomationManagerImpl.j;
        return o0;
    }

    /** U0(Lm/c;)LG0/c; */
    public static Object U0(Object arg1) throws Throwable {
        arg1 = ((api.m.AutomationManagerImpl) arg1).notificationManager;
        return arg1;
    }

    /** z(Lm/c;)Ljava/util/HashMap; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.m.AutomationManagerImpl) arg1).automatableModules;
        return arg1;
    }

    /** F9()V */
    public static void F9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.m.AutomationManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.AutomationSettingsStorage) o0).O2(o1);
        return;
    }

    /** G8(Z)V */
    public static void setAutomationEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.m.AutomationManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.AutomationSettingsStorage) o0).O2(oA1);
        return;
    }

    /** J()Ljava/lang/String; */
    public static Object getAutomationPinCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m.AutomationManagerImpl) self).storage;
                    o0 = ((api.E1.AutomationSettingsStorage) o0).J();
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.m.AutomationManagerImpl) self).assistant;
                    o0 = ((api.m.AutomationManagerImpl$a) o0).getDefaultAutomationPinCode();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 4; continue;
                case 3:
                    o0 = api.Y2.RandomTextUtils.a;
                    o0 = ((api.Y2.RandomTextUtils) o0).a();
                    o1 = ((api.m.AutomationManagerImpl) self).storage;
                    ((api.E1.AutomationSettingsStorage) o1).w(o0);
                case 4:
                    return o0;
            }
        }
    }

    /** K1(LR/a;)V */
    public static void K1(Object self, Object params) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.Intrinsics.g(params, o0);
                    o0 = ((api.R.AutomationSettingsImpExData) params).b();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.m.AutomationManagerImpl) self).getAutomationEnabled();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.m.AutomationManagerImpl) self).setAutomationEnabled(i0);
                case 3:
                    params = ((api.R.AutomationSettingsImpExData) params).c();
                    if (params == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.m.AutomationManagerImpl) self).getAutomationPinCode();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, params);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.m.AutomationManagerImpl) self).setAutomationPinCode(params);
                case 6:
                    return;
            }
        }
    }

    /** K9(Ljava/lang/String;Lm/a;)V */
    public static void K9(Object self, Object action, Object moduleAction) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "action";
        api.kotlin.jvm.internal.Intrinsics.g(action, o0);
        o0 = "moduleAction";
        api.kotlin.jvm.internal.Intrinsics.g(moduleAction, o0);
        o0 = ((api.m.AutomationManagerImpl) self).singleThread;
        o1 = api.m.AutomationManagerImpl$d.$allocate();
        ((api.m.AutomationManagerImpl$d) o1).$init(self, action, moduleAction);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** N2()Z */
    public static int getAutomationEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m.AutomationManagerImpl) self).storage;
                    o0 = ((api.E1.AutomationSettingsStorage) o0).N2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.m.AutomationManagerImpl) self).assistant;
                    i0 = ((api.m.AutomationManagerImpl$a) o0).getDefaultAutomationEnabled();
                case 3:
                    return i0;
            }
        }
    }

    /** Z3(Ljava/lang/String;Ljava/lang/String;ZLn/b;)V */
    public static void Z3(Object self, Object action, Object password, int quiet, Object suitableOptions) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i4 = 0;
        o0 = "action";
        api.kotlin.jvm.internal.Intrinsics.g(action, o0);
        o0 = "password";
        api.kotlin.jvm.internal.Intrinsics.g(password, o0);
        o0 = ((api.m.AutomationManagerImpl) self).singleThread;
        o7 = api.m.AutomationManagerImpl$c.$allocate();
        o1 = o7;
        o2 = self;
        o3 = password;
        i4 = quiet;
        o5 = action;
        o6 = suitableOptions;
        ((api.m.AutomationManagerImpl$c) o1).$init(o2, o3, i4, o5, o6);
        ((api.m3.WorkExecutor$P) o0).d(o7);
        return;
    }

    /** b9()V */
    public static void b9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.m.AutomationManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.AutomationSettingsStorage) o0).w(o1);
        return;
    }

    /** c2()LR/a; */
    public static Object c2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.R.AutomationSettingsImpExData.$allocate();
        i1 = ((api.m.AutomationManagerImpl) self).getAutomationEnabled();
        o1 = api.java.lang.Boolean.valueOf(i1);
        o2 = ((api.m.AutomationManagerImpl) self).getAutomationPinCode();
        ((api.R.AutomationSettingsImpExData) o0).$init(o1, o2);
        return o0;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.R.AutomationSettingsImpExData.class);
        ((api.m.AutomationManagerImpl) self).K1(arg1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m.AutomationManagerImpl) self).c2();
        return o0;
    }

    /** w(Ljava/lang/String;)V */
    public static void setAutomationPinCode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.m.AutomationManagerImpl) self).storage;
        ((api.E1.AutomationSettingsStorage) o0).w(arg1);
        return;
    }
}
