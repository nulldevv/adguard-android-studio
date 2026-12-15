package lowered.f1;

/** ReduceAssistant.kt (f1.a$e) */
public final class ReduceAssistant$e {
    /** Lf1/a; */
    public Object e;
    /** Lc1/k; */
    public Object i;

    /** <init>(Lf1/a;Lc1/k;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.f1.ReduceAssistant$e) self).e = arg1;
        ((api.f1.ReduceAssistant$e) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.f1.ReduceAssistant$e) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f1.ReduceAssistant$e) self).e;
                    o0 = api.f1.ReduceAssistant.a(o0);
                    o1 = ((api.f1.ReduceAssistant$e) self).i;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.g1.ReduceStrategy.class);
                    ((api.g1.ReduceStrategy) o2).b(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
