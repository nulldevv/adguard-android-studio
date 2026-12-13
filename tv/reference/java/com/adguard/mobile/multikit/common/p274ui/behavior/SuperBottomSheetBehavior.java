package com.adguard.mobile.multikit.common.p274ui.behavior;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.color.utilities.Contrast;
import p007A6.JvmPlatformAnnotations;
import p012B2.ResourceExtensions;
import p016B6.InterfaceC0107a;
import p070H6._Ranges;
import p175T3.ListenerExtensions;
import p362l2.C6506f;
import p362l2.C6509i;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: SuperBottomSheetBehavior.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u0007\n\u0002\b2\u0018\u0000 ^*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\b\b\u0002\u0010\u0004*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0005:\b:AGKN\u008c\u0001QB\u0019\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u0013\u001a\u00020\f*\u00020\u00012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\f*\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020\f*\u00020\u001dH\u0002¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010$\u001a\u00020\f*\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010\u001fJ#\u0010(\u001a\u00020'*\u00020\u00012\u0006\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u0010H\u0002¢\u0006\u0004\b(\u0010)J'\u0010,\u001a\u00020'2\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010*\u001a\u00028\u00002\u0006\u0010+\u001a\u00020\u0010H\u0016¢\u0006\u0004\b,\u0010-J'\u00100\u001a\u00020'2\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010*\u001a\u00028\u00002\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u0002022\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010*\u001a\u00028\u0000H\u0016¢\u0006\u0004\b3\u00104J'\u00106\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010*\u001a\u00028\u00002\u0006\u00105\u001a\u000202H\u0016¢\u0006\u0004\b6\u00107R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R0\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010F\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u0010$\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010J\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bG\u0010$\u001a\u0004\bH\u0010C\"\u0004\bI\u0010ER\"\u0010M\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bK\u0010$\u001a\u0004\bL\u0010C\"\u0004\b&\u0010ER\"\u0010P\u001a\u00020\u00108\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bN\u0010$\u001a\u0004\bO\u0010C\"\u0004\b\u0004\u0010ER\"\u0010W\u001a\u00020'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010Z\u001a\u00020'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010R\u001a\u0004\bX\u0010T\"\u0004\bY\u0010VR\"\u0010`\u001a\u00020[8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010d\u001a\u00020'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\ba\u0010R\u001a\u0004\bb\u0010T\"\u0004\bc\u0010VR\"\u0010h\u001a\u00020\u00108\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\be\u0010$\u001a\u0004\bf\u0010C\"\u0004\bg\u0010ER\"\u0010l\u001a\u00020\u00108\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bi\u0010$\u001a\u0004\bj\u0010C\"\u0004\bk\u0010ER0\u0010p\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bm\u0010;\u001a\u0004\bn\u0010=\"\u0004\bo\u0010?R0\u0010r\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bn\u0010;\u001a\u0004\be\u0010=\"\u0004\bq\u0010?R0\u0010t\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010;\u001a\u0004\bm\u0010=\"\u0004\bs\u0010?R0\u0010v\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010;\u001a\u0004\ba\u0010=\"\u0004\bu\u0010?R0\u0010y\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010;\u001a\u0004\bw\u0010=\"\u0004\bx\u0010?R\u0018\u0010{\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010zR\u0016\u0010|\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010RR\u0014\u0010}\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010$R\u0016\u0010~\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010\u001eR\u0016\u0010\u007f\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010RR-\u0010\u0084\u0001\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u001c\n\u0004\b\u001b\u0010$\u0012\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0005\b\u0080\u0001\u0010C\"\u0005\b\u0081\u0001\u0010ER#\u0010\u0085\u0001\u001a\u00020[8\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001e\u001a\u0004\bi\u0010]\"\u0004\b%\u0010_R-\u0010\u0089\u0001\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u001c\n\u0004\b&\u0010$\u0012\u0006\b\u0088\u0001\u0010\u0083\u0001\u001a\u0005\b\u0086\u0001\u0010C\"\u0005\b\u0087\u0001\u0010ER\u0017\u0010\u008a\u0001\u001a\u00028\u00018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010zR\u0018\u0010\u008b\u0001\u001a\u00028\u00028\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010z¨\u0006\u008d\u0001"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;", "Landroid/view/View;", "V", "P", "C", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lm6/E;", "q", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "", "sizeGetter", "configurator", "h", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "slideAnimation", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", IntegerTokenConverter.CONVERTER_KEY, "(I)Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "contentHeight", "parentHeight", "w", "(II)V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "F", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V", "G", "parent", "J", "(Landroid/view/View;)V", "I", "x", "y", "", "p", "(Landroid/view/View;II)Z", "child", "layoutDirection", "onLayoutChild", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onInterceptTouchEvent", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z", "Landroid/os/Parcelable;", "onSaveInstanceState", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/os/Parcelable;)V", "a", "Landroid/util/AttributeSet;", "b", "Lkotlin/jvm/functions/Function1;", "o", "()Lkotlin/jvm/functions/Function1;", "setShadowLambda", "(Lkotlin/jvm/functions/Function1;)V", "shadowLambda", "c", "getPreviewId$common_release", "()I", "z", "(I)V", "previewId", DateTokenConverter.CONVERTER_KEY, "getContentId$common_release", "u", "contentId", "e", "getMarginTop$common_release", "marginTop", "f", "getShadowColor$common_release", "shadowColor", "g", "Z", "getShadowDisabled$common_release", "()Z", "D", "(Z)V", "shadowDisabled", "getExpandOnClick$common_release", "v", "expandOnClick", "", "getShadowAlphaFactor$common_release", "()F", "B", "(F)V", "shadowAlphaFactor", "j", "getCollapseOnExpandedAppBarDrag$common_release", "s", "collapseOnExpandedAppBarDrag", "k", "getCollapseDragSourceId$common_release", "r", "collapseDragSourceId", "l", "getCollapseScrollableChildId$common_release", "t", "collapseScrollableChildId", "m", "n", "setPreviewExpandLambda$common_release", "previewExpandLambda", "setContentExpandLambda$common_release", "contentExpandLambda", "setPreviewCollapseLambda$common_release", "previewCollapseLambda", "setContentCollapseLambda$common_release", "contentCollapseLambda", "getPeekHeightChangeLambda$common_release", "setPeekHeightChangeLambda$common_release", "peekHeightChangeLambda", "Landroid/view/View;", "shadowView", "expandToTopMargin", "touchSlop", "initialTouchY", "wasAppBarTouched", "getVzhuhAnimation$common_release", "E", "getVzhuhAnimation$common_release$annotations", "()V", "vzhuhAnimation", "fadeRatio", "getRelativePosition$common_release", "A", "getRelativePosition$common_release$annotations", "relativePosition", "preview", "content", "SavedState", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SuperBottomSheetBehavior<V extends View, P extends View, C extends View> extends BottomSheetBehavior<V> {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: C */
    public static final Lazy5<AsyncLoggerDecorator> f10798C = LazyJVM.m21605a(C4221a.f10828e);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public C content;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AttributeSet attributeSet;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Function1<? super View, Unit> shadowLambda;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int previewId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int contentId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int marginTop;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @ColorInt
    public int shadowColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean shadowDisabled;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean expandOnClick;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public float shadowAlphaFactor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean collapseOnExpandedAppBarDrag;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @IdRes
    public int collapseDragSourceId;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @IdRes
    public int collapseScrollableChildId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Function1<? super P, Unit> previewExpandLambda;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Function1<? super C, Unit> contentExpandLambda;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Function1<? super P, Unit> previewCollapseLambda;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Function1<? super C, Unit> contentCollapseLambda;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Function1<? super Integer, Unit> peekHeightChangeLambda;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public View shadowView;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public boolean expandToTopMargin;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final int touchSlop;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public float initialTouchY;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public boolean wasAppBarTouched;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public int vzhuhAnimation;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @FloatRange(from = 0.0d, fromInclusive = false, m9174to = Contrast.RATIO_MIN, toInclusive = false)
    public float fadeRatio;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public int relativePosition;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public P preview;

    /* JADX INFO: compiled from: SuperBottomSheetBehavior.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\r¨\u0006\u0013"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;", "Landroid/os/Parcelable;", "", "savedState", "<init>", "(I)V", "Landroid/os/Parcel;", "out", "flags", "Lm6/E;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "e", "I", "a", IntegerTokenConverter.CONVERTER_KEY, "b", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class SavedState implements Parcelable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final int savedState;
        public static final Parcelable.Creator<SavedState> CREATOR = new C4219a();

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$SavedState$a */
        /* JADX INFO: compiled from: SuperBottomSheetBehavior.kt */
        @Metadata(m19801d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"com/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState$a", "Landroid/os/Parcelable$Creator;", "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;", "Landroid/os/Parcel;", "source", "a", "(Landroid/os/Parcel;)Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;", "", "size", "", "b", "(I)[Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class C4219a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel source) {
                Intrinsics.m19859f(source, "source");
                return new SavedState(source.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        }

        public SavedState(int i9) {
            this.savedState = i9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getSavedState() {
            return this.savedState;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            Intrinsics.m19859f(out, "out");
            out.writeInt(this.savedState);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$a */
    /* JADX INFO: compiled from: SuperBottomSheetBehavior.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Landroid/view/View;", "V", "P", "C", "LF2/a;", "a", "()LF2/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4221a extends Lambda implements InterfaceC0107a<AsyncLoggerDecorator> {

        /* JADX INFO: renamed from: e */
        public static final C4221a f10828e = new C4221a();

        public C4221a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AsyncLoggerDecorator invoke() {
            return new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(SuperBottomSheetBehavior.class)));
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SuperBottomSheetBehavior.kt */
    @Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\n\u001a\u0016\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0018\u00010\t\"\b\b\u0003\u0010\u0005*\u00020\u0004\"\b\b\u0004\u0010\u0006*\u00020\u0004\"\b\b\u0005\u0010\u0007*\u00020\u00042\u0006\u0010\b\u001a\u00028\u0003H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;", "", "<init>", "()V", "Landroid/view/View;", "V", "P", "C", "view", "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;", "b", "(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;", "LF2/a;", "LOG$delegate", "Lm6/g;", "c", "()LF2/a;", "LOG", "", "DEFAULT_SHADOW_ALPHA_FACTOR", "F", "SHUTDOWN_HALF_EXPANDED_RATIO", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: b */
        public final <V extends View, P extends View, C extends View> SuperBottomSheetBehavior<V, P, C> m11924b(V view) {
            Intrinsics.m19859f(view, "view");
            return (SuperBottomSheetBehavior) C4233a.m11932a(view);
        }

        /* JADX INFO: renamed from: c */
        public final AsyncLoggerDecorator m11925c() {
            return (AsyncLoggerDecorator) SuperBottomSheetBehavior.f10798C.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$c */
    /* JADX INFO: compiled from: SuperBottomSheetBehavior.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00180\u0001R\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$c;", "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$g;", "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;", "<init>", "(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V", "Landroid/view/View;", "bottomSheet", "", "slideOffset", "Lm6/E;", "onSlide", "(Landroid/view/View;F)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C4223c extends SuperBottomSheetBehavior<V, P, C>.C4227g {
        public C4223c() {
            super();
        }

        @Override // com.adguard.mobile.multikit.common.p274ui.behavior.SuperBottomSheetBehavior.C4227g, com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(View bottomSheet, float slideOffset) {
            Intrinsics.m19859f(bottomSheet, "bottomSheet");
            super.onSlide(bottomSheet, slideOffset);
            View view = SuperBottomSheetBehavior.this.preview;
            View view2 = null;
            if (view == null) {
                Intrinsics.m19876w("preview");
                view = null;
            }
            view.setAlpha(1 - Math.abs(slideOffset));
            View view3 = SuperBottomSheetBehavior.this.content;
            if (view3 == null) {
                Intrinsics.m19876w("content");
            } else {
                view2 = view3;
            }
            view2.setAlpha(Math.abs(slideOffset));
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d */
    /* JADX INFO: compiled from: SuperBottomSheetBehavior.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00180\u0001R\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$d;", "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$f;", "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;", "<init>", "(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V", "Landroid/view/View;", "bottomSheet", "", "slideOffset", "Lm6/E;", "onSlide", "(Landroid/view/View;F)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C4224d extends SuperBottomSheetBehavior<V, P, C>.AbstractC4226f {
        public C4224d() {
            super();
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(View bottomSheet, float slideOffset) {
            Intrinsics.m19859f(bottomSheet, "bottomSheet");
            View view = null;
            if (slideOffset > SuperBottomSheetBehavior.this.getFadeRatio()) {
                View view2 = SuperBottomSheetBehavior.this.preview;
                if (view2 == null) {
                    Intrinsics.m19876w("preview");
                    view2 = null;
                }
                view2.setAlpha(0.0f);
                View view3 = SuperBottomSheetBehavior.this.content;
                if (view3 == null) {
                    Intrinsics.m19876w("content");
                    view3 = null;
                }
                view3.setAlpha((slideOffset - SuperBottomSheetBehavior.this.getFadeRatio()) / (1.0f - SuperBottomSheetBehavior.this.getFadeRatio()));
                View view4 = SuperBottomSheetBehavior.this.preview;
                if (view4 == null) {
                    Intrinsics.m19876w("preview");
                    view4 = null;
                }
                view4.setVisibility(4);
                View view5 = SuperBottomSheetBehavior.this.content;
                if (view5 == null) {
                    Intrinsics.m19876w("content");
                } else {
                    view = view5;
                }
                view.setVisibility(0);
                return;
            }
            View view6 = SuperBottomSheetBehavior.this.content;
            if (view6 == null) {
                Intrinsics.m19876w("content");
                view6 = null;
            }
            view6.setAlpha(0.0f);
            View view7 = SuperBottomSheetBehavior.this.preview;
            if (view7 == null) {
                Intrinsics.m19876w("preview");
                view7 = null;
            }
            view7.setAlpha(Math.abs(slideOffset - SuperBottomSheetBehavior.this.getFadeRatio()) / SuperBottomSheetBehavior.this.getFadeRatio());
            View view8 = SuperBottomSheetBehavior.this.preview;
            if (view8 == null) {
                Intrinsics.m19876w("preview");
                view8 = null;
            }
            view8.setVisibility(0);
            View view9 = SuperBottomSheetBehavior.this.content;
            if (view9 == null) {
                Intrinsics.m19876w("content");
            } else {
                view = view9;
            }
            view.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e */
    /* JADX INFO: compiled from: SuperBottomSheetBehavior.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00180\u0001R\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;", "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$f;", "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;", "<init>", "(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V", "Landroid/view/View;", "bottomSheet", "", "slideOffset", "Lm6/E;", "onSlide", "(Landroid/view/View;F)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C4225e extends SuperBottomSheetBehavior<V, P, C>.AbstractC4226f {
        public C4225e() {
            super();
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(View bottomSheet, float slideOffset) {
            Intrinsics.m19859f(bottomSheet, "bottomSheet");
            View view = null;
            if (slideOffset <= SuperBottomSheetBehavior.this.getFadeRatio()) {
                View view2 = SuperBottomSheetBehavior.this.content;
                if (view2 == null) {
                    Intrinsics.m19876w("content");
                    view2 = null;
                }
                view2.setTranslationY(0.0f);
                View view3 = SuperBottomSheetBehavior.this.preview;
                if (view3 == null) {
                    Intrinsics.m19876w("preview");
                    view3 = null;
                }
                view3.setTranslationY(0.0f);
                View view4 = SuperBottomSheetBehavior.this.content;
                if (view4 == null) {
                    Intrinsics.m19876w("content");
                    view4 = null;
                }
                view4.setAlpha(0.0f);
                View view5 = SuperBottomSheetBehavior.this.preview;
                if (view5 == null) {
                    Intrinsics.m19876w("preview");
                    view5 = null;
                }
                view5.setAlpha(Math.abs(slideOffset - SuperBottomSheetBehavior.this.getFadeRatio()) / SuperBottomSheetBehavior.this.getFadeRatio());
                View view6 = SuperBottomSheetBehavior.this.preview;
                if (view6 == null) {
                    Intrinsics.m19876w("preview");
                    view6 = null;
                }
                view6.setVisibility(0);
                View view7 = SuperBottomSheetBehavior.this.content;
                if (view7 == null) {
                    Intrinsics.m19876w("content");
                } else {
                    view = view7;
                }
                view.setVisibility(4);
                return;
            }
            View view8 = SuperBottomSheetBehavior.this.content;
            if (view8 == null) {
                Intrinsics.m19876w("content");
                view8 = null;
            }
            View view9 = SuperBottomSheetBehavior.this.preview;
            if (view9 == null) {
                Intrinsics.m19876w("preview");
                view9 = null;
            }
            view8.setTranslationY(-view9.getHeight());
            View view10 = SuperBottomSheetBehavior.this.preview;
            if (view10 == null) {
                Intrinsics.m19876w("preview");
                view10 = null;
            }
            View view11 = SuperBottomSheetBehavior.this.preview;
            if (view11 == null) {
                Intrinsics.m19876w("preview");
                view11 = null;
            }
            view10.setTranslationY(-view11.getHeight());
            View view12 = SuperBottomSheetBehavior.this.preview;
            if (view12 == null) {
                Intrinsics.m19876w("preview");
                view12 = null;
            }
            view12.setAlpha(0.0f);
            View view13 = SuperBottomSheetBehavior.this.content;
            if (view13 == null) {
                Intrinsics.m19876w("content");
                view13 = null;
            }
            view13.setAlpha((slideOffset - SuperBottomSheetBehavior.this.getFadeRatio()) / (1.0f - SuperBottomSheetBehavior.this.getFadeRatio()));
            View view14 = SuperBottomSheetBehavior.this.preview;
            if (view14 == null) {
                Intrinsics.m19876w("preview");
                view14 = null;
            }
            view14.setVisibility(4);
            View view15 = SuperBottomSheetBehavior.this.content;
            if (view15 == null) {
                Intrinsics.m19876w("content");
            } else {
                view = view15;
            }
            view.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f */
    /* JADX INFO: compiled from: SuperBottomSheetBehavior.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b¢\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$f;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "<init>", "(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V", "Landroid/view/View;", "bottomSheet", "", "newState", "Lm6/E;", "onStateChanged", "(Landroid/view/View;I)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public abstract class AbstractC4226f extends BottomSheetBehavior.BottomSheetCallback {
        public AbstractC4226f() {
        }

        /* JADX INFO: renamed from: b */
        public static final void m11927b(Function1 function1, View view) {
            function1.invoke(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onStateChanged(View bottomSheet, int newState) {
            Intrinsics.m19859f(bottomSheet, "bottomSheet");
            if (newState != 3) {
                if (newState != 4) {
                    return;
                }
                Function1<P, Unit> function1M11905m = SuperBottomSheetBehavior.this.m11905m();
                if (function1M11905m != null) {
                    View view = SuperBottomSheetBehavior.this.preview;
                    if (view == null) {
                        Intrinsics.m19876w("preview");
                        view = null;
                    }
                    function1M11905m.invoke(view);
                }
                Function1<C, Unit> function1M11902j = SuperBottomSheetBehavior.this.m11902j();
                if (function1M11902j != null) {
                    View view2 = SuperBottomSheetBehavior.this.content;
                    if (view2 == null) {
                        Intrinsics.m19876w("content");
                        view2 = null;
                    }
                    function1M11902j.invoke(view2);
                }
                View view3 = SuperBottomSheetBehavior.this.shadowView;
                if (view3 != null) {
                    view3.setOnClickListener(null);
                    view3.setClickable(false);
                    return;
                }
                return;
            }
            Function1<P, Unit> function1M11906n = SuperBottomSheetBehavior.this.m11906n();
            if (function1M11906n != null) {
                View view4 = SuperBottomSheetBehavior.this.preview;
                if (view4 == null) {
                    Intrinsics.m19876w("preview");
                    view4 = null;
                }
                function1M11906n.invoke(view4);
            }
            Function1<C, Unit> function1M11903k = SuperBottomSheetBehavior.this.m11903k();
            if (function1M11903k != null) {
                View view5 = SuperBottomSheetBehavior.this.content;
                if (view5 == null) {
                    Intrinsics.m19876w("content");
                    view5 = null;
                }
                function1M11903k.invoke(view5);
            }
            if (SuperBottomSheetBehavior.this.m11907o() != null) {
                SuperBottomSheetBehavior<V, P, C> superBottomSheetBehavior = SuperBottomSheetBehavior.this;
                View view6 = superBottomSheetBehavior.shadowView;
                if (view6 != null) {
                    final Function1<View, Unit> function1M11907o = superBottomSheetBehavior.m11907o();
                    view6.setOnClickListener(function1M11907o != null ? new View.OnClickListener() { // from class: com.adguard.mobile.multikit.common.ui.behavior.c
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view7) {
                            SuperBottomSheetBehavior.AbstractC4226f.m11927b(function1M11907o, view7);
                        }
                    } : null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$g */
    /* JADX INFO: compiled from: SuperBottomSheetBehavior.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0092\u0004\u0018\u00002\u00180\u0001R\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$g;", "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$f;", "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;", "<init>", "(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V", "Landroid/view/View;", "bottomSheet", "", "slideOffset", "Lm6/E;", "onSlide", "(Landroid/view/View;F)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public class C4227g extends SuperBottomSheetBehavior<V, P, C>.AbstractC4226f {
        public C4227g() {
            super();
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(View bottomSheet, float slideOffset) {
            Intrinsics.m19859f(bottomSheet, "bottomSheet");
            View view = SuperBottomSheetBehavior.this.content;
            View view2 = null;
            if (view == null) {
                Intrinsics.m19876w("content");
                view = null;
            }
            View view3 = SuperBottomSheetBehavior.this.preview;
            if (view3 == null) {
                Intrinsics.m19876w("preview");
                view3 = null;
            }
            view.setTranslationY((-view3.getHeight()) * slideOffset);
            View view4 = SuperBottomSheetBehavior.this.preview;
            if (view4 == null) {
                Intrinsics.m19876w("preview");
                view4 = null;
            }
            View view5 = SuperBottomSheetBehavior.this.preview;
            if (view5 == null) {
                Intrinsics.m19876w("preview");
            } else {
                view2 = view5;
            }
            view4.setTranslationY((-view2.getHeight()) * slideOffset);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$h */
    /* JADX INFO: compiled from: SuperBottomSheetBehavior.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0003*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"Landroid/view/View;", "V", "P", "C", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4228h extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f10834e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<View, Integer> f10835i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C4228h(Function1<? super Integer, Unit> function1, Function1<? super View, Integer> function2) {
            super(1);
            this.f10834e = function1;
            this.f10835i = function2;
        }

        /* JADX INFO: renamed from: a */
        public final void m11928a(View it) {
            Intrinsics.m19859f(it, "it");
            this.f10834e.invoke(this.f10835i.invoke(it));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m11928a(view);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$i */
    /* JADX INFO: compiled from: SuperBottomSheetBehavior.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0003*\u00020\u0000*\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"Landroid/view/View;", "V", "P", "C", "Landroid/content/res/TypedArray;", "Lm6/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4229i extends Lambda implements Function1<TypedArray, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SuperBottomSheetBehavior<V, P, C> f10836e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4229i(SuperBottomSheetBehavior<V, P, C> superBottomSheetBehavior) {
            super(1);
            this.f10836e = superBottomSheetBehavior;
        }

        /* JADX INFO: renamed from: a */
        public final void m11929a(TypedArray useStyledAttributes) {
            Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
            this.f10836e.m11918z(useStyledAttributes.getResourceId(C6509i.f17497w5, 0));
            this.f10836e.m11913u(useStyledAttributes.getResourceId(C6509i.f17449q5, 0));
            this.f10836e.m11917y(useStyledAttributes.getDimensionPixelOffset(C6509i.f17489v5, 0));
            this.f10836e.m11894D(useStyledAttributes.getBoolean(C6509i.f17457r5, false));
            this.f10836e.expandToTopMargin = useStyledAttributes.getBoolean(C6509i.f17473t5, false);
            this.f10836e.m11892B(useStyledAttributes.getFloat(C6509i.f17513y5, 0.8f));
            this.f10836e.m11893C(useStyledAttributes.getColor(C6509i.f17521z5, ViewCompat.MEASURED_STATE_MASK));
            this.f10836e.m11895E(useStyledAttributes.getInt(C6509i.f17114A5, 0));
            this.f10836e.m11916x(useStyledAttributes.getFloat(C6509i.f17481u5, 0.2f));
            this.f10836e.m11914v(useStyledAttributes.getBoolean(C6509i.f17465s5, true));
            this.f10836e.m11891A(useStyledAttributes.getInt(C6509i.f17505x5, 0));
            this.f10836e.m11911s(useStyledAttributes.getBoolean(C6509i.f17433o5, false));
            this.f10836e.m11910r(useStyledAttributes.getResourceId(C6509i.f17425n5, 0));
            this.f10836e.m11912t(useStyledAttributes.getResourceId(C6509i.f17441p5, 0));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
            m11929a(typedArray);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$j */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(m19801d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011¸\u0006\u0010"}, m19802d2 = {"androidx/core/view/ViewKt$doOnNextLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "Lm6/E;", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "androidx/core/view/ViewKt$doOnLayout$$inlined$doOnNextLayout$1", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class ViewOnLayoutChangeListenerC4230j implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC4230j() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            SuperBottomSheetBehavior.this.setState(3);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$k */
    /* JADX INFO: compiled from: SuperBottomSheetBehavior.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0003*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"Landroid/view/View;", "V", "P", "C", "it", "", "a", "(Landroid/view/View;)Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4231k extends Lambda implements Function1<View, Integer> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C f10838e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4231k(C c9) {
            super(1);
            this.f10838e = c9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(View it) {
            Intrinsics.m19859f(it, "it");
            return Integer.valueOf(this.f10838e.getHeight());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$l */
    /* JADX INFO: compiled from: SuperBottomSheetBehavior.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0003*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"Landroid/view/View;", "V", "P", "C", "", "it", "Lm6/E;", "a", "(I)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4232l extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SuperBottomSheetBehavior<V, P, C> f10839e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CoordinatorLayout f10840i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4232l(SuperBottomSheetBehavior<V, P, C> superBottomSheetBehavior, CoordinatorLayout coordinatorLayout) {
            super(1);
            this.f10839e = superBottomSheetBehavior;
            this.f10840i = coordinatorLayout;
        }

        /* JADX INFO: renamed from: a */
        public final void m11931a(int i9) {
            this.f10839e.m11915w(i9, this.f10840i.getHeight());
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m11931a(num.intValue());
            return Unit.f18551a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuperBottomSheetBehavior(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.m19859f(context, "context");
        this.attributeSet = attributeSet;
        this.shadowColor = ViewCompat.MEASURED_STATE_MASK;
        this.expandOnClick = true;
        this.shadowAlphaFactor = 0.8f;
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.fadeRatio = 0.2f;
        m11909q(context);
        setPeekHeight(0);
        setGestureInsetBottomIgnored(true);
        setFitToContents(false);
        setHalfExpandedRatio(1.0E-4f);
        setHideable(false);
        addBottomSheetCallback(m11901i(this.vzhuhAnimation));
    }

    /* JADX INFO: renamed from: H */
    public static final void m11883H(SuperBottomSheetBehavior this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.setState(3);
    }

    /* JADX INFO: renamed from: A */
    public final void m11891A(int i9) {
        this.relativePosition = i9;
    }

    /* JADX INFO: renamed from: B */
    public final void m11892B(float f9) {
        this.shadowAlphaFactor = f9;
    }

    /* JADX INFO: renamed from: C */
    public final void m11893C(int i9) {
        this.shadowColor = i9;
    }

    /* JADX INFO: renamed from: D */
    public final void m11894D(boolean z9) {
        this.shadowDisabled = z9;
    }

    /* JADX INFO: renamed from: E */
    public final void m11895E(int i9) {
        this.vzhuhAnimation = i9;
    }

    /* JADX INFO: renamed from: F */
    public final void m11896F(CoordinatorLayout coordinatorLayout) {
        int i9 = this.contentId;
        if (i9 == 0) {
            INSTANCE.m11925c().debug("Content ID has not been specified");
            return;
        }
        if (this.content != null) {
            INSTANCE.m11925c().debug("Content already has been initialized");
            return;
        }
        C c9 = (C) coordinatorLayout.findViewById(i9);
        c9.setAlpha(0.0f);
        Intrinsics.m19856c(c9);
        m11900h(c9, new C4231k(c9), new C4232l(this, coordinatorLayout));
        Intrinsics.m19858e(c9, "apply(...)");
        this.content = c9;
    }

    /* JADX INFO: renamed from: G */
    public final void m11897G(CoordinatorLayout coordinatorLayout) {
        int i9 = this.previewId;
        if (i9 == 0) {
            INSTANCE.m11925c().debug("Preview ID has not been specified");
            return;
        }
        if (this.preview != null) {
            INSTANCE.m11925c().debug("Preview already has been initialized");
            return;
        }
        P p9 = (P) coordinatorLayout.findViewById(i9);
        if (this.expandOnClick) {
            p9.setOnClickListener(new View.OnClickListener() { // from class: com.adguard.mobile.multikit.common.ui.behavior.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SuperBottomSheetBehavior.m11883H(this.f10841e, view);
                }
            });
        }
        Intrinsics.m19858e(p9, "apply(...)");
        this.preview = p9;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: I */
    public final void m11898I(CoordinatorLayout coordinatorLayout) {
        ShadowBehavior shadowBehavior;
        if (this.shadowDisabled) {
            INSTANCE.m11925c().debug("Shadow is disabled");
            return;
        }
        int childCount = coordinatorLayout.getChildCount();
        int i9 = 0;
        while (true) {
            if (i9 >= childCount) {
                i9 = -1;
                break;
            }
            try {
                Companion companion = INSTANCE;
                View childAt = coordinatorLayout.getChildAt(i9);
                Intrinsics.m19857d(childAt, "null cannot be cast to non-null type V of com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior");
                companion.m11924b(childAt);
                break;
            } catch (Throwable unused) {
                i9++;
            }
        }
        if (i9 == -1) {
            INSTANCE.m11925c().debug("Failed to find current child idx");
            return;
        }
        if (i9 > 0) {
            View childAt2 = coordinatorLayout.getChildAt(i9 - 1);
            FrameLayout frameLayout = childAt2 instanceof FrameLayout ? (FrameLayout) childAt2 : null;
            if (frameLayout != null) {
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                CoordinatorLayout.LayoutParams layoutParams2 = layoutParams instanceof CoordinatorLayout.LayoutParams ? (CoordinatorLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    CoordinatorLayout.Behavior behavior = layoutParams2.getBehavior();
                    if (behavior instanceof ShadowBehavior) {
                        shadowBehavior = (ShadowBehavior) behavior;
                    } else {
                        shadowBehavior = null;
                    }
                } else {
                    shadowBehavior = null;
                }
            } else {
                shadowBehavior = null;
            }
            if (shadowBehavior != null) {
                INSTANCE.m11925c().debug("Shadow has been added before");
                return;
            }
        }
        View viewInflate = LayoutInflater.from(coordinatorLayout.getContext()).inflate(C6506f.f17075c, (ViewGroup) null);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        viewInflate.setBackgroundColor(this.shadowColor);
        coordinatorLayout.addView(viewInflate, i9);
        ViewGroup.LayoutParams layoutParams3 = viewInflate.getLayoutParams();
        CoordinatorLayout.LayoutParams layoutParams4 = layoutParams3 instanceof CoordinatorLayout.LayoutParams ? (CoordinatorLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.setBehavior(new ShadowBehavior(this.shadowAlphaFactor));
        }
        this.shadowView = viewInflate;
    }

    /* JADX INFO: renamed from: J */
    public final void m11899J(View parent) {
        P p9 = this.preview;
        if (p9 == null) {
            return;
        }
        if (p9 == null) {
            Intrinsics.m19876w("preview");
            p9 = null;
        }
        Integer numValueOf = Integer.valueOf(p9.getMeasuredHeight());
        Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue != getPeekHeight()) {
                setPeekHeight(iIntValue);
                Function1<? super Integer, Unit> function1 = this.peekHeightChangeLambda;
                if (function1 != null) {
                    function1.invoke(num);
                }
            }
            int height = parent.getHeight();
            float fM2284h = height > 0 ? _Ranges.m2284h(iIntValue / height, 1.0E-4f, 0.9999f) : 1.0E-4f;
            if (getHalfExpandedRatio() == fM2284h) {
                return;
            }
            setHalfExpandedRatio(fM2284h);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m11900h(View view, Function1<? super View, Integer> function1, Function1<? super Integer, Unit> function2) {
        if (function1.invoke(view).intValue() == 0) {
            ListenerExtensions.m6314b(view, new C4228h(function2, function1));
        } else {
            function2.invoke(function1.invoke(view));
        }
    }

    /* JADX INFO: renamed from: i */
    public final BottomSheetBehavior.BottomSheetCallback m11901i(int slideAnimation) {
        if (slideAnimation != 0) {
            if (slideAnimation == 1) {
                return new C4227g();
            }
            if (slideAnimation == 2) {
                return new C4223c();
            }
            throw new IllegalArgumentException("Unknown animation type");
        }
        int i9 = this.relativePosition;
        if (i9 == 0) {
            return new C4224d();
        }
        if (i9 == 1) {
            return new C4225e();
        }
        throw new IllegalArgumentException("Unknown relative position type");
    }

    /* JADX INFO: renamed from: j */
    public final Function1<C, Unit> m11902j() {
        return this.contentCollapseLambda;
    }

    /* JADX INFO: renamed from: k */
    public final Function1<C, Unit> m11903k() {
        return this.contentExpandLambda;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final float getFadeRatio() {
        return this.fadeRatio;
    }

    /* JADX INFO: renamed from: m */
    public final Function1<P, Unit> m11905m() {
        return this.previewCollapseLambda;
    }

    /* JADX INFO: renamed from: n */
    public final Function1<P, Unit> m11906n() {
        return this.previewExpandLambda;
    }

    /* JADX INFO: renamed from: o */
    public final Function1<View, Unit> m11907o() {
        return this.shadowLambda;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        View viewFindViewById;
        boolean zCanScrollVertically;
        Intrinsics.m19859f(parent, "parent");
        Intrinsics.m19859f(child, "child");
        Intrinsics.m19859f(event, "event");
        if (!this.collapseOnExpandedAppBarDrag) {
            return super.onInterceptTouchEvent(parent, child, event);
        }
        int actionMasked = event.getActionMasked();
        C c9 = null;
        boolean zM11908p = false;
        if (actionMasked == 0) {
            this.initialTouchY = event.getRawY();
            Integer numValueOf = Integer.valueOf(this.collapseDragSourceId);
            Integer num = numValueOf.intValue() != 0 ? numValueOf : null;
            if (num != null && (viewFindViewById = child.findViewById(num.intValue())) != null) {
                zM11908p = m11908p(viewFindViewById, (int) event.getRawX(), (int) event.getRawY());
            }
            this.wasAppBarTouched = zM11908p;
        } else if (actionMasked == 1) {
            this.wasAppBarTouched = false;
            this.initialTouchY = 0.0f;
        } else if (actionMasked == 2) {
            Object[] objArr = event.getRawY() - this.initialTouchY > ((float) this.touchSlop);
            zM11908p = getState() == 3;
            Integer numValueOf2 = Integer.valueOf(this.collapseScrollableChildId);
            if (numValueOf2.intValue() == 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                int iIntValue = numValueOf2.intValue();
                C c10 = this.content;
                if (c10 == null) {
                    Intrinsics.m19876w("content");
                } else {
                    c9 = c10;
                }
                View viewFindViewById2 = c9.findViewById(iIntValue);
                if (viewFindViewById2 != null) {
                    zCanScrollVertically = viewFindViewById2.canScrollVertically(-1);
                } else {
                    zCanScrollVertically = true;
                }
            } else {
                zCanScrollVertically = true;
            }
            if (this.wasAppBarTouched && objArr != false && zM11908p && !zCanScrollVertically) {
                setState(4);
                return true;
            }
        } else if (actionMasked == 3) {
            this.wasAppBarTouched = false;
            this.initialTouchY = 0.0f;
        }
        return super.onInterceptTouchEvent(parent, child, event);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout parent, V child, int layoutDirection) {
        Intrinsics.m19859f(parent, "parent");
        Intrinsics.m19859f(child, "child");
        m11898I(parent);
        m11897G(parent);
        m11896F(parent);
        m11899J(parent);
        return super.onLayoutChild(parent, child, layoutDirection);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onRestoreInstanceState(CoordinatorLayout parent, V child, Parcelable state) {
        Intrinsics.m19859f(parent, "parent");
        Intrinsics.m19859f(child, "child");
        Intrinsics.m19859f(state, "state");
        SavedState savedState = state instanceof SavedState ? (SavedState) state : null;
        if (savedState == null || savedState.getSavedState() != 3) {
            return;
        }
        if (!child.isLaidOut() || child.isLayoutRequested()) {
            child.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC4230j());
        } else {
            setState(3);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public Parcelable onSaveInstanceState(CoordinatorLayout parent, V child) {
        Intrinsics.m19859f(parent, "parent");
        Intrinsics.m19859f(child, "child");
        return new SavedState(getState());
    }

    /* JADX INFO: renamed from: p */
    public final boolean m11908p(View view, int i9, int i10) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i11 = iArr[0];
        int i12 = iArr[1];
        return i9 >= i11 && i9 < i11 + view.getWidth() && i10 >= i12 && i10 < i12 + view.getHeight();
    }

    /* JADX INFO: renamed from: q */
    public final void m11909q(Context context) throws Throwable {
        AttributeSet attributeSet = this.attributeSet;
        int[] SuperBottomSheetBehavior = C6509i.f17417m5;
        Intrinsics.m19858e(SuperBottomSheetBehavior, "SuperBottomSheetBehavior");
        ResourceExtensions.m290c(context, attributeSet, SuperBottomSheetBehavior, (8 & 4) != 0 ? 0 : 0, (8 & 8) != 0 ? 0 : 0, new C4229i(this));
    }

    /* JADX INFO: renamed from: r */
    public final void m11910r(int i9) {
        this.collapseDragSourceId = i9;
    }

    /* JADX INFO: renamed from: s */
    public final void m11911s(boolean z9) {
        this.collapseOnExpandedAppBarDrag = z9;
    }

    /* JADX INFO: renamed from: t */
    public final void m11912t(int i9) {
        this.collapseScrollableChildId = i9;
    }

    /* JADX INFO: renamed from: u */
    public final void m11913u(int i9) {
        this.contentId = i9;
    }

    /* JADX INFO: renamed from: v */
    public final void m11914v(boolean z9) {
        this.expandOnClick = z9;
    }

    /* JADX INFO: renamed from: w */
    public final void m11915w(int contentHeight, int parentHeight) {
        int i9 = this.marginTop;
        if (contentHeight + i9 < parentHeight && !this.expandToTopMargin) {
            setExpandedOffset(parentHeight - contentHeight);
            return;
        }
        setExpandedOffset(i9);
        C c9 = this.content;
        C c10 = null;
        if (c9 == null) {
            Intrinsics.m19876w("content");
            c9 = null;
        }
        C c11 = this.content;
        if (c11 == null) {
            Intrinsics.m19876w("content");
            c11 = null;
        }
        int paddingLeft = c11.getPaddingLeft();
        C c12 = this.content;
        if (c12 == null) {
            Intrinsics.m19876w("content");
            c12 = null;
        }
        int paddingTop = c12.getPaddingTop();
        C c13 = this.content;
        if (c13 == null) {
            Intrinsics.m19876w("content");
            c13 = null;
        }
        int paddingRight = c13.getPaddingRight();
        C c14 = this.content;
        if (c14 == null) {
            Intrinsics.m19876w("content");
        } else {
            c10 = c14;
        }
        c9.setPadding(paddingLeft, paddingTop, paddingRight, c10.getPaddingBottom() + this.marginTop);
    }

    /* JADX INFO: renamed from: x */
    public final void m11916x(float f9) {
        this.fadeRatio = f9;
    }

    /* JADX INFO: renamed from: y */
    public final void m11917y(int i9) {
        this.marginTop = i9;
    }

    /* JADX INFO: renamed from: z */
    public final void m11918z(int i9) {
        this.previewId = i9;
    }
}
