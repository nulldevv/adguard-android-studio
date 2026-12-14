package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.Toolbar$LayoutParams */
public final class Toolbar$LayoutParams {
    public static final int CUSTOM = 0;
    public static final int EXPANDED = 2;
    public static final int SYSTEM = 1;
    public int mViewType;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = -2;
        i1 = -1;
        ((api.androidx.appcompat.widget.Toolbar$LayoutParams) self).$init(i0, i1, arg1);
        return;
    }

    /** <init>(II)V */
    public static void initialize$2(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        ((api.androidx.appcompat.app.ActionBar$LayoutParams) self).$init(arg1, arg2);
        arg1 = 0;
        oA1 = null;
        ((api.androidx.appcompat.widget.Toolbar$LayoutParams) self).mViewType = arg1;
        arg1 = 0x800013;
        ((api.androidx.appcompat.app.ActionBar$LayoutParams) self).gravity = arg1;
        return;
    }

    /** <init>(III)V */
    public static void initialize$3(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null;
        ((api.androidx.appcompat.app.ActionBar$LayoutParams) self).$init(arg1, arg2);
        arg1 = 0;
        oA1 = null;
        ((api.androidx.appcompat.widget.Toolbar$LayoutParams) self).mViewType = arg1;
        ((api.androidx.appcompat.app.ActionBar$LayoutParams) self).gravity = arg3;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.app.ActionBar$LayoutParams) self).$init(arg1, arg2);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.widget.Toolbar$LayoutParams) self).mViewType = iA1;
        return;
    }

    /** <init>(Landroid/view/ViewGroup$LayoutParams;)V */
    public static void initialize$5(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.app.ActionBar$LayoutParams) self).$init(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.widget.Toolbar$LayoutParams) self).mViewType = iA1;
        return;
    }

    /** <init>(Landroid/view/ViewGroup$MarginLayoutParams;)V */
    public static void initialize$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.app.ActionBar$LayoutParams) self).$init(arg1);
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.Toolbar$LayoutParams) self).mViewType = i0;
        ((api.androidx.appcompat.widget.Toolbar$LayoutParams) self).copyMarginsFromCompat(arg1);
        return;
    }

    /** <init>(Landroidx/appcompat/app/ActionBar$LayoutParams;)V */
    public static void initialize$7(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.app.ActionBar$LayoutParams) self).$init$2(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.widget.Toolbar$LayoutParams) self).mViewType = iA1;
        return;
    }

    /** <init>(Landroidx/appcompat/widget/Toolbar$LayoutParams;)V */
    public static void initialize$8(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.androidx.appcompat.app.ActionBar$LayoutParams) self).$init$2(arg1);
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.Toolbar$LayoutParams) self).mViewType = i0;
        iA1 = ((api.androidx.appcompat.widget.Toolbar$LayoutParams) arg1).mViewType;
        ((api.androidx.appcompat.widget.Toolbar$LayoutParams) self).mViewType = iA1;
        return;
    }

    /** copyMarginsFromCompat(Landroid/view/ViewGroup$MarginLayoutParams;)V */
    public static void copyMarginsFromCompat(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).leftMargin;
        ((api.android.view.ViewGroup$MarginLayoutParams) self).leftMargin = i0;
        i0 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).topMargin;
        ((api.android.view.ViewGroup$MarginLayoutParams) self).topMargin = i0;
        i0 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).rightMargin;
        ((api.android.view.ViewGroup$MarginLayoutParams) self).rightMargin = i0;
        iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).bottomMargin;
        ((api.android.view.ViewGroup$MarginLayoutParams) self).bottomMargin = iA1;
        return;
    }
}
