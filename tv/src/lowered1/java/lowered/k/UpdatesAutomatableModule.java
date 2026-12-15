package lowered.k;

/** UpdatesAutomatableModule.kt (k.d) */
public final class UpdatesAutomatableModule {
    /** Landroid/content/Context; */
    public Object context;
    /** Le1/d; */
    public Object updateManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Lk/b; */
    public Object automationManager;
    /** Lw/b; */
    public Object dnsFilteringManager;
    /** LA/f; */
    public Object extensionsManager;

    /** <init>(Landroid/content/Context;Le1/d;Lcom/adguard/android/management/filtering/a;Lk/b;Lw/b;LA/f;)V */
    public static void initialize(Object self, Object context, Object updateManager, Object filteringManager, Object automationManager, Object dnsFilteringManager, Object extensionsManager) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "updateManager";
        api.kotlin.jvm.internal.Intrinsics.f(updateManager, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.f(filteringManager, o0);
        o0 = "automationManager";
        api.kotlin.jvm.internal.Intrinsics.f(automationManager, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.f(dnsFilteringManager, o0);
        o0 = "extensionsManager";
        api.kotlin.jvm.internal.Intrinsics.f(extensionsManager, o0);
        ((api.java.lang.Object) self).$init();
        ((api.k.UpdatesAutomatableModule) self).context = context;
        ((api.k.UpdatesAutomatableModule) self).updateManager = updateManager;
        ((api.k.UpdatesAutomatableModule) self).filteringManager = filteringManager;
        ((api.k.UpdatesAutomatableModule) self).automationManager = automationManager;
        ((api.k.UpdatesAutomatableModule) self).dnsFilteringManager = dnsFilteringManager;
        ((api.k.UpdatesAutomatableModule) self).extensionsManager = extensionsManager;
        context = "update";
        ((api.k.AutomationManager) automationManager).T0(context, self);
        return;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k.UpdatesAutomatableModule) self).updateManager;
                    o1 = "dns-filters";
                    i0 = ((api.P2.UpdateManager) o0).a(o1);
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.k.UpdatesAutomatableModule) self).dnsFilteringManager;
                    i0 = ((api.w.DnsFilteringManager) o0).l0();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.k.UpdatesAutomatableModule) self).dnsFilteringManager;
                    i0 = ((api.w.DnsFilteringManager) o0).R();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    o0 = ((api.k.UpdatesAutomatableModule) self).updateManager;
                    o3 = "filters";
                    i0 = ((api.P2.UpdateManager) o0).a(o3);
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.k.UpdatesAutomatableModule) self).filteringManager;
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).p1();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o3 = o2;
                case 9:
                    o0 = ((api.k.UpdatesAutomatableModule) self).updateManager;
                    o4 = "userscripts";
                    i0 = ((api.P2.UpdateManager) o0).a(o4);
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    o0 = ((api.k.UpdatesAutomatableModule) self).extensionsManager;
                    i0 = ((api.A.ExtensionsManager$f) o0).A();
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    o0 = ((api.k.UpdatesAutomatableModule) self).extensionsManager;
                    o0 = ((api.A.ExtensionsManager$f) o0).I0();
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o4 = o2;
                case 14:
                    o0 = ((api.k.UpdatesAutomatableModule) self).updateManager;
                    o5 = "safebrowsing";
                    i0 = ((api.P2.UpdateManager) o0).a(o5);
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    o0 = ((api.k.UpdatesAutomatableModule) self).filteringManager;
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getBrowsingSecurityEnabled();
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o5 = o2;
                case 18:
                    o0 = ((api.k.UpdatesAutomatableModule) self).updateManager;
                    o6 = "application";
                    i0 = ((api.P2.UpdateManager) o0).a(o6);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o2 = o6;
                case 20:
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o2};
                    o0 = api.n6.q.r(o0);
                    o1 = ((api.java.lang.Iterable) o0).iterator();
                case 21:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 23; continue; }
                case 22:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.k.UpdatesAutomatableModule) self).d(o2);
                    block = 21; continue;
                case 23:
                    i0 = ((api.java.util.List) o0).size();
                    o1 = ((api.k.UpdatesAutomatableModule) self).context;
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    i0 = api.e.j.x;
                    block = 26; continue;
                case 25:
                    i0 = api.e.j.o;
                case 26:
                    o0 = ((api.android.content.Context) o1).getString(i0);
                    o1 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    return o0;
            }
        }
    }

    /** d(Ljava/lang/String;)V */
    public static void d(Object self, Object updateId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.java.util.concurrent.CountDownLatch.$allocate();
        i1 = 1;
        ((api.java.util.concurrent.CountDownLatch) o0).$init(i1);
        o1 = ((api.k.UpdatesAutomatableModule) self).updateManager;
        o2 = api.k.UpdatesAutomatableModule$a.$allocate();
        ((api.k.UpdatesAutomatableModule$a) o2).$init(o0);
        ((api.P2.UpdateManager) o1).c(updateId, o2);
        ((api.java.util.concurrent.CountDownLatch) o0).await();
        return;
    }
}
