package androidx.viewpager.widget;

/** ViewPager.java */
public class ViewPager$LayoutParams extends android.view.ViewGroup.LayoutParams {
    int childIndex;
    public int gravity;
    public boolean isDecor;
    boolean needsMeasure;
    int position;
    float widthFactor;

    public ViewPager$LayoutParams() {
        super(-1, -1);
        this.widthFactor = 0.0f;
    }

    public ViewPager$LayoutParams(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.widthFactor = 0.0f;
        int[] array = androidx.viewpager.widget.ViewPager.LAYOUT_ATTRS;
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(attributeSet, array);
        int value = typedArray.getInteger(0, 48);
        this.gravity = value;
        typedArray.recycle();
    }
}
