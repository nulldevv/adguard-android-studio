package lowered.L1;

/** FilterGroup_N93_3707ec4543.kt (L1.k$a) */
public final class FilterGroup_N93_3707ec4543$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.L1.FilterGroup_N93_3707ec4543$a) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)LL1/k; */
    public static Object a(Object self, Object json) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.L1.FilterGroup_N93_3707ec4543.getEntries();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.L1.FilterGroup_N93_3707ec4543.class);
                    o2 = ((api.java.lang.Enum) o2).name();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, json);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.L1.FilterGroup_N93_3707ec4543.class);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = api.L1.FilterGroup_N93_3707ec4543.Other;
                case 7:
                    return o1;
            }
        }
    }
}
