package lowered.f1;

/** ReduceAssistant.kt (f1.a$f) */
public final class ReduceAssistant$f {
    /** Lf1/a; */
    public Object e;
    /** Lc1/k; */
    public Object i;
    public long j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;

    /** <init>(Lf1/a;Lc1/k;JJJJJJJ)V */
    public static void initialize(Object self, Object arg1, Object arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = self;
        o1 = arg1;
        ((api.f1.ReduceAssistant$f) o0).e = o1;
        o1 = arg2;
        ((api.f1.ReduceAssistant$f) o0).i = o1;
        l1 = arg3;
        ((api.f1.ReduceAssistant$f) o0).j = l1;
        l1 = arg4;
        ((api.f1.ReduceAssistant$f) o0).k = l1;
        l1 = arg5;
        ((api.f1.ReduceAssistant$f) o0).l = l1;
        l1 = arg6;
        ((api.f1.ReduceAssistant$f) o0).m = l1;
        l1 = arg7;
        ((api.f1.ReduceAssistant$f) o0).n = l1;
        l1 = arg8;
        ((api.f1.ReduceAssistant$f) o0).o = l1;
        l1 = arg9;
        ((api.f1.ReduceAssistant$f) o0).p = l1;
        i1 = 0;
        o1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.f1.ReduceAssistant$f) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o14 = null, o17 = null, o32 = null;
        int i17 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l15 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, l26 = 0L, l28 = 0L, l30 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.f1.ReduceAssistant$f) o0).e;
                    o1 = api.f1.ReduceAssistant.a(o1);
                    o14 = ((api.f1.ReduceAssistant$f) o0).i;
                    l12 = ((api.f1.ReduceAssistant$f) o0).j;
                    l10 = ((api.f1.ReduceAssistant$f) o0).k;
                    l8 = ((api.f1.ReduceAssistant$f) o0).l;
                    l6 = ((api.f1.ReduceAssistant$f) o0).m;
                    l4 = ((api.f1.ReduceAssistant$f) o0).n;
                    l2 = ((api.f1.ReduceAssistant$f) o0).o;
                    l15 = l8;
                    l8 = ((api.f1.ReduceAssistant$f) o0).p;
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i17 = ((api.java.util.Iterator) o1).hasNext();
                    if (i17 == 0) { block = 3; continue; }
                case 2:
                    o17 = ((api.java.util.Iterator) o1).next();
                    o17 = bridge.Runtime.cast(o17, api.java.util.Map$Entry.class);
                    o17 = ((api.java.util.Map$Entry) o17).getValue();
                    o17 = bridge.Runtime.cast(o17, api.g1.ReduceStrategy.class);
                    l18 = l2;
                    o2 = o17;
                    o3 = o14;
                    l20 = l4;
                    l4 = l12;
                    l22 = l6;
                    l6 = l10;
                    l26 = l8;
                    l24 = l15;
                    l8 = l24;
                    l28 = l10;
                    l10 = l22;
                    l30 = l12;
                    l12 = l20;
                    o32 = o14;
                    l14 = l18;
                    l16 = l26;
                    ((api.g1.ReduceStrategy) o2).d(o3, l4, l6, l8, l10, l12, l14, l16);
                    l2 = l18;
                    l4 = l20;
                    l6 = l22;
                    l15 = l24;
                    l8 = l26;
                    l10 = l28;
                    l12 = l30;
                    o14 = o32;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
