package com.adguard.mobile.multikit.common.p274ui.stories;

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
import p229Z3.StoryTapListener;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StoriesTouchOverlay.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000e\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u000eJ'\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0016\u0010.\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0018\u00103\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/MotionEvent;", "ev", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "LZ3/m;", "listener", "Lm6/E;", "setTapListener", "(LZ3/m;)V", "Landroid/view/ViewGroup;", "container", "setContentContainer", "(Landroid/view/ViewGroup;)V", "e", "group", "x", "y", DateTokenConverter.CONVERTER_KEY, "(Landroid/view/ViewGroup;II)Z", "Landroid/view/GestureDetector;", "Landroid/view/GestureDetector;", "gestureDetector", IntegerTokenConverter.CONVERTER_KEY, "I", "touchSlop", "", "j", "F", "downX", "k", "downY", "l", "Z", "allow", "m", "longPressTriggered", "n", "Landroid/view/ViewGroup;", "contentContainer", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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
    public ViewGroup contentContainer;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay$a */
    /* JADX INFO: compiled from: StoriesTouchOverlay.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"com/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay$a", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", "Lm6/E;", "onLongPress", "(Landroid/view/MotionEvent;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C4305a extends GestureDetector.SimpleOnGestureListener {
        public C4305a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e9) {
            Intrinsics.m19859f(e9, "e");
            if (StoriesTouchOverlay.this.m12120e(e9)) {
                return;
            }
            StoriesTouchOverlay.this.longPressTriggered = true;
            StoriesTouchOverlay.m12116a(StoriesTouchOverlay.this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoriesTouchOverlay(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m19859f(context, "context");
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ StoryTapListener m12116a(StoriesTouchOverlay storiesTouchOverlay) {
        storiesTouchOverlay.getClass();
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12119d(ViewGroup group, int x9, int y9) {
        int childCount = group.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = group.getChildAt(i9);
            if (childAt.isShown()) {
                Rect rect = new Rect();
                childAt.getGlobalVisibleRect(rect);
                if (rect.contains(x9, y9) && (childAt.isClickable() || childAt.isLongClickable() || childAt.hasOnClickListeners() || ((childAt instanceof ViewGroup) && m12119d((ViewGroup) childAt, x9, y9)))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m12120e(MotionEvent e9) {
        ViewGroup viewGroup = this.contentContainer;
        if (viewGroup == null) {
            return false;
        }
        return m12119d(viewGroup, (int) e9.getRawX(), (int) e9.getRawY());
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.m19859f(ev, "ev");
        int actionMasked = ev.getActionMasked();
        if (actionMasked == 0) {
            this.allow = !m12120e(ev);
            this.downX = ev.getX();
            this.downY = ev.getY();
            this.longPressTriggered = false;
            return this.allow;
        }
        if (actionMasked == 2) {
            float fAbs = Math.abs(ev.getX() - this.downX);
            float fAbs2 = Math.abs(ev.getY() - this.downY);
            int i9 = this.touchSlop;
            if (fAbs > i9 || fAbs2 > i9) {
                this.allow = false;
                return false;
            }
        }
        return this.allow;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.m19859f(event, "event");
        if (!this.allow) {
            return false;
        }
        this.gestureDetector.onTouchEvent(event);
        if (event.getActionMasked() == 1) {
            float fAbs = Math.abs(event.getX() - this.downX);
            float fAbs2 = Math.abs(event.getY() - this.downY);
            int i9 = this.touchSlop;
            if (fAbs < i9 && fAbs2 < i9 && !this.longPressTriggered && !m12120e(event)) {
                event.getX();
                getWidth();
            }
        }
        return true;
    }

    public final void setContentContainer(ViewGroup container) {
        Intrinsics.m19859f(container, "container");
        this.contentContainer = container;
    }

    public final void setTapListener(StoryTapListener listener) {
        Intrinsics.m19859f(listener, "listener");
    }

    public /* synthetic */ StoriesTouchOverlay(Context context, AttributeSet attributeSet, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, (i10 & 4) != 0 ? 0 : i9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoriesTouchOverlay(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        Intrinsics.m19859f(context, "context");
        this.gestureDetector = new GestureDetector(context, new C4305a());
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.allow = true;
    }
}
