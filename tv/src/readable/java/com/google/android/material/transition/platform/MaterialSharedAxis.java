package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.R.attr;

public final class MaterialSharedAxis extends MaterialVisibility {
    private static final int DEFAULT_THEMED_DURATION_ATTR = attr.motionDurationLong1;
    private static final int DEFAULT_THEMED_EASING_ATTR = attr.motionEasingEmphasizedInterpolator;
    public static final int X = 0;
    public static final int Y = 1;
    public static final int Z = 2;
    private final int axis;
    private final boolean forward;

    public MaterialSharedAxis(int axis, boolean forward) {
        super(createPrimaryAnimatorProvider(axis, forward), createSecondaryAnimatorProvider());
        this.axis = axis;
        this.forward = forward;
    }

    private static VisibilityAnimatorProvider createPrimaryAnimatorProvider(int number, boolean flag) {
        if (number != 0) {
            if (number != 1) {
                if (number == 2) {
                    return new ScaleProvider(flag);
                } else {
                    StringBuilder builder = new StringBuilder();
                    builder.append("Invalid axis: ");
                    builder.append(number);
                    throw new IllegalArgumentException(builder.toString());
                }
            } else {
                byte octet;
                if (flag) {
                    octet = 80;
                } else {
                    octet = 48;
                }

                return new SlideDistanceProvider(octet);
            }
        } else {
            if (flag) {
                number = 8388613;
            } else {
                number = 8388611;
            }

            return new SlideDistanceProvider(number);
        }
    }

    private static VisibilityAnimatorProvider createSecondaryAnimatorProvider() {
        return new FadeThroughProvider();
    }

    public void addAdditionalAnimatorProvider(VisibilityAnimatorProvider visibilityAnimatorProvider) {
        super.addAdditionalAnimatorProvider(visibilityAnimatorProvider);
    }

    public void clearAdditionalAnimatorProvider() {
        super.clearAdditionalAnimatorProvider();
    }

    public int getAxis() {
        return this.axis;
    }

    public int getDurationThemeAttrResId(boolean flag) {
        return DEFAULT_THEMED_DURATION_ATTR;
    }

    public int getEasingThemeAttrResId(boolean flag) {
        return DEFAULT_THEMED_EASING_ATTR;
    }

    public VisibilityAnimatorProvider getPrimaryAnimatorProvider() {
        return super.getPrimaryAnimatorProvider();
    }

    public VisibilityAnimatorProvider getSecondaryAnimatorProvider() {
        return super.getSecondaryAnimatorProvider();
    }

    public boolean isForward() {
        return this.forward;
    }

    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return super.onAppear(viewGroup, view, transitionValues, transitionValues2);
    }

    public Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return super.onDisappear(viewGroup, view, transitionValues, transitionValues2);
    }

    public boolean removeAdditionalAnimatorProvider(VisibilityAnimatorProvider visibilityAnimatorProvider) {
        return super.removeAdditionalAnimatorProvider(visibilityAnimatorProvider);
    }

    public void setSecondaryAnimatorProvider(VisibilityAnimatorProvider visibilityAnimatorProvider) {
        super.setSecondaryAnimatorProvider(visibilityAnimatorProvider);
    }
}
