package lowered.com.google.android.material.transformation;

/** com.google.android.material.transformation.FabTransformationSheetBehavior */
public final class FabTransformationSheetBehavior {
    /** Ljava/util/Map; */
    public Object importantForAccessibilityMap;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.google.android.material.transformation.FabTransformationBehavior) self).$init();
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.transformation.FabTransformationBehavior) self).$init(arg1, arg2);
        return;
    }

    /** updateImportantForAccessibility(Landroid/view/View;Z)V */
    public static void updateImportantForAccessibility(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                    i1 = (o0 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout ? 1 : 0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout.class);
                    i1 = ((api.android.view.ViewGroup) o0).getChildCount();
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init(i1);
                    ((api.com.google.android.material.transformation.FabTransformationSheetBehavior) self).importantForAccessibilityMap = o2;
                case 4:
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 5:
                    if (i3 >= i1) { block = 19; continue; }
                case 6:
                    o4 = ((api.android.view.ViewGroup) o0).getChildAt(i3);
                    o5 = ((api.android.view.View) o4).getLayoutParams();
                    i5 = (o5 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams ? 1 : 0);
                    if (i5 == 0) { block = 9; continue; }
                case 7:
                    o5 = ((api.android.view.View) o4).getLayoutParams();
                    o5 = bridge.Runtime.cast(o5, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o5 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o5).getBehavior();
                    i5 = (o5 instanceof api.com.google.android.material.transformation.FabTransformationScrimBehavior ? 1 : 0);
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    i5 = 1;
                    block = 10; continue;
                case 9:
                    i5 = i2;
                case 10:
                    if (o4 == arg1) { block = 18; continue; }
                case 11:
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    if (arg2 != 0) { block = 17; continue; }
                case 14:
                    o5 = ((api.com.google.android.material.transformation.FabTransformationSheetBehavior) self).importantForAccessibilityMap;
                    if (o5 == null) { block = 18; continue; }
                case 15:
                    i5 = ((api.java.util.Map) o5).containsKey(o4);
                    if (i5 == 0) { block = 18; continue; }
                case 16:
                    o5 = ((api.com.google.android.material.transformation.FabTransformationSheetBehavior) self).importantForAccessibilityMap;
                    o5 = ((api.java.util.Map) o5).get(o4);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(o4, i5);
                    block = 18; continue;
                case 17:
                    o5 = ((api.com.google.android.material.transformation.FabTransformationSheetBehavior) self).importantForAccessibilityMap;
                    i6 = ((api.android.view.View) o4).getImportantForAccessibility();
                    o6 = api.java.lang.Integer.valueOf(i6);
                    ((api.java.util.Map) o5).put(o4, o6);
                    i5 = 4;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(o4, i5);
                case 18:
                    i3 = i3 + 1;
                    block = 5; continue;
                case 19:
                    if (arg2 != 0) { block = 21; continue; }
                case 20:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.transformation.FabTransformationSheetBehavior) self).importantForAccessibilityMap = arg1;
                case 21:
                    return;
            }
        }
    }

    /** onCreateMotionSpec(Landroid/content/Context;Z)Lcom/google/android/material/transformation/FabTransformationBehavior$FabTransformationSpec; */
    public static Object onCreateMotionSpec(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.com.google.android.material.R$animator.mtrl_fab_transformation_sheet_expand_spec;
                    block = 3; continue;
                case 2:
                    arg2 = api.com.google.android.material.R$animator.mtrl_fab_transformation_sheet_collapse_spec;
                case 3:
                    o0 = api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec.$allocate();
                    ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) o0).$init();
                    arg1 = api.com.google.android.material.animation.MotionSpec.createFromResource(arg1, arg2);
                    ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) o0).timings = arg1;
                    arg1 = api.com.google.android.material.animation.Positioning.$allocate();
                    arg2 = 17;
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.animation.Positioning) arg1).$init(arg2, Float.intBitsToFloat(i1), Float.intBitsToFloat(i1));
                    ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) o0).positioning = arg1;
                    return o0;
            }
        }
    }

    /** onExpandedStateChange(Landroid/view/View;Landroid/view/View;ZZ)Z */
    public static int onExpandedStateChange(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.google.android.material.transformation.FabTransformationSheetBehavior) self).updateImportantForAccessibility(arg2, arg3);
        iA1 = ((api.com.google.android.material.transformation.ExpandableTransformationBehavior) self).$parent$onExpandedStateChange(arg1, arg2, arg3, arg4);
        return iA1;
    }
}
