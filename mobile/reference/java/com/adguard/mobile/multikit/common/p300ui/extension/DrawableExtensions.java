package com.adguard.mobile.multikit.common.p300ui.extension;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import p385k3.AndroidVersion;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.g, reason: use source file name */
/* JADX INFO: compiled from: DrawableExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0000*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "Le7/E;", "b", "(Landroid/graphics/drawable/Drawable;)V", "a", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DrawableExtensions {

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.g$a */
    /* JADX INFO: compiled from: DrawableExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"com/adguard/mobile/multikit/common/ui/extension/g$a", "Landroid/graphics/drawable/Animatable2$AnimationCallback;", "Landroid/graphics/drawable/Drawable;", "drawable", "Le7/E;", "onAnimationEnd", "(Landroid/graphics/drawable/Drawable;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends Animatable2.AnimationCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Drawable f25264a;

        public a(Drawable drawable) {
            this.f25264a = drawable;
        }

        /* JADX INFO: renamed from: b */
        public static final void m23989b(Drawable drawable) {
            ((AnimatedVectorDrawable) drawable).start();
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationEnd(Drawable drawable) {
            if (AndroidVersion.f36465a.m33748e()) {
                ((AnimatedVectorDrawable) this.f25264a).start();
                return;
            }
            Handler handler = new Handler(Looper.getMainLooper());
            final Drawable drawable2 = this.f25264a;
            handler.post(new Runnable() { // from class: com.adguard.mobile.multikit.common.ui.extension.f
                @Override // java.lang.Runnable
                public final void run() {
                    DrawableExtensions.a.m23989b(drawable2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.g$b */
    /* JADX INFO: compiled from: DrawableExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"com/adguard/mobile/multikit/common/ui/extension/g$b", "Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;", "Landroid/graphics/drawable/Drawable;", "drawable1", "Le7/E;", "onAnimationEnd", "(Landroid/graphics/drawable/Drawable;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends Animatable2Compat.AnimationCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Drawable f25265a;

        public b(Drawable drawable) {
            this.f25265a = drawable;
        }

        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
        public void onAnimationEnd(Drawable drawable1) {
            ((AnimatedVectorDrawableCompat) this.f25265a).start();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Drawable m23986a(Drawable drawable) {
        Drawable drawableNewDrawable;
        Intrinsics3.m34267g(drawable, "<this>");
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null || (drawableNewDrawable = constantState.newDrawable()) == null) {
            return null;
        }
        drawableNewDrawable.setBounds(drawable.getBounds());
        return drawableNewDrawable;
    }

    /* JADX INFO: renamed from: b */
    public static final void m23987b(Drawable drawable) {
        if (drawable instanceof AnimatedVectorDrawable) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
            animatedVectorDrawable.registerAnimationCallback(new a(drawable));
            animatedVectorDrawable.start();
        } else if (drawable instanceof AnimatedVectorDrawableCompat) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = (AnimatedVectorDrawableCompat) drawable;
            animatedVectorDrawableCompat.registerAnimationCallback(new b(drawable));
            animatedVectorDrawableCompat.start();
        }
    }
}
