package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import java.util.Collection;
import java.util.List;

public class AnimatorSetCompat {
    public static void playTogether(AnimatorSet animatorSet, List list) {
        Animator animator2;
        int n2 = list.size();
        long l2 = 0L;
        for (int i3 = 0; i3 < n2; ++i3) {
            animator2 = (Animator)list.get(i3);
            l2 = Math.max(l2, animator2.getStartDelay() + animator2.getDuration());
        }
        animator2 = ValueAnimator.ofInt((int[])new int[]{0, 0});
        animator2.setDuration(l2);
        list.add(0, animator2);
        animatorSet.playTogether((Collection)list);
    }
}
