package lowered.P2;

/** LowLevelPreferencesFallbackUpstreamsViewModel.kt (P2.c$i) */
public final class LowLevelPreferencesFallbackUpstreamsViewModel$i {
    public String e;
    /** LP2/c; */
    public Object i;

    /** <init>(Ljava/lang/String;LP2/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.P2.LowLevelPreferencesFallbackUpstreamsViewModel$i) self).e = arg1;
        ((api.P2.LowLevelPreferencesFallbackUpstreamsViewModel$i) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.P2.LowLevelPreferencesFallbackUpstreamsViewModel$i) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P2.LowLevelPreferencesFallbackUpstreamsViewModel$i) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.P2.LowLevelPreferencesFallbackUpstreamsViewModel$i) self).i;
                    o1 = api.P2.LowLevelPreferencesFallbackUpstreamsViewModel.e(o1, o0);
                    o2 = ((api.P2.LowLevelPreferencesFallbackUpstreamsViewModel$i) self).i;
                    o2 = api.P2.LowLevelPreferencesFallbackUpstreamsViewModel.b(o2);
                    i3 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    i4 = 1;
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    i3 = ((api.java.util.Collection) o1).isEmpty();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i3 = ((api.H3.DnsValidator) o2).a(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 8:
                    i4 = 0;
                    o4 = null;
                case 9:
                    o1 = api.P2.LowLevelPreferencesFallbackUpstreamsViewModel$c.$allocate();
                    ((api.P2.LowLevelPreferencesFallbackUpstreamsViewModel$c) o1).$init(o0, i4);
                    o0 = ((api.P2.LowLevelPreferencesFallbackUpstreamsViewModel$i) self).i;
                    o0 = api.P2.LowLevelPreferencesFallbackUpstreamsViewModel.c(o0);
                    ((api.C5.OptionalHolder) o0).e(o1);
                    o0 = ((api.P2.LowLevelPreferencesFallbackUpstreamsViewModel$i) self).i;
                    o0 = ((api.P2.LowLevelPreferencesFallbackUpstreamsViewModel) o0).getValidationLiveData();
                    o1 = ((api.P2.LowLevelPreferencesFallbackUpstreamsViewModel$i) self).i;
                    o1 = api.P2.LowLevelPreferencesFallbackUpstreamsViewModel.c(o1);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }
}
