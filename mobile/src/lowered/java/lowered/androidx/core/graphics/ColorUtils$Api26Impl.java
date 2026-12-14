package lowered.androidx.core.graphics;

/** androidx.core.graphics.ColorUtils$Api26Impl */
public final class ColorUtils$Api26Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** compositeColors(Landroid/graphics/Color;Landroid/graphics/Color;)Landroid/graphics/Color; */
    public static Object compositeColors(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.graphics.Color) arg1).getModel();
                    o1 = ((api.android.graphics.Color) arg2).getModel();
                    i0 = api.java.util.Objects.$equals(o0, o1);
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    o0 = ((api.android.graphics.Color) arg2).getColorSpace();
                    o1 = ((api.android.graphics.Color) arg1).getColorSpace();
                    i0 = api.java.util.Objects.$equals(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.android.graphics.Color) arg2).getColorSpace();
                    arg1 = ((api.android.graphics.Color) arg1).convert(o0);
                case 4:
                    o0 = ((api.android.graphics.Color) arg1).getComponents();
                    o1 = ((api.android.graphics.Color) arg2).getComponents();
                    iA0 = Float.floatToRawIntBits(((api.android.graphics.Color) arg1).alpha());
                    i2 = Float.floatToRawIntBits(((api.android.graphics.Color) arg2).alpha());
                    i3 = 0x3f800000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(iA0));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
                    i3 = ((api.android.graphics.Color) arg2).getComponentCount();
                    i3 = i3 + -1;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) + Float.intBitsToFloat(i2));
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i4);
                    i5 = 0;
                    o5 = null;
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    if (i5 <= 0) { block = 6; continue; }
                case 5:
                    iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) / Float.intBitsToFloat(i4));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i4));
                case 6:
                    i4 = 0;
                    o4 = null;
                case 7:
                    if (i4 >= i3) { block = 9; continue; }
                case 8:
                    i5 = Float.floatToRawIntBits(((float[]) o0)[i4]);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(iA0));
                    i6 = Float.floatToRawIntBits(((float[]) o1)[i4]);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i2));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
                    ((float[]) o1)[i4] = Float.intBitsToFloat(i5);
                    i4 = i4 + 1;
                    block = 7; continue;
                case 9:
                    arg1 = ((api.android.graphics.Color) arg2).getColorSpace();
                    arg1 = api.android.graphics.Color.valueOf(o1, arg1);
                    return arg1;
                case 10:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Color models must match (";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.android.graphics.Color) arg1).getModel();
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " vs. ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.android.graphics.Color) arg2).getModel();
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ")";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
