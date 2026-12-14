package androidx.drawerlayout.widget;

/** DrawerLayout.java */
public class DrawerLayout$LayoutParams extends android.view.ViewGroup.MarginLayoutParams {
    private static final int FLAG_IS_CLOSING = 4;
    private static final int FLAG_IS_OPENED = 1;
    private static final int FLAG_IS_OPENING = 2;
    public int gravity;
    boolean isPeeking;
    float onScreen;
    int openState;

    public DrawerLayout$LayoutParams(int value, int value2) {
        super(value, value2);
        this.gravity = 0;
    }

    public DrawerLayout$LayoutParams(int value, int value2, int value3) {
        this(value, value2);
        this.gravity = value3;
    }

    public DrawerLayout$LayoutParams(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gravity = 0;
        int[] array = androidx.drawerlayout.widget.DrawerLayout.LAYOUT_ATTRS;
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(attributeSet, array);
        int value = typedArray.getInt(0, 0);
        this.gravity = value;
        typedArray.recycle();
    }

    public DrawerLayout$LayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.gravity = 0;
    }

    public DrawerLayout$LayoutParams(android.view.ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.gravity = 0;
    }

    public DrawerLayout$LayoutParams(androidx.drawerlayout.widget.DrawerLayout$LayoutParams layoutParams) {
        super((android.view.ViewGroup.MarginLayoutParams) layoutParams);
        this.gravity = 0;
        int value = layoutParams.gravity;
        this.gravity = value;
    }
}
