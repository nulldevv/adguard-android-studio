package lowered.com.google.android.material.color.utilities;

/** QuantizerWu.java (com.google.android.material.color.utilities.QuantizerWu) */
public final class QuantizerWu {
    public static final int INDEX_BITS = 5;
    public static final int INDEX_COUNT = 33;
    public static final int TOTAL_SIZE = 35937;
    /** [Lcom/google/android/material/color/utilities/QuantizerWu$Box; */
    public Object[] cubes;
    /** [D */
    public double[] moments;
    /** [I */
    public int[] momentsB;
    /** [I */
    public int[] momentsG;
    /** [I */
    public int[] momentsR;
    /** [I */
    public int[] weights;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** bottom(Lcom/google/android/material/color/utilities/QuantizerWu$Box;Lcom/google/android/material/color/utilities/QuantizerWu$Direction;[I)I */
    public static int bottom(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.color.utilities.QuantizerWu$1.$SwitchMap$com$google$android$material$color$utilities$QuantizerWu$Direction;
                    i1 = ((api.java.lang.Enum) arg2).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 7; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 6; continue; }
                case 2:
                    i1 = 3;
                    if (i0 != i1) { block = 5; continue; }
                case 3:
                    iA1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r1;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g1;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
                    iA1 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(iA1, i0, i1);
                    iA1 = ((int[]) arg3)[iA1];
                    iA1 = -iA1;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r1;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
                    i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
                    i0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i0, i1, i2);
                    i0 = ((int[]) arg3)[i0];
                    iA1 = iA1 + i0;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g1;
                    i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
                    i0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i0, i1, i2);
                    i0 = ((int[]) arg3)[i0];
                    iA1 = iA1 + i0;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
                    iA0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
                    iA0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i0, i1, iA0);
                    iA0 = ((int[]) arg3)[iA0];
                case 4:
                    iA1 = iA1 - iA0;
                    return iA1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "unexpected direction ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 6:
                    iA1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r1;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b1;
                    iA1 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(iA1, i0, i1);
                    iA1 = ((int[]) arg3)[iA1];
                    iA1 = -iA1;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r1;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
                    i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
                    i0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i0, i1, i2);
                    i0 = ((int[]) arg3)[i0];
                    iA1 = iA1 + i0;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
                    i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b1;
                    i0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i0, i1, i2);
                    i0 = ((int[]) arg3)[i0];
                    iA1 = iA1 + i0;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
                    iA0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
                    iA0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i0, i1, iA0);
                    iA0 = ((int[]) arg3)[iA0];
                    block = 4; continue;
                case 7:
                    iA1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g1;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b1;
                    iA1 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(iA1, i0, i1);
                    iA1 = ((int[]) arg3)[iA1];
                    iA1 = -iA1;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g1;
                    i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
                    i0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i0, i1, i2);
                    i0 = ((int[]) arg3)[i0];
                    iA1 = iA1 + i0;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
                    i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b1;
                    i0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i0, i1, i2);
                    i0 = ((int[]) arg3)[i0];
                    iA1 = iA1 + i0;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
                    iA0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
                    iA0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i0, i1, iA0);
                    iA0 = ((int[]) arg3)[iA0];
                    block = 4; continue;
            }
        }
    }

    /** getIndex(III)I */
    public static int getIndex(int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = arg1 << 10;
        i1 = arg1 << 6;
        i0 = i0 + i1;
        i0 = i0 + arg1;
        arg1 = arg2 << 5;
        i0 = i0 + arg1;
        i0 = i0 + arg2;
        i0 = i0 + arg3;
        return i0;
    }

    /** top(Lcom/google/android/material/color/utilities/QuantizerWu$Box;Lcom/google/android/material/color/utilities/QuantizerWu$Direction;I[I)I */
    public static int top(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.color.utilities.QuantizerWu$1.$SwitchMap$com$google$android$material$color$utilities$QuantizerWu$Direction;
                    i1 = ((api.java.lang.Enum) arg2).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 7; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 6; continue; }
                case 2:
                    i1 = 3;
                    if (i0 != i1) { block = 5; continue; }
                case 3:
                    iA1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r1;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g1;
                    iA1 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(iA1, i0, arg3);
                    iA1 = ((int[]) arg4)[iA1];
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r1;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
                    i0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i0, i1, arg3);
                    i0 = ((int[]) arg4)[i0];
                    iA1 = iA1 - i0;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g1;
                    i0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i0, i1, arg3);
                    i0 = ((int[]) arg4)[i0];
                    iA1 = iA1 - i0;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
                    iA0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
                    iA0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i0, iA0, arg3);
                    iA0 = ((int[]) arg4)[iA0];
                case 4:
                    iA1 = iA1 + iA0;
                    return iA1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    arg4 = "unexpected direction ";
                    ((api.java.lang.StringBuilder) oA2).append(arg4);
                    ((api.java.lang.StringBuilder) oA2).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 6:
                    iA1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r1;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b1;
                    iA1 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(iA1, arg3, i0);
                    iA1 = ((int[]) arg4)[iA1];
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r1;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
                    i0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i0, arg3, i1);
                    i0 = ((int[]) arg4)[i0];
                    iA1 = iA1 - i0;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b1;
                    i0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i0, arg3, i1);
                    i0 = ((int[]) arg4)[i0];
                    iA1 = iA1 - i0;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
                    iA0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
                    iA0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i0, arg3, iA0);
                    iA0 = ((int[]) arg4)[iA0];
                    block = 4; continue;
                case 7:
                    iA1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g1;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b1;
                    iA1 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(arg3, iA1, i0);
                    iA1 = ((int[]) arg4)[iA1];
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g1;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
                    i0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(arg3, i0, i1);
                    i0 = ((int[]) arg4)[i0];
                    iA1 = iA1 - i0;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b1;
                    i0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(arg3, i0, i1);
                    i0 = ((int[]) arg4)[i0];
                    iA1 = iA1 - i0;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
                    iA0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
                    iA0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(arg3, i0, iA0);
                    iA0 = ((int[]) arg4)[iA0];
                    block = 4; continue;
            }
        }
    }

    /** volume(Lcom/google/android/material/color/utilities/QuantizerWu$Box;[I)I */
    public static int volume(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r1;
        i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g1;
        i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b1;
        i0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i0, i1, i2);
        i0 = ((int[]) arg2)[i0];
        i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r1;
        i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g1;
        i3 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
        i1 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i1, i2, i3);
        i1 = ((int[]) arg2)[i1];
        i0 = i0 - i1;
        i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r1;
        i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
        i3 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b1;
        i1 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i1, i2, i3);
        i1 = ((int[]) arg2)[i1];
        i0 = i0 - i1;
        i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r1;
        i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
        i3 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
        i1 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i1, i2, i3);
        i1 = ((int[]) arg2)[i1];
        i0 = i0 + i1;
        i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
        i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g1;
        i3 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b1;
        i1 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i1, i2, i3);
        i1 = ((int[]) arg2)[i1];
        i0 = i0 - i1;
        i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
        i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g1;
        i3 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
        i1 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i1, i2, i3);
        i1 = ((int[]) arg2)[i1];
        i0 = i0 + i1;
        i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
        i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
        i3 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b1;
        i1 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i1, i2, i3);
        i1 = ((int[]) arg2)[i1];
        i0 = i0 + i1;
        i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
        i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
        iA0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
        iA0 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i1, i2, iA0);
        iA0 = ((int[]) arg2)[iA0];
        i0 = i0 - iA0;
        return i0;
    }

    /** constructHistogram(Ljava/util/Map;)V */
    public static void constructHistogram(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l0 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 35937;
                    o1 = new int[i0];
                    ((api.com.google.android.material.color.utilities.QuantizerWu) self).weights = o1;
                    o1 = new int[i0];
                    ((api.com.google.android.material.color.utilities.QuantizerWu) self).momentsR = o1;
                    o1 = new int[i0];
                    ((api.com.google.android.material.color.utilities.QuantizerWu) self).momentsG = o1;
                    o1 = new int[i0];
                    ((api.com.google.android.material.color.utilities.QuantizerWu) self).momentsB = o1;
                    o0 = new double[i0];
                    ((api.com.google.android.material.color.utilities.QuantizerWu) self).moments = o0;
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    i2 = api.com.google.android.material.color.utilities.ColorUtils.redFromArgb(i1);
                    i3 = api.com.google.android.material.color.utilities.ColorUtils.greenFromArgb(i1);
                    i1 = api.com.google.android.material.color.utilities.ColorUtils.blueFromArgb(i1);
                    i4 = i2 >> 3;
                    i4 = i4 + 1;
                    i5 = i3 >> 3;
                    i5 = i5 + 1;
                    i6 = i1 >> 3;
                    i6 = i6 + 1;
                    i4 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i4, i5, i6);
                    o5 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).weights;
                    i6 = ((int[]) o5)[i4];
                    i6 = i6 + i0;
                    ((int[]) o5)[i4] = i6;
                    o5 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).momentsR;
                    i6 = ((int[]) o5)[i4];
                    i7 = i2 * i0;
                    i6 = i6 + i7;
                    ((int[]) o5)[i4] = i6;
                    o5 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).momentsG;
                    i6 = ((int[]) o5)[i4];
                    i7 = i3 * i0;
                    i6 = i6 + i7;
                    ((int[]) o5)[i4] = i6;
                    o5 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).momentsB;
                    i6 = ((int[]) o5)[i4];
                    i7 = i1 * i0;
                    i6 = i6 + i7;
                    ((int[]) o5)[i4] = i6;
                    o5 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).moments;
                    l6 = Double.doubleToRawLongBits(((double[]) o5)[i4]);
                    i2 = i2 * i2;
                    i3 = i3 * i3;
                    i2 = i2 + i3;
                    i1 = i1 * i1;
                    i2 = i2 + i1;
                    i0 = i0 * i2;
                    l0 = Double.doubleToRawLongBits((double) i0);
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l0));
                    ((double[]) o5)[i4] = Double.longBitsToDouble(l6);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** createBoxes(I)Lcom/google/android/material/color/utilities/QuantizerWu$CreateBoxesResult; */
    public static Object createBoxes(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i12 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = new api.com.google.android.material.color.utilities.QuantizerWu$Box[arg1];
                    ((api.com.google.android.material.color.utilities.QuantizerWu) self).cubes = o0;
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    if (i1 >= arg1) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).cubes;
                    o3 = api.com.google.android.material.color.utilities.QuantizerWu$Box.$allocate();
                    i4 = 0;
                    o4 = null;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o3).$init(o4);
                    ((Object[]) o2)[i1] = o3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    o1 = new double[arg1];
                    o2 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).cubes;
                    o2 = ((Object[]) o2)[i0];
                    i3 = 32;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o2).r1 = i3;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o2).g1 = i3;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o2).b1 = i3;
                    i2 = 1;
                    i4 = i0;
                    i3 = i2;
                case 4:
                    if (i3 >= arg1) { block = 22; continue; }
                case 5:
                    o5 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).cubes;
                    o6 = ((Object[]) o5)[i4];
                    o5 = ((Object[]) o5)[i3];
                    o5 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).cut(o6, o5);
                    i5 = ((api.java.lang.Boolean) o5).booleanValue();
                    l6 = 0L;
                    if (i5 == 0) { block = 13; continue; }
                case 6:
                    o5 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).cubes;
                    o5 = ((Object[]) o5)[i4];
                    i8 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o5).vol;
                    if (i8 <= i2) { block = 8; continue; }
                case 7:
                    l8 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.QuantizerWu) self).variance(o5));
                    block = 9; continue;
                case 8:
                    l8 = l6;
                case 9:
                    ((double[]) o1)[i4] = Double.longBitsToDouble(l8);
                    o4 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).cubes;
                    o4 = ((Object[]) o4)[i3];
                    i5 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o4).vol;
                    if (i5 <= i2) { block = 11; continue; }
                case 10:
                    l4 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.QuantizerWu) self).variance(o4));
                    block = 12; continue;
                case 11:
                    l4 = l6;
                case 12:
                    ((double[]) o1)[i3] = Double.longBitsToDouble(l4);
                    block = 14; continue;
                case 13:
                    ((double[]) o1)[i4] = Double.longBitsToDouble(l6);
                    i3 = i3 + -1;
                case 14:
                    l4 = Double.doubleToRawLongBits(((double[]) o1)[i0]);
                    i8 = i0;
                    i9 = i2;
                case 15:
                    if (i9 > i3) { block = 19; continue; }
                case 16:
                    l10 = Double.doubleToRawLongBits(((double[]) o1)[i9]);
                    i12 = bridge.Runtime.cmpl(Double.longBitsToDouble(l10), Double.longBitsToDouble(l4));
                    if (i12 <= 0) { block = 18; continue; }
                case 17:
                    i8 = i9;
                    l4 = l10;
                case 18:
                    i9 = i9 + 1;
                    block = 15; continue;
                case 19:
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (i4 > 0) { block = 21; continue; }
                case 20:
                    i3 = i3 + i2;
                    block = 23; continue;
                case 21:
                    i3 = i3 + 1;
                    i4 = i8;
                    block = 4; continue;
                case 22:
                    i3 = arg1;
                case 23:
                    o0 = api.com.google.android.material.color.utilities.QuantizerWu$CreateBoxesResult.$allocate();
                    ((api.com.google.android.material.color.utilities.QuantizerWu$CreateBoxesResult) o0).$init(arg1, i3);
                    return o0;
            }
        }
    }

    /** createMoments()V */
    public static void createMoments(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0;
        long l11 = 0L, l14 = 0L, l17 = 0L, l18 = 0L, l20 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i2 = 1;
                case 1:
                    i3 = 33;
                    if (i2 >= i3) { block = 9; continue; }
                case 2:
                    o4 = new int[i3];
                    o5 = new int[i3];
                    o6 = new int[i3];
                    o7 = new int[i3];
                    o8 = new double[i3];
                    i9 = 1;
                case 3:
                    if (i9 >= i3) { block = 8; continue; }
                case 4:
                    i10 = 0;
                    o10 = null;
                    l11 = 0L;
                    i13 = i10;
                    l14 = l11;
                    i1 = 1;
                    i11 = i13;
                    i12 = i11;
                case 5:
                    if (i1 >= i3) { block = 7; continue; }
                case 6:
                    i16 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i2, i9, i1);
                    o3 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).weights;
                    i3 = ((int[]) o3)[i16];
                    i10 = i10 + i3;
                    o3 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).momentsR;
                    i3 = ((int[]) o3)[i16];
                    i11 = i11 + i3;
                    o3 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).momentsG;
                    i3 = ((int[]) o3)[i16];
                    i12 = i12 + i3;
                    o3 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).momentsB;
                    i3 = ((int[]) o3)[i16];
                    i13 = i13 + i3;
                    o3 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).moments;
                    l17 = Double.doubleToRawLongBits(((double[]) o3)[i16]);
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) + Double.longBitsToDouble(l17));
                    i3 = ((int[]) o4)[i1];
                    i3 = i3 + i10;
                    ((int[]) o4)[i1] = i3;
                    i3 = ((int[]) o5)[i1];
                    i3 = i3 + i11;
                    ((int[]) o5)[i1] = i3;
                    i3 = ((int[]) o6)[i1];
                    i3 = i3 + i12;
                    ((int[]) o6)[i1] = i3;
                    i3 = ((int[]) o7)[i1];
                    i3 = i3 + i13;
                    ((int[]) o7)[i1] = i3;
                    l17 = Double.doubleToRawLongBits(((double[]) o8)[i1]);
                    l17 = Double.doubleToRawLongBits(Double.longBitsToDouble(l17) + Double.longBitsToDouble(l14));
                    ((double[]) o8)[i1] = Double.longBitsToDouble(l17);
                    i3 = i2 + -1;
                    i3 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i3, i9, i1);
                    i17 = i10;
                    o10 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).weights;
                    i18 = ((int[]) o10)[i3];
                    i19 = ((int[]) o4)[i1];
                    i18 = i18 + i19;
                    ((int[]) o10)[i16] = i18;
                    o10 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).momentsR;
                    i18 = ((int[]) o10)[i3];
                    i19 = ((int[]) o5)[i1];
                    i18 = i18 + i19;
                    ((int[]) o10)[i16] = i18;
                    o10 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).momentsG;
                    i18 = ((int[]) o10)[i3];
                    i19 = ((int[]) o6)[i1];
                    i18 = i18 + i19;
                    ((int[]) o10)[i16] = i18;
                    o10 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).momentsB;
                    i18 = ((int[]) o10)[i3];
                    i19 = ((int[]) o7)[i1];
                    i18 = i18 + i19;
                    ((int[]) o10)[i16] = i18;
                    o10 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).moments;
                    l18 = Double.doubleToRawLongBits(((double[]) o10)[i3]);
                    l20 = Double.doubleToRawLongBits(((double[]) o8)[i1]);
                    l18 = Double.doubleToRawLongBits(Double.longBitsToDouble(l18) + Double.longBitsToDouble(l20));
                    ((double[]) o10)[i16] = Double.longBitsToDouble(l18);
                    i1 = i1 + 1;
                    i10 = i17;
                    i3 = 33;
                    block = 5; continue;
                case 7:
                    i9 = i9 + 1;
                    i3 = 33;
                    block = 3; continue;
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** createResult(I)Ljava/util/List; */
    public static Object createResult(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= arg1) { block = 5; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).cubes;
                    o2 = ((Object[]) o2)[i1];
                    o3 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).weights;
                    i3 = api.com.google.android.material.color.utilities.QuantizerWu.volume(o2, o3);
                    if (i3 <= 0) { block = 4; continue; }
                case 3:
                    o4 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).momentsR;
                    i4 = api.com.google.android.material.color.utilities.QuantizerWu.volume(o2, o4);
                    i4 = i4 / i3;
                    o5 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).momentsG;
                    i5 = api.com.google.android.material.color.utilities.QuantizerWu.volume(o2, o5);
                    i5 = i5 / i3;
                    o6 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).momentsB;
                    i2 = api.com.google.android.material.color.utilities.QuantizerWu.volume(o2, o6);
                    i2 = i2 / i3;
                    i3 = i4 & 255;
                    i3 = i3 << 16;
                    i4 = -16777216;
                    i3 = i3 | i4;
                    i4 = i5 & 255;
                    i4 = i4 << 8;
                    i3 = i3 | i4;
                    i2 = i2 & 255;
                    i2 = i2 | i3;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.List) o0).add(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** cut(Lcom/google/android/material/color/utilities/QuantizerWu$Box;Lcom/google/android/material/color/utilities/QuantizerWu$Box;)Ljava/lang/Boolean; */
    public static Object cut(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o10 = arg1;
                    o11 = arg2;
                    o0 = ((api.com.google.android.material.color.utilities.QuantizerWu) o9).momentsR;
                    i12 = api.com.google.android.material.color.utilities.QuantizerWu.volume(o10, o0);
                    o0 = ((api.com.google.android.material.color.utilities.QuantizerWu) o9).momentsG;
                    i13 = api.com.google.android.material.color.utilities.QuantizerWu.volume(o10, o0);
                    o0 = ((api.com.google.android.material.color.utilities.QuantizerWu) o9).momentsB;
                    i14 = api.com.google.android.material.color.utilities.QuantizerWu.volume(o10, o0);
                    o0 = ((api.com.google.android.material.color.utilities.QuantizerWu) o9).weights;
                    i15 = api.com.google.android.material.color.utilities.QuantizerWu.volume(o10, o0);
                    o16 = api.com.google.android.material.color.utilities.QuantizerWu$Direction.RED;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).r0;
                    i8 = 1;
                    i3 = i0 + 1;
                    i4 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).r1;
                    o0 = self;
                    o1 = arg1;
                    o2 = o16;
                    i5 = i12;
                    i6 = i13;
                    i7 = i14;
                    i9 = i8;
                    i8 = i15;
                    o8 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).maximize(o1, o2, i3, i4, i5, i6, i7, i8);
                    o17 = api.com.google.android.material.color.utilities.QuantizerWu$Direction.GREEN;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).g0;
                    i3 = i0 + 1;
                    i4 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).g1;
                    o0 = self;
                    o2 = o17;
                    o18 = o8;
                    i8 = i15;
                    o8 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).maximize(o1, o2, i3, i4, i5, i6, i7, i8);
                    o19 = api.com.google.android.material.color.utilities.QuantizerWu$Direction.BLUE;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).b0;
                    i3 = i0 + 1;
                    i4 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).b1;
                    o0 = self;
                    o2 = o19;
                    o12 = o8;
                    i8 = i15;
                    o0 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).maximize(o1, o2, i3, i4, i5, i6, i7, i8);
                    o1 = o18;
                    l2 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.QuantizerWu$MaximizeResult) o1).maximum);
                    l4 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.QuantizerWu$MaximizeResult) o12).maximum);
                    l6 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.QuantizerWu$MaximizeResult) o0).maximum);
                    i8 = bridge.Runtime.cmpl(Double.longBitsToDouble(l2), Double.longBitsToDouble(l4));
                    if (i8 < 0) { block = 4; continue; }
                case 1:
                    i8 = bridge.Runtime.cmpl(Double.longBitsToDouble(l2), Double.longBitsToDouble(l6));
                    if (i8 < 0) { block = 4; continue; }
                case 2:
                    i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$MaximizeResult) o1).cutLocation;
                    if (i2 >= 0) { block = 8; continue; }
                case 3:
                    o0 = api.java.lang.Boolean.FALSE;
                    return o0;
                case 4:
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l2));
                    if (i2 < 0) { block = 7; continue; }
                case 5:
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (i2 < 0) { block = 7; continue; }
                case 6:
                    o16 = o17;
                    block = 8; continue;
                case 7:
                    o16 = o19;
                case 8:
                    i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).r1;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).r1 = i2;
                    i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).g1;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).g1 = i2;
                    i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).b1;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).b1 = i2;
                    o2 = api.com.google.android.material.color.utilities.QuantizerWu$1.$SwitchMap$com$google$android$material$color$utilities$QuantizerWu$Direction;
                    i3 = ((api.java.lang.Enum) o16).ordinal();
                    i2 = ((int[]) o2)[i3];
                    if (i2 == i9) { block = 14; continue; }
                case 9:
                    i1 = 2;
                    if (i2 == i1) { block = 13; continue; }
                case 10:
                    i1 = 3;
                    if (i2 == i1) { block = 12; continue; }
                case 11:
                    block = 15; continue;
                case 12:
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$MaximizeResult) o0).cutLocation;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).b1 = i0;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).r0;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).r0 = i1;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).g0;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).g0 = i1;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).b0 = i0;
                    block = 15; continue;
                case 13:
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$MaximizeResult) o12).cutLocation;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).g1 = i0;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).r0;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).r0 = i1;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).g0 = i0;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).b0;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).b0 = i0;
                    block = 15; continue;
                case 14:
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$MaximizeResult) o1).cutLocation;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).r1 = i0;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).r0 = i0;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).g0;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).g0 = i0;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).b0;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).b0 = i0;
                case 15:
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).r1;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).r0;
                    i0 = i0 - i1;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).g1;
                    i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).g0;
                    i1 = i1 - i2;
                    i0 = i0 * i1;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).b1;
                    i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).b0;
                    i1 = i1 - i2;
                    i0 = i0 * i1;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o10).vol = i0;
                    i0 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).r1;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).r0;
                    i0 = i0 - i1;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).g1;
                    i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).g0;
                    i1 = i1 - i2;
                    i0 = i0 * i1;
                    i1 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).b1;
                    i2 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).b0;
                    i1 = i1 - i2;
                    i0 = i0 * i1;
                    ((api.com.google.android.material.color.utilities.QuantizerWu$Box) o11).vol = i0;
                    o0 = api.java.lang.Boolean.TRUE;
                    return o0;
            }
        }
    }

    /** maximize(Lcom/google/android/material/color/utilities/QuantizerWu$Box;Lcom/google/android/material/color/utilities/QuantizerWu$Direction;IIIIII)Lcom/google/android/material/color/utilities/QuantizerWu$MaximizeResult; */
    public static Object maximize(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        long l0 = 0L, l2 = 0L, l7 = 0L, l8 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).momentsR;
                    i3 = api.com.google.android.material.color.utilities.QuantizerWu.bottom(o1, o2, o3);
                    o4 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).momentsG;
                    i4 = api.com.google.android.material.color.utilities.QuantizerWu.bottom(o1, o2, o4);
                    o5 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).momentsB;
                    i5 = api.com.google.android.material.color.utilities.QuantizerWu.bottom(o1, o2, o5);
                    o6 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).weights;
                    i6 = api.com.google.android.material.color.utilities.QuantizerWu.bottom(o1, o2, o6);
                    l7 = 0L;
                    i9 = -1;
                    i11 = arg4;
                    i10 = i9;
                    l8 = l7;
                    i7 = arg3;
                case 1:
                    if (i7 >= i11) { block = 9; continue; }
                case 2:
                    o12 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).momentsR;
                    i12 = api.com.google.android.material.color.utilities.QuantizerWu.top(o1, o2, i7, o12);
                    i12 = i12 + i3;
                    o13 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).momentsG;
                    i13 = api.com.google.android.material.color.utilities.QuantizerWu.top(o1, o2, i7, o13);
                    i13 = i13 + i4;
                    o14 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).momentsB;
                    i14 = api.com.google.android.material.color.utilities.QuantizerWu.top(o1, o2, i7, o14);
                    i14 = i14 + i5;
                    o15 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).weights;
                    i15 = api.com.google.android.material.color.utilities.QuantizerWu.top(o1, o2, i7, o15);
                    i15 = i15 + i6;
                    if (i15 != 0) { block = 4; continue; }
                case 3:
                    i16 = i3;
                    block = 8; continue;
                case 4:
                    i16 = i12 * i12;
                    i17 = i13 * i13;
                    i16 = i16 + i17;
                    i17 = i14 * i14;
                    i0 = i16 + i17;
                    l0 = Double.doubleToRawLongBits((double) i0);
                    i16 = i3;
                    l2 = Double.doubleToRawLongBits((double) i15);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
                    i2 = arg5 - i12;
                    i3 = arg6 - i13;
                    i12 = arg7 - i14;
                    i13 = arg8 - i15;
                    if (i13 != 0) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    i2 = i2 * i2;
                    i3 = i3 * i3;
                    i2 = i2 + i3;
                    i12 = i12 * i12;
                    i2 = i2 + i12;
                    l2 = Double.doubleToRawLongBits((double) i2);
                    l12 = Double.doubleToRawLongBits((double) i13);
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(l12));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l2));
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(l8));
                    if (i2 <= 0) { block = 8; continue; }
                case 7:
                    l8 = l0;
                    i10 = i7;
                case 8:
                    i7 = i7 + 1;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    i3 = i16;
                    block = 1; continue;
                case 9:
                    o0 = api.com.google.android.material.color.utilities.QuantizerWu$MaximizeResult.$allocate();
                    ((api.com.google.android.material.color.utilities.QuantizerWu$MaximizeResult) o0).$init(i10, Double.longBitsToDouble(l8));
                    return o0;
            }
        }
    }

    /** quantize([II)Lcom/google/android/material/color/utilities/QuantizerResult; */
    public static Object quantize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.color.utilities.QuantizerMap.$allocate();
                    ((api.com.google.android.material.color.utilities.QuantizerMap) o0).$init();
                    arg1 = ((api.com.google.android.material.color.utilities.QuantizerMap) o0).quantize(arg1, arg2);
                    arg1 = ((api.com.google.android.material.color.utilities.QuantizerResult) arg1).colorToCount;
                    ((api.com.google.android.material.color.utilities.QuantizerWu) self).constructHistogram(arg1);
                    ((api.com.google.android.material.color.utilities.QuantizerWu) self).createMoments();
                    arg1 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).createBoxes(arg2);
                    iA1 = ((api.com.google.android.material.color.utilities.QuantizerWu$CreateBoxesResult) arg1).resultCount;
                    arg1 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).createResult(iA1);
                    oA2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) oA2).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    ((api.java.lang.Integer) o0).intValue();
                    i1 = 0;
                    o1 = null;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Map) oA2).put(o0, o1);
                    block = 1; continue;
                case 3:
                    arg1 = api.com.google.android.material.color.utilities.QuantizerResult.$allocate();
                    ((api.com.google.android.material.color.utilities.QuantizerResult) arg1).$init(oA2);
                    return arg1;
            }
        }
    }

    /** variance(Lcom/google/android/material/color/utilities/QuantizerWu$Box;)D */
    public static double variance(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        long l0 = 0L, l3 = 0L, l5 = 0L;
        o0 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).momentsR;
        i0 = api.com.google.android.material.color.utilities.QuantizerWu.volume(arg1, o0);
        o1 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).momentsG;
        i1 = api.com.google.android.material.color.utilities.QuantizerWu.volume(arg1, o1);
        o2 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).momentsB;
        i2 = api.com.google.android.material.color.utilities.QuantizerWu.volume(arg1, o2);
        o3 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).moments;
        i4 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r1;
        i5 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g1;
        i6 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b1;
        i4 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i4, i5, i6);
        l3 = Double.doubleToRawLongBits(((double[]) o3)[i4]);
        o5 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).moments;
        i6 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r1;
        i7 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g1;
        i8 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
        i6 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i6, i7, i8);
        l5 = Double.doubleToRawLongBits(((double[]) o5)[i6]);
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) - Double.longBitsToDouble(l5));
        o5 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).moments;
        i6 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r1;
        i7 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
        i8 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b1;
        i6 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i6, i7, i8);
        l5 = Double.doubleToRawLongBits(((double[]) o5)[i6]);
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) - Double.longBitsToDouble(l5));
        o5 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).moments;
        i6 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r1;
        i7 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
        i8 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
        i6 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i6, i7, i8);
        l5 = Double.doubleToRawLongBits(((double[]) o5)[i6]);
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l5));
        o5 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).moments;
        i6 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
        i7 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g1;
        i8 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b1;
        i6 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i6, i7, i8);
        l5 = Double.doubleToRawLongBits(((double[]) o5)[i6]);
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) - Double.longBitsToDouble(l5));
        o5 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).moments;
        i6 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
        i7 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g1;
        i8 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
        i6 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i6, i7, i8);
        l5 = Double.doubleToRawLongBits(((double[]) o5)[i6]);
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l5));
        o5 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).moments;
        i6 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
        i7 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
        i8 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b1;
        i6 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i6, i7, i8);
        l5 = Double.doubleToRawLongBits(((double[]) o5)[i6]);
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l5));
        o5 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).moments;
        i6 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).r0;
        i7 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).g0;
        i8 = ((api.com.google.android.material.color.utilities.QuantizerWu$Box) arg1).b0;
        i6 = api.com.google.android.material.color.utilities.QuantizerWu.getIndex(i6, i7, i8);
        l5 = Double.doubleToRawLongBits(((double[]) o5)[i6]);
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) - Double.longBitsToDouble(l5));
        i0 = i0 * i0;
        i1 = i1 * i1;
        i0 = i0 + i1;
        i2 = i2 * i2;
        i0 = i0 + i2;
        o1 = ((api.com.google.android.material.color.utilities.QuantizerWu) self).weights;
        iA1 = api.com.google.android.material.color.utilities.QuantizerWu.volume(arg1, o1);
        l0 = Double.doubleToRawLongBits((double) i0);
        l5 = Double.doubleToRawLongBits((double) iA1);
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l5));
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) - Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(l3);
    }
}
