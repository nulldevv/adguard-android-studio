package com.adguard.mobile.multikit.common.ui.stories;

/** StoriesPagerContainer.kt */
public final class StoriesPagerContainer$j implements android.animation.Animator.AnimatorListener {
    public final kotlin.jvm.internal.D a;
    public final long b;
    public final com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer c;
    public final B6.a d;

    public StoriesPagerContainer$j(kotlin.jvm.internal.D item, long value, com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer, B6.a item2) {
        this.a = item;
        this.b = value;
        this.c = storiesPagerContainer;
        this.d = item2;
    }

    public void onAnimationCancel(android.animation.Animator animation) {
        kotlin.jvm.internal.p.f((Object) animation, "animation");
        this.onAnimationEnd(animation);
    }

    public void onAnimationEnd(android.animation.Animator animation) {
        kotlin.jvm.internal.p.f((Object) animation, "animation");
        kotlin.jvm.internal.D item = this.a;
        boolean flag = item.e;
        if (flag) {
            return;
        }
        long value = this.b;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer = this.c;
        long value2 = com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.i(storiesPagerContainer);
        int value3 = Long.compare(value, value2);
        if (value3 != 0) {
            return;
        }
        kotlin.jvm.internal.D item2 = this.a;
        item2.e = true;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer2 = this.c;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.l(storiesPagerContainer2, (android.animation.ValueAnimator) null);
        B6.a item3 = this.d;
        item3.invoke();
    }

    public void onAnimationRepeat(android.animation.Animator animation) {
        kotlin.jvm.internal.p.f((Object) animation, "animation");
    }

    public void onAnimationStart(android.animation.Animator animation) {
        kotlin.jvm.internal.p.f((Object) animation, "animation");
    }
}
