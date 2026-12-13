package p507v4;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Map;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: v4.a, reason: use source file name */
/* JADX INFO: compiled from: ResizeFadeInTranslation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0015\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001)B#\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\fJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0019\u0010\fJ!\u0010\u001a\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010!R\u0016\u0010%\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010!R\u0016\u0010'\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001d¨\u0006*"}, m34209d2 = {"Lv4/a;", "Landroid/transition/Transition;", "", "dialogId", "Lkotlin/Function0;", "Le7/E;", "doOnEnd", "<init>", "(ILt7/a;)V", "Landroid/transition/TransitionValues;", "transitionValues", "captureStartValues", "(Landroid/transition/TransitionValues;)V", "captureEndValues", "Landroid/view/ViewGroup;", "sceneRoot", "startValues", "endValues", "Landroid/animation/Animator;", "createAnimator", "(Landroid/view/ViewGroup;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator;", "", "resizeDuration", DateTokenConverter.CONVERTER_KEY, "(J)V", "b", "c", "(Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator;", "e", "I", IntegerTokenConverter.CONVERTER_KEY, "Lt7/a;", "j", "J", "k", "fadeInDuration", "l", "fadeInStartDelay", "m", "startHeight", "n", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ResizeFadeInTranslation extends Transition {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @IdRes
    public final int dialogId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final InterfaceC10177a<Unit> doOnEnd;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public long resizeDuration = 500;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public long fadeInDuration = 300;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public long fadeInStartDelay = 500;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int startHeight;

    public ResizeFadeInTranslation(@IdRes int i10, InterfaceC10177a<Unit> interfaceC10177a) {
        this.dialogId = i10;
        this.doOnEnd = interfaceC10177a;
    }

    /* JADX INFO: renamed from: b */
    public final void m39306b(TransitionValues transitionValues) {
        View view;
        if (transitionValues == null || (view = transitionValues.view) == null) {
            return;
        }
        if (view.getHeight() == 0 && view.getWidth() == 0) {
            return;
        }
        Map values = transitionValues.values;
        Intrinsics3.m34266f(values, "values");
        values.put("adguard:resizeFadeInTransition:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
    }

    /* JADX INFO: renamed from: c */
    public final Animator m39307c(TransitionValues startValues, TransitionValues endValues) {
        if (this.fadeInStartDelay == 0) {
            return null;
        }
        View view = endValues.view;
        Intrinsics3.m34266f(view, "view");
        Object obj = startValues.values.get("adguard:resizeFadeInTransition:bounds");
        Intrinsics3.m34265e(obj, "null cannot be cast to non-null type android.graphics.Rect");
        Object obj2 = endValues.values.get("adguard:resizeFadeInTransition:bounds");
        Intrinsics3.m34265e(obj2, "null cannot be cast to non-null type android.graphics.Rect");
        int i10 = ((Rect) obj).top;
        int i11 = ((Rect) obj2).top;
        view.setTop(i10);
        return ObjectAnimator.ofInt(view, "top", i10, i11).setDuration(this.resizeDuration);
    }

    @Override // android.transition.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        View view;
        if (this.startHeight != 0 && transitionValues != null && (view = transitionValues.view) != null && view.getId() == this.dialogId && transitionValues.view.getHeight() == this.startHeight) {
            this.fadeInStartDelay = 0L;
        }
        m39306b(transitionValues);
    }

    @Override // android.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        View view;
        if (transitionValues != null && (view = transitionValues.view) != null && view.getId() == this.dialogId) {
            this.startHeight = transitionValues.view.getHeight();
        }
        m39306b(transitionValues);
    }

    @Override // android.transition.Transition
    public Animator createAnimator(ViewGroup sceneRoot, TransitionValues startValues, TransitionValues endValues) {
        ObjectAnimator duration;
        Intrinsics3.m34267g(sceneRoot, "sceneRoot");
        if (startValues != null && endValues != null && startValues.view.getId() == this.dialogId) {
            return m39307c(startValues, endValues);
        }
        if ((endValues != null ? endValues.view : null) != null) {
            View view = endValues.view;
            Intrinsics3.m34266f(view, "view");
            view.setAlpha(0.0f);
            duration = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration(this.fadeInDuration);
            duration.setStartDelay(this.fadeInStartDelay);
        } else {
            duration = null;
        }
        if (duration == null) {
            return null;
        }
        addListener(new b());
        return duration;
    }

    /* JADX INFO: renamed from: d */
    public final void m39308d(long resizeDuration) {
        this.resizeDuration = resizeDuration;
        this.fadeInStartDelay = resizeDuration;
    }

    /* JADX INFO: renamed from: v4.a$b */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006¨\u0006\f¸\u0006\u000b"}, m34209d2 = {"androidx/core/transition/TransitionKt$addListener$listener$1", "Landroid/transition/Transition$TransitionListener;", "Landroid/transition/Transition;", "transition", "Le7/E;", "onTransitionEnd", "(Landroid/transition/Transition;)V", "onTransitionResume", "onTransitionPause", "onTransitionCancel", "onTransitionStart", "androidx/core/transition/TransitionKt$doOnEnd$$inlined$addListener$default$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b implements Transition.TransitionListener {
        public b() {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            InterfaceC10177a interfaceC10177a = ResizeFadeInTranslation.this.doOnEnd;
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }
}
