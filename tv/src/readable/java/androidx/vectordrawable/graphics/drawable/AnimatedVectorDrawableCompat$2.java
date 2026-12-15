package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback;
import java.util.ArrayList;

/** AnimatedVectorDrawableCompat.java */
class AnimatedVectorDrawableCompat$2 extends AnimatorListenerAdapter {
    final AnimatedVectorDrawableCompat this$0;

    public AnimatedVectorDrawableCompat$2(AnimatedVectorDrawableCompat this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Animator animator) {
        ArrayList arrayList = new ArrayList(this.this$0.mAnimationCallbacks);
        int number = arrayList.size();

        for (int index = 0; index < number; index++) {
            ((Animatable2Compat$AnimationCallback)arrayList.get(index)).onAnimationEnd(this.this$0);
        }
    }

    public void onAnimationStart(Animator animator) {
        ArrayList arrayList = new ArrayList(this.this$0.mAnimationCallbacks);
        int number = arrayList.size();

        for (int index = 0; index < number; index++) {
            ((Animatable2Compat$AnimationCallback)arrayList.get(index)).onAnimationStart(this.this$0);
        }
    }
}
