package lowered.com.google.android.material.snackbar;

/** com.google.android.material.snackbar.Snackbar$SnackbarLayout */
public final class Snackbar$SnackbarLayout {

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).$init(arg1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).$init(arg1, arg2);
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).$parent$onMeasure(arg1, arg2);
                    arg1 = ((api.android.view.ViewGroup) self).getChildCount();
                    arg2 = ((api.android.view.View) self).getMeasuredWidth();
                    i0 = ((api.android.view.View) self).getPaddingLeft();
                    arg2 = arg2 - i0;
                    i0 = ((api.android.view.View) self).getPaddingRight();
                    arg2 = arg2 - i0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= arg1) { block = 5; continue; }
                case 2:
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    o2 = ((api.android.view.View) o1).getLayoutParams();
                    i2 = ((api.android.view.ViewGroup$LayoutParams) o2).width;
                    i3 = -1;
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    i2 = 0x40000000;
                    i3 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, i2);
                    i4 = ((api.android.view.View) o1).getMeasuredHeight();
                    i2 = api.android.view.View$MeasureSpec.makeMeasureSpec(i4, i2);
                    ((api.android.view.View) o1).measure(i3, i2);
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** setBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackground(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).$parent$setBackground(arg1);
        return;
    }

    /** setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackgroundDrawable(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).$parent$setBackgroundDrawable(arg1);
        return;
    }

    /** setBackgroundTintList(Landroid/content/res/ColorStateList;)V */
    public static void setBackgroundTintList(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).$parent$setBackgroundTintList(arg1);
        return;
    }

    /** setBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setBackgroundTintMode(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).$parent$setBackgroundTintMode(arg1);
        return;
    }

    /** setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V */
    public static void setLayoutParams(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).$parent$setLayoutParams(arg1);
        return;
    }

    /** setOnClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setOnClickListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) self).$parent$setOnClickListener(arg1);
        return;
    }
}
