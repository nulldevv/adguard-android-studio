package com.adguard.mobile.multikit.common.ui.view;

/** AnimatedSwitch.kt */
public final class AnimatedSwitch$h extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch e;

    public AnimatedSwitch$h(com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch animatedSwitch) {
        super(0);
        this.e = animatedSwitch;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch animatedSwitch = this.e;
        l5.e item = animatedSwitch.getAnimationStrategy$common_release();
        float value = item.b();
        float value2 = com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.e(animatedSwitch, value);
        com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch animatedSwitch2 = this.e;
        l5.e item2 = animatedSwitch2.getAnimationStrategy$common_release();
        float value3 = item2.d();
        float value4 = com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.e(animatedSwitch2, value3);
        com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch animatedSwitch3 = this.e;
        com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$h$a item3 = new com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$h$a(animatedSwitch3);
        android.animation.ValueAnimator valueAnimator = com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.f(animatedSwitch, value2, value4, (t7.a) item3);
        com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.h(animatedSwitch, valueAnimator);
    }
}
