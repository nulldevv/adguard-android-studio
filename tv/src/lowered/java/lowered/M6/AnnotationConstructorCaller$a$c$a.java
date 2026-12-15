package lowered.M6;

/** AnnotationConstructorCaller.kt (M6.c$a) */
public final class AnnotationConstructorCaller$a$c$a {
    /** Ljava/util/Map; */
    public Object e;

    /** <init>(Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.M6.AnnotationConstructorCaller$a$c$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Ljava/lang/Integer; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M6.AnnotationConstructorCaller$a$c$a) self).e;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 22; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    i4 = (o2 instanceof boolean[] ? 1 : 0);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, boolean[].class);
                    i2 = api.java.util.Arrays.$hashCode$2(o2);
                    block = 21; continue;
                case 4:
                    i4 = (o2 instanceof char[] ? 1 : 0);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o2 = bridge.Runtime.cast(o2, char[].class);
                    i2 = api.java.util.Arrays.$hashCode$3(o2);
                    block = 21; continue;
                case 6:
                    i4 = (o2 instanceof byte[] ? 1 : 0);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o2 = bridge.Runtime.cast(o2, byte[].class);
                    i2 = api.java.util.Arrays.$hashCode$4(o2);
                    block = 21; continue;
                case 8:
                    i4 = (o2 instanceof short[] ? 1 : 0);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    o2 = bridge.Runtime.cast(o2, short[].class);
                    i2 = api.java.util.Arrays.$hashCode$5(o2);
                    block = 21; continue;
                case 10:
                    i4 = (o2 instanceof int[] ? 1 : 0);
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    o2 = bridge.Runtime.cast(o2, int[].class);
                    i2 = api.java.util.Arrays.$hashCode$6(o2);
                    block = 21; continue;
                case 12:
                    i4 = (o2 instanceof float[] ? 1 : 0);
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    o2 = bridge.Runtime.cast(o2, float[].class);
                    i2 = api.java.util.Arrays.$hashCode$7(o2);
                    block = 21; continue;
                case 14:
                    i4 = (o2 instanceof long[] ? 1 : 0);
                    if (i4 == 0) { block = 16; continue; }
                case 15:
                    o2 = bridge.Runtime.cast(o2, long[].class);
                    i2 = api.java.util.Arrays.$hashCode$8(o2);
                    block = 21; continue;
                case 16:
                    i4 = (o2 instanceof double[] ? 1 : 0);
                    if (i4 == 0) { block = 18; continue; }
                case 17:
                    o2 = bridge.Runtime.cast(o2, double[].class);
                    i2 = api.java.util.Arrays.$hashCode$9(o2);
                    block = 21; continue;
                case 18:
                    i4 = (o2 instanceof api.java.lang.Object[] ? 1 : 0);
                    if (i4 == 0) { block = 20; continue; }
                case 19:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Object[].class);
                    i2 = api.java.util.Arrays.$hashCode(o2);
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 21:
                    i3 = ((api.java.lang.String) o3).$hashCode();
                    i3 = i3 * 127;
                    i2 = i2 ^ i3;
                    i1 = i1 + i2;
                    block = 1; continue;
                case 22:
                    o0 = api.java.lang.Integer.valueOf(i1);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.AnnotationConstructorCaller$a$c$a) self).a();
        return o0;
    }
}
