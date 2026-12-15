package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable.ConstantState;
import androidx.collection.ArrayMap;
import java.util.ArrayList;

/** AnimatedVectorDrawableCompat.java */
class AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState extends ConstantState {
    AnimatorSet mAnimatorSet;
    ArrayList mAnimators;
    int mChangingConfigurations;
    ArrayMap mTargetNameMap;
    VectorDrawableCompat mVectorDrawable;

    public AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState(
        Context var1, AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState var2, Callback var3, Resources var4
    ) {
        if (var2 != null) {
            this.mChangingConfigurations = var2.mChangingConfigurations;
            VectorDrawableCompat var7 = var2.mVectorDrawable;
            int var5 = 0;
            if (var7 != null) {
                ConstantState var8 = var7.getConstantState();
                if (var4 != null) {
                    this.mVectorDrawable = (VectorDrawableCompat)var8.newDrawable(var4);
                } else {
                    this.mVectorDrawable = (VectorDrawableCompat)var8.newDrawable();
                }

                VectorDrawableCompat var9 = (VectorDrawableCompat)this.mVectorDrawable.mutate();
                this.mVectorDrawable = var9;
                var9.setCallback(var3);
                this.mVectorDrawable.setBounds(var2.mVectorDrawable.getBounds());
                this.mVectorDrawable.setAllowCaching(false);
            }

            ArrayList var10 = var2.mAnimators;
            if (var10 != null) {
                int var6 = var10.size();
                this.mAnimators = new ArrayList(var6);

                for (this.mTargetNameMap = new ArrayMap(var6); var5 < var6; var5++) {
                    Animator var12 = (Animator)var2.mAnimators.get(var5);
                    Animator var11 = var12.clone();
                    String var13 = (String)var2.mTargetNameMap.get(var12);
                    var11.setTarget(this.mVectorDrawable.getTargetByName(var13));
                    this.mAnimators.add(var11);
                    this.mTargetNameMap.put(var11, var13);
                }

                this.setupAnimatorSet();
            }
        }
    }

    public int getChangingConfigurations() {
        return this.mChangingConfigurations;
    }

    public Drawable newDrawable() {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }

    public Drawable newDrawable(Resources resources) {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }

    public void setupAnimatorSet() {
        if (this.mAnimatorSet == null) {
            this.mAnimatorSet = new AnimatorSet();
        }

        this.mAnimatorSet.playTogether(this.mAnimators);
    }
}
