package p557N4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager;
import com.fasterxml.jackson.core.JsonLocation;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p363i3.C8495b;
import p488t7.InterfaceC10177a;
import p510v7.MathJVM;
import p538y3.DimensionExtensions;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: N4.N, reason: use source file name */
/* JADX INFO: compiled from: RVFastScroller.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0003:\u0012<B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0017H\u0016¢\u0006\u0004\b!\u0010\"J'\u0010'\u001a\u00020\t2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\t¢\u0006\u0004\b)\u0010\u000eJ\u0017\u0010*\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0014H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\tH\u0002¢\u0006\u0004\b1\u0010\u000eJ\u0017\u00103\u001a\u00020\t2\u0006\u00102\u001a\u00020\u0005H\u0002¢\u0006\u0004\b3\u0010\u0011J\u000f\u00104\u001a\u00020\tH\u0002¢\u0006\u0004\b4\u0010\u000eJ\u0017\u00105\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0014H\u0002¢\u0006\u0004\b5\u00100R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00109R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010;R\u0014\u0010=\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00109R\u0014\u0010?\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00109R\u0014\u0010A\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00109R\u0016\u0010D\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u00109R\u0016\u0010G\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010CR\u0016\u0010I\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u00109R\u0016\u0010J\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u00109R\u0016\u0010K\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u00109R\u0016\u0010M\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u00109R\u0016\u0010N\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00109R\u0016\u0010O\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00109R\u0016\u0010R\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001b\u0010W\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bH\u0010VR\u0016\u0010Y\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010CR\u001c\u0010^\u001a\n [*\u0004\u0018\u00010Z0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u00109R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010f\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010CR\u0016\u0010g\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010C¨\u0006h"}, m34209d2 = {"LN4/N;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$OnItemTouchListener;", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "", "colorNormal", "colorPressed", "Lkotlin/Function0;", "Le7/E;", "onScrollStarted", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;IILt7/a;)V", "requestRedraw", "()V", "st", "setState", "(I)V", DateTokenConverter.CONVERTER_KEY, "hide", "", "x", "y", "", "isPointInsideVerticalThumb", "(FF)Z", "Landroid/view/MotionEvent;", "me", "onInterceptTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", "disallowIntercept", "onRequestDisallowInterceptTouchEvent", "(Z)V", "Landroid/graphics/Canvas;", "canvas", "parent", "Landroidx/recyclerview/widget/RecyclerView$State;", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "show", "l", "(Landroid/view/MotionEvent;)Z", "m", "(Landroid/view/MotionEvent;)V", "ratio", "o", "(F)V", "cancelHide", "delay", "resetHideDelay", "j", "p", "a", "Landroidx/recyclerview/widget/RecyclerView;", "b", "I", "c", "Lt7/a;", "e", "thumbWidth", "f", "touchWidth", "g", "padding", "h", "F", "thumbY", IntegerTokenConverter.CONVERTER_KEY, "thumbHeight", "thumbScrollRange", "k", "rvWidth", "rvHeight", "rvPaddingTop", "n", "rvPaddingBottom", "scrollableRange", "state", "q", "Z", "needRecompute", "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;", "r", "Le7/g;", "()Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;", "layoutManager", "s", "alpha", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "t", "Landroid/animation/ValueAnimator;", "showHideAnimator", "u", "animationState", "Ljava/lang/Runnable;", "v", "Ljava/lang/Runnable;", "hideRunnable", "w", "lastRawY", "pendingScrollOffset", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RVFastScroller extends RecyclerView.ItemDecoration implements RecyclerView.OnItemTouchListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final RecyclerView rv;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int colorNormal;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int colorPressed;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final InterfaceC10177a<Unit> onScrollStarted;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int thumbWidth;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int touchWidth;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int padding;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public float thumbY;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int thumbHeight;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public float thumbScrollRange;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int rvWidth;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int rvHeight;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int rvPaddingTop;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int rvPaddingBottom;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int scrollableRange;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int state;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean needRecompute;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 layoutManager;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public float alpha;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final ValueAnimator showHideAnimator;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public int animationState;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Runnable hideRunnable;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public float lastRawY;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public float pendingScrollOffset;

    /* JADX INFO: renamed from: N4.N$a */
    /* JADX INFO: compiled from: RVFastScroller.kt */
    @Metadata(m34208d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"N4/N$a", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "Le7/E;", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            Intrinsics3.m34267g(recyclerView, "recyclerView");
            RVFastScroller.this.m8601j();
        }
    }

    /* JADX INFO: renamed from: N4.N$b */
    /* JADX INFO: compiled from: RVFastScroller.kt */
    @Metadata(m34208d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"N4/N$b", "Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver;", "", "positionStart", "itemCount", "Le7/E;", "onItemRangeInserted", "(II)V", "onItemRangeRemoved", "a", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends RecyclerView.AdapterDataObserver {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final void m8607a() {
            RVFastScroller.this.needRecompute = true;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int positionStart, int itemCount) {
            m8607a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int positionStart, int itemCount) {
            m8607a();
        }
    }

    /* JADX INFO: renamed from: N4.N$c */
    /* JADX INFO: compiled from: RVFastScroller.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m34209d2 = {"LN4/N$c;", "Landroid/animation/AnimatorListenerAdapter;", "<init>", "(LN4/N;)V", "Landroid/animation/Animator;", "animation", "Le7/E;", "onAnimationEnd", "(Landroid/animation/Animator;)V", "onAnimationCancel", "", "a", "Z", "canceled", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public boolean canceled;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
            this.canceled = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
            if (this.canceled) {
                this.canceled = false;
                return;
            }
            Object animatedValue = RVFastScroller.this.showHideAnimator.getAnimatedValue();
            Intrinsics3.m34265e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            if (((Float) animatedValue).floatValue() == 0.0f) {
                RVFastScroller.this.animationState = 0;
                RVFastScroller.this.setState(0);
            } else {
                RVFastScroller.this.animationState = 2;
                RVFastScroller.this.requestRedraw();
            }
        }
    }

    /* JADX INFO: renamed from: N4.N$d */
    /* JADX INFO: compiled from: RVFastScroller.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LN4/N$d;", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "<init>", "(LN4/N;)V", "Landroid/animation/ValueAnimator;", "a", "Le7/E;", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator a10) {
            Intrinsics3.m34267g(a10, "a");
            RVFastScroller rVFastScroller = RVFastScroller.this;
            Object animatedValue = a10.getAnimatedValue();
            Intrinsics3.m34265e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            rVFastScroller.alpha = ((Float) animatedValue).floatValue();
            RVFastScroller.this.requestRedraw();
        }
    }

    /* JADX INFO: renamed from: N4.N$f */
    /* JADX INFO: compiled from: RVFastScroller.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;", "a", "()Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<LinearRecyclerLayoutManager> {
        public f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LinearRecyclerLayoutManager invoke() {
            RecyclerView.LayoutManager layoutManager = RVFastScroller.this.rv.getLayoutManager();
            Intrinsics3.m34265e(layoutManager, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager");
            return (LinearRecyclerLayoutManager) layoutManager;
        }
    }

    public RVFastScroller(RecyclerView rv, int i10, int i11, InterfaceC10177a<Unit> interfaceC10177a) {
        Intrinsics3.m34267g(rv, "rv");
        this.rv = rv;
        this.colorNormal = i10;
        this.colorPressed = i11;
        this.onScrollStarted = interfaceC10177a;
        Context context = rv.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        this.thumbWidth = (int) DimensionExtensions.m40373b(context, C8495b.f33161r1);
        Context context2 = rv.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        this.touchWidth = (int) DimensionExtensions.m40373b(context2, C8495b.f33164s1);
        Context context3 = rv.getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        this.padding = (int) DimensionExtensions.m40373b(context3, C8495b.f33167t1);
        this.needRecompute = true;
        this.layoutManager = LazyJVM.m27662b(new f());
        this.alpha = 1.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        this.showHideAnimator = valueAnimatorOfFloat;
        this.hideRunnable = new Runnable() { // from class: N4.M
            @Override // java.lang.Runnable
            public final void run() {
                RVFastScroller.m8600n(this.f7406e);
            }
        };
        rv.setVerticalScrollBarEnabled(false);
        rv.addItemDecoration(this);
        rv.addOnItemTouchListener(this);
        rv.addOnScrollListener(new a());
        RecyclerView.Adapter adapter = rv.getAdapter();
        if (adapter != null) {
            adapter.registerAdapterDataObserver(new b());
        }
    }

    private final void hide(int d10) {
        ValueAnimator valueAnimator = this.showHideAnimator;
        if (this.animationState == 1) {
            valueAnimator.cancel();
            this.animationState = 2;
        }
        if (this.animationState == 2) {
            this.animationState = 3;
            valueAnimator.setFloatValues(this.alpha, 0.0f);
            valueAnimator.setDuration(d10);
            valueAnimator.start();
        }
    }

    private final boolean isPointInsideVerticalThumb(float x9, float y9) {
        float f10 = this.rvPaddingTop + this.thumbY;
        return x9 >= ((float) (this.rvWidth - this.touchWidth)) && y9 >= f10 && y9 < f10 + ((float) this.thumbHeight);
    }

    /* JADX INFO: renamed from: n */
    public static final void m8600n(RVFastScroller this$0) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.hide(JsonLocation.MAX_CONTENT_SNIPPET);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestRedraw() {
        this.rv.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setState(int st) {
        if (this.state == 2 && st != 2) {
            this.needRecompute = true;
            this.pendingScrollOffset = 0.0f;
        }
        if (st == 0) {
            requestRedraw();
        } else {
            show();
        }
        if (this.state == 2 && st != 2) {
            resetHideDelay(PathInterpolatorCompat.MAX_NUM_POINTS);
        } else if (st == 1) {
            resetHideDelay(1500);
        }
        this.state = st;
    }

    public final void cancelHide() {
        this.rv.removeCallbacks(this.hideRunnable);
    }

    /* JADX INFO: renamed from: j */
    public final void m8601j() {
        if (this.rvWidth == 0 || this.rvHeight == 0) {
            this.rvWidth = this.rv.getWidth();
            this.rvHeight = this.rv.getHeight();
        }
        this.rvPaddingTop = this.rv.getPaddingTop();
        this.rvPaddingBottom = this.rv.getPaddingBottom();
        this.needRecompute = false;
        int iComputeVerticalScrollOffset = this.rv.computeVerticalScrollOffset();
        int iComputeVerticalScrollRange = this.rv.computeVerticalScrollRange() - this.rv.computeVerticalScrollExtent();
        this.scrollableRange = iComputeVerticalScrollRange;
        if (iComputeVerticalScrollRange <= 0) {
            setState(0);
            return;
        }
        float f10 = iComputeVerticalScrollOffset / iComputeVerticalScrollRange;
        int i10 = (this.rvHeight - this.rvPaddingTop) - this.rvPaddingBottom;
        int i11 = i10 / 3;
        this.thumbHeight = i11;
        int i12 = i10 - i11;
        if (i12 <= 0) {
            setState(0);
            return;
        }
        this.thumbScrollRange = i12;
        m8606p(f10);
        int i13 = this.state;
        if (i13 == 0 || i13 == 1) {
            setState(1);
        }
    }

    /* JADX INFO: renamed from: k */
    public final LinearRecyclerLayoutManager m8602k() {
        return (LinearRecyclerLayoutManager) this.layoutManager.getValue();
    }

    /* JADX INFO: renamed from: l */
    public final boolean m8603l(MotionEvent me) {
        if (this.state != 1 || !isPointInsideVerticalThumb(me.getX(), me.getY())) {
            return false;
        }
        cancelHide();
        setState(2);
        requestRedraw();
        this.lastRawY = me.getRawY();
        InterfaceC10177a<Unit> interfaceC10177a = this.onScrollStarted;
        if (interfaceC10177a != null) {
            interfaceC10177a.invoke();
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final void m8604m(MotionEvent me) {
        if (this.state != 2 || this.thumbScrollRange <= 0.0f) {
            return;
        }
        show();
        float rawY = me.getRawY();
        float f10 = rawY - this.lastRawY;
        this.lastRawY = rawY;
        float f11 = this.thumbY;
        this.thumbY = _Ranges.m40825i(f10 + f11, 0.0f, this.thumbScrollRange);
        requestRedraw();
        int iComputeVerticalScrollRange = this.rv.computeVerticalScrollRange() - ((this.rvHeight - this.rvPaddingTop) - this.rvPaddingBottom);
        if (iComputeVerticalScrollRange <= 0) {
            return;
        }
        float f12 = this.pendingScrollOffset + (((this.thumbY - f11) / this.thumbScrollRange) * iComputeVerticalScrollRange);
        int i10 = (int) f12;
        this.pendingScrollOffset = f12 - i10;
        if (i10 != 0) {
            if (Math.abs(i10) > this.rvHeight) {
                m8605o(this.thumbY / this.thumbScrollRange);
            } else {
                this.rv.scrollBy(0, i10);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m8605o(float ratio) {
        int iFindLastVisibleItemPosition = m8602k().findLastVisibleItemPosition() - m8602k().findFirstVisibleItemPosition();
        RecyclerView.Adapter adapter = this.rv.getAdapter();
        int itemCount = (adapter != null ? adapter.getItemCount() : 0) - iFindLastVisibleItemPosition;
        if (itemCount <= 0) {
            return;
        }
        m8602k().scrollToPositionWithOffset(_Ranges.m40826j(MathJVM.m39427d(itemCount * ratio), 0, itemCount), 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas canvas, RecyclerView parent, RecyclerView.State st) {
        Intrinsics3.m34267g(canvas, "canvas");
        Intrinsics3.m34267g(parent, "parent");
        Intrinsics3.m34267g(st, "st");
        if (this.rvWidth != this.rv.getWidth() || this.rvHeight != this.rv.getHeight()) {
            this.rvWidth = this.rv.getWidth();
            this.rvHeight = this.rv.getHeight();
            this.needRecompute = true;
        }
        if (this.rvPaddingTop != this.rv.getPaddingTop() || this.rvPaddingBottom != this.rv.getPaddingBottom()) {
            this.needRecompute = true;
        }
        if (this.needRecompute) {
            m8601j();
        }
        if (this.animationState == 0 || this.state == 0) {
            return;
        }
        canvas.save();
        int i10 = this.rvWidth;
        int i11 = this.thumbWidth;
        float f10 = (i10 - i11) - this.padding;
        float f11 = this.rvPaddingTop + this.thumbY;
        float f12 = this.thumbHeight + f11;
        float f13 = i11 + f10;
        canvas.clipRect(f10, f11, f13, f12);
        int i12 = this.state == 2 ? this.colorPressed : this.colorNormal;
        float f14 = this.alpha;
        if (f14 != 1.0f) {
            i12 = (((int) ((i12 >>> 24) * f14)) << 24) | (16777215 & i12);
        }
        Paint paint = new Paint();
        paint.setColor(i12);
        float f15 = this.thumbWidth;
        Path path = new Path();
        int i13 = this.padding;
        path.addRoundRect(new RectF(f10, f11 + i13, f13, f12 - i13), f15, f15, Path.Direction.CW);
        canvas.drawPath(path, paint);
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0025  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent me) {
        Intrinsics3.m34267g(rv, "rv");
        Intrinsics3.m34267g(me, "me");
        int action = me.getAction();
        if (action == 0) {
            return m8603l(me);
        }
        if (action == 1) {
            if (this.state == 2) {
                return false;
            }
            setState(1);
            requestRedraw();
        } else if (action != 2) {
            if (action != 3) {
                return false;
            }
            if (this.state == 2) {
                return false;
            }
            setState(1);
            requestRedraw();
        } else if (this.state != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView rv, MotionEvent me) {
        Intrinsics3.m34267g(rv, "rv");
        Intrinsics3.m34267g(me, "me");
        if (this.state == 0) {
            return;
        }
        int action = me.getAction();
        if (action != 0 && action != 1) {
            if (action == 2) {
                m8604m(me);
                return;
            } else if (action != 3) {
                return;
            }
        }
        onInterceptTouchEvent(rv, me);
    }

    /* JADX INFO: renamed from: p */
    public final void m8606p(float ratio) {
        if (this.state == 2) {
            this.thumbY = _Ranges.m40825i(this.thumbY, 0.0f, this.thumbScrollRange);
        } else {
            this.thumbY = ratio * this.thumbScrollRange;
        }
    }

    public final void resetHideDelay(int delay) {
        cancelHide();
        this.rv.postDelayed(this.hideRunnable, delay);
    }

    public final void show() {
        ValueAnimator valueAnimator = this.showHideAnimator;
        if (this.animationState == 3) {
            valueAnimator.cancel();
            this.animationState = 0;
        }
        if (this.animationState == 0) {
            this.animationState = 1;
            valueAnimator.setFloatValues(this.alpha, 1.0f);
            valueAnimator.setDuration(200L);
            valueAnimator.setStartDelay(0L);
            valueAnimator.start();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean disallowIntercept) {
    }
}
