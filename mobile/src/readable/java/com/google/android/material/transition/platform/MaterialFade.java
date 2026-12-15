package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.R.attr;
import com.google.android.material.animation.AnimationUtils;

public final class MaterialFade extends MaterialVisibility {
    private static final float DEFAULT_FADE_END_THRESHOLD_ENTER = 0.3F;
    private static final float DEFAULT_START_SCALE = 0.8F;
    private static final int DEFAULT_THEMED_INCOMING_DURATION_ATTR = attr.motionDurationMedium4;
    private static final int DEFAULT_THEMED_INCOMING_EASING_ATTR = attr.motionEasingEmphasizedDecelerateInterpolator;
    private static final int DEFAULT_THEMED_OUTGOING_DURATION_ATTR = attr.motionDurationShort3;
    private static final int DEFAULT_THEMED_OUTGOING_EASING_ATTR = attr.motionEasingEmphasizedAccelerateInterpolator;

    public MaterialFade() {
        super(createPrimaryAnimatorProvider(), createSecondaryAnimatorProvider());
    }

    private static FadeProvider createPrimaryAnimatorProvider() {
        FadeProvider fadeProvider = new FadeProvider();
        fadeProvider.setIncomingEndThreshold(0.3F);
        return fadeProvider;
    }

    private static VisibilityAnimatorProvider createSecondaryAnimatorProvider() {
        ScaleProvider scaleProvider = new ScaleProvider();
        scaleProvider.setScaleOnDisappear(false);
        scaleProvider.setIncomingStartScale(0.8F);
        return scaleProvider;
    }

    public void addAdditionalAnimatorProvider(VisibilityAnimatorProvider visibilityAnimatorProvider) {
        super.addAdditionalAnimatorProvider(visibilityAnimatorProvider);
    }

    public void clearAdditionalAnimatorProvider() {
        super.clearAdditionalAnimatorProvider();
    }

    public TimeInterpolator getDefaultEasingInterpolator(boolean flag) {
        return AnimationUtils.LINEAR_INTERPOLATOR;
    }

    public int getDurationThemeAttrResId(boolean flag) {
        int number;
        if (flag) {
            number = DEFAULT_THEMED_INCOMING_DURATION_ATTR;
        } else {
            number = DEFAULT_THEMED_OUTGOING_DURATION_ATTR;
        }

        return number;
    }

    public int getEasingThemeAttrResId(boolean flag) {
        int number;
        if (flag) {
            number = DEFAULT_THEMED_INCOMING_EASING_ATTR;
        } else {
            number = DEFAULT_THEMED_OUTGOING_EASING_ATTR;
        }

        return number;
    }

    public VisibilityAnimatorProvider getPrimaryAnimatorProvider() {
        return super.getPrimaryAnimatorProvider();
    }

    public VisibilityAnimatorProvider getSecondaryAnimatorProvider() {
        return super.getSecondaryAnimatorProvider();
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
