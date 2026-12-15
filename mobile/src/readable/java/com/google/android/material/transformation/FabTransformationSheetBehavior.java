package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams;
import androidx.core.view.ViewCompat;
import com.google.android.material.R.animator;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.animation.Positioning;
import com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec;
import java.util.HashMap;
import java.util.Map;

@java.lang.Deprecated
public class FabTransformationSheetBehavior extends FabTransformationBehavior {
    private Map importantForAccessibilityMap;

    public FabTransformationSheetBehavior() {
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void updateImportantForAccessibility(View view, boolean flag) {
        ViewParent parent = view.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout)parent;
            int childCount = coordinatorLayout.getChildCount();
            if (flag) {
                this.importantForAccessibilityMap = new HashMap(childCount);
            }

            for (int index = 0; index < childCount; index++) {
                View childAt = coordinatorLayout.getChildAt(index);
                boolean flag2;
                if (childAt.getLayoutParams() instanceof CoordinatorLayout$LayoutParams
                    && ((CoordinatorLayout$LayoutParams)childAt.getLayoutParams()).getBehavior() instanceof FabTransformationScrimBehavior) {
                    flag2 = true;
                } else {
                    flag2 = false;
                }

                if (childAt != view && !flag2) {
                    if (!flag) {
                        Map importantForAccessibilityMap = this.importantForAccessibilityMap;
                        if (importantForAccessibilityMap != null && importantForAccessibilityMap.containsKey(childAt)) {
                            ViewCompat.setImportantForAccessibility(childAt, (Integer)this.importantForAccessibilityMap.get(childAt));
                        }
                    } else {
                        this.importantForAccessibilityMap.put(childAt, childAt.getImportantForAccessibility());
                        ViewCompat.setImportantForAccessibility(childAt, 4);
                    }
                }
            }

            if (!flag) {
                this.importantForAccessibilityMap = null;
            }
        }
    }

    public FabTransformationBehavior$FabTransformationSpec onCreateMotionSpec(Context context, boolean flag) {
        int number;
        if (flag) {
            number = animator.mtrl_fab_transformation_sheet_expand_spec;
        } else {
            number = animator.mtrl_fab_transformation_sheet_collapse_spec;
        }

        FabTransformationBehavior$FabTransformationSpec fabTransformationSpec = new FabTransformationBehavior$FabTransformationSpec();
        fabTransformationSpec.timings = MotionSpec.createFromResource(context, number);
        fabTransformationSpec.positioning = new Positioning(17, 0.0F, 0.0F);
        return fabTransformationSpec;
    }

    public boolean onExpandedStateChange(View view, View view2, boolean flag, boolean flag2) {
        this.updateImportantForAccessibility(view2, flag);
        return super.onExpandedStateChange(view, view2, flag, flag2);
    }
}
