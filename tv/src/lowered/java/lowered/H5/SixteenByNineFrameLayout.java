package lowered.H5;

/** SixteenByNineFrameLayout.kt (H5.b) */
public final class SixteenByNineFrameLayout {

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object context, Object attrs) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        i0 = 0;
        o0 = null;
        ((api.H5.SixteenByNineFrameLayout) self).$init(context, attrs, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.android.widget.FrameLayout) self).$init(context, attrs, defStyleAttr);
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int widthMeasureSpec, int heightMeasureSpec) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getLayoutParams();
                    i0 = ((api.android.view.ViewGroup$LayoutParams) o0).height;
                    i1 = -2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    heightMeasureSpec = api.android.view.View$MeasureSpec.getSize(widthMeasureSpec);
                    heightMeasureSpec = heightMeasureSpec * 9;
                    heightMeasureSpec = heightMeasureSpec / 16;
                    i0 = 0x40000000;
                    heightMeasureSpec = api.android.view.View$MeasureSpec.makeMeasureSpec(heightMeasureSpec, i0);
                    ((api.android.widget.FrameLayout) self).$parent$onMeasure(widthMeasureSpec, heightMeasureSpec);
                    block = 3; continue;
                case 2:
                    ((api.android.widget.FrameLayout) self).$parent$onMeasure(widthMeasureSpec, heightMeasureSpec);
                case 3:
                    return;
            }
        }
    }
}
