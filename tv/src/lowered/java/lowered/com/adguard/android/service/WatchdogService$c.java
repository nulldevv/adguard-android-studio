package lowered.com.adguard.android.service;

/** WatchdogService.kt (com.adguard.android.service.WatchdogService$c) */
public final class WatchdogService$c {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [Lcom/adguard/android/service/WatchdogService$c; */
    public static Object[] $VALUES;
    /** Lcom/adguard/android/service/WatchdogService$c; */
    public static Object DoNotRestore;
    /** Lcom/adguard/android/service/WatchdogService$c; */
    public static Object ResetAlarm;
    /** Lcom/adguard/android/service/WatchdogService$c; */
    public static Object RestoreProtection;
    /** Lcom/adguard/android/service/WatchdogService$c; */
    public static Object StopWatch;
    /** Lkotlin/jvm/functions/Function1; */
    public Object loggerAction;

    /** $values()[Lcom/adguard/android/service/WatchdogService$c; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.adguard.android.service.WatchdogService$c.ResetAlarm;
        o1 = api.com.adguard.android.service.WatchdogService$c.StopWatch;
        o2 = api.com.adguard.android.service.WatchdogService$c.RestoreProtection;
        o3 = api.com.adguard.android.service.WatchdogService$c.DoNotRestore;
        o0 = new api.com.adguard.android.service.WatchdogService$c[] {(api.com.adguard.android.service.WatchdogService$c) o0, (api.com.adguard.android.service.WatchdogService$c) o1, (api.com.adguard.android.service.WatchdogService$c) o2, (api.com.adguard.android.service.WatchdogService$c) o3};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.service.WatchdogService$c.$allocate();
        i1 = 0;
        o1 = null;
        o2 = api.com.adguard.android.service.WatchdogService$c$a.e;
        o3 = "ResetAlarm";
        ((api.com.adguard.android.service.WatchdogService$c) o0).$init(o3, i1, o2);
        api.com.adguard.android.service.WatchdogService$c.ResetAlarm = o0;
        o0 = api.com.adguard.android.service.WatchdogService$c.$allocate();
        i1 = 1;
        o2 = api.com.adguard.android.service.WatchdogService$c$b.e;
        o3 = "StopWatch";
        ((api.com.adguard.android.service.WatchdogService$c) o0).$init(o3, i1, o2);
        api.com.adguard.android.service.WatchdogService$c.StopWatch = o0;
        o0 = api.com.adguard.android.service.WatchdogService$c.$allocate();
        i1 = 2;
        o2 = api.com.adguard.android.service.WatchdogService$c$c.e;
        o3 = "RestoreProtection";
        ((api.com.adguard.android.service.WatchdogService$c) o0).$init(o3, i1, o2);
        api.com.adguard.android.service.WatchdogService$c.RestoreProtection = o0;
        o0 = api.com.adguard.android.service.WatchdogService$c.$allocate();
        i1 = 3;
        o2 = api.com.adguard.android.service.WatchdogService$c$d.e;
        o3 = "DoNotRestore";
        ((api.com.adguard.android.service.WatchdogService$c) o0).$init(o3, i1, o2);
        api.com.adguard.android.service.WatchdogService$c.DoNotRestore = o0;
        o0 = api.com.adguard.android.service.WatchdogService$c.$values();
        api.com.adguard.android.service.WatchdogService$c.$VALUES = o0;
        o0 = api.u6.EnumEntries$b.a(o0);
        api.com.adguard.android.service.WatchdogService$c.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.adguard.android.service.WatchdogService$c) self).loggerAction = arg3;
        return;
    }

    /** getEntries()Lu6/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.service.WatchdogService$c.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lcom/adguard/android/service/WatchdogService$c; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.service.WatchdogService$c.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.service.WatchdogService$c.class);
        return arg1;
    }

    /** values()[Lcom/adguard/android/service/WatchdogService$c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.service.WatchdogService$c.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.service.WatchdogService$c[].class);
        return o0;
    }

    /** getLoggerAction()Lkotlin/jvm/functions/Function1; */
    public static Object getLoggerAction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.WatchdogService$c) self).loggerAction;
        return o0;
    }
}
