package lowered.androidx.core.os;

/** androidx.core.os.BundleKt */
public final class BundleKt {

    /** bundleOf()Landroid/os/Bundle; */
    public static Object bundleOf() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.android.os.Bundle.$allocate();
        i1 = 0;
        o1 = null;
        ((api.android.os.Bundle) o0).$init(i1);
        return o0;
    }

    /** bundleOf([Lm6/n;)Landroid/os/Bundle; */
    public static Object bundleOf$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i8 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.android.os.Bundle) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 62; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o4 = ((api.m6.n) o3).a();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o3 = ((api.m6.n) o3).b();
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    i3 = 0;
                    o3 = null;
                    ((api.android.os.BaseBundle) o0).putString(o4, o3);
                    block = 60; continue;
                case 4:
                    i5 = (o3 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    ((api.android.os.BaseBundle) o0).putBoolean(o4, i3);
                    block = 60; continue;
                case 6:
                    i5 = (o3 instanceof api.java.lang.Byte ? 1 : 0);
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).byteValue();
                    ((api.android.os.Bundle) o0).putByte(o4, i3);
                    block = 60; continue;
                case 8:
                    i5 = (o3 instanceof api.java.lang.Character ? 1 : 0);
                    if (i5 == 0) { block = 10; continue; }
                case 9:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Character.class);
                    i3 = ((api.java.lang.Character) o3).charValue();
                    ((api.android.os.Bundle) o0).putChar(o4, i3);
                    block = 60; continue;
                case 10:
                    i5 = (o3 instanceof api.java.lang.Double ? 1 : 0);
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    l5 = Double.doubleToRawLongBits(((api.java.lang.Number) o3).doubleValue());
                    ((api.android.os.BaseBundle) o0).putDouble(o4, Double.longBitsToDouble(l5));
                    block = 60; continue;
                case 12:
                    i5 = (o3 instanceof api.java.lang.Float ? 1 : 0);
                    if (i5 == 0) { block = 14; continue; }
                case 13:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    ((api.android.os.Bundle) o0).putFloat(o4, Float.intBitsToFloat(i3));
                    block = 60; continue;
                case 14:
                    i5 = (o3 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i5 == 0) { block = 16; continue; }
                case 15:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    ((api.android.os.BaseBundle) o0).putInt(o4, i3);
                    block = 60; continue;
                case 16:
                    i5 = (o3 instanceof api.java.lang.Long ? 1 : 0);
                    if (i5 == 0) { block = 18; continue; }
                case 17:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    l5 = ((api.java.lang.Number) o3).longValue();
                    ((api.android.os.BaseBundle) o0).putLong(o4, l5);
                    block = 60; continue;
                case 18:
                    i5 = (o3 instanceof api.java.lang.Short ? 1 : 0);
                    if (i5 == 0) { block = 20; continue; }
                case 19:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).shortValue();
                    ((api.android.os.Bundle) o0).putShort(o4, i3);
                    block = 60; continue;
                case 20:
                    i5 = (o3 instanceof api.android.os.Bundle ? 1 : 0);
                    if (i5 == 0) { block = 22; continue; }
                case 21:
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                    ((api.android.os.Bundle) o0).putBundle(o4, o3);
                    block = 60; continue;
                case 22:
                    i5 = (o3 instanceof api.java.lang.CharSequence ? 1 : 0);
                    if (i5 == 0) { block = 24; continue; }
                case 23:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.CharSequence.class);
                    ((api.android.os.Bundle) o0).putCharSequence(o4, o3);
                    block = 60; continue;
                case 24:
                    i5 = (o3 instanceof api.android.os.Parcelable ? 1 : 0);
                    if (i5 == 0) { block = 26; continue; }
                case 25:
                    o3 = bridge.Runtime.cast(o3, api.android.os.Parcelable.class);
                    ((api.android.os.Bundle) o0).putParcelable(o4, o3);
                    block = 60; continue;
                case 26:
                    i5 = (o3 instanceof boolean[] ? 1 : 0);
                    if (i5 == 0) { block = 28; continue; }
                case 27:
                    o3 = bridge.Runtime.cast(o3, boolean[].class);
                    ((api.android.os.BaseBundle) o0).putBooleanArray(o4, o3);
                    block = 60; continue;
                case 28:
                    i5 = (o3 instanceof byte[] ? 1 : 0);
                    if (i5 == 0) { block = 30; continue; }
                case 29:
                    o3 = bridge.Runtime.cast(o3, byte[].class);
                    ((api.android.os.Bundle) o0).putByteArray(o4, o3);
                    block = 60; continue;
                case 30:
                    i5 = (o3 instanceof char[] ? 1 : 0);
                    if (i5 == 0) { block = 32; continue; }
                case 31:
                    o3 = bridge.Runtime.cast(o3, char[].class);
                    ((api.android.os.Bundle) o0).putCharArray(o4, o3);
                    block = 60; continue;
                case 32:
                    i5 = (o3 instanceof double[] ? 1 : 0);
                    if (i5 == 0) { block = 34; continue; }
                case 33:
                    o3 = bridge.Runtime.cast(o3, double[].class);
                    ((api.android.os.BaseBundle) o0).putDoubleArray(o4, o3);
                    block = 60; continue;
                case 34:
                    i5 = (o3 instanceof float[] ? 1 : 0);
                    if (i5 == 0) { block = 36; continue; }
                case 35:
                    o3 = bridge.Runtime.cast(o3, float[].class);
                    ((api.android.os.Bundle) o0).putFloatArray(o4, o3);
                    block = 60; continue;
                case 36:
                    i5 = (o3 instanceof int[] ? 1 : 0);
                    if (i5 == 0) { block = 38; continue; }
                case 37:
                    o3 = bridge.Runtime.cast(o3, int[].class);
                    ((api.android.os.BaseBundle) o0).putIntArray(o4, o3);
                    block = 60; continue;
                case 38:
                    i5 = (o3 instanceof long[] ? 1 : 0);
                    if (i5 == 0) { block = 40; continue; }
                case 39:
                    o3 = bridge.Runtime.cast(o3, long[].class);
                    ((api.android.os.BaseBundle) o0).putLongArray(o4, o3);
                    block = 60; continue;
                case 40:
                    i5 = (o3 instanceof short[] ? 1 : 0);
                    if (i5 == 0) { block = 42; continue; }
                case 41:
                    o3 = bridge.Runtime.cast(o3, short[].class);
                    ((api.android.os.Bundle) o0).putShortArray(o4, o3);
                    block = 60; continue;
                case 42:
                    i5 = (o3 instanceof api.java.lang.Object[] ? 1 : 0);
                    i6 = 34;
                    o7 = " for key \"";
                    if (i5 == 0) { block = 52; continue; }
                case 43:
                    o5 = ((api.java.lang.Object) o3).$getClass();
                    o5 = ((api.java.lang.Class) o5).getComponentType();
                    api.kotlin.jvm.internal.p.c(o5);
                    o8 = api.android.os.Parcelable.class;
                    i8 = ((api.java.lang.Class) o8).isAssignableFrom(o5);
                    if (i8 == 0) { block = 45; continue; }
                case 44:
                    o5 = "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>";
                    api.kotlin.jvm.internal.p.d(o3, o5);
                    o3 = bridge.Runtime.cast(o3, api.android.os.Parcelable[].class);
                    ((api.android.os.Bundle) o0).putParcelableArray(o4, o3);
                    block = 60; continue;
                case 45:
                    o8 = api.java.lang.String.class;
                    i8 = ((api.java.lang.Class) o8).isAssignableFrom(o5);
                    if (i8 == 0) { block = 47; continue; }
                case 46:
                    o5 = "null cannot be cast to non-null type kotlin.Array<kotlin.String>";
                    api.kotlin.jvm.internal.p.d(o3, o5);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String[].class);
                    ((api.android.os.BaseBundle) o0).putStringArray(o4, o3);
                    block = 60; continue;
                case 47:
                    o8 = api.java.lang.CharSequence.class;
                    i8 = ((api.java.lang.Class) o8).isAssignableFrom(o5);
                    if (i8 == 0) { block = 49; continue; }
                case 48:
                    o5 = "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>";
                    api.kotlin.jvm.internal.p.d(o3, o5);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.CharSequence[].class);
                    ((api.android.os.Bundle) o0).putCharSequenceArray(o4, o3);
                    block = 60; continue;
                case 49:
                    o8 = api.java.io.Serializable.class;
                    i8 = ((api.java.lang.Class) o8).isAssignableFrom(o5);
                    if (i8 == 0) { block = 51; continue; }
                case 50:
                    o3 = bridge.Runtime.cast(o3, api.java.io.Serializable.class);
                    ((api.android.os.Bundle) o0).putSerializable(o4, o3);
                    block = 60; continue;
                case 51:
                    arg1 = ((api.java.lang.Class) o5).getCanonicalName();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Illegal value array type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(o7);
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append$2(i6);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 52:
                    i5 = (o3 instanceof api.java.io.Serializable ? 1 : 0);
                    if (i5 == 0) { block = 54; continue; }
                case 53:
                    o3 = bridge.Runtime.cast(o3, api.java.io.Serializable.class);
                    ((api.android.os.Bundle) o0).putSerializable(o4, o3);
                    block = 60; continue;
                case 54:
                    i5 = (o3 instanceof api.android.os.IBinder ? 1 : 0);
                    if (i5 == 0) { block = 56; continue; }
                case 55:
                    o3 = bridge.Runtime.cast(o3, api.android.os.IBinder.class);
                    ((api.android.os.Bundle) o0).putBinder(o4, o3);
                    block = 60; continue;
                case 56:
                    i5 = (o3 instanceof api.android.util.Size ? 1 : 0);
                    if (i5 == 0) { block = 58; continue; }
                case 57:
                    o3 = bridge.Runtime.cast(o3, api.android.util.Size.class);
                    api.androidx.core.os.BundleApi21ImplKt.putSize(o0, o4, o3);
                    block = 60; continue;
                case 58:
                    i5 = (o3 instanceof api.android.util.SizeF ? 1 : 0);
                    if (i5 == 0) { block = 61; continue; }
                case 59:
                    o3 = bridge.Runtime.cast(o3, api.android.util.SizeF.class);
                    api.androidx.core.os.BundleApi21ImplKt.putSizeF(o0, o4, o3);
                case 60:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 61:
                    arg1 = ((api.java.lang.Object) o3).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getCanonicalName();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Illegal value type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(o7);
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append$2(i6);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 62:
                    return o0;
            }
        }
    }
}
