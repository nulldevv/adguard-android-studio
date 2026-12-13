package com.adguard.mobile.multikit.common.p274ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import p012B2.ResourceExtensions;
import p362l2.C6509i;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: AnimationView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "()V", "e", "onDetachedFromWindow", "c", "", "Z", "startInfinitelyOnCreate", IntegerTokenConverter.CONVERTER_KEY, "startedInfinitely", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AnimationView extends AppCompatImageView {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean startInfinitelyOnCreate;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean startedInfinitely;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.AnimationView$a */
    /* JADX INFO: compiled from: AnimationView.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lm6/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4307a extends Lambda implements Function1<TypedArray, Unit> {
        public C4307a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m12133a(TypedArray useStyledAttributes) {
            Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
            AnimationView.this.startInfinitelyOnCreate = useStyledAttributes.getBoolean(C6509i.f17331c, false);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
            m12133a(typedArray);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.AnimationView$b */
    /* JADX INFO: compiled from: AnimationView.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"com/adguard/mobile/multikit/common/ui/view/AnimationView$b", "Landroid/graphics/drawable/Animatable2$AnimationCallback;", "Landroid/graphics/drawable/Drawable;", "drawable", "Lm6/E;", "onAnimationEnd", "(Landroid/graphics/drawable/Drawable;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C4308b extends Animatable2.AnimationCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Drawable f11019a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AnimationView f11020b;

        public C4308b(Drawable drawable, AnimationView animationView) {
            this.f11019a = drawable;
            this.f11020b = animationView;
        }

        /* JADX INFO: renamed from: b */
        public static final void m12135b(AnimationView this$0, Drawable animatedDrawable) {
            Intrinsics.m19859f(this$0, "this$0");
            Intrinsics.m19859f(animatedDrawable, "$animatedDrawable");
            if (this$0.startedInfinitely) {
                ((AnimatedVectorDrawable) animatedDrawable).start();
            }
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationEnd(Drawable drawable) {
            if (AndroidVersion.f18740a.m21832e()) {
                ((AnimatedVectorDrawable) this.f11019a).start();
                return;
            }
            final AnimationView animationView = this.f11020b;
            final Drawable drawable2 = this.f11019a;
            animationView.post(new Runnable() { // from class: g4.a
                @Override // java.lang.Runnable
                public final void run() {
                    AnimationView.C4308b.m12135b(animationView, drawable2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.AnimationView$c */
    /* JADX INFO: compiled from: AnimationView.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"com/adguard/mobile/multikit/common/ui/view/AnimationView$c", "Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;", "Landroid/graphics/drawable/Drawable;", "drawable1", "Lm6/E;", "onAnimationEnd", "(Landroid/graphics/drawable/Drawable;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C4309c extends Animatable2Compat.AnimationCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Drawable f11021a;

        public C4309c(Drawable drawable) {
            this.f11021a = drawable;
        }

        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
        public void onAnimationEnd(Drawable drawable1) {
            ((AnimatedVectorDrawableCompat) this.f11021a).start();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m19859f(context, "context");
    }

    /* JADX INFO: renamed from: c */
    public final void m12130c() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        if (drawable instanceof AnimatedVectorDrawable) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
            animatedVectorDrawable.registerAnimationCallback(new C4308b(drawable, this));
            animatedVectorDrawable.start();
        } else if (drawable instanceof AnimatedVectorDrawableCompat) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = (AnimatedVectorDrawableCompat) drawable;
            animatedVectorDrawableCompat.registerAnimationCallback(new C4309c(drawable));
            animatedVectorDrawableCompat.start();
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m12131d() {
        if (this.startedInfinitely) {
            return;
        }
        this.startedInfinitely = true;
        setVisibility(0);
        m12130c();
    }

    /* JADX INFO: renamed from: e */
    public final void m12132e() {
        if (this.startedInfinitely) {
            Drawable drawable = getDrawable();
            if (drawable != null) {
                if (drawable instanceof AnimatedVectorDrawable) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    animatedVectorDrawable.stop();
                    animatedVectorDrawable.clearAnimationCallbacks();
                } else if (drawable instanceof AnimatedVectorDrawableCompat) {
                    AnimatedVectorDrawableCompat animatedVectorDrawableCompat = (AnimatedVectorDrawableCompat) drawable;
                    animatedVectorDrawableCompat.stop();
                    animatedVectorDrawableCompat.clearAnimationCallbacks();
                }
            }
            setVisibility(4);
            this.startedInfinitely = false;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        if (this.startedInfinitely) {
            m12132e();
        }
        super.onDetachedFromWindow();
    }

    public /* synthetic */ AnimationView(Context context, AttributeSet attributeSet, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, (i10 & 4) != 0 ? 0 : i9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimationView(Context context, AttributeSet attributeSet, int i9) throws Throwable {
        super(context, attributeSet, i9);
        Intrinsics.m19859f(context, "context");
        int[] AnimationView = C6509i.f17323b;
        Intrinsics.m19858e(AnimationView, "AnimationView");
        ResourceExtensions.m290c(context, attributeSet, AnimationView, 0, 0, new C4307a());
        if (this.startInfinitelyOnCreate) {
            m12131d();
        }
    }
}
