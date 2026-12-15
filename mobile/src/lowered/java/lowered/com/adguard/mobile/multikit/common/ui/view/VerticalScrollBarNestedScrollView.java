package lowered.com.adguard.mobile.multikit.common.ui.view;

/** VerticalScrollBarNestedScrollView.kt (com.adguard.mobile.multikit.common.ui.view.VerticalScrollBarNestedScrollView) */
public final class VerticalScrollBarNestedScrollView {

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.com.adguard.mobile.multikit.common.ui.view.VerticalScrollBarNestedScrollView) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.androidx.core.widget.NestedScrollView) self).$init(context, attrs, defStyleAttr);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.i3.b.k0;
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.VerticalScrollBarNestedScrollView) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** computeVerticalScrollExtent()I */
    public static int computeVerticalScrollExtent(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.widget.NestedScrollView) self).$parent$computeVerticalScrollRange();
        i0 = i0 / 3;
        return i0;
    }

    /** computeVerticalScrollOffset()I */
    public static int computeVerticalScrollOffset(Object self) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).$parent$computeVerticalScrollOffset();
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.view.VerticalScrollBarNestedScrollView) self).computeVerticalScrollRange();
                    i2 = ((api.android.view.View) self).getHeight();
                    i1 = i1 - i2;
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.view.VerticalScrollBarNestedScrollView) self).computeVerticalScrollRange();
                    i3 = ((api.com.adguard.mobile.multikit.common.ui.view.VerticalScrollBarNestedScrollView) self).computeVerticalScrollExtent();
                    i2 = i2 - i3;
                    i3 = 0;
                    o3 = null;
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    return i3;
                case 2:
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i2 = 0;
                    o2 = null;
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return i3;
                case 4:
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    return i0;
            }
        }
    }

    /** computeVerticalScrollRange()I */
    public static int computeVerticalScrollRange(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).$parent$computeVerticalScrollRange();
                    i1 = ((api.android.view.View) self).getHeight();
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    return i0;
            }
        }
    }
}
