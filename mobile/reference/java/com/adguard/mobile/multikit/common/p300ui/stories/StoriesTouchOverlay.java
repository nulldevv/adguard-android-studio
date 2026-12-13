package com.adguard.mobile.multikit.common.p300ui.stories;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p292c5.StoryTapListener;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: StoriesTouchOverlay.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0010\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u000eJ'\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0016\u0010.\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/MotionEvent;", "ev", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "Lc5/q;", "listener", "Le7/E;", "setTapListener", "(Lc5/q;)V", "Landroid/view/ViewGroup;", "container", "setContentContainer", "(Landroid/view/ViewGroup;)V", "e", "group", "x", "y", DateTokenConverter.CONVERTER_KEY, "(Landroid/view/ViewGroup;II)Z", "Landroid/view/GestureDetector;", "Landroid/view/GestureDetector;", "gestureDetector", IntegerTokenConverter.CONVERTER_KEY, "I", "touchSlop", "", "j", "F", "downX", "k", "downY", "l", "Z", "allow", "m", "longPressTriggered", "n", "Lc5/q;", "o", "Landroid/view/ViewGroup;", "contentContainer", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StoriesTouchOverlay extends FrameLayout {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final GestureDetector gestureDetector;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int touchSlop;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public float downX;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public float downY;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean allow;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean longPressTriggered;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public StoryTapListener listener;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ViewGroup contentContainer;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay$a */
    /* JADX INFO: compiled from: StoriesTouchOverlay.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"com/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay$a", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", "Le7/E;", "onLongPress", "(Landroid/view/MotionEvent;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6895a extends GestureDetector.SimpleOnGestureListener {
        public C6895a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e10) {
            Intrinsics3.m34267g(e10, "e");
            if (StoriesTouchOverlay.this.m24065e(e10)) {
                return;
            }
            StoriesTouchOverlay.this.longPressTriggered = true;
            StoryTapListener storyTapListener = StoriesTouchOverlay.this.listener;
            if (storyTapListener != null) {
                storyTapListener.mo16194a();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoriesTouchOverlay(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX INFO: renamed from: d */
    public final boolean m24064d(ViewGroup group, int x9, int y9) {
        int childCount = group.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = group.getChildAt(i10);
            if (childAt.isShown()) {
                Rect rect = new Rect();
                childAt.getGlobalVisibleRect(rect);
                if (rect.contains(x9, y9) && (childAt.isClickable() || childAt.isLongClickable() || childAt.hasOnClickListeners() || ((childAt instanceof ViewGroup) && m24064d((ViewGroup) childAt, x9, y9)))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m24065e(MotionEvent e10) {
        ViewGroup viewGroup = this.contentContainer;
        if (viewGroup == null) {
            return false;
        }
        return m24064d(viewGroup, (int) e10.getRawX(), (int) e10.getRawY());
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics3.m34267g(ev, "ev");
        int actionMasked = ev.getActionMasked();
        if (actionMasked == 0) {
            this.allow = !m24065e(ev);
            this.downX = ev.getX();
            this.downY = ev.getY();
            this.longPressTriggered = false;
            return this.allow;
        }
        if (actionMasked == 2) {
            float fAbs = Math.abs(ev.getX() - this.downX);
            float fAbs2 = Math.abs(ev.getY() - this.downY);
            int i10 = this.touchSlop;
            if (fAbs > i10 || fAbs2 > i10) {
                this.allow = false;
                return false;
            }
        }
        return this.allow;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        StoryTapListener storyTapListener;
        Intrinsics3.m34267g(event, "event");
        if (!this.allow) {
            return false;
        }
        this.gestureDetector.onTouchEvent(event);
        int actionMasked = event.getActionMasked();
        if (actionMasked == 1) {
            float fAbs = Math.abs(event.getX() - this.downX);
            float fAbs2 = Math.abs(event.getY() - this.downY);
            int i10 = this.touchSlop;
            if (fAbs < i10 && fAbs2 < i10 && !this.longPressTriggered && !m24065e(event)) {
                if (event.getX() < getWidth() / 2.0f) {
                    StoryTapListener storyTapListener2 = this.listener;
                    if (storyTapListener2 != null) {
                        storyTapListener2.mo16195b();
                    }
                } else {
                    StoryTapListener storyTapListener3 = this.listener;
                    if (storyTapListener3 != null) {
                        storyTapListener3.mo16197d();
                    }
                }
            }
            StoryTapListener storyTapListener4 = this.listener;
            if (storyTapListener4 != null) {
                storyTapListener4.mo16196c();
            }
        } else if (actionMasked == 3 && (storyTapListener = this.listener) != null) {
            storyTapListener.mo16196c();
        }
        return true;
    }

    public final void setContentContainer(ViewGroup container) {
        Intrinsics3.m34267g(container, "container");
        this.contentContainer = container;
    }

    public final void setTapListener(StoryTapListener listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.listener = listener;
    }

    public /* synthetic */ StoriesTouchOverlay(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoriesTouchOverlay(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics3.m34267g(context, "context");
        this.gestureDetector = new GestureDetector(context, new C6895a());
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.allow = true;
    }
}
