package lowered.androidx.window.embedding;

/** SplitPlaceholderRule.kt (androidx.window.embedding.SplitPlaceholderRule) */
public final class SplitPlaceholderRule {
    /** Ljava/util/Set; */
    public Object filters;
    /** Landroid/content/Intent; */
    public Object placeholderIntent;

    /** <init>(Ljava/util/Set;Landroid/content/Intent;IIFI)V */
    public static void initialize(Object self, Object filters, Object placeholderIntent, int minWidth, int minSmallestWidth, float splitRatio, int layoutDirection) throws Throwable {
        int bits5 = Float.floatToRawIntBits(splitRatio);
        Object o0 = null;
        o0 = "filters";
        api.kotlin.jvm.internal.Intrinsics.g(filters, o0);
        o0 = "placeholderIntent";
        api.kotlin.jvm.internal.Intrinsics.g(placeholderIntent, o0);
        ((api.androidx.window.embedding.SplitRule) self).$init(minWidth, minSmallestWidth, Float.intBitsToFloat(bits5), layoutDirection);
        ((api.androidx.window.embedding.SplitPlaceholderRule) self).placeholderIntent = placeholderIntent;
        filters = api.f7.q.d1(filters);
        ((api.androidx.window.embedding.SplitPlaceholderRule) self).filters = filters;
        return;
    }

    /** <init>(Ljava/util/Set;Landroid/content/Intent;IIFIILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4, float arg5, int arg6, int arg7, Object arg8) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg7 & 4;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i5 = i1;
                    block = 3; continue;
                case 2:
                    i5 = arg3;
                case 3:
                    i0 = arg7 & 8;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i6 = i1;
                    block = 6; continue;
                case 5:
                    i6 = arg4;
                case 6:
                    i0 = arg7 & 16;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = 0x3f000000;
                    i7 = i0;
                    block = 9; continue;
                case 8:
                    i7 = bits5;
                case 9:
                    i0 = arg7 & 32;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    i0 = 3;
                    i8 = i0;
                    block = 12; continue;
                case 11:
                    i8 = arg6;
                case 12:
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    ((api.androidx.window.embedding.SplitPlaceholderRule) o2).$init(o3, o4, i5, i6, Float.intBitsToFloat(i7), i8);
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.androidx.window.embedding.SplitPlaceholderRule ? 1 : 0);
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
                    i1 = ((api.androidx.window.embedding.SplitRule) self).$parent$$equals(other);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.androidx.window.embedding.SplitPlaceholderRule) self).filters;
                    other = bridge.Runtime.cast(other, api.androidx.window.embedding.SplitPlaceholderRule.class);
                    o3 = ((api.androidx.window.embedding.SplitPlaceholderRule) other).filters;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.androidx.window.embedding.SplitPlaceholderRule) self).placeholderIntent;
                    other = ((api.androidx.window.embedding.SplitPlaceholderRule) other).placeholderIntent;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    return i0;
            }
        }
    }

    /** getFilters()Ljava/util/Set; */
    public static Object getFilters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.embedding.SplitPlaceholderRule) self).filters;
        return o0;
    }

    /** getPlaceholderIntent()Landroid/content/Intent; */
    public static Object getPlaceholderIntent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.embedding.SplitPlaceholderRule) self).placeholderIntent;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.window.embedding.SplitRule) self).$parent$$hashCode();
        i0 = i0 * 31;
        o1 = ((api.androidx.window.embedding.SplitPlaceholderRule) self).filters;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.androidx.window.embedding.SplitPlaceholderRule) self).placeholderIntent;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** plus$window_release(Landroidx/window/embedding/ActivityFilter;)Landroidx/window/embedding/SplitPlaceholderRule; */
    public static Object plus(Object self, Object filter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "filter";
        api.kotlin.jvm.internal.Intrinsics.g(filter, o0);
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        o1 = ((api.androidx.window.embedding.SplitPlaceholderRule) self).filters;
        ((api.java.util.Set) o0).addAll(o1);
        ((api.java.util.Set) o0).add(filter);
        filter = api.androidx.window.embedding.SplitPlaceholderRule.$allocate();
        o3 = api.f7.q.d1(o0);
        o4 = ((api.androidx.window.embedding.SplitPlaceholderRule) self).placeholderIntent;
        i5 = ((api.androidx.window.embedding.SplitRule) self).getMinWidth();
        i6 = ((api.androidx.window.embedding.SplitRule) self).getMinSmallestWidth();
        i7 = Float.floatToRawIntBits(((api.androidx.window.embedding.SplitRule) self).getSplitRatio());
        i8 = ((api.androidx.window.embedding.SplitRule) self).getLayoutDirection();
        o2 = filter;
        ((api.androidx.window.embedding.SplitPlaceholderRule) o2).$init(o3, o4, i5, i6, Float.intBitsToFloat(i7), i8);
        return filter;
    }
}
