package androidx.appcompat.widget;

/** AppCompatPopupWindow.java */
class AppCompatPopupWindow extends android.widget.PopupWindow {
    private static final boolean COMPAT_OVERLAP_ANCHOR;
    private boolean mOverlapAnchor;

    static {
        COMPAT_OVERLAP_ANCHOR = false;
    }

    public AppCompatPopupWindow(android.content.Context context, android.util.AttributeSet attributeSet, int value) {
        super(context, attributeSet, value);
        this.init(context, attributeSet, value, 0);
    }

    public AppCompatPopupWindow(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2) {
        super(context, attributeSet, value, value2);
        this.init(context, attributeSet, value, value2);
    }

    private void init(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2) {
        int[] array = androidx.appcompat.R.styleable.PopupWindow;
        androidx.appcompat.widget.TintTypedArray tintTypedArray = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(context, attributeSet, array, value, value2);
        int value3 = androidx.appcompat.R.styleable.PopupWindow_overlapAnchor;
        boolean flag = tintTypedArray.hasValue(value3);
        if (!flag) {
            int value4 = androidx.appcompat.R.styleable.PopupWindow_android_popupBackground;
            android.graphics.drawable.Drawable drawable = tintTypedArray.getDrawable(value4);
            this.setBackgroundDrawable(drawable);
            tintTypedArray.recycle();
            return;
        }
        int value5 = androidx.appcompat.R.styleable.PopupWindow_overlapAnchor;
        boolean flag2 = tintTypedArray.getBoolean(value5, false);
        this.setSupportOverlapAnchor(flag2);
        int value6 = androidx.appcompat.R.styleable.PopupWindow_android_popupBackground;
        android.graphics.drawable.Drawable drawable2 = tintTypedArray.getDrawable(value6);
        this.setBackgroundDrawable(drawable2);
        tintTypedArray.recycle();
    }

    private void setSupportOverlapAnchor(boolean flag) {
        boolean flag2 = androidx.appcompat.widget.AppCompatPopupWindow.COMPAT_OVERLAP_ANCHOR;
        if (!flag2) {
            androidx.core.widget.PopupWindowCompat.setOverlapAnchor((android.widget.PopupWindow) this, flag);
            return;
        }
        this.mOverlapAnchor = flag;
    }

    public void showAsDropDown(android.view.View view, int value, int value2) {
        boolean flag = androidx.appcompat.widget.AppCompatPopupWindow.COMPAT_OVERLAP_ANCHOR;
        if (!flag) {
            super.showAsDropDown(view, value, value2);
            return;
        }
        boolean flag2 = this.mOverlapAnchor;
        if (!flag2) {
            super.showAsDropDown(view, value, value2);
            return;
        }
        int value3 = view.getHeight();
        int value4 = (value2 - value3);
        super.showAsDropDown(view, value, value4);
    }

    public void showAsDropDown(android.view.View view, int value, int value2, int value3) {
        boolean flag = androidx.appcompat.widget.AppCompatPopupWindow.COMPAT_OVERLAP_ANCHOR;
        if (!flag) {
            super.showAsDropDown(view, value, value2, value3);
            return;
        }
        boolean flag2 = this.mOverlapAnchor;
        if (!flag2) {
            super.showAsDropDown(view, value, value2, value3);
            return;
        }
        int value4 = view.getHeight();
        int value5 = (value2 - value4);
        super.showAsDropDown(view, value, value5, value3);
    }

    public void update(android.view.View view, int value, int value2, int value3, int value4) {
        boolean flag = androidx.appcompat.widget.AppCompatPopupWindow.COMPAT_OVERLAP_ANCHOR;
        if (!flag) {
            super.update(view, value, value2, value3, value4);
            return;
        }
        boolean flag2 = this.mOverlapAnchor;
        if (!flag2) {
            super.update(view, value, value2, value3, value4);
            return;
        }
        int value5 = view.getHeight();
        int value6 = (value2 - value5);
        super.update(view, value, value6, value3, value4);
    }
}
