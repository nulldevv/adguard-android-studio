package lowered.P2;

/** LowLevelPreferencesBootstrapUpstreamsViewModel.kt (P2.b$f) */
public final class LowLevelPreferencesBootstrapUpstreamsViewModel$f {
    public String e;
    /** LP2/b; */
    public Object i;

    /** <init>(Ljava/lang/String;LP2/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$f) self).e = arg1;
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$f) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$f) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$f) self).e;
                    if (o0 == null) { block = 15; continue; }
                case 1:
                    o1 = "\n";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = api.N8.o.D0(o0, o1, i2, i3, i4, o5);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 15; continue;
                case 3:
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 != 0) { block = 10; continue; }
                case 4:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    o1 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i2 = api.N8.o.y(o2);
                    if (i2 != 0) { block = 7; continue; }
                case 9:
                    i1 = 0;
                    o1 = null;
                    block = 11; continue;
                case 10:
                    i1 = 1;
                case 11:
                    o2 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$f) self).i;
                    o2 = api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel.a(o2);
                    o2 = ((api.y.DnsFilteringManager) o2).A0();
                    o3 = api.com.adguard.android.storage.DnsBootstrapUpstreamsType.CustomDns;
                    if (o2 != o3) { block = 14; continue; }
                case 12:
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o1 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$f) self).i;
                    o1 = api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel.a(o1);
                    o2 = api.com.adguard.android.storage.DnsBootstrapUpstreamsType.Automatic;
                    ((api.y.DnsFilteringManager) o1).i1(o2);
                case 14:
                    o1 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$f) self).i;
                    o1 = api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel.a(o1);
                    ((api.y.DnsFilteringManager) o1).r9(o0);
                case 15:
                    return;
            }
        }
    }
}
