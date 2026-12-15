package lowered.Z0;

/** ReduceAssistant.kt (Z0.a$e) */
public final class ReduceAssistant$e {
    /** LZ0/a; */
    public Object e;
    /** LW0/a; */
    public Object i;

    /** <init>(LZ0/a;LW0/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.Z0.ReduceAssistant$e) self).e = arg1;
        ((api.Z0.ReduceAssistant$e) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.Z0.ReduceAssistant$e) self).invoke();
        o0 = api.m6.Unit.a;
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
                    o0 = ((api.Z0.ReduceAssistant$e) self).e;
                    o0 = api.Z0.ReduceAssistant.a(o0);
                    o1 = ((api.Z0.ReduceAssistant$e) self).i;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.a1.ReduceStrategy.class);
                    ((api.a1.ReduceStrategy) o2).b(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
