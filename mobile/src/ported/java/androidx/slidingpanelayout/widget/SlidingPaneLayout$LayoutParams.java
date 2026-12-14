package androidx.slidingpanelayout.widget;

/** SlidingPaneLayout.java */
public class SlidingPaneLayout$LayoutParams extends android.view.ViewGroup.MarginLayoutParams {
    private static final int[] ATTRS;
    android.graphics.Paint dimPaint;
    boolean dimWhenOffset;
    boolean slideable;
    public float weight;

    static {
        int[] array = new int[] {0x1010181};
        ATTRS = array;
    }

    public SlidingPaneLayout$LayoutParams() {
        super(-1, -1);
        this.weight = 0.0f;
    }

    public SlidingPaneLayout$LayoutParams(int value, int value2) {
        super(value, value2);
        this.weight = 0.0f;
    }

    public SlidingPaneLayout$LayoutParams(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.weight = 0.0f;
        int[] array = androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.ATTRS;
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(attributeSet, array);
        float value = typedArray.getFloat(0, 0.0f);
        this.weight = value;
        typedArray.recycle();
    }

    public SlidingPaneLayout$LayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.weight = 0.0f;
    }

    public SlidingPaneLayout$LayoutParams(android.view.ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.weight = 0.0f;
    }

    public SlidingPaneLayout$LayoutParams(androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams layoutParams) {
        super((android.view.ViewGroup.MarginLayoutParams) layoutParams);
        this.weight = 0.0f;
        float value = layoutParams.weight;
        this.weight = value;
    }
}
