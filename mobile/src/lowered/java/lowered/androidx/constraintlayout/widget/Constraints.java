package lowered.androidx.constraintlayout.widget;

/** androidx.constraintlayout.widget.Constraints */
public final class Constraints {
    public static final String TAG = "Constraints";
    /** Landroidx/constraintlayout/widget/ConstraintSet; */
    public Object myConstraintSet;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1);
        iA1 = 8;
        ((api.android.view.View) self).$parent$setVisibility(iA1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1, arg2);
        ((api.androidx.constraintlayout.widget.Constraints) self).init(arg2);
        iA1 = 8;
        ((api.android.view.View) self).$parent$setVisibility(iA1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1, arg2, arg3);
        ((api.androidx.constraintlayout.widget.Constraints) self).init(arg2);
        iA1 = 8;
        ((api.android.view.View) self).$parent$setVisibility(iA1);
        return;
    }

    /** init(Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = "Constraints";
        o0 = " ################# init";
        api.android.util.Log.v(arg1, o0);
        return;
    }

    /** generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.Constraints) self).generateDefaultLayoutParams();
        return o0;
    }

    /** generateDefaultLayoutParams()Landroidx/constraintlayout/widget/Constraints$LayoutParams; */
    public static Object generateDefaultLayoutParams$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.constraintlayout.widget.Constraints$LayoutParams.$allocate();
        i1 = -2;
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) o0).$init(i1, i1);
        return o0;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.widget.Constraints) self).generateLayoutParams(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.$allocate();
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).$init(arg1);
        return o0;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroidx/constraintlayout/widget/Constraints$LayoutParams; */
    public static Object generateLayoutParams$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.constraintlayout.widget.Constraints$LayoutParams.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) o0).$init(o1, arg1);
        return o0;
    }

    /** getConstraintSet()Landroidx/constraintlayout/widget/ConstraintSet; */
    public static Object getConstraintSet(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.Constraints) self).myConstraintSet;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.widget.ConstraintSet.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).$init();
                    ((api.androidx.constraintlayout.widget.Constraints) self).myConstraintSet = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.widget.Constraints) self).myConstraintSet;
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).$clone$3(self);
                    o0 = ((api.androidx.constraintlayout.widget.Constraints) self).myConstraintSet;
                    return o0;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        return;
    }
}
