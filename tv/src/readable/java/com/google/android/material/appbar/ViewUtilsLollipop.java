package com.google.android.material.appbar;

import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.R.attr;
import com.google.android.material.R.integer;
import com.google.android.material.internal.ThemeEnforcement;

class ViewUtilsLollipop {
    private static final int[] STATE_LIST_ANIM_ATTRS = new int[]{16843848};

    public ViewUtilsLollipop() {
    }

    public static void setBoundsViewOutlineProvider(View view) {
        view.setOutlineProvider(ViewOutlineProvider.BOUNDS);
    }

    public static void setDefaultAppBarLayoutStateListAnimator(View view, float amount) {
        int resources = view.getResources().getInteger(integer.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        int number = attr.state_liftable;
        int number2 = -attr.state_lifted;
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat(view, "elevation", new float[]{0.0F});
        long number3 = resources;
        objectAnimator = objectAnimator.setDuration(number3);
        stateListAnimator.addState(new int[]{16842910, number, number2}, objectAnimator);
        objectAnimator = ObjectAnimator.ofFloat(view, "elevation", new float[]{amount}).setDuration(number3);
        stateListAnimator.addState(new int[]{16842910}, objectAnimator);
        objectAnimator = ObjectAnimator.ofFloat(view, "elevation", new float[]{0.0F}).setDuration(0L);
        stateListAnimator.addState(new int[0], objectAnimator);
        view.setStateListAnimator(stateListAnimator);
    }

    public static void setStateListAnimatorFromAttrs(View view, AttributeSet attributeSet, int number, int number2) {
        Context context = view.getContext();
        TypedArray typedArray = ThemeEnforcement.obtainStyledAttributes(context, attributeSet, STATE_LIST_ANIM_ATTRS, number, number2, new int[0]);

        try {
            if (typedArray.hasValue(0)) {
                view.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, typedArray.getResourceId(0, 0)));
            }
        } finally {
            typedArray.recycle();
        }
    }
}
