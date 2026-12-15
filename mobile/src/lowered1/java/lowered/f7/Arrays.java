package lowered.f7;

/** Arrays.kt (f7.k) */
public final class Arrays {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.f7.ArraysJVM) self).$init();
        return;
    }

    /** d([Ljava/lang/Object;[Ljava/lang/Object;)Z */
    public static int d(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 70; continue; }
                case 3:
                    if (arg2 == null) { block = 70; continue; }
                case 4:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    if (i2 == i3) { block = 6; continue; }
                case 5:
                    block = 70; continue;
                case 6:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = i1;
                case 7:
                    if (i3 >= i2) { block = 69; continue; }
                case 8:
                    o4 = ((Object[]) arg1)[i3];
                    o5 = ((Object[]) arg2)[i3];
                    if (o4 != o5) { block = 10; continue; }
                case 9:
                    block = 67; continue;
                case 10:
                    if (o4 == null) { block = 68; continue; }
                case 11:
                    if (o5 != null) { block = 13; continue; }
                case 12:
                    block = 68; continue;
                case 13:
                    i6 = (o4 instanceof api.java.lang.Object[] ? 1 : 0);
                    if (i6 == 0) { block = 17; continue; }
                case 14:
                    i6 = (o5 instanceof api.java.lang.Object[] ? 1 : 0);
                    if (i6 == 0) { block = 17; continue; }
                case 15:
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Object[].class);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Object[].class);
                    i4 = api.f7.i.d(o4, o5);
                    if (i4 != 0) { block = 67; continue; }
                case 16:
                    return i1;
                case 17:
                    i6 = (o4 instanceof byte[] ? 1 : 0);
                    if (i6 == 0) { block = 21; continue; }
                case 18:
                    i6 = (o5 instanceof byte[] ? 1 : 0);
                    if (i6 == 0) { block = 21; continue; }
                case 19:
                    o4 = bridge.Runtime.cast(o4, byte[].class);
                    o5 = bridge.Runtime.cast(o5, byte[].class);
                    i4 = api.java.util.Arrays.$equals$4(o4, o5);
                    if (i4 != 0) { block = 67; continue; }
                case 20:
                    return i1;
                case 21:
                    i6 = (o4 instanceof short[] ? 1 : 0);
                    if (i6 == 0) { block = 25; continue; }
                case 22:
                    i6 = (o5 instanceof short[] ? 1 : 0);
                    if (i6 == 0) { block = 25; continue; }
                case 23:
                    o4 = bridge.Runtime.cast(o4, short[].class);
                    o5 = bridge.Runtime.cast(o5, short[].class);
                    i4 = api.java.util.Arrays.$equals$5(o4, o5);
                    if (i4 != 0) { block = 67; continue; }
                case 24:
                    return i1;
                case 25:
                    i6 = (o4 instanceof int[] ? 1 : 0);
                    if (i6 == 0) { block = 29; continue; }
                case 26:
                    i6 = (o5 instanceof int[] ? 1 : 0);
                    if (i6 == 0) { block = 29; continue; }
                case 27:
                    o4 = bridge.Runtime.cast(o4, int[].class);
                    o5 = bridge.Runtime.cast(o5, int[].class);
                    i4 = api.java.util.Arrays.$equals$6(o4, o5);
                    if (i4 != 0) { block = 67; continue; }
                case 28:
                    return i1;
                case 29:
                    i6 = (o4 instanceof long[] ? 1 : 0);
                    if (i6 == 0) { block = 33; continue; }
                case 30:
                    i6 = (o5 instanceof long[] ? 1 : 0);
                    if (i6 == 0) { block = 33; continue; }
                case 31:
                    o4 = bridge.Runtime.cast(o4, long[].class);
                    o5 = bridge.Runtime.cast(o5, long[].class);
                    i4 = api.java.util.Arrays.$equals$8(o4, o5);
                    if (i4 != 0) { block = 67; continue; }
                case 32:
                    return i1;
                case 33:
                    i6 = (o4 instanceof float[] ? 1 : 0);
                    if (i6 == 0) { block = 37; continue; }
                case 34:
                    i6 = (o5 instanceof float[] ? 1 : 0);
                    if (i6 == 0) { block = 37; continue; }
                case 35:
                    o4 = bridge.Runtime.cast(o4, float[].class);
                    o5 = bridge.Runtime.cast(o5, float[].class);
                    i4 = api.java.util.Arrays.$equals$7(o4, o5);
                    if (i4 != 0) { block = 67; continue; }
                case 36:
                    return i1;
                case 37:
                    i6 = (o4 instanceof double[] ? 1 : 0);
                    if (i6 == 0) { block = 41; continue; }
                case 38:
                    i6 = (o5 instanceof double[] ? 1 : 0);
                    if (i6 == 0) { block = 41; continue; }
                case 39:
                    o4 = bridge.Runtime.cast(o4, double[].class);
                    o5 = bridge.Runtime.cast(o5, double[].class);
                    i4 = api.java.util.Arrays.$equals$9(o4, o5);
                    if (i4 != 0) { block = 67; continue; }
                case 40:
                    return i1;
                case 41:
                    i6 = (o4 instanceof char[] ? 1 : 0);
                    if (i6 == 0) { block = 45; continue; }
                case 42:
                    i6 = (o5 instanceof char[] ? 1 : 0);
                    if (i6 == 0) { block = 45; continue; }
                case 43:
                    o4 = bridge.Runtime.cast(o4, char[].class);
                    o5 = bridge.Runtime.cast(o5, char[].class);
                    i4 = api.java.util.Arrays.$equals$3(o4, o5);
                    if (i4 != 0) { block = 67; continue; }
                case 44:
                    return i1;
                case 45:
                    i6 = (o4 instanceof boolean[] ? 1 : 0);
                    if (i6 == 0) { block = 49; continue; }
                case 46:
                    i6 = (o5 instanceof boolean[] ? 1 : 0);
                    if (i6 == 0) { block = 49; continue; }
                case 47:
                    o4 = bridge.Runtime.cast(o4, boolean[].class);
                    o5 = bridge.Runtime.cast(o5, boolean[].class);
                    i4 = api.java.util.Arrays.$equals$2(o4, o5);
                    if (i4 != 0) { block = 67; continue; }
                case 48:
                    return i1;
                case 49:
                    i6 = (o4 instanceof api.e7.UByteArray ? 1 : 0);
                    if (i6 == 0) { block = 53; continue; }
                case 50:
                    i6 = (o5 instanceof api.e7.UByteArray ? 1 : 0);
                    if (i6 == 0) { block = 53; continue; }
                case 51:
                    o4 = bridge.Runtime.cast(o4, api.e7.UByteArray.class);
                    o4 = ((api.e7.UByteArray) o4).m();
                    o5 = bridge.Runtime.cast(o5, api.e7.UByteArray.class);
                    o5 = ((api.e7.UByteArray) o5).m();
                    i4 = api.h7.a.c(o4, o5);
                    if (i4 != 0) { block = 67; continue; }
                case 52:
                    return i1;
                case 53:
                    i6 = (o4 instanceof api.e7.UShortArray ? 1 : 0);
                    if (i6 == 0) { block = 57; continue; }
                case 54:
                    i6 = (o5 instanceof api.e7.UShortArray ? 1 : 0);
                    if (i6 == 0) { block = 57; continue; }
                case 55:
                    o4 = bridge.Runtime.cast(o4, api.e7.UShortArray.class);
                    o4 = ((api.e7.UShortArray) o4).m();
                    o5 = bridge.Runtime.cast(o5, api.e7.UShortArray.class);
                    o5 = ((api.e7.UShortArray) o5).m();
                    i4 = api.h7.a.a(o4, o5);
                    if (i4 != 0) { block = 67; continue; }
                case 56:
                    return i1;
                case 57:
                    i6 = (o4 instanceof api.e7.UIntArray ? 1 : 0);
                    if (i6 == 0) { block = 61; continue; }
                case 58:
                    i6 = (o5 instanceof api.e7.UIntArray ? 1 : 0);
                    if (i6 == 0) { block = 61; continue; }
                case 59:
                    o4 = bridge.Runtime.cast(o4, api.e7.UIntArray.class);
                    o4 = ((api.e7.UIntArray) o4).m();
                    o5 = bridge.Runtime.cast(o5, api.e7.UIntArray.class);
                    o5 = ((api.e7.UIntArray) o5).m();
                    i4 = api.h7.a.b(o4, o5);
                    if (i4 != 0) { block = 67; continue; }
                case 60:
                    return i1;
                case 61:
                    i6 = (o4 instanceof api.e7.ULongArray ? 1 : 0);
                    if (i6 == 0) { block = 65; continue; }
                case 62:
                    i6 = (o5 instanceof api.e7.ULongArray ? 1 : 0);
                    if (i6 == 0) { block = 65; continue; }
                case 63:
                    o4 = bridge.Runtime.cast(o4, api.e7.ULongArray.class);
                    o4 = ((api.e7.ULongArray) o4).m();
                    o5 = bridge.Runtime.cast(o5, api.e7.ULongArray.class);
                    o5 = ((api.e7.ULongArray) o5).m();
                    i4 = api.h7.a.d(o4, o5);
                    if (i4 != 0) { block = 67; continue; }
                case 64:
                    return i1;
                case 65:
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, o5);
                    if (i4 != 0) { block = 67; continue; }
                case 66:
                    return i1;
                case 67:
                    i3 = i3 + 1;
                    block = 7; continue;
                case 68:
                    return i1;
                case 69:
                    return i0;
                case 70:
                    return i1;
            }
        }
    }
}
