package p354h5;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7._Arrays;
import p334f7._Collections;
import p477s7.JvmPlatformAnnotations;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: h5.a, reason: use source file name */
/* JADX INFO: compiled from: Animation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010JG\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u0010JK\u0010\u0017\u001a\u00020\u000e2\u0016\u0010\u0015\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0014\"\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u001a\u001a\u00020\u000e2\u0016\u0010\u0015\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0014\"\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u001f\u0010 J?\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00042\u0016\u0010!\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0014\"\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\"\u0010#J[\u0010%\u001a\u00020\u000e2\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00062\u0016\u0010!\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0014\"\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00062\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b%\u0010&J\u001d\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b)\u0010*J)\u0010+\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b+\u0010,J)\u0010-\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b-\u0010,J)\u0010/\u001a\u00020\u000e2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040.2\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u00100J)\u00101\u001a\u00020\u000e2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040.2\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b1\u00100¨\u00062"}, m34209d2 = {"Lh5/a;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "disableView", "", "duration", "startDelay", "Lkotlin/Function0;", "Le7/E;", "doOnEnd", "Landroid/animation/Animator;", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/view/View;ZJJLt7/a;)Landroid/animation/Animator;", "enableView", "doOnStart", "e", "", "views", "disableViews", "j", "([Landroid/view/View;ZJLt7/a;)Landroid/animation/Animator;", "enableViews", "f", "([Landroid/view/View;ZJ)Landroid/animation/Animator;", "viewToFadeOut", "viewToFadeIn", "doAfterFadeOutAndBeforeFadeIn", "m", "(Landroid/view/View;Landroid/view/View;Lt7/a;)Landroid/animation/Animator;", "viewsToFadeIn", "n", "(Landroid/view/View;[Landroid/view/View;Lt7/a;)Landroid/animation/Animator;", "viewsToFadeOut", "o", "([Landroid/view/View;Z[Landroid/view/View;ZLt7/a;)Landroid/animation/Animator;", "Landroid/view/ViewGroup;", "viewGroup", "s", "(Landroid/view/ViewGroup;J)Landroid/animation/Animator;", "v", "(Landroid/view/View;JJ)Landroid/animation/Animator;", "t", "", "c", "(Ljava/util/List;J)Landroid/animation/Animator;", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Animation {

    /* JADX INFO: renamed from: a */
    public static final Animation f32811a = new Animation();

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Animator m29555b(Animation animation, List list, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 250;
        }
        return animation.m29568a(list, j10);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Animator m29556d(Animation animation, List list, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 250;
        }
        return animation.m29569c(list, j10);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: e */
    public static final Animator m29557e(View view, boolean enableView, long duration, long startDelay, InterfaceC10177a<Unit> doOnStart) {
        Intrinsics3.m34267g(view, "view");
        if (enableView) {
            view.setEnabled(true);
        }
        Animator animatorM29576t = f32811a.m29576t(view, duration, startDelay);
        animatorM29576t.addListener(new a(doOnStart));
        animatorM29576t.start();
        return animatorM29576t;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Animator m29558g(View view, boolean z9, long j10, long j11, InterfaceC10177a interfaceC10177a, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        if ((i10 & 4) != 0) {
            j10 = 250;
        }
        long j12 = j10;
        if ((i10 & 8) != 0) {
            j11 = 0;
        }
        long j13 = j11;
        if ((i10 & 16) != 0) {
            interfaceC10177a = null;
        }
        return m29557e(view, z9, j12, j13, interfaceC10177a);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Animator m29559h(Animation animation, View[] viewArr, boolean z9, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        if ((i10 & 4) != 0) {
            j10 = 250;
        }
        return animation.m29570f(viewArr, z9, j10);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: i */
    public static final Animator m29560i(View view, boolean disableView, long duration, long startDelay, InterfaceC10177a<Unit> doOnEnd) {
        Intrinsics3.m34267g(view, "view");
        if (disableView) {
            view.setEnabled(false);
        }
        Animator animatorM29577v = f32811a.m29577v(view, duration, startDelay);
        animatorM29577v.addListener(new b(doOnEnd));
        animatorM29577v.start();
        return animatorM29577v;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Animator m29561k(View view, boolean z9, long j10, long j11, InterfaceC10177a interfaceC10177a, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        if ((i10 & 4) != 0) {
            j10 = 250;
        }
        long j12 = j10;
        if ((i10 & 8) != 0) {
            j11 = 0;
        }
        long j13 = j11;
        if ((i10 & 16) != 0) {
            interfaceC10177a = null;
        }
        return m29560i(view, z9, j12, j13, interfaceC10177a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public static /* synthetic */ Animator m29562l(Animation animation, View[] viewArr, boolean z9, long j10, InterfaceC10177a interfaceC10177a, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        boolean z10 = z9;
        if ((i10 & 4) != 0) {
            j10 = 250;
        }
        long j11 = j10;
        if ((i10 & 8) != 0) {
            interfaceC10177a = null;
        }
        return animation.m29571j(viewArr, z10, j11, interfaceC10177a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public static /* synthetic */ Animator m29563p(Animation animation, View view, View view2, InterfaceC10177a interfaceC10177a, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            interfaceC10177a = null;
        }
        return animation.m29572m(view, view2, interfaceC10177a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public static /* synthetic */ Animator m29564q(Animation animation, View view, View[] viewArr, InterfaceC10177a interfaceC10177a, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            interfaceC10177a = null;
        }
        return animation.m29573n(view, viewArr, interfaceC10177a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public static /* synthetic */ Animator m29565r(Animation animation, View[] viewArr, boolean z9, View[] viewArr2, boolean z10, InterfaceC10177a interfaceC10177a, int i10, Object obj) {
        boolean z11 = (i10 & 2) != 0 ? false : z9;
        boolean z12 = (i10 & 8) != 0 ? false : z10;
        if ((i10 & 16) != 0) {
            interfaceC10177a = null;
        }
        return animation.m29574o(viewArr, z11, viewArr2, z12, interfaceC10177a);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ Animator m29566u(Animation animation, View view, long j10, long j11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 250;
        }
        long j12 = j10;
        if ((i10 & 4) != 0) {
            j11 = 0;
        }
        return animation.m29576t(view, j12, j11);
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ Animator m29567w(Animation animation, View view, long j10, long j11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 250;
        }
        long j12 = j10;
        if ((i10 & 4) != 0) {
            j11 = 0;
        }
        return animation.m29577v(view, j12, j11);
    }

    /* JADX INFO: renamed from: a */
    public final Animator m29568a(List<? extends View> views, long duration) {
        AnimatorSet animatorSet = new AnimatorSet();
        List listM28211i0 = _Collections.m28211i0(views);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28211i0, 10));
        Iterator it = listM28211i0.iterator();
        while (it.hasNext()) {
            arrayList.add(m29566u(f32811a, (View) it.next(), duration, 0L, 4, null));
        }
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    /* JADX INFO: renamed from: c */
    public final Animator m29569c(List<? extends View> views, long duration) {
        AnimatorSet animatorSet = new AnimatorSet();
        List listM28211i0 = _Collections.m28211i0(views);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28211i0, 10));
        Iterator it = listM28211i0.iterator();
        while (it.hasNext()) {
            arrayList.add(m29567w(f32811a, (View) it.next(), duration, 0L, 4, null));
        }
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    /* JADX INFO: renamed from: f */
    public final Animator m29570f(View[] views, boolean enableViews, long duration) {
        Intrinsics3.m34267g(views, "views");
        List<? extends View> listM28464G = _Arrays.m28464G(views);
        if (enableViews) {
            Iterator<T> it = listM28464G.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setEnabled(true);
            }
        }
        Animator animatorM29568a = m29568a(listM28464G, duration);
        animatorM29568a.start();
        return animatorM29568a;
    }

    /* JADX INFO: renamed from: j */
    public final Animator m29571j(View[] views, boolean disableViews, long duration, InterfaceC10177a<Unit> doOnEnd) {
        Intrinsics3.m34267g(views, "views");
        List<? extends View> listM28464G = _Arrays.m28464G(views);
        if (disableViews) {
            Iterator<T> it = listM28464G.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setEnabled(false);
            }
        }
        Animator animatorM29569c = m29569c(listM28464G, duration);
        animatorM29569c.addListener(new c(doOnEnd));
        animatorM29569c.start();
        return animatorM29569c;
    }

    /* JADX INFO: renamed from: m */
    public final Animator m29572m(View viewToFadeOut, View viewToFadeIn, InterfaceC10177a<Unit> doAfterFadeOutAndBeforeFadeIn) {
        Intrinsics3.m34267g(viewToFadeOut, "viewToFadeOut");
        Intrinsics3.m34267g(viewToFadeIn, "viewToFadeIn");
        Animator animatorM29567w = m29567w(this, viewToFadeOut, 0L, 0L, 6, null);
        Animator animatorM29566u = m29566u(this, viewToFadeIn, 0L, 0L, 6, null);
        animatorM29566u.addListener(new d(doAfterFadeOutAndBeforeFadeIn));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(animatorM29567w, animatorM29566u);
        animatorSet.start();
        return animatorSet;
    }

    /* JADX INFO: renamed from: n */
    public final Animator m29573n(View viewToFadeOut, View[] viewsToFadeIn, InterfaceC10177a<Unit> doAfterFadeOutAndBeforeFadeIn) {
        Intrinsics3.m34267g(viewToFadeOut, "viewToFadeOut");
        Intrinsics3.m34267g(viewsToFadeIn, "viewsToFadeIn");
        Animator animatorM29567w = m29567w(this, viewToFadeOut, 0L, 0L, 6, null);
        Animator animatorM29555b = m29555b(this, _Arrays.m28519y0(viewsToFadeIn), 0L, 2, null);
        animatorM29555b.addListener(new e(doAfterFadeOutAndBeforeFadeIn));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(animatorM29567w, animatorM29555b);
        animatorSet.start();
        return animatorSet;
    }

    /* JADX INFO: renamed from: o */
    public final Animator m29574o(View[] viewsToFadeOut, boolean disableViews, View[] viewsToFadeIn, boolean enableViews, InterfaceC10177a<Unit> doAfterFadeOutAndBeforeFadeIn) {
        Intrinsics3.m34267g(viewsToFadeOut, "viewsToFadeOut");
        Intrinsics3.m34267g(viewsToFadeIn, "viewsToFadeIn");
        List listM28464G = _Arrays.m28464G(viewsToFadeOut);
        List listM28464G2 = _Arrays.m28464G(viewsToFadeIn);
        if (disableViews) {
            Iterator it = listM28464G.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setEnabled(false);
            }
        }
        Animator animatorM29556d = m29556d(this, listM28464G, 0L, 2, null);
        Animator animatorM29555b = m29555b(this, listM28464G2, 0L, 2, null);
        animatorM29555b.addListener(new f(enableViews, listM28464G2, doAfterFadeOutAndBeforeFadeIn));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(animatorM29556d, animatorM29555b);
        animatorSet.start();
        return animatorSet;
    }

    /* JADX INFO: renamed from: s */
    public final Animator m29575s(ViewGroup viewGroup, long duration) {
        Intrinsics3.m34267g(viewGroup, "viewGroup");
        ArrayList arrayList = new ArrayList();
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            arrayList.add(ObjectAnimator.ofFloat(viewGroup.getChildAt(i10), "alpha", 1.0f, 0.0f).setDuration(duration));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    /* JADX INFO: renamed from: t */
    public final Animator m29576t(View view, long duration, long startDelay) {
        Intrinsics3.m34267g(view, "view");
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 1.0f).setDuration(duration);
        duration2.setStartDelay(startDelay);
        Intrinsics3.m34266f(duration2, "apply(...)");
        return duration2;
    }

    /* JADX INFO: renamed from: v */
    public final Animator m29577v(View view, long duration, long startDelay) {
        Intrinsics3.m34267g(view, "view");
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 0.0f).setDuration(duration);
        duration2.setStartDelay(startDelay);
        Intrinsics3.m34266f(duration2, "apply(...)");
        return duration2;
    }

    /* JADX INFO: renamed from: h5.a$a */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m34209d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Le7/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnStart$$inlined$addListener$default$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC10177a f32812a;

        public a(InterfaceC10177a interfaceC10177a) {
            this.f32812a = interfaceC10177a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            InterfaceC10177a interfaceC10177a = this.f32812a;
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: h5.a$b */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m34209d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Le7/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC10177a f32813a;

        public b(InterfaceC10177a interfaceC10177a) {
            this.f32813a = interfaceC10177a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            InterfaceC10177a interfaceC10177a = this.f32813a;
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: h5.a$c */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m34209d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Le7/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC10177a f32814a;

        public c(InterfaceC10177a interfaceC10177a) {
            this.f32814a = interfaceC10177a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            InterfaceC10177a interfaceC10177a = this.f32814a;
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: h5.a$d */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m34209d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Le7/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnStart$$inlined$addListener$default$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC10177a f32815a;

        public d(InterfaceC10177a interfaceC10177a) {
            this.f32815a = interfaceC10177a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            InterfaceC10177a interfaceC10177a = this.f32815a;
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: h5.a$e */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m34209d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Le7/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnStart$$inlined$addListener$default$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC10177a f32816a;

        public e(InterfaceC10177a interfaceC10177a) {
            this.f32816a = interfaceC10177a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            InterfaceC10177a interfaceC10177a = this.f32816a;
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: h5.a$f */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m34209d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Le7/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnStart$$inlined$addListener$default$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f32817a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List f32818b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC10177a f32819c;

        public f(boolean z9, List list, InterfaceC10177a interfaceC10177a) {
            this.f32817a = z9;
            this.f32818b = list;
            this.f32819c = interfaceC10177a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f32817a) {
                Iterator it = this.f32818b.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).setEnabled(true);
                }
            }
            InterfaceC10177a interfaceC10177a = this.f32819c;
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }
}
