package com.adguard.mobile.multikit.common.p300ui.stories;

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
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.stories.StoriesPagerContainer;
import p225W4.VisibilityExtensions;
import p323e7.Unit;
import p363i3.C8499f;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: StoriesPagerContainer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 62\u00020\u0001:\u0003stuB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0013\u0010\fJ\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001b\u0010\u001aJ\r\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\fJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\"\u0010 J\u0015\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%J'\u0010)\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0014H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010%J\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020&H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020\n2\u0006\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020\u0014H\u0002¢\u0006\u0004\b1\u00102J%\u00106\u001a\u00020\n2\u0006\u00103\u001a\u00020&2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\n04H\u0002¢\u0006\u0004\b6\u00107J\u000f\u0010'\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010\fJ\u000f\u00108\u001a\u00020\nH\u0002¢\u0006\u0004\b8\u0010\fJ\u000f\u00109\u001a\u00020\nH\u0002¢\u0006\u0004\b9\u0010\fJ\u0017\u0010:\u001a\u00020\n2\u0006\u0010,\u001a\u00020&H\u0002¢\u0006\u0004\b:\u0010.J\u001f\u0010;\u001a\u00020\n2\u0006\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020\u0014H\u0002¢\u0006\u0004\b;\u00102J\u0017\u0010<\u001a\u00020\n2\u0006\u00103\u001a\u00020&H\u0002¢\u0006\u0004\b<\u0010.J\u000f\u0010=\u001a\u00020\nH\u0002¢\u0006\u0004\b=\u0010\fJ\u000f\u0010>\u001a\u00020\nH\u0002¢\u0006\u0004\b>\u0010\fJ\u0017\u0010B\u001a\u00020A2\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\nH\u0002¢\u0006\u0004\bD\u0010\fJ\u000f\u0010E\u001a\u00020\nH\u0002¢\u0006\u0004\bE\u0010\fJ\u0017\u0010G\u001a\u00020\n2\u0006\u0010F\u001a\u00020&H\u0002¢\u0006\u0004\bG\u0010.J\u0017\u0010H\u001a\u00020\n2\u0006\u00100\u001a\u00020\u0014H\u0002¢\u0006\u0004\bH\u0010\u0017J%\u0010J\u001a\u00020\n2\u0006\u0010I\u001a\u00020&2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\n04H\u0002¢\u0006\u0004\bJ\u00107R\u0018\u0010M\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010O\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010LR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010V\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010JR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010\\\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010[R\u0016\u0010]\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010[R\u0016\u0010^\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010[R\u0016\u0010_\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010[R\u0016\u0010`\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010SR\u0016\u0010a\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010SR\u0016\u0010b\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010SR\u0016\u0010c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010JR\u0016\u0010d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010JR\u0016\u0010e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010JR\u0016\u0010f\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010[R\u0018\u0010i\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010hR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010hR\u0018\u0010l\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010kR\u0016\u0010n\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010mR\u0016\u0010o\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010SR\u0016\u0010p\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010SR\u0016\u0010q\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010JR\u0016\u0010r\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010J¨\u0006v"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Le7/E;", "onAttachedToWindow", "()V", "onFinishInflate", "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;", "listener", "setListener", "(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;)V", "y", "onDetachedFromWindow", "", "has", "setHasPrev", "(Z)V", "setHasNext", "getCurrentPageContainer", "()Landroid/widget/FrameLayout;", "getAdjacentPageContainer", "K", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "direction", "n", "(I)V", "", "x", "canDrag", "r", "(IFZ)V", "D", "deltaX", "p", "(F)V", "velocityX", "cancelled", "A", "(FZ)V", "targetX", "Lkotlin/Function0;", "onEnd", "G", "(FLt7/a;)V", "v", "E", "o", "z", "settleBoundaryToPosition", "u", "w", "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;", "type", "", "s", "(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;)J", "B", "t", "translationY", "q", "C", "targetY", "I", "e", "Landroid/widget/FrameLayout;", "currentPage", IntegerTokenConverter.CONVERTER_KEY, "adjacentPage", "j", "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;", "k", "Z", "disposed", "l", "touchSlop", "Landroid/view/VelocityTracker;", "m", "Landroid/view/VelocityTracker;", "velocityTracker", "F", "downX", "downY", "lastX", "dragStartY", "isDragging", "isVerticalDragging", "isBoundaryDragging", "dragDirection", "boundaryDirection", "activePointerId", "lastVerticalTranslation", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator;", "settleAnimator", "verticalSettleAnimator", "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;", "interaction", "J", "interactionGeneration", "hasPrev", "hasNext", "sysLeftEdgePx", "sysRightEdgePx", "a", "b", "c", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StoriesPagerContainer extends FrameLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public EnumC6884b interaction;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public long interactionGeneration;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public boolean hasPrev;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public boolean hasNext;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public int sysLeftEdgePx;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public int sysRightEdgePx;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public FrameLayout currentPage;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public FrameLayout adjacentPage;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public InterfaceC6885c listener;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean disposed;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final int touchSlop;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public VelocityTracker velocityTracker;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public float downX;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public float downY;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public float lastX;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public float dragStartY;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean isDragging;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public boolean isVerticalDragging;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public boolean isBoundaryDragging;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public int dragDirection;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public int boundaryDirection;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public int activePointerId;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public float lastVerticalTranslation;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public ValueAnimator settleAnimator;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public ValueAnimator verticalSettleAnimator;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$b */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;", "", "<init>", "(Ljava/lang/String;I)V", "Horizontal", "Boundary", "Vertical", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC6884b {
        Horizontal,
        Boundary,
        Vertical;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC6884b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;", "", "", "direction", "Le7/E;", "f", "(I)V", "a", "e", "()V", "c", "b", "", "translationY", "progress", "g", "(FF)V", "", "commit", DateTokenConverter.CONVERTER_KEY, "(Z)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface InterfaceC6885c {
        /* JADX INFO: renamed from: a */
        void mo24054a(int direction);

        /* JADX INFO: renamed from: b */
        void mo24055b();

        /* JADX INFO: renamed from: c */
        void mo24056c(int direction);

        /* JADX INFO: renamed from: d */
        void mo24057d(boolean commit);

        /* JADX INFO: renamed from: e */
        void mo24058e();

        /* JADX INFO: renamed from: f */
        void mo24059f(int direction);

        /* JADX INFO: renamed from: g */
        void mo24060g(float translationY, float progress);
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$d */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6886d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f25296a;

        static {
            int[] iArr = new int[EnumC6884b.values().length];
            try {
                iArr[EnumC6884b.Horizontal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6884b.Boundary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6884b.Vertical.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f25296a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$e */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6887e extends Lambda implements InterfaceC10177a<Unit> {
        public C6887e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StoriesPagerContainer.this.m24051x();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$f */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6888f extends Lambda implements InterfaceC10177a<Unit> {
        public C6888f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StoriesPagerContainer.this.m24051x();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$g */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6889g extends Lambda implements InterfaceC10177a<Unit> {
        public C6889g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StoriesPagerContainer.this.m24049v();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$h */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6890h extends Lambda implements InterfaceC10177a<Unit> {
        public C6890h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC6885c interfaceC6885c = StoriesPagerContainer.this.listener;
            if (interfaceC6885c != null) {
                interfaceC6885c.mo24057d(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$i */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6891i extends Lambda implements InterfaceC10177a<Unit> {
        public C6891i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC6885c interfaceC6885c = StoriesPagerContainer.this.listener;
            if (interfaceC6885c != null) {
                interfaceC6885c.mo24057d(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$j */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, m34209d2 = {"com/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$j", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Le7/E;", "onAnimationEnd", "(Landroid/animation/Animator;)V", "onAnimationCancel", "onAnimationStart", "onAnimationRepeat", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6892j implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Ref f25302a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f25303b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ StoriesPagerContainer f25304c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ FrameLayout f25305d;

        public C6892j(Ref ref, long j10, StoriesPagerContainer storiesPagerContainer, FrameLayout frameLayout) {
            this.f25302a = ref;
            this.f25303b = j10;
            this.f25304c = storiesPagerContainer;
            this.f25305d = frameLayout;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
            onAnimationEnd(animation);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
            if (this.f25302a.f36704e || this.f25303b != this.f25304c.interactionGeneration) {
                return;
            }
            this.f25302a.f36704e = true;
            this.f25304c.settleAnimator = null;
            this.f25304c.m24034B();
            this.f25304c.boundaryDirection = 0;
            this.f25305d.setAlpha(1.0f);
            this.f25305d.setTranslationX(0.0f);
            InterfaceC6885c interfaceC6885c = this.f25304c.listener;
            if (interfaceC6885c != null) {
                interfaceC6885c.mo24058e();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$k */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, m34209d2 = {"com/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Le7/E;", "onAnimationEnd", "(Landroid/animation/Animator;)V", "onAnimationCancel", "onAnimationStart", "onAnimationRepeat", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6893k implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Ref f25306a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f25307b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ StoriesPagerContainer f25308c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC10177a<Unit> f25309d;

        public C6893k(Ref ref, long j10, StoriesPagerContainer storiesPagerContainer, InterfaceC10177a<Unit> interfaceC10177a) {
            this.f25306a = ref;
            this.f25307b = j10;
            this.f25308c = storiesPagerContainer;
            this.f25309d = interfaceC10177a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
            onAnimationEnd(animation);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
            if (this.f25306a.f36704e || this.f25307b != this.f25308c.interactionGeneration) {
                return;
            }
            this.f25306a.f36704e = true;
            this.f25308c.settleAnimator = null;
            this.f25309d.invoke();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$l */
    /* JADX INFO: compiled from: StoriesPagerContainer.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, m34209d2 = {"com/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$l", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Le7/E;", "onAnimationEnd", "(Landroid/animation/Animator;)V", "onAnimationCancel", "onAnimationStart", "onAnimationRepeat", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6894l implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Ref f25310a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f25311b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ StoriesPagerContainer f25312c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC10177a<Unit> f25313d;

        public C6894l(Ref ref, long j10, StoriesPagerContainer storiesPagerContainer, InterfaceC10177a<Unit> interfaceC10177a) {
            this.f25310a = ref;
            this.f25311b = j10;
            this.f25312c = storiesPagerContainer;
            this.f25313d = interfaceC10177a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
            if (this.f25310a.f36704e || this.f25311b != this.f25312c.interactionGeneration) {
                return;
            }
            this.f25312c.setTranslationY(0.0f);
            this.f25312c.setAlpha(1.0f);
            onAnimationEnd(animation);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
            if (this.f25310a.f36704e || this.f25311b != this.f25312c.interactionGeneration) {
                return;
            }
            this.f25310a.f36704e = true;
            this.f25312c.verticalSettleAnimator = null;
            this.f25312c.m24034B();
            this.f25313d.invoke();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoriesPagerContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX INFO: renamed from: F */
    public static final void m24017F(long j10, StoriesPagerContainer this$0, FrameLayout curr, float f10, float f11, float f12, ValueAnimator animator) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(curr, "$curr");
        Intrinsics3.m34267g(animator, "animator");
        if (j10 != this$0.interactionGeneration) {
            return;
        }
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics3.m34265e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        curr.setTranslationX(f10 + ((f11 - f10) * fFloatValue));
        curr.setAlpha(f12 + ((1.0f - f12) * fFloatValue));
    }

    /* JADX INFO: renamed from: H */
    public static final void m24018H(long j10, StoriesPagerContainer this$0, float f10, float f11, FrameLayout curr, FrameLayout adj, int i10, ValueAnimator animator) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(curr, "$curr");
        Intrinsics3.m34267g(adj, "$adj");
        Intrinsics3.m34267g(animator, "animator");
        if (j10 != this$0.interactionGeneration) {
            return;
        }
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics3.m34265e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = f10 + ((f11 - f10) * ((Float) animatedValue).floatValue());
        curr.setTranslationX(fFloatValue);
        adj.setTranslationX(i10 == -1 ? fFloatValue + this$0.getWidth() : fFloatValue - this$0.getWidth());
    }

    /* JADX INFO: renamed from: J */
    public static final void m24019J(long j10, StoriesPagerContainer this$0, float f10, float f11, float f12, float f13, ValueAnimator animator) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(animator, "animator");
        if (j10 != this$0.interactionGeneration) {
            return;
        }
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics3.m34265e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        this$0.setTranslationY(f10 + ((f11 - f10) * fFloatValue));
        this$0.setAlpha(f12 + ((f13 - f12) * fFloatValue));
    }

    /* JADX INFO: renamed from: e */
    public static final WindowInsetsCompat m24024e(StoriesPagerContainer this$0, View view, WindowInsetsCompat insets) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(view, "<anonymous parameter 0>");
        Intrinsics3.m34267g(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemGestures());
        Intrinsics3.m34266f(insets2, "getInsets(...)");
        this$0.sysLeftEdgePx = insets2.left;
        this$0.sysRightEdgePx = insets2.right;
        return insets;
    }

    private final void settleBoundaryToPosition(final float targetX) {
        final FrameLayout frameLayout = this.currentPage;
        if (frameLayout == null) {
            return;
        }
        final float translationX = frameLayout.getTranslationX();
        final float alpha = frameLayout.getAlpha();
        final long j10 = this.interactionGeneration;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c5.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                StoriesPagerContainer.m24017F(j10, this, frameLayout, translationX, targetX, alpha, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new C6892j(new Ref(), j10, this, frameLayout));
        valueAnimatorOfFloat.start();
        this.settleAnimator = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: A */
    public final void m24033A(float velocityX, boolean cancelled) {
        int i10;
        FrameLayout frameLayout = this.currentPage;
        if (frameLayout == null) {
            return;
        }
        float translationX = frameLayout.getTranslationX();
        float width = getWidth() * 0.3f;
        if (cancelled || (Math.abs(translationX) <= width && (((i10 = this.dragDirection) != -1 || velocityX >= -400.0f) && (i10 != 1 || velocityX <= 400.0f)))) {
            m24038G(0.0f, new C6889g());
        } else {
            m24038G(this.dragDirection == -1 ? -getWidth() : getWidth(), new C6888f());
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m24034B() {
        this.interaction = null;
        this.interactionGeneration++;
        this.isDragging = false;
        this.isBoundaryDragging = false;
        this.isVerticalDragging = false;
    }

    /* JADX INFO: renamed from: C */
    public final void m24035C(boolean cancelled) {
        float translationY = getHeight() > 0 ? getTranslationY() / getHeight() : 0.0f;
        if (cancelled || translationY <= 0.15f) {
            m24039I(0.0f, new C6891i());
        } else {
            m24039I(getHeight(), new C6890h());
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m24036D(int direction) {
        FrameLayout frameLayout = this.adjacentPage;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
            frameLayout.setTranslationX(direction == -1 ? getWidth() : -getWidth());
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m24037E() {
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

    /* JADX INFO: renamed from: G */
    public final void m24038G(final float targetX, InterfaceC10177a<Unit> onEnd) {
        final FrameLayout frameLayout;
        final FrameLayout frameLayout2 = this.currentPage;
        if (frameLayout2 == null || (frameLayout = this.adjacentPage) == null) {
            return;
        }
        final float translationX = frameLayout2.getTranslationX();
        final long j10 = this.interactionGeneration;
        final int i10 = this.dragDirection;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c5.g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                StoriesPagerContainer.m24018H(j10, this, translationX, targetX, frameLayout2, frameLayout, i10, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new C6893k(new Ref(), j10, this, onEnd));
        valueAnimatorOfFloat.start();
        this.settleAnimator = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: I */
    public final void m24039I(final float targetY, InterfaceC10177a<Unit> onEnd) {
        final float translationY = getTranslationY();
        final float alpha = getAlpha();
        final float f10 = targetY > 0.0f ? 0.0f : 1.0f;
        final long j10 = this.interactionGeneration;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c5.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                StoriesPagerContainer.m24019J(j10, this, translationY, targetY, alpha, f10, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new C6894l(new Ref(), j10, this, onEnd));
        valueAnimatorOfFloat.start();
        this.verticalSettleAnimator = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: K */
    public final void m24040K() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2 = this.adjacentPage;
        if (frameLayout2 == null || (frameLayout = this.currentPage) == null) {
            return;
        }
        this.currentPage = frameLayout2;
        this.adjacentPage = frameLayout;
        VisibilityExtensions.m13036c(frameLayout2);
        frameLayout2.setTranslationX(0.0f);
        frameLayout2.bringToFront();
        VisibilityExtensions.m13035b(frameLayout, false, 1, null);
        frameLayout.setTranslationX(0.0f);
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
    public final void m24041n(int direction) {
        if (this.disposed) {
            return;
        }
        if (this.currentPage == null || this.adjacentPage == null) {
            InterfaceC6885c interfaceC6885c = this.listener;
            if (interfaceC6885c != null) {
                interfaceC6885c.mo24058e();
                return;
            }
            return;
        }
        m24047t();
        this.dragDirection = direction;
        long jM24046s = m24046s(EnumC6884b.Horizontal);
        InterfaceC6885c interfaceC6885c2 = this.listener;
        if (interfaceC6885c2 != null) {
            interfaceC6885c2.mo24059f(direction);
        }
        if (jM24046s != this.interactionGeneration) {
            return;
        }
        m24036D(direction);
        m24038G(direction == -1 ? -getWidth() : getWidth(), new C6887e());
    }

    /* JADX INFO: renamed from: o */
    public final void m24042o(float deltaX) {
        FrameLayout frameLayout = this.currentPage;
        if (frameLayout == null) {
            return;
        }
        float translationX = frameLayout.getTranslationX() + (deltaX * 0.25f);
        float width = getWidth() * 0.3f;
        float fM40825i = this.boundaryDirection == -1 ? _Ranges.m40825i(translationX, -width, 0.0f) : _Ranges.m40825i(translationX, 0.0f, width);
        frameLayout.setTranslationX(fM40825i);
        frameLayout.setAlpha(_Ranges.m40825i(1.0f - ((width > 0.0f ? Math.abs(fM40825i) / width : 0.0f) * 0.5f), 0.5f, 1.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        m24047t();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setId(C8499f.f33209T);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.currentPage = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setId(C8499f.f33208S);
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout2.setVisibility(4);
        this.adjacentPage = frameLayout2;
        addView(frameLayout2);
        addView(this.currentPage);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c1  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        VelocityTracker velocityTracker;
        int iFindPointerIndex;
        ViewParent parent;
        Intrinsics3.m34267g(ev, "ev");
        boolean z9 = false;
        if (this.disposed) {
            return false;
        }
        int actionMasked = ev.getActionMasked();
        if (actionMasked == 0) {
            m24048u();
            m24050w();
            m24047t();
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
                float f10 = this.downX;
                boolean z10 = f10 < ((float) this.sysLeftEdgePx) || f10 > ((float) (getWidth() - this.sysRightEdgePx));
                int i10 = this.touchSlop;
                if (fAbs > i10 && fAbs > fAbs2 * 1.5f) {
                    if (z10) {
                        return false;
                    }
                    int i11 = x9 < 0.0f ? -1 : 1;
                    if ((i11 == -1 && this.hasNext) || (i11 == 1 && this.hasPrev)) {
                        z9 = true;
                    }
                    m24045r(i11, ev.getX(), z9);
                    return true;
                }
                if (y9 <= i10 || fAbs2 <= fAbs * 1.5f || (iFindPointerIndex = ev.findPointerIndex(this.activePointerId)) < 0) {
                    return false;
                }
                this.isVerticalDragging = true;
                this.dragStartY = ev.getY(iFindPointerIndex);
                this.lastVerticalTranslation = 0.0f;
                long jM24046s = m24046s(EnumC6884b.Vertical);
                InterfaceC6885c interfaceC6885c = this.listener;
                if (interfaceC6885c != null) {
                    interfaceC6885c.mo24055b();
                }
                if (jM24046s == this.interactionGeneration && (parent = getParent()) != null) {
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
        Intrinsics3.m34267g(event, "event");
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
                m24033A(xVelocity, z11);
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
                m24053z(xVelocity, z10);
                this.isBoundaryDragging = false;
            } else if (this.isVerticalDragging) {
                if (event.getActionMasked() == 3) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                m24035C(z9);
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
                    m24033A(xVelocity, z11);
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
                    m24053z(xVelocity, z10);
                    this.isBoundaryDragging = false;
                } else if (this.isVerticalDragging) {
                    if (event.getActionMasked() == 3) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    m24035C(z9);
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
            m24043p(x9);
        } else if (this.isBoundaryDragging) {
            float x10 = event.getX() - this.lastX;
            this.lastX = event.getX();
            m24042o(x10);
        } else {
            if (!this.isVerticalDragging || (iFindPointerIndex = event.findPointerIndex(this.activePointerId)) < 0) {
                return true;
            }
            float fM40818b = (this.lastVerticalTranslation * 0.3f) + (_Ranges.m40818b(event.getY(iFindPointerIndex) - this.dragStartY, 0.0f) * 0.7f);
            this.lastVerticalTranslation = fM40818b;
            m24044q(fM40818b);
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m24043p(float deltaX) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2 = this.currentPage;
        if (frameLayout2 == null || (frameLayout = this.adjacentPage) == null) {
            return;
        }
        float translationX = frameLayout2.getTranslationX() + deltaX;
        float fM40825i = this.dragDirection == -1 ? _Ranges.m40825i(translationX, -getWidth(), 0.0f) : _Ranges.m40825i(translationX, 0.0f, getWidth());
        frameLayout2.setTranslationX(fM40825i);
        frameLayout.setTranslationX(this.dragDirection == -1 ? fM40825i + getWidth() : fM40825i - getWidth());
    }

    /* JADX INFO: renamed from: q */
    public final void m24044q(float translationY) {
        setTranslationY(translationY);
        float height = getHeight() > 0 ? translationY / getHeight() : 0.0f;
        setAlpha(_Ranges.m40825i(1.0f - (0.7f * height), 0.3f, 1.0f));
        InterfaceC6885c interfaceC6885c = this.listener;
        if (interfaceC6885c != null) {
            interfaceC6885c.mo24060g(translationY, height);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m24045r(int direction, float x9, boolean canDrag) {
        this.isDragging = canDrag;
        this.isBoundaryDragging = !canDrag;
        this.dragDirection = canDrag ? direction : 0;
        this.boundaryDirection = canDrag ? 0 : direction;
        this.lastX = x9;
        long jM24046s = m24046s(canDrag ? EnumC6884b.Horizontal : EnumC6884b.Boundary);
        InterfaceC6885c interfaceC6885c = this.listener;
        if (interfaceC6885c != null) {
            interfaceC6885c.mo24059f(direction);
        }
        if (jM24046s != this.interactionGeneration) {
            return;
        }
        if (canDrag) {
            m24036D(direction);
        }
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    /* JADX INFO: renamed from: s */
    public final long m24046s(EnumC6884b type) {
        this.interaction = type;
        long j10 = this.interactionGeneration + 1;
        this.interactionGeneration = j10;
        return j10;
    }

    public final void setHasNext(boolean has) {
        this.hasNext = has;
    }

    public final void setHasPrev(boolean has) {
        this.hasPrev = has;
    }

    public final void setListener(InterfaceC6885c listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.disposed = false;
        this.listener = listener;
    }

    /* JADX INFO: renamed from: t */
    public final void m24047t() {
        InterfaceC6885c interfaceC6885c;
        EnumC6884b enumC6884b = this.interaction;
        m24034B();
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
        m24037E();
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
        int i10 = enumC6884b != null ? C6886d.f25296a[enumC6884b.ordinal()] : -1;
        if (i10 == 1 || i10 == 2) {
            InterfaceC6885c interfaceC6885c2 = this.listener;
            if (interfaceC6885c2 != null) {
                interfaceC6885c2.mo24058e();
                return;
            }
            return;
        }
        if (i10 == 3 && (interfaceC6885c = this.listener) != null) {
            interfaceC6885c.mo24057d(false);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m24048u() {
        ValueAnimator valueAnimator = this.settleAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.settleAnimator = null;
    }

    /* JADX INFO: renamed from: v */
    public final void m24049v() {
        m24034B();
        m24037E();
        InterfaceC6885c interfaceC6885c = this.listener;
        if (interfaceC6885c != null) {
            interfaceC6885c.mo24058e();
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m24050w() {
        ValueAnimator valueAnimator = this.verticalSettleAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.verticalSettleAnimator = null;
    }

    /* JADX INFO: renamed from: x */
    public final void m24051x() {
        int i10 = this.dragDirection;
        m24034B();
        m24037E();
        InterfaceC6885c interfaceC6885c = this.listener;
        if (interfaceC6885c != null) {
            interfaceC6885c.mo24054a(i10);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m24052y() {
        this.disposed = true;
        m24047t();
        this.listener = null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    /* JADX INFO: renamed from: z */
    public final void m24053z(float velocityX, boolean cancelled) {
        boolean z9;
        InterfaceC6885c interfaceC6885c;
        if (cancelled) {
            z9 = false;
        } else {
            int i10 = this.boundaryDirection;
            z9 = true;
            if ((i10 != -1 || velocityX >= -800.0f) && (i10 != 1 || velocityX <= 800.0f)) {
                z9 = false;
            }
        }
        long j10 = this.interactionGeneration;
        if (z9 && (interfaceC6885c = this.listener) != null) {
            interfaceC6885c.mo24056c(this.boundaryDirection);
        }
        if (j10 != this.interactionGeneration) {
            return;
        }
        settleBoundaryToPosition(0.0f);
    }

    public /* synthetic */ StoriesPagerContainer(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoriesPagerContainer(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics3.m34267g(context, "context");
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.activePointerId = -1;
        float f10 = 24;
        this.sysLeftEdgePx = (int) (getResources().getDisplayMetrics().density * f10);
        this.sysRightEdgePx = (int) (f10 * getResources().getDisplayMetrics().density);
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: c5.d
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return StoriesPagerContainer.m24024e(this.f14729a, view, windowInsetsCompat);
            }
        });
    }
}
