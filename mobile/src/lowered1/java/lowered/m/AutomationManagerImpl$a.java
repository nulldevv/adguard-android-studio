package lowered.m;

/** AutomationManagerImpl.kt (m.c$a) */
public final class AutomationManagerImpl$a {
    public boolean defaultAutomationEnabled;
    /** Ljava/lang/Void; */
    public Object defaultAutomationPinCode;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Z */
    public static int getDefaultAutomationEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.m.AutomationManagerImpl$a) self).defaultAutomationEnabled;
        return i0;
    }

    /** b()Ljava/lang/Void; */
    public static Object getDefaultAutomationPinCode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m.AutomationManagerImpl$a) self).defaultAutomationPinCode;
        return o0;
    }
}
