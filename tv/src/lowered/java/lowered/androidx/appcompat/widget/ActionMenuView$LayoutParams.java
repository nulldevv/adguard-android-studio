package lowered.androidx.appcompat.widget;

/** ActionMenuView.java (androidx.appcompat.widget.ActionMenuView$LayoutParams) */
public final class ActionMenuView$LayoutParams {
    public int cellsUsed;
    public boolean expandable;
    public boolean expanded;
    public int extraPixels;
    public boolean isOverflowButton;
    public boolean preventEdgeOffset;

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        ((api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) self).$init(arg1, arg2);
        arg1 = 0;
        oA1 = null;
        ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) self).isOverflowButton = arg1;
        return;
    }

    /** <init>(IIZ)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        ((api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) self).$init(arg1, arg2);
        ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) self).isOverflowButton = arg3;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Landroid/view/ViewGroup$LayoutParams;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) self).$init(arg1);
        return;
    }

    /** <init>(Landroidx/appcompat/widget/ActionMenuView$LayoutParams;)V */
    public static void initialize$5(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) self).$init(arg1);
        iA1 = ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) arg1).isOverflowButton;
        ((api.androidx.appcompat.widget.ActionMenuView$LayoutParams) self).isOverflowButton = iA1;
        return;
    }
}
