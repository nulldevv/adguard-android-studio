package lowered.com.airbnb.lottie;

/** PerformanceTracker.java (com.airbnb.lottie.M) */
public final class PerformanceTracker {
    public boolean a;
    /** Ljava/util/Set; */
    public Object b;
    /** Ljava/util/Map; */
    public Object c;
    /** Ljava/util/Comparator; */
    public Object d;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.airbnb.lottie.PerformanceTracker) self).a = i0;
        o0 = api.androidx.collection.ArraySet.$allocate();
        ((api.androidx.collection.ArraySet) o0).$init();
        ((api.com.airbnb.lottie.PerformanceTracker) self).b = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.com.airbnb.lottie.PerformanceTracker) self).c = o0;
        o0 = api.com.airbnb.lottie.PerformanceTracker$a.$allocate();
        ((api.com.airbnb.lottie.PerformanceTracker$a) o0).$init(self);
        ((api.com.airbnb.lottie.PerformanceTracker) self).d = o0;
        return;
    }

    /** a(Ljava/lang/String;F)V */
    public static void a(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.airbnb.lottie.PerformanceTracker) self).a;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.airbnb.lottie.PerformanceTracker) self).c;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.Y5.MeanCalculator.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.Y5.MeanCalculator.$allocate();
                    ((api.Y5.MeanCalculator) o0).$init();
                    o1 = ((api.com.airbnb.lottie.PerformanceTracker) self).c;
                    ((api.java.util.Map) o1).put(arg1, o0);
                case 4:
                    ((api.Y5.MeanCalculator) o0).a(Float.intBitsToFloat(bits2));
                    o0 = "__container";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 == 0) { block = 8; continue; }
                case 5:
                    arg1 = ((api.com.airbnb.lottie.PerformanceTracker) self).b;
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 6:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.airbnb.lottie.PerformanceTracker$b.class);
                    ((api.com.airbnb.lottie.PerformanceTracker$b) o0).a(Float.intBitsToFloat(bits2));
                    block = 6; continue;
                case 8:
                    return;
            }
        }
    }

    /** b(Z)V */
    public static void b(Object self, int arg1) throws Throwable {
        ((api.com.airbnb.lottie.PerformanceTracker) self).a = arg1;
        return;
    }
}
