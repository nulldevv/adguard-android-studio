package com.adguard.android.p298ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.ScrollView;
import androidx.annotation.AttrRes;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p315e.C7986b;
import p315e.C7988d;
import p315e.C7997m;
import p315e.C7998n;
import p510v7.MathJVM;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: ThumbDraggableVerticalScrollBarScrollView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0015\n\u0002\b\r\b\u0007\u0018\u0000 x2\u00020\u0001:\u0002y\u001fB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u0017J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u000eJ\u001f\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u000eJ\u000f\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\fJ\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u000eJ\u0017\u0010%\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010&J\u000f\u0010)\u001a\u00020\u0015H\u0003¢\u0006\u0004\b)\u0010\u0019J'\u0010-\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0013H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0002¢\u0006\u0004\b3\u00104J'\u00107\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u00132\u0006\u00106\u001a\u000202H\u0002¢\u0006\u0004\b7\u00108J'\u00109\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u00132\u0006\u00106\u001a\u000202H\u0002¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020\u0015H\u0002¢\u0006\u0004\b:\u0010\u0019J\u000f\u0010;\u001a\u00020\u0013H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u0013H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u000fH\u0002¢\u0006\u0004\bA\u0010\u0012J7\u0010C\u001a\u00020\u00152\u0006\u0010B\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0014¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020\u00152\u0006\u0010F\u001a\u00020EH\u0015¢\u0006\u0004\bG\u0010HJ/\u0010K\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u0006H\u0014¢\u0006\u0004\bK\u0010LJ/\u0010P\u001a\u00020\u00152\u0006\u0010M\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u00062\u0006\u0010O\u001a\u00020\u0006H\u0014¢\u0006\u0004\bP\u0010LJ\u0017\u0010Q\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bQ\u0010\u0012J\u0017\u0010R\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\bR\u0010\u0012R\u0016\u0010U\u001a\u0004\u0018\u00010S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010TR\u0016\u0010V\u001a\u0004\u0018\u00010S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010TR\u0018\u0010W\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010TR\u0014\u0010Y\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010XR\u0014\u0010Z\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010XR\u0014\u0010[\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010XR\u0014\u0010\\\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010XR\u0016\u0010_\u001a\u00020]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010^R\u0016\u0010`\u001a\u00020]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010^R\u0016\u0010b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010aR\u0016\u0010d\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010cR\u0016\u0010e\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010cR\u0016\u0010f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010XR\u0016\u0010g\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010cR\u0016\u0010i\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010XR\u0016\u0010j\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010XR\u0016\u0010l\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010XR\u0014\u0010p\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010r\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010oR*\u0010u\u001a\u00020\n2\u0006\u0010s\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010a\u001a\u0004\bu\u0010\f\"\u0004\bv\u0010w¨\u0006z"}, m34209d2 = {"Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;", "Landroid/widget/ScrollView;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "t", "()Z", "getScrollableRange", "()I", "Landroid/view/MotionEvent;", "ev", "n", "(Landroid/view/MotionEvent;)Z", "", "touchY", "Le7/E;", "u", "(F)V", "m", "()V", "currentY", "k", "getUsableViewHeight", "adjustedCurrentY", "trackHeight", "b", "(FI)F", DateTokenConverter.CONVERTER_KEY, "o", "c", "delta", IntegerTokenConverter.CONVERTER_KEY, "(I)V", "unconsumedY", "l", "h", "range", "extent", "viewHeight", "f", "(III)F", "thumbHeight", "g", "(IF)F", "Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;", "e", "()Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;", "thumbY", "dimensions", "r", "(FFLcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;)V", "s", "q", "getScrollFraction", "()F", "fraction", "j", "(F)I", NotificationCompat.CATEGORY_EVENT, "p", "changed", "onLayout", "(ZIIII)V", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "oldl", "oldt", "onScrollChanged", "(IIII)V", "w", "oldw", "oldh", "onSizeChanged", "onInterceptTouchEvent", "onTouchEvent", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "thumbNormal", "thumbPressed", "currentThumbDrawable", "I", "thumbWidth", "thumbPadding", "touchThumbWidth", "thumbMinHeight", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "thumbBounds", "touchBounds", "Z", "isDraggingThumb", "F", "dragStartY", "dragStartFraction", "maxOverscroll", "currentFraction", "v", "dragStartTop", "dragStartScrollY", "x", "topOffset", "", "y", "[I", "consumed", "z", "offsetInWindow", "value", "A", "isFastScrollEnabled", "setFastScrollEnabled", "(Z)V", "B", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
@SuppressLint({"RestrictedApi"})
public final class ThumbDraggableVerticalScrollBarScrollView extends ScrollView {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public boolean isFastScrollEnabled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Drawable thumbNormal;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Drawable thumbPressed;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Drawable currentThumbDrawable;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final int thumbWidth;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final int thumbPadding;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final int touchThumbWidth;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final int thumbMinHeight;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Rect thumbBounds;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Rect touchBounds;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean isDraggingThumb;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public float dragStartY;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public float dragStartFraction;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public int maxOverscroll;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public float currentFraction;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public int dragStartTop;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public int dragStartScrollY;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public int topOffset;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final int[] consumed;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final int[] offsetInWindow;

    /* JADX INFO: renamed from: com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView$b, reason: from toString */
    /* JADX INFO: compiled from: ThumbDraggableVerticalScrollBarScrollView.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;", "", "", "currentWidth", "maxWidth", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ThumbDimensions {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int currentWidth;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int maxWidth;

        public ThumbDimensions(int i10, int i11) {
            this.currentWidth = i10;
            this.maxWidth = i11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getCurrentWidth() {
            return this.currentWidth;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getMaxWidth() {
            return this.maxWidth;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ThumbDimensions)) {
                return false;
            }
            ThumbDimensions thumbDimensions = (ThumbDimensions) other;
            return this.currentWidth == thumbDimensions.currentWidth && this.maxWidth == thumbDimensions.maxWidth;
        }

        public int hashCode() {
            return (Integer.hashCode(this.currentWidth) * 31) + Integer.hashCode(this.maxWidth);
        }

        public String toString() {
            return "ThumbDimensions(currentWidth=" + this.currentWidth + ", maxWidth=" + this.maxWidth + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView$c */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(m34208d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011¸\u0006\u0010"}, m34209d2 = {"androidx/core/view/ViewKt$doOnNextLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "Le7/E;", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "androidx/core/view/ViewKt$doOnLayout$$inlined$doOnNextLayout$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class ViewOnLayoutChangeListenerC6649c implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC6649c() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            ThumbDraggableVerticalScrollBarScrollView thumbDraggableVerticalScrollBarScrollView = ThumbDraggableVerticalScrollBarScrollView.this;
            thumbDraggableVerticalScrollBarScrollView.dragStartTop = thumbDraggableVerticalScrollBarScrollView.getTop();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThumbDraggableVerticalScrollBarScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics3.m34267g(context, "context");
    }

    private final float getScrollFraction() {
        int scrollableRange = getScrollableRange();
        if (scrollableRange <= 0) {
            return 0.0f;
        }
        return getScrollY() / scrollableRange;
    }

    private final int getScrollableRange() {
        return _Ranges.m40819c(computeVerticalScrollRange() - computeVerticalScrollExtent(), 0);
    }

    private final int getUsableViewHeight() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    /* JADX INFO: renamed from: b */
    public final float m23465b(float adjustedCurrentY, int trackHeight) {
        return (adjustedCurrentY - this.dragStartY) / trackHeight;
    }

    /* JADX INFO: renamed from: c */
    public final int m23466c() {
        float f10 = this.currentFraction;
        int iM39427d = MathJVM.m39427d((f10 < 0.0f ? -f10 : f10 - 1.0f) * this.maxOverscroll);
        float f11 = this.currentFraction;
        if (f11 < 0.0f) {
            return -iM39427d;
        }
        if (f11 > 1.0f) {
            return iM39427d;
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m23467d() {
        return m23478o() ? m23466c() : m23473j(_Ranges.m40825i(this.currentFraction, 0.0f, 1.0f)) - getScrollY();
    }

    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"RestrictedApi"})
    public void dispatchDraw(Canvas canvas) {
        Intrinsics3.m34267g(canvas, "canvas");
        super.dispatchDraw(canvas);
        if (m23483t()) {
            canvas.save();
            canvas.translate(0.0f, getScrollY());
            Drawable drawable = this.currentThumbDrawable;
            if (drawable != null) {
                drawable.setBounds(this.thumbBounds);
            }
            Drawable drawable2 = this.currentThumbDrawable;
            if (drawable2 != null) {
                drawable2.draw(canvas);
            }
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: e */
    public final ThumbDimensions m23468e() {
        Drawable drawable = this.currentThumbDrawable;
        int iM40819c = _Ranges.m40819c(drawable != null ? drawable.getIntrinsicWidth() : this.thumbWidth, 1);
        int i10 = this.thumbWidth;
        Drawable drawable2 = this.thumbPressed;
        return new ThumbDimensions(iM40819c, Math.max(i10, drawable2 != null ? drawable2.getIntrinsicWidth() : 0));
    }

    /* JADX INFO: renamed from: f */
    public final float m23469f(int range, int extent, int viewHeight) {
        if (range > 0) {
            return _Ranges.m40818b((extent / range) * viewHeight, this.thumbMinHeight);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: g */
    public final float m23470g(int viewHeight, float thumbHeight) {
        return getPaddingTop() + _Ranges.m40818b((viewHeight - thumbHeight) * (this.isDraggingThumb ? _Ranges.m40825i(this.currentFraction, 0.0f, 1.0f) : getScrollFraction()), 0.0f);
    }

    @SuppressLint({"RestrictedApi"})
    /* JADX INFO: renamed from: h */
    public final void m23471h() {
        int usableViewHeight = getUsableViewHeight();
        if (usableViewHeight <= 0) {
            return;
        }
        int iComputeVerticalScrollRange = computeVerticalScrollRange();
        int iComputeVerticalScrollExtent = computeVerticalScrollExtent();
        if (getScrollableRange() <= 0 || !this.isFastScrollEnabled) {
            this.thumbBounds.setEmpty();
            this.touchBounds.setEmpty();
            return;
        }
        float fM23469f = m23469f(iComputeVerticalScrollRange, iComputeVerticalScrollExtent, usableViewHeight);
        float fM23470g = m23470g(usableViewHeight, fM23469f);
        this.topOffset = this.dragStartTop - getTop();
        ThumbDimensions thumbDimensionsM23468e = m23468e();
        m23481r(fM23470g, fM23469f, thumbDimensionsM23468e);
        m23482s(fM23470g, fM23469f, thumbDimensionsM23468e);
    }

    /* JADX INFO: renamed from: i */
    public final void m23472i(int delta) {
        m23480q();
        dispatchNestedPreScroll(0, delta, this.consumed, this.offsetInWindow);
        int i10 = delta - this.consumed[1];
        if (i10 != 0) {
            m23475l(i10);
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m23473j(float fraction) {
        int scrollableRange = getScrollableRange();
        return _Ranges.m40826j(MathJVM.m39427d(fraction * scrollableRange), 0, scrollableRange);
    }

    /* JADX INFO: renamed from: k */
    public final void m23474k(float currentY) {
        int iHeight;
        float f10 = currentY - this.topOffset;
        int usableViewHeight = getUsableViewHeight();
        if (usableViewHeight <= 0 || getScrollableRange() < 0 || (iHeight = usableViewHeight - this.thumbBounds.height()) <= 0) {
            return;
        }
        this.currentFraction = this.dragStartFraction + m23465b(f10, iHeight);
        int iM23467d = m23467d();
        if (iM23467d != 0) {
            m23472i(iM23467d);
        }
        m23471h();
    }

    /* JADX INFO: renamed from: l */
    public final void m23475l(int unconsumedY) {
        int scrollY = getScrollY();
        scrollBy(0, unconsumedY);
        int scrollY2 = getScrollY() - scrollY;
        int i10 = unconsumedY - scrollY2;
        int[] iArr = this.consumed;
        iArr[0] = 0;
        iArr[1] = 0;
        dispatchNestedScroll(0, scrollY2, 0, i10, this.offsetInWindow);
    }

    /* JADX INFO: renamed from: m */
    public final void m23476m() {
        this.isDraggingThumb = false;
        this.topOffset = 0;
        this.dragStartTop = getTop();
        this.currentThumbDrawable = this.thumbNormal;
        stopNestedScroll();
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        m23471h();
        invalidate();
    }

    /* JADX INFO: renamed from: n */
    public final boolean m23477n(MotionEvent ev) {
        m23471h();
        if (!m23479p(ev)) {
            return false;
        }
        m23484u(ev.getY());
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m23478o() {
        float f10 = this.currentFraction;
        return f10 < 0.0f || f10 > 1.0f;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics3.m34267g(ev, "ev");
        if (!this.isFastScrollEnabled) {
            return super.onInterceptTouchEvent(ev);
        }
        if (ev.getActionMasked() == 0 && m23477n(ev)) {
            return true;
        }
        return super.onInterceptTouchEvent(ev);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
        super.onLayout(changed, l10, t10, r10, b10);
        if (this.isDraggingThumb) {
            this.topOffset = this.dragStartTop - getTop();
        }
        m23471h();
    }

    @Override // android.view.View
    public void onScrollChanged(int l10, int t10, int oldl, int oldt) {
        super.onScrollChanged(l10, t10, oldl, oldt);
        if (this.isDraggingThumb) {
            return;
        }
        m23471h();
        invalidate();
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onSizeChanged(int w10, int h10, int oldw, int oldh) {
        super.onSizeChanged(w10, h10, oldw, oldh);
        m23471h();
    }

    @Override // android.widget.ScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent ev) {
        Intrinsics3.m34267g(ev, "ev");
        if (!this.isFastScrollEnabled || !this.isDraggingThumb) {
            return super.onTouchEvent(ev);
        }
        int actionMasked = ev.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                m23474k(ev.getY());
                return true;
            }
            if (actionMasked != 3) {
                return super.onTouchEvent(ev);
            }
        }
        m23476m();
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m23479p(MotionEvent event) {
        if (this.touchBounds.isEmpty()) {
            return false;
        }
        return this.touchBounds.contains((int) event.getX(), (int) event.getY());
    }

    /* JADX INFO: renamed from: q */
    public final void m23480q() {
        int[] iArr = this.consumed;
        iArr[0] = 0;
        iArr[1] = 0;
        int[] iArr2 = this.offsetInWindow;
        iArr2[0] = 0;
        iArr2[1] = 0;
    }

    /* JADX INFO: renamed from: r */
    public final void m23481r(float thumbY, float thumbHeight, ThumbDimensions dimensions) {
        int width = (getWidth() - dimensions.getCurrentWidth()) - this.thumbPadding;
        this.thumbBounds.set(width, MathJVM.m39427d(thumbY), dimensions.getCurrentWidth() + width, MathJVM.m39427d(thumbY + thumbHeight));
    }

    /* JADX INFO: renamed from: s */
    public final void m23482s(float thumbY, float thumbHeight, ThumbDimensions dimensions) {
        this.touchBounds.set(getWidth() - Math.max(this.touchThumbWidth, dimensions.getMaxWidth()), MathJVM.m39427d(thumbY), getWidth(), MathJVM.m39427d(thumbY + thumbHeight));
    }

    public final void setFastScrollEnabled(boolean z9) {
        this.isFastScrollEnabled = z9;
        m23471h();
        invalidate();
    }

    /* JADX INFO: renamed from: t */
    public final boolean m23483t() {
        return this.isFastScrollEnabled && getScrollableRange() > 0 && this.thumbBounds.height() > 0;
    }

    /* JADX INFO: renamed from: u */
    public final void m23484u(float touchY) {
        this.currentThumbDrawable = this.thumbPressed;
        m23471h();
        invalidate();
        this.dragStartY = touchY;
        float scrollFraction = getScrollFraction();
        this.dragStartFraction = scrollFraction;
        this.currentFraction = scrollFraction;
        this.isDraggingThumb = true;
        this.dragStartTop = getTop();
        this.dragStartScrollY = getScrollY();
        this.topOffset = 0;
        startNestedScroll(2);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    public /* synthetic */ ThumbDraggableVerticalScrollBarScrollView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? C7986b.f27277K : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThumbDraggableVerticalScrollBarScrollView(Context context, AttributeSet attributeSet, @AttrRes int i10) {
        super(context, attributeSet, i10);
        Intrinsics3.m34267g(context, "context");
        this.thumbBounds = new Rect();
        this.touchBounds = new Rect();
        this.consumed = new int[2];
        this.offsetInWindow = new int[2];
        setVerticalScrollBarEnabled(false);
        setNestedScrollingEnabled(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7998n.f30893V4, i10, C7997m.f30759j);
        Intrinsics3.m34266f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C7998n.f30911Y4);
            this.thumbNormal = drawable;
            this.thumbPressed = typedArrayObtainStyledAttributes.getDrawable(C7998n.f30924a5);
            this.thumbWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(C7998n.f30938c5, getResources().getDimensionPixelSize(C7988d.f27310c));
            this.thumbPadding = typedArrayObtainStyledAttributes.getDimensionPixelSize(C7998n.f30917Z4, getResources().getDimensionPixelSize(C7988d.f27310c));
            this.touchThumbWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(C7998n.f30931b5, getResources().getDimensionPixelSize(C7988d.f27308a));
            this.thumbMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(C7998n.f30905X4, getResources().getDimensionPixelSize(C7988d.f27311d));
            this.maxOverscroll = typedArrayObtainStyledAttributes.getDimensionPixelSize(C7998n.f30899W4, MathJVM.m39427d(getResources().getDisplayMetrics().density * 300.0f));
            this.currentThumbDrawable = drawable;
            typedArrayObtainStyledAttributes.recycle();
            if (isLaidOut() && !isLayoutRequested()) {
                this.dragStartTop = getTop();
            } else {
                addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC6649c());
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
