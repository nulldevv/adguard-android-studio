package p284d4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p007A6.JvmPlatformAnnotations;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p386n6.Iterables2;
import p386n6._Arrays;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d4.a, reason: use source file name */
/* JADX INFO: compiled from: Animation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010JG\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u0010JK\u0010\u0017\u001a\u00020\u000e2\u0016\u0010\u0015\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0014\"\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u001a\u001a\u00020\u000e2\u0016\u0010\u0015\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0014\"\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u001f\u0010 J[\u0010#\u001a\u00020\u000e2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00062\u0016\u0010\"\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0014\"\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00062\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b#\u0010$J\u001d\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b'\u0010(J)\u0010)\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b)\u0010*J)\u0010+\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b+\u0010*J)\u0010-\u001a\u00020\u000e2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040,2\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010.J)\u0010/\u001a\u00020\u000e2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040,2\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u0010.¨\u00060"}, m19802d2 = {"Ld4/a;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "disableView", "", "duration", "startDelay", "Lkotlin/Function0;", "Lm6/E;", "doOnEnd", "Landroid/animation/Animator;", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/view/View;ZJJLB6/a;)Landroid/animation/Animator;", "enableView", "doOnStart", "e", "", "views", "disableViews", "j", "([Landroid/view/View;ZJLB6/a;)Landroid/animation/Animator;", "enableViews", "f", "([Landroid/view/View;ZJ)Landroid/animation/Animator;", "viewToFadeOut", "viewToFadeIn", "doAfterFadeOutAndBeforeFadeIn", "m", "(Landroid/view/View;Landroid/view/View;LB6/a;)Landroid/animation/Animator;", "viewsToFadeOut", "viewsToFadeIn", "n", "([Landroid/view/View;Z[Landroid/view/View;ZLB6/a;)Landroid/animation/Animator;", "Landroid/view/ViewGroup;", "viewGroup", "q", "(Landroid/view/ViewGroup;J)Landroid/animation/Animator;", "t", "(Landroid/view/View;JJ)Landroid/animation/Animator;", "r", "", "c", "(Ljava/util/List;J)Landroid/animation/Animator;", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Animation {

    /* JADX INFO: renamed from: a */
    public static final Animation f12118a = new Animation();

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Animator m14331b(Animation animation, List list, long j9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            j9 = 250;
        }
        return animation.m14343a(list, j9);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Animator m14332d(Animation animation, List list, long j9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            j9 = 250;
        }
        return animation.m14344c(list, j9);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: e */
    public static final Animator m14333e(View view, boolean enableView, long duration, long startDelay, InterfaceC0107a<Unit> doOnStart) {
        Intrinsics.m19859f(view, "view");
        if (enableView) {
            view.setEnabled(true);
        }
        Animator animatorM14350r = f12118a.m14350r(view, duration, startDelay);
        animatorM14350r.addListener(new a(doOnStart));
        animatorM14350r.start();
        return animatorM14350r;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Animator m14334g(View view, boolean z9, long j9, long j10, InterfaceC0107a interfaceC0107a, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        if ((i9 & 4) != 0) {
            j9 = 250;
        }
        long j11 = j9;
        if ((i9 & 8) != 0) {
            j10 = 0;
        }
        long j12 = j10;
        if ((i9 & 16) != 0) {
            interfaceC0107a = null;
        }
        return m14333e(view, z9, j11, j12, interfaceC0107a);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Animator m14335h(Animation animation, View[] viewArr, boolean z9, long j9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        if ((i9 & 4) != 0) {
            j9 = 250;
        }
        return animation.m14345f(viewArr, z9, j9);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: i */
    public static final Animator m14336i(View view, boolean disableView, long duration, long startDelay, InterfaceC0107a<Unit> doOnEnd) {
        Intrinsics.m19859f(view, "view");
        if (disableView) {
            view.setEnabled(false);
        }
        Animator animatorM14351t = f12118a.m14351t(view, duration, startDelay);
        animatorM14351t.addListener(new b(doOnEnd));
        animatorM14351t.start();
        return animatorM14351t;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Animator m14337k(View view, boolean z9, long j9, long j10, InterfaceC0107a interfaceC0107a, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        if ((i9 & 4) != 0) {
            j9 = 250;
        }
        long j11 = j9;
        if ((i9 & 8) != 0) {
            j10 = 0;
        }
        long j12 = j10;
        if ((i9 & 16) != 0) {
            interfaceC0107a = null;
        }
        return m14336i(view, z9, j11, j12, interfaceC0107a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public static /* synthetic */ Animator m14338l(Animation animation, View[] viewArr, boolean z9, long j9, InterfaceC0107a interfaceC0107a, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        boolean z10 = z9;
        if ((i9 & 4) != 0) {
            j9 = 250;
        }
        long j10 = j9;
        if ((i9 & 8) != 0) {
            interfaceC0107a = null;
        }
        return animation.m14346j(viewArr, z10, j10, interfaceC0107a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public static /* synthetic */ Animator m14339o(Animation animation, View view, View view2, InterfaceC0107a interfaceC0107a, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            interfaceC0107a = null;
        }
        return animation.m14347m(view, view2, interfaceC0107a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public static /* synthetic */ Animator m14340p(Animation animation, View[] viewArr, boolean z9, View[] viewArr2, boolean z10, InterfaceC0107a interfaceC0107a, int i9, Object obj) {
        boolean z11 = (i9 & 2) != 0 ? false : z9;
        boolean z12 = (i9 & 8) != 0 ? false : z10;
        if ((i9 & 16) != 0) {
            interfaceC0107a = null;
        }
        return animation.m14348n(viewArr, z11, viewArr2, z12, interfaceC0107a);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ Animator m14341s(Animation animation, View view, long j9, long j10, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            j9 = 250;
        }
        long j11 = j9;
        if ((i9 & 4) != 0) {
            j10 = 0;
        }
        return animation.m14350r(view, j11, j10);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ Animator m14342u(Animation animation, View view, long j9, long j10, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            j9 = 250;
        }
        long j11 = j9;
        if ((i9 & 4) != 0) {
            j10 = 0;
        }
        return animation.m14351t(view, j11, j10);
    }

    /* JADX INFO: renamed from: a */
    public final Animator m14343a(List<? extends View> views, long duration) {
        AnimatorSet animatorSet = new AnimatorSet();
        List listM21920j0 = _Collections.m21920j0(views);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM21920j0, 10));
        Iterator it = listM21920j0.iterator();
        while (it.hasNext()) {
            arrayList.add(m14341s(f12118a, (View) it.next(), duration, 0L, 4, null));
        }
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    /* JADX INFO: renamed from: c */
    public final Animator m14344c(List<? extends View> views, long duration) {
        AnimatorSet animatorSet = new AnimatorSet();
        List listM21920j0 = _Collections.m21920j0(views);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM21920j0, 10));
        Iterator it = listM21920j0.iterator();
        while (it.hasNext()) {
            arrayList.add(m14342u(f12118a, (View) it.next(), duration, 0L, 4, null));
        }
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    /* JADX INFO: renamed from: f */
    public final Animator m14345f(View[] views, boolean enableViews, long duration) {
        Intrinsics.m19859f(views, "views");
        List<? extends View> listM22170G = _Arrays.m22170G(views);
        if (enableViews) {
            Iterator<T> it = listM22170G.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setEnabled(true);
            }
        }
        Animator animatorM14343a = m14343a(listM22170G, duration);
        animatorM14343a.start();
        return animatorM14343a;
    }

    /* JADX INFO: renamed from: j */
    public final Animator m14346j(View[] views, boolean disableViews, long duration, InterfaceC0107a<Unit> doOnEnd) {
        Intrinsics.m19859f(views, "views");
        List<? extends View> listM22170G = _Arrays.m22170G(views);
        if (disableViews) {
            Iterator<T> it = listM22170G.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setEnabled(false);
            }
        }
        Animator animatorM14344c = m14344c(listM22170G, duration);
        animatorM14344c.addListener(new c(doOnEnd));
        animatorM14344c.start();
        return animatorM14344c;
    }

    /* JADX INFO: renamed from: m */
    public final Animator m14347m(View viewToFadeOut, View viewToFadeIn, InterfaceC0107a<Unit> doAfterFadeOutAndBeforeFadeIn) {
        Intrinsics.m19859f(viewToFadeOut, "viewToFadeOut");
        Intrinsics.m19859f(viewToFadeIn, "viewToFadeIn");
        Animator animatorM14342u = m14342u(this, viewToFadeOut, 0L, 0L, 6, null);
        Animator animatorM14341s = m14341s(this, viewToFadeIn, 0L, 0L, 6, null);
        animatorM14341s.addListener(new d(doAfterFadeOutAndBeforeFadeIn));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(animatorM14342u, animatorM14341s);
        animatorSet.start();
        return animatorSet;
    }

    /* JADX INFO: renamed from: n */
    public final Animator m14348n(View[] viewsToFadeOut, boolean disableViews, View[] viewsToFadeIn, boolean enableViews, InterfaceC0107a<Unit> doAfterFadeOutAndBeforeFadeIn) {
        Intrinsics.m19859f(viewsToFadeOut, "viewsToFadeOut");
        Intrinsics.m19859f(viewsToFadeIn, "viewsToFadeIn");
        List listM22170G = _Arrays.m22170G(viewsToFadeOut);
        List listM22170G2 = _Arrays.m22170G(viewsToFadeIn);
        if (disableViews) {
            Iterator it = listM22170G.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setEnabled(false);
            }
        }
        Animator animatorM14332d = m14332d(this, listM22170G, 0L, 2, null);
        Animator animatorM14331b = m14331b(this, listM22170G2, 0L, 2, null);
        animatorM14331b.addListener(new e(enableViews, listM22170G2, doAfterFadeOutAndBeforeFadeIn));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(animatorM14332d, animatorM14331b);
        animatorSet.start();
        return animatorSet;
    }

    /* JADX INFO: renamed from: q */
    public final Animator m14349q(ViewGroup viewGroup, long duration) {
        Intrinsics.m19859f(viewGroup, "viewGroup");
        ArrayList arrayList = new ArrayList();
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            arrayList.add(ObjectAnimator.ofFloat(viewGroup.getChildAt(i9), "alpha", 1.0f, 0.0f).setDuration(duration));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    /* JADX INFO: renamed from: r */
    public final Animator m14350r(View view, long duration, long startDelay) {
        Intrinsics.m19859f(view, "view");
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 1.0f).setDuration(duration);
        duration2.setStartDelay(startDelay);
        Intrinsics.m19858e(duration2, "apply(...)");
        return duration2;
    }

    /* JADX INFO: renamed from: t */
    public final Animator m14351t(View view, long duration, long startDelay) {
        Intrinsics.m19859f(view, "view");
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 0.0f).setDuration(duration);
        duration2.setStartDelay(startDelay);
        Intrinsics.m19858e(duration2, "apply(...)");
        return duration2;
    }

    /* JADX INFO: renamed from: d4.a$a */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m19802d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lm6/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnStart$$inlined$addListener$default$1", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC0107a f12119a;

        public a(InterfaceC0107a interfaceC0107a) {
            this.f12119a = interfaceC0107a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            InterfaceC0107a interfaceC0107a = this.f12119a;
            if (interfaceC0107a != null) {
                interfaceC0107a.invoke();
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

    /* JADX INFO: renamed from: d4.a$b */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m19802d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lm6/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC0107a f12120a;

        public b(InterfaceC0107a interfaceC0107a) {
            this.f12120a = interfaceC0107a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            InterfaceC0107a interfaceC0107a = this.f12120a;
            if (interfaceC0107a != null) {
                interfaceC0107a.invoke();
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

    /* JADX INFO: renamed from: d4.a$c */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m19802d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lm6/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC0107a f12121a;

        public c(InterfaceC0107a interfaceC0107a) {
            this.f12121a = interfaceC0107a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            InterfaceC0107a interfaceC0107a = this.f12121a;
            if (interfaceC0107a != null) {
                interfaceC0107a.invoke();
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

    /* JADX INFO: renamed from: d4.a$d */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m19802d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lm6/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnStart$$inlined$addListener$default$1", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC0107a f12122a;

        public d(InterfaceC0107a interfaceC0107a) {
            this.f12122a = interfaceC0107a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            InterfaceC0107a interfaceC0107a = this.f12122a;
            if (interfaceC0107a != null) {
                interfaceC0107a.invoke();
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

    /* JADX INFO: renamed from: d4.a$e */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m19802d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lm6/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnStart$$inlined$addListener$default$1", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class e implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f12123a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List f12124b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC0107a f12125c;

        public e(boolean z9, List list, InterfaceC0107a interfaceC0107a) {
            this.f12123a = z9;
            this.f12124b = list;
            this.f12125c = interfaceC0107a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f12123a) {
                Iterator it = this.f12124b.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).setEnabled(true);
                }
            }
            InterfaceC0107a interfaceC0107a = this.f12125c;
            if (interfaceC0107a != null) {
                interfaceC0107a.invoke();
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
