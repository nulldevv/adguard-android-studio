package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.ArcCurveFit */
public final class ArcCurveFit {
    public static final int ARC_START_FLIP = 3;
    public static final int ARC_START_HORIZONTAL = 2;
    public static final int ARC_START_LINEAR = 0;
    public static final int ARC_START_VERTICAL = 1;
    public static final int START_HORIZONTAL = 2;
    public static final int START_LINEAR = 3;
    public static final int START_VERTICAL = 1;
    /** [Landroidx/constraintlayout/core/motion/utils/ArcCurveFit$Arc; */
    public Object[] mArcs;
    public boolean mExtrapolate;
    /** [D */
    public double[] mTime;

    /** <init>([I[D[[D)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o7 = null, o8 = null, o22 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i23 = 0;
        long l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) self).$init();
                    i2 = 1;
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) o0).mExtrapolate = i2;
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) o0).mTime = o1;
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i3 = i3 - i2;
                    o3 = new api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[i3];
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) o0).mArcs = o3;
                    i3 = 0;
                    o3 = null;
                    i5 = i2;
                    i6 = i5;
                    i4 = i3;
                case 1:
                    o7 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) o0).mArcs;
                    i8 = java.lang.reflect.Array.getLength(o7);
                    if (i4 >= i8) { block = 14; continue; }
                case 2:
                    i8 = ((int[]) arg1)[i4];
                    i9 = 3;
                    if (i8 == 0) { block = 12; continue; }
                case 3:
                    if (i8 == i2) { block = 11; continue; }
                case 4:
                    i10 = 2;
                    if (i8 == i10) { block = 10; continue; }
                case 5:
                    if (i8 == i9) { block = 7; continue; }
                case 6:
                    block = 13; continue;
                case 7:
                    if (i5 != i2) { block = 11; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i6 = i5;
                    block = 13; continue;
                case 10:
                    i5 = i10;
                    block = 9; continue;
                case 11:
                    i5 = i2;
                    block = 9; continue;
                case 12:
                    i6 = i9;
                case 13:
                    o22 = api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc.$allocate();
                    l10 = Double.doubleToRawLongBits(((double[]) o1)[i4]);
                    i23 = i4 + 1;
                    l12 = Double.doubleToRawLongBits(((double[]) o1)[i23]);
                    o8 = ((Object[]) arg3)[i4];
                    l14 = Double.doubleToRawLongBits(((double[]) o8)[i3]);
                    l16 = Double.doubleToRawLongBits(((double[]) o8)[i2]);
                    o8 = ((Object[]) arg3)[i23];
                    l18 = Double.doubleToRawLongBits(((double[]) o8)[i3]);
                    l20 = Double.doubleToRawLongBits(((double[]) o8)[i2]);
                    o8 = o22;
                    i9 = i6;
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o8).$init(i9, Double.longBitsToDouble(l10), Double.longBitsToDouble(l12), Double.longBitsToDouble(l14), Double.longBitsToDouble(l16), Double.longBitsToDouble(l18), Double.longBitsToDouble(l20));
                    ((Object[]) o7)[i4] = o22;
                    i4 = i23;
                    block = 1; continue;
                case 14:
                    return;
            }
        }
    }

    /** getPos(DI)D */
    public static double getPos(Object self, double arg1, int arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mExtrapolate;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 16; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o2 = ((Object[]) o0)[i1];
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o2).mTime1);
                    i5 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l3));
                    if (i5 >= 0) { block = 11; continue; }
                case 2:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l3));
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o2).linear;
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    if (arg2 != 0) { block = 6; continue; }
                case 4:
                    l5 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o2).getLinearX(Double.longBitsToDouble(l3)));
                    oA3 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA3 = ((Object[]) oA3)[i1];
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA3).getLinearDX(Double.longBitsToDouble(l3)));
                case 5:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) + Double.longBitsToDouble(bits1));
                    return Double.longBitsToDouble(l5);
                case 6:
                    l5 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o2).getLinearY(Double.longBitsToDouble(l3)));
                    oA3 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA3 = ((Object[]) oA3)[i1];
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA3).getLinearDY(Double.longBitsToDouble(l3)));
                    block = 5; continue;
                case 7:
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o2).setPoint(Double.longBitsToDouble(l3));
                    if (arg2 != 0) { block = 10; continue; }
                case 8:
                    oA3 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA3 = ((Object[]) oA3)[i1];
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA3).getX());
                    oA3 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA3 = ((Object[]) oA3)[i1];
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA3).getDX());
                case 9:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(bits1));
                    return Double.longBitsToDouble(l2);
                case 10:
                    oA3 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA3 = ((Object[]) oA3)[i1];
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA3).getY());
                    oA3 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA3 = ((Object[]) oA3)[i1];
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA3).getDY());
                    block = 9; continue;
                case 11:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i2 = i2 + -1;
                    o2 = ((Object[]) o0)[i2];
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o2).mTime2);
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l2));
                    if (i2 <= 0) { block = 20; continue; }
                case 12:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 + -1;
                    o1 = ((Object[]) o0)[i1];
                    l1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o1).mTime2);
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l1));
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i3 = i3 + -1;
                    if (arg2 != 0) { block = 15; continue; }
                case 13:
                    oA3 = ((Object[]) o0)[i3];
                    l4 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA3).getLinearX(Double.longBitsToDouble(l1)));
                    oA3 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA3 = ((Object[]) oA3)[i3];
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA3).getLinearDX(Double.longBitsToDouble(l1)));
                case 14:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(bits1));
                    return Double.longBitsToDouble(l4);
                case 15:
                    oA3 = ((Object[]) o0)[i3];
                    l4 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA3).getLinearY(Double.longBitsToDouble(l1)));
                    oA3 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA3 = ((Object[]) oA3)[i3];
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA3).getLinearDY(Double.longBitsToDouble(l1)));
                    block = 14; continue;
                case 16:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o2 = ((Object[]) o0)[i1];
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o2).mTime1);
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l2));
                    if (i4 >= 0) { block = 18; continue; }
                case 17:
                    bits1 = l2;
                    block = 20; continue;
                case 18:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i2 = i2 + -1;
                    o2 = ((Object[]) o0)[i2];
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o2).mTime2);
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l2));
                    if (i2 <= 0) { block = 20; continue; }
                case 19:
                    iA1 = java.lang.reflect.Array.getLength(o0);
                    iA1 = iA1 + -1;
                    oA1 = ((Object[]) o0)[iA1];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).mTime2);
                case 20:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i1 >= i2) { block = 30; continue; }
                case 21:
                    o0 = ((Object[]) o0)[i1];
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).mTime2);
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l2));
                    if (i2 > 0) { block = 29; continue; }
                case 22:
                    i2 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).linear;
                    if (i2 == 0) { block = 26; continue; }
                case 23:
                    if (arg2 != 0) { block = 25; continue; }
                case 24:
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearX(Double.longBitsToDouble(bits1)));
                    return Double.longBitsToDouble(bits1);
                case 25:
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearY(Double.longBitsToDouble(bits1)));
                    return Double.longBitsToDouble(bits1);
                case 26:
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).setPoint(Double.longBitsToDouble(bits1));
                    if (arg2 != 0) { block = 28; continue; }
                case 27:
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA1 = ((Object[]) oA1)[i1];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).getX());
                    return Double.longBitsToDouble(bits1);
                case 28:
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA1 = ((Object[]) oA1)[i1];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).getY());
                    return Double.longBitsToDouble(bits1);
                case 29:
                    i1 = i1 + 1;
                    block = 20; continue;
                case 30:
                    bits1 = 9221120237041090560L;
                    return Double.longBitsToDouble(bits1);
            }
        }
    }

    /** getPos(D[D)V */
    public static void getPos$2(Object self, double arg1, Object arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        long l0 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mExtrapolate;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o3 = ((Object[]) o0)[i1];
                    l4 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).mTime1);
                    i6 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i6 >= 0) { block = 6; continue; }
                case 2:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l4));
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).linear;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    l6 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).getLinearX(Double.longBitsToDouble(l4)));
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i1];
                    l8 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearDX(Double.longBitsToDouble(l4)));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(bits1));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l8));
                    ((double[]) arg2)[i1] = Double.longBitsToDouble(l6);
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i1];
                    l6 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearY(Double.longBitsToDouble(l4)));
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i1];
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearDY(Double.longBitsToDouble(l4)));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(bits1));
                    ((double[]) arg2)[i2] = Double.longBitsToDouble(l6);
                    block = 5; continue;
                case 4:
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).setPoint(Double.longBitsToDouble(l4));
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i1];
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getX());
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i1];
                    l5 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getDX());
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(bits1));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l5));
                    ((double[]) arg2)[i1] = Double.longBitsToDouble(l3);
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i1];
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getY());
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i1];
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getDY());
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(bits1));
                    ((double[]) arg2)[i2] = Double.longBitsToDouble(l3);
                case 5:
                    return;
                case 6:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i3 = i3 - i2;
                    o3 = ((Object[]) o0)[i3];
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).mTime2);
                    i3 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l3));
                    if (i3 <= 0) { block = 15; continue; }
                case 7:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i3 = i3 - i2;
                    o3 = ((Object[]) o0)[i3];
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).mTime2);
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l3));
                    i7 = java.lang.reflect.Array.getLength(o0);
                    i7 = i7 - i2;
                    o0 = ((Object[]) o0)[i7];
                    i8 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).linear;
                    if (i8 == 0) { block = 9; continue; }
                case 8:
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearX(Double.longBitsToDouble(l3)));
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i7];
                    l8 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearDX(Double.longBitsToDouble(l3)));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l5));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(l8));
                    ((double[]) arg2)[i1] = Double.longBitsToDouble(bits1);
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA1 = ((Object[]) oA1)[i7];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).getLinearY(Double.longBitsToDouble(l3)));
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i7];
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearDY(Double.longBitsToDouble(l3)));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l0));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(l5));
                    ((double[]) arg2)[i2] = Double.longBitsToDouble(bits1);
                    block = 10; continue;
                case 9:
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).setPoint(Double.longBitsToDouble(bits1));
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA1 = ((Object[]) oA1)[i7];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).getX());
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i7];
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getDX());
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l5));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(l3));
                    ((double[]) arg2)[i1] = Double.longBitsToDouble(bits1);
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA1 = ((Object[]) oA1)[i7];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).getY());
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i7];
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getDY());
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l0));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(l5));
                    ((double[]) arg2)[i2] = Double.longBitsToDouble(bits1);
                case 10:
                    return;
                case 11:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o3 = ((Object[]) o0)[i1];
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).mTime1);
                    i5 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l3));
                    if (i5 >= 0) { block = 13; continue; }
                case 12:
                    bits1 = l3;
                case 13:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i3 = i3 - i2;
                    o3 = ((Object[]) o0)[i3];
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).mTime2);
                    i3 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l3));
                    if (i3 <= 0) { block = 15; continue; }
                case 14:
                    iA1 = java.lang.reflect.Array.getLength(o0);
                    iA1 = iA1 - i2;
                    oA1 = ((Object[]) o0)[iA1];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).mTime2);
                case 15:
                    i0 = i1;
                case 16:
                    o3 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    if (i0 >= i4) { block = 22; continue; }
                case 17:
                    o3 = ((Object[]) o3)[i0];
                    l4 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).mTime2);
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i4 > 0) { block = 21; continue; }
                case 18:
                    i4 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).linear;
                    if (i4 == 0) { block = 20; continue; }
                case 19:
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).getLinearX(Double.longBitsToDouble(bits1)));
                    ((double[]) arg2)[i1] = Double.longBitsToDouble(l3);
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o1)[i0];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearY(Double.longBitsToDouble(bits1)));
                    ((double[]) arg2)[i2] = Double.longBitsToDouble(bits1);
                    return;
                case 20:
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).setPoint(Double.longBitsToDouble(bits1));
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA1 = ((Object[]) oA1)[i0];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).getX());
                    ((double[]) arg2)[i1] = Double.longBitsToDouble(bits1);
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA1 = ((Object[]) oA1)[i0];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).getY());
                    ((double[]) arg2)[i2] = Double.longBitsToDouble(bits1);
                    return;
                case 21:
                    i0 = i0 + 1;
                    block = 16; continue;
                case 22:
                    return;
            }
        }
    }

    /** getPos(D[F)V */
    public static void getPos$3(Object self, double arg1, Object arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        long l0 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mExtrapolate;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o3 = ((Object[]) o0)[i1];
                    l4 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).mTime1);
                    i6 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i6 >= 0) { block = 6; continue; }
                case 2:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l4));
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).linear;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    l6 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).getLinearX(Double.longBitsToDouble(l4)));
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i1];
                    l8 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearDX(Double.longBitsToDouble(l4)));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(bits1));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l8));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    ((float[]) arg2)[i1] = Float.intBitsToFloat(i0);
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i1];
                    l6 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearY(Double.longBitsToDouble(l4)));
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i1];
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearDY(Double.longBitsToDouble(l4)));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(bits1));
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    ((float[]) arg2)[i2] = Float.intBitsToFloat(iA1);
                    block = 5; continue;
                case 4:
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).setPoint(Double.longBitsToDouble(l4));
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i1];
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getX());
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i1];
                    l5 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getDX());
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(bits1));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l5));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    ((float[]) arg2)[i1] = Float.intBitsToFloat(i0);
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i1];
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getY());
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i1];
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getDY());
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(bits1));
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    ((float[]) arg2)[i2] = Float.intBitsToFloat(iA1);
                case 5:
                    return;
                case 6:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i3 = i3 - i2;
                    o3 = ((Object[]) o0)[i3];
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).mTime2);
                    i3 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l3));
                    if (i3 <= 0) { block = 15; continue; }
                case 7:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i3 = i3 - i2;
                    o3 = ((Object[]) o0)[i3];
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).mTime2);
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l3));
                    i7 = java.lang.reflect.Array.getLength(o0);
                    i7 = i7 - i2;
                    o0 = ((Object[]) o0)[i7];
                    i8 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).linear;
                    if (i8 == 0) { block = 9; continue; }
                case 8:
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearX(Double.longBitsToDouble(l3)));
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i7];
                    l8 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearDX(Double.longBitsToDouble(l3)));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l5));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(l8));
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(bits1));
                    ((float[]) arg2)[i1] = Float.intBitsToFloat(iA1);
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA1 = ((Object[]) oA1)[i7];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).getLinearY(Double.longBitsToDouble(l3)));
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o0)[i7];
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearDY(Double.longBitsToDouble(l3)));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l0));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(l5));
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(bits1));
                    ((float[]) arg2)[i2] = Float.intBitsToFloat(iA1);
                    block = 10; continue;
                case 9:
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).setPoint(Double.longBitsToDouble(bits1));
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA1 = ((Object[]) oA1)[i7];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).getX());
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(bits1));
                    ((float[]) arg2)[i1] = Float.intBitsToFloat(iA1);
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA1 = ((Object[]) oA1)[i7];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).getY());
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(bits1));
                    ((float[]) arg2)[i2] = Float.intBitsToFloat(iA1);
                case 10:
                    return;
                case 11:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o3 = ((Object[]) o0)[i1];
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).mTime1);
                    i5 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l3));
                    if (i5 >= 0) { block = 13; continue; }
                case 12:
                    bits1 = l3;
                    block = 15; continue;
                case 13:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i3 = i3 - i2;
                    o3 = ((Object[]) o0)[i3];
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).mTime2);
                    i3 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l3));
                    if (i3 <= 0) { block = 15; continue; }
                case 14:
                    iA1 = java.lang.reflect.Array.getLength(o0);
                    iA1 = iA1 - i2;
                    oA1 = ((Object[]) o0)[iA1];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).mTime2);
                case 15:
                    i0 = i1;
                case 16:
                    o3 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    if (i0 >= i4) { block = 22; continue; }
                case 17:
                    o3 = ((Object[]) o3)[i0];
                    l4 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).mTime2);
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i4 > 0) { block = 21; continue; }
                case 18:
                    i4 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).linear;
                    if (i4 == 0) { block = 20; continue; }
                case 19:
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).getLinearX(Double.longBitsToDouble(bits1)));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    ((float[]) arg2)[i1] = Float.intBitsToFloat(i3);
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o1)[i0];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearY(Double.longBitsToDouble(bits1)));
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(bits1));
                    ((float[]) arg2)[i2] = Float.intBitsToFloat(iA1);
                    return;
                case 20:
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o3).setPoint(Double.longBitsToDouble(bits1));
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA1 = ((Object[]) oA1)[i0];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).getX());
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(bits1));
                    ((float[]) arg2)[i1] = Float.intBitsToFloat(iA1);
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA1 = ((Object[]) oA1)[i0];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).getY());
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(bits1));
                    ((float[]) arg2)[i2] = Float.intBitsToFloat(iA1);
                    return;
                case 21:
                    i0 = i0 + 1;
                    block = 16; continue;
                case 22:
                    return;
            }
        }
    }

    /** getSlope(DI)D */
    public static double getSlope(Object self, double arg1, int arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    i1 = 0;
                    o1 = null;
                    o2 = ((Object[]) o0)[i1];
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o2).mTime1);
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l2));
                    if (i4 >= 0) { block = 2; continue; }
                case 1:
                    bits1 = l2;
                case 2:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i2 = i2 + -1;
                    o2 = ((Object[]) o0)[i2];
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o2).mTime2);
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l2));
                    if (i2 <= 0) { block = 4; continue; }
                case 3:
                    iA1 = java.lang.reflect.Array.getLength(o0);
                    iA1 = iA1 + -1;
                    oA1 = ((Object[]) o0)[iA1];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).mTime2);
                case 4:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i1 >= i2) { block = 14; continue; }
                case 5:
                    o0 = ((Object[]) o0)[i1];
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).mTime2);
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l2));
                    if (i2 > 0) { block = 13; continue; }
                case 6:
                    i2 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).linear;
                    if (i2 == 0) { block = 10; continue; }
                case 7:
                    if (arg2 != 0) { block = 9; continue; }
                case 8:
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearDX(Double.longBitsToDouble(bits1)));
                    return Double.longBitsToDouble(bits1);
                case 9:
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearDY(Double.longBitsToDouble(bits1)));
                    return Double.longBitsToDouble(bits1);
                case 10:
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).setPoint(Double.longBitsToDouble(bits1));
                    if (arg2 != 0) { block = 12; continue; }
                case 11:
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA1 = ((Object[]) oA1)[i1];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).getDX());
                    return Double.longBitsToDouble(bits1);
                case 12:
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA1 = ((Object[]) oA1)[i1];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).getDY());
                    return Double.longBitsToDouble(bits1);
                case 13:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 14:
                    bits1 = 9221120237041090560L;
                    return Double.longBitsToDouble(bits1);
            }
        }
    }

    /** getSlope(D[D)V */
    public static void getSlope$2(Object self, double arg1, Object arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    i1 = 0;
                    o1 = null;
                    o2 = ((Object[]) o0)[i1];
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o2).mTime1);
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l2));
                    i5 = 1;
                    if (i4 >= 0) { block = 2; continue; }
                case 1:
                    bits1 = l2;
                    block = 4; continue;
                case 2:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i2 = i2 - i5;
                    o2 = ((Object[]) o0)[i2];
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o2).mTime2);
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l2));
                    if (i2 <= 0) { block = 4; continue; }
                case 3:
                    iA1 = java.lang.reflect.Array.getLength(o0);
                    iA1 = iA1 - i5;
                    oA1 = ((Object[]) o0)[iA1];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).mTime2);
                case 4:
                    i0 = i1;
                case 5:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i0 >= i3) { block = 11; continue; }
                case 6:
                    o2 = ((Object[]) o2)[i0];
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o2).mTime2);
                    i3 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l3));
                    if (i3 > 0) { block = 10; continue; }
                case 7:
                    i3 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o2).linear;
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o2).getLinearDX(Double.longBitsToDouble(bits1)));
                    ((double[]) arg2)[i1] = Double.longBitsToDouble(l2);
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    o0 = ((Object[]) o1)[i0];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).getLinearDY(Double.longBitsToDouble(bits1)));
                    ((double[]) arg2)[i5] = Double.longBitsToDouble(bits1);
                    return;
                case 9:
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o2).setPoint(Double.longBitsToDouble(bits1));
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA1 = ((Object[]) oA1)[i0];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).getDX());
                    ((double[]) arg2)[i1] = Double.longBitsToDouble(bits1);
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mArcs;
                    oA1 = ((Object[]) oA1)[i0];
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) oA1).getDY());
                    ((double[]) arg2)[i5] = Double.longBitsToDouble(bits1);
                    return;
                case 10:
                    i0 = i0 + 1;
                    block = 5; continue;
                case 11:
                    return;
            }
        }
    }

    /** getTimePoints()[D */
    public static Object getTimePoints(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) self).mTime;
        return o0;
    }
}
