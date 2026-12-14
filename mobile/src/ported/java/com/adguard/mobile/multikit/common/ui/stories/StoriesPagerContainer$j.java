package com.adguard.mobile.multikit.common.ui.stories;

/** StoriesPagerContainer.kt */
public final class StoriesPagerContainer$j implements android.animation.Animator.AnimatorListener {
    public final kotlin.jvm.internal.D a;
    public final long b;
    public final com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer c;
    public final android.widget.FrameLayout d;

    public StoriesPagerContainer$j(kotlin.jvm.internal.D item, long value, com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer, android.widget.FrameLayout frameLayout) {
        this.a = item;
        this.b = value;
        this.c = storiesPagerContainer;
        this.d = frameLayout;
    }

    public void onAnimationCancel(android.animation.Animator animation) {
        kotlin.jvm.internal.p.g((Object) animation, "animation");
        this.onAnimationEnd(animation);
    }

    public void onAnimationEnd(android.animation.Animator animation) {
        kotlin.jvm.internal.p.g((Object) animation, "animation");
        kotlin.jvm.internal.D item = this.a;
        boolean flag = item.e;
        if (flag) {
            return;
        }
        long value = this.b;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer = this.c;
        long value2 = com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.i(storiesPagerContainer);
        int value3 = Long.compare(value, value2);
        if (value3 == 0) {
            kotlin.jvm.internal.D item2 = this.a;
            item2.e = true;
            com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer2 = this.c;
            com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.l(storiesPagerContainer2, (android.animation.ValueAnimator) null);
            com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer3 = this.c;
            com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.h(storiesPagerContainer3);
            com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer4 = this.c;
            com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.k(storiesPagerContainer4, 0);
            android.widget.FrameLayout frameLayout = this.d;
            ((android.view.View) frameLayout).setAlpha(1.0f);
            android.widget.FrameLayout frameLayout2 = this.d;
            ((android.view.View) frameLayout2).setTranslationX(0.0f);
            com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer5 = this.c;
            com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c item3 = com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.j(storiesPagerContainer5);
            if (item3 == null) {
                return;
            }
            item3.e();
            return;
        }
    }

    public void onAnimationRepeat(android.animation.Animator animation) {
        kotlin.jvm.internal.p.g((Object) animation, "animation");
    }

    public void onAnimationStart(android.animation.Animator animation) {
        kotlin.jvm.internal.p.g((Object) animation, "animation");
    }
}
