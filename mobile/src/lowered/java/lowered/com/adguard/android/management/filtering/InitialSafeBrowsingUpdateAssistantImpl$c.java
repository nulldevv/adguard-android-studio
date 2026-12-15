package lowered.com.adguard.android.management.filtering;

/** InitialSafeBrowsingUpdateAssistantImpl.kt (com.adguard.android.management.filtering.c$c) */
public final class InitialSafeBrowsingUpdateAssistantImpl$c {
    /** LF3/g; */
    public Object e;
    /** Lcom/adguard/android/management/filtering/c; */
    public Object i;

    /** <init>(LF3/g;Lcom/adguard/android/management/filtering/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl$c) self).e = arg1;
        ((api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl$c) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl.b();
                    o1 = ((api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl$c) self).e;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Internet state changed to ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ", let\'s check if SafeBrowsing DB should be updated on application start up";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).debug(o1);
                    o0 = ((api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl$c) self).e;
                    o0 = ((api.F3.ConnectivityStateChanged) o0).a();
                    o0 = ((api.F3.ConnectivityState$f) o0).a();
                    o1 = api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl$c$b.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 10; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i2) { block = 10; continue; }
                case 2:
                    i3 = 3;
                    if (i0 == i3) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    o0 = ((api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl$c) self).i;
                    o0 = api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl.c(o0);
                    i0 = ((api.a1.SettingsManager) o0).getAutoUpdateEnabled();
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl$c) self).i;
                    o1 = api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl.b();
                    o5 = "Cannot perform SafeBrowsing BD update since auto-update is disabled";
                    ((api.C3.Logger) o1).debug(o5);
                    o1 = api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl.a(o0);
                    o0 = api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl.d(o0);
                    api.m3.Bus$a.c(o1, o0, i4, i2, o3);
                    return;
                case 6:
                    o0 = ((api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl$c) self).i;
                    o0 = api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl.e(o0);
                    o5 = "safebrowsing";
                    i0 = ((api.M3.UpdateManager) o0).a(o5);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl$c) self).i;
                    o1 = api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl.b();
                    o5 = "Cannot perform SafeBrowsing BD update since no UpdatableModules registered for \'safebrowsing\' id";
                    ((api.C3.Logger) o1).debug(o5);
                    o1 = api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl.a(o0);
                    o0 = api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl.d(o0);
                    api.m3.Bus$a.c(o1, o0, i4, i2, o3);
                    return;
                case 8:
                    o0 = api.java.util.concurrent.CountDownLatch.$allocate();
                    ((api.java.util.concurrent.CountDownLatch) o0).$init(i1);
                    o1 = ((api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl$c) self).i;
                    o1 = api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl.e(o1);
                    o2 = api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl$c$a.$allocate();
                    o3 = ((api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl$c) self).i;
                    ((api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl$c$a) o2).$init(o3, o0);
                    ((api.M3.UpdateManager) o1).c(o5, o2);
                    ((api.java.util.concurrent.CountDownLatch) o0).await();
                case 9:
                    return;
                case 10:
                    o0 = ((api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl$c) self).e;
                    o1 = api.com.adguard.android.management.filtering.InitialSafeBrowsingUpdateAssistantImpl.b();
                    o0 = ((api.F3.ConnectivityStateChanged) o0).a();
                    o0 = ((api.F3.ConnectivityState$f) o0).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot perform SafeBrowsing BD update with connectivity state \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = "\'";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o1).debug(o0);
                    return;
            }
        }
    }
}
