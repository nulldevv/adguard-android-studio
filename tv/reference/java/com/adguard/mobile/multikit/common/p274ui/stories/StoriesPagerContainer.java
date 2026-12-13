package com.adguard.mobile.multikit.common.p274ui.stories;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.stories.StoriesPagerContainer;
import p016B6.InterfaceC0107a;
import p070H6._Ranges;
import p362l2.C6505e;
import p376m6.Unit;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: StoriesPagerContainer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 X2\u00020\u0001:\u0003qrsB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010!J\u0017\u0010$\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010\u0016J\u001f\u0010\f\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\f\u0010\u001aJ\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010\u0016J\u000f\u0010&\u001a\u00020\u000fH\u0002¢\u0006\u0004\b&\u0010!J\u000f\u0010'\u001a\u00020\u000fH\u0002¢\u0006\u0004\b'\u0010!J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000fH\u0002¢\u0006\u0004\b-\u0010!J\u000f\u0010.\u001a\u00020\u000fH\u0002¢\u0006\u0004\b.\u0010!J\u0017\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000bH\u0002¢\u0006\u0004\b0\u0010\u0016J\u0017\u00101\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b1\u00102J%\u00104\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001cH\u0002¢\u0006\u0004\b4\u0010\u001fJ\u000f\u00105\u001a\u00020\u000fH\u0014¢\u0006\u0004\b5\u0010!J\u000f\u00106\u001a\u00020\u000fH\u0014¢\u0006\u0004\b6\u0010!J\u0015\u00109\u001a\u00020\u000f2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u000fH\u0014¢\u0006\u0004\b;\u0010!J\u0015\u0010=\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020\r¢\u0006\u0004\b=\u00102J\u0015\u0010>\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020\r¢\u0006\u0004\b>\u00102J\u000f\u0010?\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bA\u0010@J\u0017\u0010D\u001a\u00020\r2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\r2\u0006\u0010F\u001a\u00020BH\u0016¢\u0006\u0004\bG\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010IR\u0016\u0010O\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010R\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Z\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010XR\u0016\u0010[\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010XR\u0016\u0010\\\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010XR\u0016\u0010]\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010NR\u0016\u0010^\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010NR\u0016\u0010_\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010NR\u0016\u0010`\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010QR\u0016\u0010a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010QR\u0016\u0010b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010QR\u0016\u0010c\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010XR\u0018\u0010f\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010eR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010eR\u0018\u0010i\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010hR\u0016\u0010k\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010jR\u0016\u0010l\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010NR\u0016\u0010m\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010NR\u0016\u0010o\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010QR\u0016\u0010p\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010Q¨\u0006t"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "direction", "", "x", "", "canDrag", "Lm6/E;", "q", "(IFZ)V", "B", "(I)V", "deltaX", "o", "(F)V", "velocityX", "cancelled", "y", "(FZ)V", "targetX", "Lkotlin/Function0;", "onEnd", "E", "(FLB6/a;)V", "w", "()V", "u", "C", "n", "settleBoundaryToPosition", "t", "v", "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;", "type", "", "r", "(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;)J", "z", "s", "translationY", "p", "A", "(Z)V", "targetY", "G", "onAttachedToWindow", "onFinishInflate", "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;", "listener", "setListener", "(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;)V", "onDetachedFromWindow", "has", "setHasPrev", "setHasNext", "getCurrentPageContainer", "()Landroid/widget/FrameLayout;", "getAdjacentPageContainer", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "e", "Landroid/widget/FrameLayout;", "currentPage", IntegerTokenConverter.CONVERTER_KEY, "adjacentPage", "j", "Z", "disposed", "k", "I", "touchSlop", "Landroid/view/VelocityTracker;", "l", "Landroid/view/VelocityTracker;", "velocityTracker", "m", "F", "downX", "downY", "lastX", "dragStartY", "isDragging", "isVerticalDragging", "isBoundaryDragging", "dragDirection", "boundaryDirection", "activePointerId", "lastVerticalTranslation", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator;", "settleAnimator", "verticalSettleAnimator", "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;", "interaction", "J", "interactionGeneration", "hasPrev", "hasNext", "D", "sysLeftEdgePx", "sysRightEdgePx", "a", "b", "c", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class StoriesPagerContainer extends FrameLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public long interactionGeneration;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public boolean hasPrev;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public boolean hasNext;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public int sysLeftEdgePx;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public int sysRightEdgePx;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public FrameLayout currentPage;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public FrameLayout adjacentPage;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean disposed;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final int touchSlop;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public VelocityTracker velocityTracker;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public float downX;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public float downY;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public float lastX;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public float dragStartY;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean isDragging;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean isVerticalDragging;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public boolean isBoundaryDragging;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public int dragDirection;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public int boundaryDirection;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public int activePointerId;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public float lastVerticalTranslation;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public ValueAnimator settleAnimator;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public ValueAnimator verticalSettleAnimator;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public EnumC4295b interaction;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$b */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;", "", "<init>", "(Ljava/lang/String;I)V", "Horizontal", "Boundary", "Vertical", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum EnumC4295b {
        Horizontal,
        Boundary,
        Vertical;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<EnumC4295b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;", "", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface InterfaceC4296c {
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$d */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4297d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10977a;

        static {
            int[] iArr = new int[EnumC4295b.values().length];
            try {
                iArr[EnumC4295b.Horizontal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4295b.Boundary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4295b.Vertical.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f10977a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$e */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4298e extends Lambda implements InterfaceC0107a<Unit> {
        public C4298e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StoriesPagerContainer.this.m12112w();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$f */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4299f extends Lambda implements InterfaceC0107a<Unit> {
        public C4299f() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StoriesPagerContainer.this.m12110u();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$g */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4300g extends Lambda implements InterfaceC0107a<Unit> {
        public C4300g() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StoriesPagerContainer.m12094j(StoriesPagerContainer.this);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$h */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4301h extends Lambda implements InterfaceC0107a<Unit> {
        public C4301h() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StoriesPagerContainer.m12094j(StoriesPagerContainer.this);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$i */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, m19802d2 = {"com/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$i", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lm6/E;", "onAnimationEnd", "(Landroid/animation/Animator;)V", "onAnimationCancel", "onAnimationStart", "onAnimationRepeat", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C4302i implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Ref f10982a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f10983b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ StoriesPagerContainer f10984c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ FrameLayout f10985d;

        public C4302i(Ref ref, long j9, StoriesPagerContainer storiesPagerContainer, FrameLayout frameLayout) {
            this.f10982a = ref;
            this.f10983b = j9;
            this.f10984c = storiesPagerContainer;
            this.f10985d = frameLayout;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
            onAnimationEnd(animation);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
            if (this.f10982a.f16743e || this.f10983b != this.f10984c.interactionGeneration) {
                return;
            }
            this.f10982a.f16743e = true;
            this.f10984c.settleAnimator = null;
            this.f10984c.m12115z();
            this.f10984c.boundaryDirection = 0;
            this.f10985d.setAlpha(1.0f);
            this.f10985d.setTranslationX(0.0f);
            StoriesPagerContainer.m12094j(this.f10984c);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$j */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, m19802d2 = {"com/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$j", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lm6/E;", "onAnimationEnd", "(Landroid/animation/Animator;)V", "onAnimationCancel", "onAnimationStart", "onAnimationRepeat", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C4303j implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Ref f10986a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f10987b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ StoriesPagerContainer f10988c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC0107a<Unit> f10989d;

        public C4303j(Ref ref, long j9, StoriesPagerContainer storiesPagerContainer, InterfaceC0107a<Unit> interfaceC0107a) {
            this.f10986a = ref;
            this.f10987b = j9;
            this.f10988c = storiesPagerContainer;
            this.f10989d = interfaceC0107a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
            onAnimationEnd(animation);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
            if (this.f10986a.f16743e || this.f10987b != this.f10988c.interactionGeneration) {
                return;
            }
            this.f10986a.f16743e = true;
            this.f10988c.settleAnimator = null;
            this.f10989d.invoke();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$k */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, m19802d2 = {"com/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lm6/E;", "onAnimationEnd", "(Landroid/animation/Animator;)V", "onAnimationCancel", "onAnimationStart", "onAnimationRepeat", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C4304k implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Ref f10990a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f10991b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ StoriesPagerContainer f10992c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC0107a<Unit> f10993d;

        public C4304k(Ref ref, long j9, StoriesPagerContainer storiesPagerContainer, InterfaceC0107a<Unit> interfaceC0107a) {
            this.f10990a = ref;
            this.f10991b = j9;
            this.f10992c = storiesPagerContainer;
            this.f10993d = interfaceC0107a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
            if (this.f10990a.f16743e || this.f10991b != this.f10992c.interactionGeneration) {
                return;
            }
            this.f10992c.setTranslationY(0.0f);
            this.f10992c.setAlpha(1.0f);
            onAnimationEnd(animation);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
            if (this.f10990a.f16743e || this.f10991b != this.f10992c.interactionGeneration) {
                return;
            }
            this.f10990a.f16743e = true;
            this.f10992c.verticalSettleAnimator = null;
            this.f10992c.m12115z();
            this.f10993d.invoke();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoriesPagerContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m19859f(context, "context");
    }

    /* JADX INFO: renamed from: D */
    public static final void m12082D(long j9, StoriesPagerContainer this$0, FrameLayout curr, float f9, float f10, float f11, ValueAnimator animator) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(curr, "$curr");
        Intrinsics.m19859f(animator, "animator");
        if (j9 != this$0.interactionGeneration) {
            return;
        }
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.m19857d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        curr.setTranslationX(f9 + ((f10 - f9) * fFloatValue));
        curr.setAlpha(f11 + ((1.0f - f11) * fFloatValue));
    }

    /* JADX INFO: renamed from: F */
    public static final void m12083F(long j9, StoriesPagerContainer this$0, float f9, float f10, FrameLayout curr, FrameLayout adj, int i9, ValueAnimator animator) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(curr, "$curr");
        Intrinsics.m19859f(adj, "$adj");
        Intrinsics.m19859f(animator, "animator");
        if (j9 != this$0.interactionGeneration) {
            return;
        }
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.m19857d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = f9 + ((f10 - f9) * ((Float) animatedValue).floatValue());
        curr.setTranslationX(fFloatValue);
        adj.setTranslationX(i9 == -1 ? fFloatValue + this$0.getWidth() : fFloatValue - this$0.getWidth());
    }

    /* JADX INFO: renamed from: H */
    public static final void m12084H(long j9, StoriesPagerContainer this$0, float f9, float f10, float f11, float f12, ValueAnimator animator) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(animator, "animator");
        if (j9 != this$0.interactionGeneration) {
            return;
        }
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.m19857d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        this$0.setTranslationY(f9 + ((f10 - f9) * fFloatValue));
        this$0.setAlpha(f11 + ((f12 - f11) * fFloatValue));
    }

    /* JADX INFO: renamed from: e */
    public static final WindowInsetsCompat m12089e(StoriesPagerContainer this$0, View view, WindowInsetsCompat insets) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(view, "<anonymous parameter 0>");
        Intrinsics.m19859f(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemGestures());
        Intrinsics.m19858e(insets2, "getInsets(...)");
        this$0.sysLeftEdgePx = insets2.left;
        this$0.sysRightEdgePx = insets2.right;
        return insets;
    }

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ InterfaceC4296c m12094j(StoriesPagerContainer storiesPagerContainer) {
        storiesPagerContainer.getClass();
        return null;
    }

    private final void settleBoundaryToPosition(final float targetX) {
        final FrameLayout frameLayout = this.currentPage;
        if (frameLayout == null) {
            return;
        }
        final float translationX = frameLayout.getTranslationX();
        final float alpha = frameLayout.getAlpha();
        final long j9 = this.interactionGeneration;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Z3.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                StoriesPagerContainer.m12082D(j9, this, frameLayout, translationX, targetX, alpha, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new C4302i(new Ref(), j9, this, frameLayout));
        valueAnimatorOfFloat.start();
        this.settleAnimator = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: A */
    public final void m12098A(boolean cancelled) {
        float translationY = getHeight() > 0 ? getTranslationY() / getHeight() : 0.0f;
        if (cancelled || translationY <= 0.15f) {
            m12102G(0.0f, new C4301h());
        } else {
            m12102G(getHeight(), new C4300g());
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m12099B(int direction) {
        FrameLayout frameLayout = this.adjacentPage;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
            frameLayout.setTranslationX(direction == -1 ? getWidth() : -getWidth());
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m12100C() {
        FrameLayout frameLayout = this.currentPage;
        if (frameLayout != null) {
            frameLayout.setTranslationX(0.0f);
        }
        FrameLayout frameLayout2 = this.adjacentPage;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(4);
            frameLayout2.setTranslationX(0.0f);
        }
        this.dragDirection = 0;
    }

    /* JADX INFO: renamed from: E */
    public final void m12101E(final float targetX, InterfaceC0107a<Unit> onEnd) {
        final FrameLayout frameLayout;
        final FrameLayout frameLayout2 = this.currentPage;
        if (frameLayout2 == null || (frameLayout = this.adjacentPage) == null) {
            return;
        }
        final float translationX = frameLayout2.getTranslationX();
        final long j9 = this.interactionGeneration;
        final int i9 = this.dragDirection;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Z3.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                StoriesPagerContainer.m12083F(j9, this, translationX, targetX, frameLayout2, frameLayout, i9, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new C4303j(new Ref(), j9, this, onEnd));
        valueAnimatorOfFloat.start();
        this.settleAnimator = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: G */
    public final void m12102G(final float targetY, InterfaceC0107a<Unit> onEnd) {
        final float translationY = getTranslationY();
        final float alpha = getAlpha();
        final float f9 = targetY > 0.0f ? 0.0f : 1.0f;
        final long j9 = this.interactionGeneration;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Z3.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                StoriesPagerContainer.m12084H(j9, this, translationY, targetY, alpha, f9, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new C4304k(new Ref(), j9, this, onEnd));
        valueAnimatorOfFloat.start();
        this.verticalSettleAnimator = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: getAdjacentPageContainer, reason: from getter */
    public final FrameLayout getAdjacentPage() {
        return this.adjacentPage;
    }

    /* JADX INFO: renamed from: getCurrentPageContainer, reason: from getter */
    public final FrameLayout getCurrentPage() {
        return this.currentPage;
    }

    /* JADX INFO: renamed from: n */
    public final void m12103n(float deltaX) {
        FrameLayout frameLayout = this.currentPage;
        if (frameLayout == null) {
            return;
        }
        float translationX = frameLayout.getTranslationX() + (deltaX * 0.25f);
        float width = getWidth() * 0.3f;
        float fM2284h = this.boundaryDirection == -1 ? _Ranges.m2284h(translationX, -width, 0.0f) : _Ranges.m2284h(translationX, 0.0f, width);
        frameLayout.setTranslationX(fM2284h);
        frameLayout.setAlpha(_Ranges.m2284h(1.0f - ((width > 0.0f ? Math.abs(fM2284h) / width : 0.0f) * 0.5f), 0.5f, 1.0f));
    }

    /* JADX INFO: renamed from: o */
    public final void m12104o(float deltaX) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2 = this.currentPage;
        if (frameLayout2 == null || (frameLayout = this.adjacentPage) == null) {
            return;
        }
        float translationX = frameLayout2.getTranslationX() + deltaX;
        float fM2284h = this.dragDirection == -1 ? _Ranges.m2284h(translationX, -getWidth(), 0.0f) : _Ranges.m2284h(translationX, 0.0f, getWidth());
        frameLayout2.setTranslationX(fM2284h);
        frameLayout.setTranslationX(this.dragDirection == -1 ? fM2284h + getWidth() : fM2284h - getWidth());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        m12108s();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setId(C6505e.f17026V);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.currentPage = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setId(C6505e.f17025U);
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout2.setVisibility(4);
        this.adjacentPage = frameLayout2;
        addView(frameLayout2);
        addView(this.currentPage);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ba  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        VelocityTracker velocityTracker;
        int iFindPointerIndex;
        ViewParent parent;
        Intrinsics.m19859f(ev, "ev");
        boolean z9 = false;
        if (this.disposed) {
            return false;
        }
        int actionMasked = ev.getActionMasked();
        if (actionMasked == 0) {
            m12109t();
            m12111v();
            m12108s();
            this.activePointerId = ev.getPointerId(0);
            this.downX = ev.getX();
            this.downY = ev.getY();
            this.lastX = ev.getX();
            this.isDragging = false;
            this.isVerticalDragging = false;
            this.isBoundaryDragging = false;
            this.dragDirection = 0;
            this.boundaryDirection = 0;
            VelocityTracker velocityTracker2 = this.velocityTracker;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
            }
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.velocityTracker = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(ev);
            }
            return false;
        }
        if (actionMasked == 1) {
            velocityTracker = this.velocityTracker;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            this.velocityTracker = null;
        } else {
            if (actionMasked == 2) {
                VelocityTracker velocityTracker3 = this.velocityTracker;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(ev);
                }
                float x9 = ev.getX() - this.downX;
                float y9 = ev.getY() - this.downY;
                float fAbs = Math.abs(x9);
                float fAbs2 = Math.abs(y9);
                float f9 = this.downX;
                boolean z10 = f9 < ((float) this.sysLeftEdgePx) || f9 > ((float) (getWidth() - this.sysRightEdgePx));
                int i9 = this.touchSlop;
                if (fAbs > i9 && fAbs > fAbs2 * 1.5f) {
                    if (z10) {
                        return false;
                    }
                    int i10 = x9 < 0.0f ? -1 : 1;
                    if ((i10 == -1 && this.hasNext) || (i10 == 1 && this.hasPrev)) {
                        z9 = true;
                    }
                    m12106q(i10, ev.getX(), z9);
                    return true;
                }
                if (y9 <= i9 || fAbs2 <= fAbs * 1.5f || (iFindPointerIndex = ev.findPointerIndex(this.activePointerId)) < 0) {
                    return false;
                }
                this.isVerticalDragging = true;
                this.dragStartY = ev.getY(iFindPointerIndex);
                this.lastVerticalTranslation = 0.0f;
                if (m12107r(EnumC4295b.Vertical) == this.interactionGeneration && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                return true;
            }
            if (actionMasked == 3) {
                velocityTracker = this.velocityTracker;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                this.velocityTracker = null;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0078  */
    /* JADX WARN: Code duplicated, block: B:28:0x007e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:37:0x0095  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00be  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e0  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean z9;
        VelocityTracker velocityTracker;
        float xVelocity;
        boolean z10;
        VelocityTracker velocityTracker2;
        ViewParent parent;
        VelocityTracker velocityTracker3;
        boolean z11;
        int iFindPointerIndex;
        Intrinsics.m19859f(event, "event");
        if (this.disposed) {
            return false;
        }
        VelocityTracker velocityTracker4 = this.velocityTracker;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(event);
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 1) {
            if (this.isDragging) {
                velocityTracker3 = this.velocityTracker;
                if (velocityTracker3 != null) {
                    velocityTracker3.computeCurrentVelocity(1000);
                }
                VelocityTracker velocityTracker5 = this.velocityTracker;
                xVelocity = velocityTracker5 != null ? velocityTracker5.getXVelocity() : 0.0f;
                if (event.getActionMasked() == 3) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                m12114y(xVelocity, z11);
                this.isDragging = false;
            } else if (this.isBoundaryDragging) {
                velocityTracker = this.velocityTracker;
                if (velocityTracker != null) {
                    velocityTracker.computeCurrentVelocity(1000);
                }
                VelocityTracker velocityTracker6 = this.velocityTracker;
                xVelocity = velocityTracker6 != null ? velocityTracker6.getXVelocity() : 0.0f;
                if (event.getActionMasked() == 3) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                m12113x(xVelocity, z10);
                this.isBoundaryDragging = false;
            } else if (this.isVerticalDragging) {
                if (event.getActionMasked() == 3) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                m12098A(z9);
                this.isVerticalDragging = false;
            }
            velocityTracker2 = this.velocityTracker;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
            }
            this.velocityTracker = null;
            parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.isDragging) {
                    velocityTracker3 = this.velocityTracker;
                    if (velocityTracker3 != null) {
                        velocityTracker3.computeCurrentVelocity(1000);
                    }
                    VelocityTracker velocityTracker7 = this.velocityTracker;
                    if (velocityTracker7 != null) {
                    }
                    if (event.getActionMasked() == 3) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    m12114y(xVelocity, z11);
                    this.isDragging = false;
                } else if (this.isBoundaryDragging) {
                    velocityTracker = this.velocityTracker;
                    if (velocityTracker != null) {
                        velocityTracker.computeCurrentVelocity(1000);
                    }
                    VelocityTracker velocityTracker8 = this.velocityTracker;
                    if (velocityTracker8 != null) {
                    }
                    if (event.getActionMasked() == 3) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    m12113x(xVelocity, z10);
                    this.isBoundaryDragging = false;
                } else if (this.isVerticalDragging) {
                    if (event.getActionMasked() == 3) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    m12098A(z9);
                    this.isVerticalDragging = false;
                }
                velocityTracker2 = this.velocityTracker;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                }
                this.velocityTracker = null;
                parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            }
        } else if (this.isDragging) {
            float x9 = event.getX() - this.lastX;
            this.lastX = event.getX();
            m12104o(x9);
        } else if (this.isBoundaryDragging) {
            float x10 = event.getX() - this.lastX;
            this.lastX = event.getX();
            m12103n(x10);
        } else {
            if (!this.isVerticalDragging || (iFindPointerIndex = event.findPointerIndex(this.activePointerId)) < 0) {
                return true;
            }
            float fM2278b = (this.lastVerticalTranslation * 0.3f) + (_Ranges.m2278b(event.getY(iFindPointerIndex) - this.dragStartY, 0.0f) * 0.7f);
            this.lastVerticalTranslation = fM2278b;
            m12105p(fM2278b);
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m12105p(float translationY) {
        setTranslationY(translationY);
        setAlpha(_Ranges.m2284h(1.0f - ((getHeight() > 0 ? translationY / getHeight() : 0.0f) * 0.7f), 0.3f, 1.0f));
    }

    /* JADX INFO: renamed from: q */
    public final void m12106q(int direction, float x9, boolean canDrag) {
        this.isDragging = canDrag;
        this.isBoundaryDragging = !canDrag;
        this.dragDirection = canDrag ? direction : 0;
        this.boundaryDirection = canDrag ? 0 : direction;
        this.lastX = x9;
        if (m12107r(canDrag ? EnumC4295b.Horizontal : EnumC4295b.Boundary) != this.interactionGeneration) {
            return;
        }
        if (canDrag) {
            m12099B(direction);
        }
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    /* JADX INFO: renamed from: r */
    public final long m12107r(EnumC4295b type) {
        this.interaction = type;
        long j9 = this.interactionGeneration + 1;
        this.interactionGeneration = j9;
        return j9;
    }

    /* JADX INFO: renamed from: s */
    public final void m12108s() {
        EnumC4295b enumC4295b = this.interaction;
        m12115z();
        ValueAnimator valueAnimator = this.settleAnimator;
        ValueAnimator valueAnimator2 = this.verticalSettleAnimator;
        this.settleAnimator = null;
        this.verticalSettleAnimator = null;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
        }
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.velocityTracker = null;
        this.activePointerId = -1;
        this.boundaryDirection = 0;
        this.lastVerticalTranslation = 0.0f;
        m12100C();
        FrameLayout frameLayout = this.currentPage;
        if (frameLayout != null) {
            frameLayout.setAlpha(1.0f);
        }
        setTranslationY(0.0f);
        setAlpha(1.0f);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        if (enumC4295b == null) {
            return;
        }
        int i9 = C4297d.f10977a[enumC4295b.ordinal()];
    }

    public final void setHasNext(boolean has) {
        this.hasNext = has;
    }

    public final void setHasPrev(boolean has) {
        this.hasPrev = has;
    }

    public final void setListener(InterfaceC4296c listener) {
        Intrinsics.m19859f(listener, "listener");
        this.disposed = false;
    }

    /* JADX INFO: renamed from: t */
    public final void m12109t() {
        ValueAnimator valueAnimator = this.settleAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.settleAnimator = null;
    }

    /* JADX INFO: renamed from: u */
    public final void m12110u() {
        m12115z();
        m12100C();
    }

    /* JADX INFO: renamed from: v */
    public final void m12111v() {
        ValueAnimator valueAnimator = this.verticalSettleAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.verticalSettleAnimator = null;
    }

    /* JADX INFO: renamed from: w */
    public final void m12112w() {
        m12115z();
        m12100C();
    }

    /* JADX INFO: renamed from: x */
    public final void m12113x(float velocityX, boolean cancelled) {
        if (!cancelled && this.boundaryDirection == -1) {
            int i9 = (velocityX > (-800.0f) ? 1 : (velocityX == (-800.0f) ? 0 : -1));
        }
        long j9 = this.interactionGeneration;
        if (j9 != j9) {
            return;
        }
        settleBoundaryToPosition(0.0f);
    }

    /* JADX INFO: renamed from: y */
    public final void m12114y(float velocityX, boolean cancelled) {
        int i9;
        FrameLayout frameLayout = this.currentPage;
        if (frameLayout == null) {
            return;
        }
        float translationX = frameLayout.getTranslationX();
        float width = getWidth() * 0.3f;
        if (cancelled || (Math.abs(translationX) <= width && (((i9 = this.dragDirection) != -1 || velocityX >= -400.0f) && (i9 != 1 || velocityX <= 400.0f)))) {
            m12101E(0.0f, new C4299f());
        } else {
            m12101E(this.dragDirection == -1 ? -getWidth() : getWidth(), new C4298e());
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m12115z() {
        this.interaction = null;
        this.interactionGeneration++;
        this.isDragging = false;
        this.isBoundaryDragging = false;
        this.isVerticalDragging = false;
    }

    public /* synthetic */ StoriesPagerContainer(Context context, AttributeSet attributeSet, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, (i10 & 4) != 0 ? 0 : i9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoriesPagerContainer(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        Intrinsics.m19859f(context, "context");
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.activePointerId = -1;
        float f9 = 24;
        this.sysLeftEdgePx = (int) (getResources().getDisplayMetrics().density * f9);
        this.sysRightEdgePx = (int) (f9 * getResources().getDisplayMetrics().density);
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: Z3.c
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return StoriesPagerContainer.m12089e(this.f6815a, view, windowInsetsCompat);
            }
        });
    }
}
