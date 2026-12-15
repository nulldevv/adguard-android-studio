package lowered.androidx.window.embedding;

/** SplitPairRule.kt (androidx.window.embedding.SplitPairRule) */
public final class SplitPairRule {
    public boolean clearTop;
    /** Ljava/util/Set; */
    public Object filters;
    public boolean finishPrimaryWithSecondary;
    public boolean finishSecondaryWithPrimary;

    /** <init>(Ljava/util/Set;ZZZIIFI)V */
    public static void initialize(Object self, Object filters, int finishPrimaryWithSecondary, int finishSecondaryWithPrimary, int clearTop, int minWidth, int minSmallestWidth, float splitRatio, int layoutDir) throws Throwable {
        int bits7 = Float.floatToRawIntBits(splitRatio);
        Object o0 = null;
        o0 = "filters";
        api.kotlin.jvm.internal.Intrinsics.g(filters, o0);
        ((api.androidx.window.embedding.SplitRule) self).$init(minWidth, minSmallestWidth, Float.intBitsToFloat(bits7), layoutDir);
        ((api.androidx.window.embedding.SplitPairRule) self).finishPrimaryWithSecondary = finishPrimaryWithSecondary;
        ((api.androidx.window.embedding.SplitPairRule) self).finishSecondaryWithPrimary = finishSecondaryWithPrimary;
        ((api.androidx.window.embedding.SplitPairRule) self).clearTop = clearTop;
        filters = api.f7.q.d1(filters);
        ((api.androidx.window.embedding.SplitPairRule) self).filters = filters;
        return;
    }

    /** <init>(Ljava/util/Set;ZZZIIFIILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, float arg7, int arg8, int arg9, Object arg10) throws Throwable {
        int bits7 = Float.floatToRawIntBits(arg7);
        Object o2 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg9;
                    i1 = i0 & 2;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = arg2;
                case 3:
                    i3 = i0 & 4;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    i3 = 1;
                    block = 6; continue;
                case 5:
                    i3 = arg3;
                case 6:
                    i4 = i0 & 8;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    i4 = i2;
                    block = 9; continue;
                case 8:
                    i4 = arg4;
                case 9:
                    i5 = i0 & 16;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    i5 = i2;
                    block = 12; continue;
                case 11:
                    i5 = arg5;
                case 12:
                    i6 = i0 & 32;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i2 = arg6;
                case 15:
                    i6 = i0 & 64;
                    if (i6 == 0) { block = 17; continue; }
                case 16:
                    i6 = 0x3f000000;
                    block = 18; continue;
                case 17:
                    i6 = bits7;
                case 18:
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    i0 = 3;
                    block = 21; continue;
                case 20:
                    i0 = arg8;
                case 21:
                    oA2 = self;
                    oA3 = arg1;
                    arg4 = i1;
                    arg5 = i3;
                    arg6 = i4;
                    bits7 = i5;
                    arg8 = i2;
                    arg9 = i6;
                    iA10 = i0;
                    ((api.androidx.window.embedding.SplitPairRule) oA2).$init(oA3, arg4, arg5, arg6, bits7, arg8, Float.intBitsToFloat(arg9), iA10);
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.androidx.window.embedding.SplitPairRule ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i1 = ((api.androidx.window.embedding.SplitRule) self).$parent$$equals(other);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.androidx.window.embedding.SplitPairRule) self).filters;
                    other = bridge.Runtime.cast(other, api.androidx.window.embedding.SplitPairRule.class);
                    o3 = ((api.androidx.window.embedding.SplitPairRule) other).filters;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.androidx.window.embedding.SplitPairRule) self).finishPrimaryWithSecondary;
                    i3 = ((api.androidx.window.embedding.SplitPairRule) other).finishPrimaryWithSecondary;
                    if (i1 == i3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.androidx.window.embedding.SplitPairRule) self).finishSecondaryWithPrimary;
                    i3 = ((api.androidx.window.embedding.SplitPairRule) other).finishSecondaryWithPrimary;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.androidx.window.embedding.SplitPairRule) self).clearTop;
                    iA1 = ((api.androidx.window.embedding.SplitPairRule) other).clearTop;
                    if (i1 == iA1) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    return i0;
            }
        }
    }

    /** getClearTop()Z */
    public static int getClearTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.window.embedding.SplitPairRule) self).clearTop;
        return i0;
    }

    /** getFilters()Ljava/util/Set; */
    public static Object getFilters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.embedding.SplitPairRule) self).filters;
        return o0;
    }

    /** getFinishPrimaryWithSecondary()Z */
    public static int getFinishPrimaryWithSecondary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.window.embedding.SplitPairRule) self).finishPrimaryWithSecondary;
        return i0;
    }

    /** getFinishSecondaryWithPrimary()Z */
    public static int getFinishSecondaryWithPrimary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.window.embedding.SplitPairRule) self).finishSecondaryWithPrimary;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.window.embedding.SplitRule) self).$parent$$hashCode();
        i0 = i0 * 31;
        o1 = ((api.androidx.window.embedding.SplitPairRule) self).filters;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.androidx.window.embedding.SplitPairRule) self).finishPrimaryWithSecondary;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.androidx.window.embedding.SplitPairRule) self).finishSecondaryWithPrimary;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.androidx.window.embedding.SplitPairRule) self).clearTop;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** plus$window_release(Landroidx/window/embedding/SplitPairFilter;)Landroidx/window/embedding/SplitPairRule; */
    public static Object plus(Object self, Object filter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = "filter";
        api.kotlin.jvm.internal.Intrinsics.g(filter, o0);
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        o1 = ((api.androidx.window.embedding.SplitPairRule) self).filters;
        ((api.java.util.Set) o0).addAll(o1);
        ((api.java.util.Set) o0).add(filter);
        filter = api.androidx.window.embedding.SplitPairRule.$allocate();
        o3 = api.f7.q.d1(o0);
        i4 = ((api.androidx.window.embedding.SplitPairRule) self).finishPrimaryWithSecondary;
        i5 = ((api.androidx.window.embedding.SplitPairRule) self).finishSecondaryWithPrimary;
        i6 = ((api.androidx.window.embedding.SplitPairRule) self).clearTop;
        i7 = ((api.androidx.window.embedding.SplitRule) self).getMinWidth();
        i8 = ((api.androidx.window.embedding.SplitRule) self).getMinSmallestWidth();
        i9 = Float.floatToRawIntBits(((api.androidx.window.embedding.SplitRule) self).getSplitRatio());
        i10 = ((api.androidx.window.embedding.SplitRule) self).getLayoutDirection();
        o2 = filter;
        ((api.androidx.window.embedding.SplitPairRule) o2).$init(o3, i4, i5, i6, i7, i8, Float.intBitsToFloat(i9), i10);
        return filter;
    }
}
