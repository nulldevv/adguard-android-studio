package lowered.androidx.constraintlayout.utils.widget;

/** androidx.constraintlayout.utils.widget.ImageFilterButton$1 */
public final class ImageFilterButton$1 {
    /** Landroidx/constraintlayout/utils/widget/ImageFilterButton; */
    public Object this$0;

    /** <init>(Landroidx/constraintlayout/utils/widget/ImageFilterButton;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.utils.widget.ImageFilterButton$1) self).this$0 = arg1;
        ((api.android.view.ViewOutlineProvider) self).$init();
        return;
    }

    /** getOutline(Landroid/view/View;Landroid/graphics/Outline;)V */
    public static void getOutline(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        arg1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterButton$1) self).this$0;
        i3 = ((api.android.view.View) arg1).getWidth();
        arg1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterButton$1) self).this$0;
        i4 = ((api.android.view.View) arg1).getHeight();
        iA1 = api.java.lang.Math.min(i3, i4);
        iA1 = Float.floatToRawIntBits((float) iA1);
        o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterButton$1) self).this$0;
        i0 = Float.floatToRawIntBits(api.androidx.constraintlayout.utils.widget.ImageFilterButton.access$000(o0));
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i0));
        i0 = 0x40000000;
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i0));
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        o0 = arg2;
        ((api.android.graphics.Outline) o0).setRoundRect(i1, i2, i3, i4, Float.intBitsToFloat(i5));
        return;
    }
}
