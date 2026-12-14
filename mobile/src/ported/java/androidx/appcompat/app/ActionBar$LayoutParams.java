package androidx.appcompat.app;

/** ActionBar.java */
public class ActionBar$LayoutParams extends android.view.ViewGroup.MarginLayoutParams {
    public int gravity;

    public ActionBar$LayoutParams(int value) {
        this(-2, -1, value);
    }

    public ActionBar$LayoutParams(int value, int value2) {
        super(value, value2);
        this.gravity = 0x800013;
    }

    public ActionBar$LayoutParams(int value, int value2, int value3) {
        super(value, value2);
        this.gravity = value3;
    }

    public ActionBar$LayoutParams(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gravity = 0;
        int[] array = androidx.appcompat.R.styleable.ActionBarLayout;
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(attributeSet, array);
        int value = androidx.appcompat.R.styleable.ActionBarLayout_android_layout_gravity;
        int value2 = typedArray.getInt(value, 0);
        this.gravity = value2;
        typedArray.recycle();
    }

    public ActionBar$LayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.gravity = 0;
    }

    public ActionBar$LayoutParams(androidx.appcompat.app.ActionBar$LayoutParams layoutParams) {
        super((android.view.ViewGroup.MarginLayoutParams) layoutParams);
        this.gravity = 0;
        int value = layoutParams.gravity;
        this.gravity = value;
    }
}
