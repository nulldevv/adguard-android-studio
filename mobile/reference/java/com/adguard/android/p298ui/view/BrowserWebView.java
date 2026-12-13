package com.adguard.android.p298ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.app.NotificationCompat;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ViewCompat;
import androidx.core.widget.EdgeEffectCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.view.BrowserWebView;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p139N8.MatchGroup;
import p139N8.MatchResult;
import p139N8.MatchResult2;
import p139N8.Regex4;
import p139N8.StringsJVM;
import p323e7.Unit;
import p385k3.AndroidVersion;
import p488t7.InterfaceC10177a;
import p505v2.BrowserEngine;
import p505v2.CoordinatorLayoutChildHelper;
import p505v2.CoreWebViewClient;
import p505v2.InternalScrollDetector;
import p505v2.PrivateBrowserDialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: BrowserWebView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 ¥\u00012\u00020\u00012\u00020\u0002:\u0004¦\u0001§\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u000bJ\u001f\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019JO\u0010!\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0014H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u0014H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\t2\u0006\u0010(\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\tH\u0002¢\u0006\u0004\b+\u0010\u000bJ\u000f\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\b,\u0010\u000bJ\u0017\u0010-\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b-\u0010\u0012J\u0017\u00100\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\t2\u0006\u00102\u001a\u00020\fH\u0003¢\u0006\u0004\b3\u0010*J\u001d\u00106\u001a\u00020\t2\u0006\u00105\u001a\u0002042\u0006\u00102\u001a\u00020\f¢\u0006\u0004\b6\u00107J)\u0010;\u001a\u00020\t2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\t082\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\t08¢\u0006\u0004\b;\u0010<J\u0015\u0010?\u001a\u00020\t2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\tH\u0016¢\u0006\u0004\bA\u0010\u000bJI\u0010J\u001a\u00020\t2\u0006\u0010B\u001a\u00020\u00142\u0006\u0010C\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00142\b\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010H\u001a\u00020\u00142\u0006\u0010I\u001a\u00020FH\u0016¢\u0006\u0004\bJ\u0010KJ\u001f\u0010M\u001a\u00020\f2\u0006\u0010L\u001a\u00020\u00142\u0006\u0010H\u001a\u00020\u0014H\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020\t2\u0006\u0010H\u001a\u00020\u0014H\u0016¢\u0006\u0004\bO\u0010'J\u0017\u0010P\u001a\u00020\f2\u0006\u0010H\u001a\u00020\u0014H\u0016¢\u0006\u0004\bP\u0010%JA\u0010J\u001a\u00020\f2\u0006\u0010B\u001a\u00020\u00142\u0006\u0010C\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00142\b\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010H\u001a\u00020\u0014H\u0016¢\u0006\u0004\bJ\u0010QJ;\u0010T\u001a\u00020\f2\u0006\u0010R\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\u00142\b\u0010I\u001a\u0004\u0018\u00010F2\b\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010H\u001a\u00020\u0014H\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020\t2\u0006\u0010V\u001a\u00020\fH\u0016¢\u0006\u0004\bW\u0010*J\u000f\u0010X\u001a\u00020\fH\u0016¢\u0006\u0004\bX\u0010\u000eJ\u0017\u0010M\u001a\u00020\f2\u0006\u0010L\u001a\u00020\u0014H\u0016¢\u0006\u0004\bM\u0010%J\u000f\u0010O\u001a\u00020\tH\u0016¢\u0006\u0004\bO\u0010\u000bJ\u000f\u0010P\u001a\u00020\fH\u0016¢\u0006\u0004\bP\u0010\u000eJ9\u0010J\u001a\u00020\f2\u0006\u0010B\u001a\u00020\u00142\u0006\u0010C\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00142\b\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bJ\u0010YJ3\u0010T\u001a\u00020\f2\u0006\u0010R\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\u00142\b\u0010I\u001a\u0004\u0018\u00010F2\b\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bT\u0010ZJ'\u0010\\\u001a\u00020\f2\u0006\u0010[\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00162\u0006\u0010I\u001a\u00020\fH\u0016¢\u0006\u0004\b\\\u0010]J\u001f\u0010^\u001a\u00020\f2\u0006\u0010[\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0016H\u0016¢\u0006\u0004\b^\u0010_JW\u0010c\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010`\u001a\u00020\u00142\u0006\u0010a\u001a\u00020\u00142\u0006\u0010b\u001a\u00020\fH\u0014¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\u0014H\u0016¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\tH\u0014¢\u0006\u0004\bg\u0010\u000bJ/\u0010j\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010h\u001a\u00020\f2\u0006\u0010i\u001a\u00020\fH\u0014¢\u0006\u0004\bj\u0010kJ/\u0010n\u001a\u00020\t2\u0006\u00103\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010l\u001a\u00020\u00142\u0006\u0010m\u001a\u00020\u0014H\u0014¢\u0006\u0004\bn\u0010oJ\u0017\u0010q\u001a\u00020\f2\u0006\u0010p\u001a\u00020\u000fH\u0016¢\u0006\u0004\bq\u0010rJ\u0019\u0010u\u001a\u00020\t2\b\u0010t\u001a\u0004\u0018\u00010sH\u0016¢\u0006\u0004\bu\u0010vR$\u0010z\u001a\u00020\f2\u0006\u0010w\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b6\u0010x\u001a\u0004\by\u0010\u000eR\u0014\u0010}\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010|R\u0015\u0010\u0080\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u007fR\u0019\u0010\u0083\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b&\u0010\u0082\u0001R\u0019\u0010\u0086\u0001\u001a\u00030\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b3\u0010\u0085\u0001R\u0019\u0010\u0089\u0001\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\n\u0010\u0088\u0001R\u0019\u0010\u008a\u0001\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\r\u0010\u0088\u0001R*\u0010\u008e\u0001\u001a\u0014\u0012\u0004\u0012\u00020=0\u008b\u0001j\t\u0012\u0004\u0012\u00020=`\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0011\u0010\u008d\u0001R\u0018\u0010\u0090\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b-\u0010\u008f\u0001R\u0017\u0010\u0091\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010xR#\u0010\u0095\u0001\u001a\r \u0093\u0001*\u0005\u0018\u00010\u0092\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b0\u0010\u0094\u0001R\u0018\u0010\u0096\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b,\u0010\u008f\u0001R\u0018\u0010\u0097\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0018\u0010\u008f\u0001R\u0018\u0010\u0098\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b)\u0010\u008f\u0001R\u0019\u0010\u009a\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u008f\u0001R\u0017\u0010\u009d\u0001\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0016\u0010\u009e\u0001\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010\u009c\u0001R\u0019\u0010 \u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u008f\u0001R\u0019\u0010¢\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010\u008f\u0001R\u0016\u0010¤\u0001\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b£\u0001\u0010f¨\u0006¨\u0001"}, m34209d2 = {"Lcom/adguard/android/ui/view/BrowserWebView;", "Landroid/webkit/WebView;", "Landroidx/core/view/NestedScrollingChild3;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Le7/E;", "m", "()V", "", "n", "()Z", "Landroid/view/MotionEvent;", "ev", "o", "(Landroid/view/MotionEvent;)V", "c", "", "deltaY", "", "x", "t", "(IF)I", "deltaX", "scrollX", "scrollY", "scrollRangeX", "scrollRangeY", "maxOverScrollXValue", "maxOverScrollYValue", "q", "(IIIIIIII)Z", "velocityY", IntegerTokenConverter.CONVERTER_KEY, "(I)Z", "k", "(I)V", "participateInNestedScrolling", "u", "(Z)V", "j", "s", "p", "", "userAgent", "r", "(Ljava/lang/String;)Ljava/lang/String;", "isDarkTheme", "l", "Lv2/c$c;", "bundle", "e", "(Lv2/c$c;Z)V", "Lkotlin/Function0;", "action", "fallback", "g", "(Lt7/a;Lt7/a;)V", "Lcom/adguard/android/ui/view/BrowserWebView$b;", "listener", DateTokenConverter.CONVERTER_KEY, "(Lcom/adguard/android/ui/view/BrowserWebView$b;)V", "computeScroll", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "", "offsetInWindow", "type", "consumed", "dispatchNestedScroll", "(IIII[II[I)V", "axes", "startNestedScroll", "(II)Z", "stopNestedScroll", "hasNestedScrollingParent", "(IIII[II)Z", "dx", "dy", "dispatchNestedPreScroll", "(II[I[II)Z", "enabled", "setNestedScrollingEnabled", "isNestedScrollingEnabled", "(IIII[I)Z", "(II[I[I)Z", "velocityX", "dispatchNestedFling", "(FFZ)Z", "dispatchNestedPreFling", "(FF)Z", "maxOverScrollX", "maxOverScrollY", "isTouchEvent", "overScrollBy", "(IIIIIIIIZ)Z", "getNestedScrollAxes", "()I", "onAttachedToWindow", "clampedX", "clampedY", "onOverScrolled", "(IIZZ)V", "oldl", "oldt", "onScrollChanged", "(IIII)V", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/view/ViewStructure;", "structure", "dispatchProvideStructure", "(Landroid/view/ViewStructure;)V", "<set-?>", "Z", "getConfigured", "configured", "Lv2/d;", "Lv2/d;", "coordinatorLayoutChildHelper", "Lv2/n;", "Lv2/n;", "internalScrollDetector", "Landroidx/core/view/NestedScrollingChildHelper;", "Landroidx/core/view/NestedScrollingChildHelper;", "mChildHelper", "Landroid/widget/OverScroller;", "Landroid/widget/OverScroller;", "mScroller", "Landroid/widget/EdgeEffect;", "Landroid/widget/EdgeEffect;", "mEdgeGlowTop", "mEdgeGlowBottom", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "Ljava/util/HashSet;", "scrollChangedListeners", "I", "mLastMotionY", "mIsBeingDragged", "Landroid/view/VelocityTracker;", "kotlin.jvm.PlatformType", "Landroid/view/VelocityTracker;", "mVelocityTracker", "mTouchSlop", "mMinimumVelocity", "mMaximumVelocity", "v", "mActivePointerId", "w", "[I", "mScrollOffset", "mScrollConsumed", "y", "mNestedYOffset", "z", "mLastScrollerY", "getScrollRange", "scrollRange", "A", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BrowserWebView extends WebView implements NestedScrollingChild3 {

    /* JADX INFO: renamed from: B */
    public static final AsyncLoggerDecorator f24710B = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(BrowserWebView.class)));

    /* JADX INFO: renamed from: C */
    public static final String f24711C = "(function() {\n    var hasOnbeforeunload = typeof window.onbeforeunload === 'function';\n    var hasEventListeners = false;\n    if (window.getEventListeners) {\n        var listeners = window.getEventListeners(window);\n        hasEventListeners = listeners && listeners.beforeunload && listeners.beforeunload.length > 0;\n    }\n    return hasOnbeforeunload || hasEventListeners;\n})();";

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean configured;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final CoordinatorLayoutChildHelper coordinatorLayoutChildHelper;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final InternalScrollDetector internalScrollDetector;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public NestedScrollingChildHelper mChildHelper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public OverScroller mScroller;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public EdgeEffect mEdgeGlowTop;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public EdgeEffect mEdgeGlowBottom;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public HashSet<InterfaceC6638b> scrollChangedListeners;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int mLastMotionY;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean mIsBeingDragged;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public VelocityTracker mVelocityTracker;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public int mTouchSlop;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public int mMinimumVelocity;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public int mMaximumVelocity;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public int mActivePointerId;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final int[] mScrollOffset;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final int[] mScrollConsumed;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public int mNestedYOffset;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public int mLastScrollerY;

    /* JADX INFO: renamed from: com.adguard.android.ui.view.BrowserWebView$b */
    /* JADX INFO: compiled from: BrowserWebView.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/view/BrowserWebView$b;", "", "", "currentHorizontalScrollOrigin", "currentVerticalScrollOrigin", "previousHorizontalScrollOrigin", "previousVerticalScrollOrigin", "Le7/E;", "a", "(IIII)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface InterfaceC6638b {
        /* JADX INFO: renamed from: a */
        void mo23411a(int currentHorizontalScrollOrigin, int currentVerticalScrollOrigin, int previousHorizontalScrollOrigin, int previousVerticalScrollOrigin);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrowserWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics3.m34267g(context, "context");
        CoordinatorLayoutChildHelper coordinatorLayoutChildHelper = new CoordinatorLayoutChildHelper();
        this.coordinatorLayoutChildHelper = coordinatorLayoutChildHelper;
        InternalScrollDetector internalScrollDetector = new InternalScrollDetector();
        this.internalScrollDetector = internalScrollDetector;
        this.mChildHelper = new NestedScrollingChildHelper(this);
        this.mScroller = new OverScroller(context);
        EdgeEffect edgeEffectCreate = EdgeEffectCompat.create(context, attributeSet);
        Intrinsics3.m34266f(edgeEffectCreate, "create(...)");
        this.mEdgeGlowTop = edgeEffectCreate;
        EdgeEffect edgeEffectCreate2 = EdgeEffectCompat.create(context, attributeSet);
        Intrinsics3.m34266f(edgeEffectCreate2, "create(...)");
        this.mEdgeGlowBottom = edgeEffectCreate2;
        this.scrollChangedListeners = new HashSet<>();
        this.mVelocityTracker = VelocityTracker.obtain();
        this.mActivePointerId = -1;
        this.mScrollOffset = new int[2];
        this.mScrollConsumed = new int[2];
        coordinatorLayoutChildHelper.m39185d(true);
        internalScrollDetector.m39213e(true);
        setOverScrollMode(2);
        setFocusable(true);
        setDescendantFocusability(262144);
        setNestedScrollingEnabled(true);
        setWillNotDraw(false);
        WebView.setWebContentsDebuggingEnabled(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinimumVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    /* JADX INFO: renamed from: f */
    public static final void m23392f(BrowserEngine.c bundle, String str, String str2, String str3, String str4, long j10) {
        Function1<PrivateBrowserDialog, Boolean> function1M39175a;
        Intrinsics3.m34267g(bundle, "$bundle");
        if (str4 == null || !(!StringsJVM.m8997y(str4)) || str3 == null || !(!StringsJVM.m8997y(str3)) || (function1M39175a = bundle.m39175a()) == null) {
            return;
        }
        Intrinsics3.m34264d(str);
        Intrinsics3.m34264d(str3);
        Intrinsics3.m34264d(str4);
        function1M39175a.invoke(new PrivateBrowserDialog.FileDownload(str, str3, str4));
    }

    private final int getScrollRange() {
        return computeVerticalScrollRange();
    }

    /* JADX INFO: renamed from: h */
    public static final void m23393h(InterfaceC10177a action, InterfaceC10177a fallback, String str) {
        Intrinsics3.m34267g(action, "$action");
        Intrinsics3.m34267g(fallback, "$fallback");
        if (Intrinsics3.m34262b(str, "true")) {
            action.invoke();
        } else {
            fallback.invoke();
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m23394k(int velocityY) {
        this.mScroller.fling(getScrollX(), getScrollY(), 0, velocityY, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
        m23410u(true);
    }

    /* JADX INFO: renamed from: c */
    public final void m23395c() {
        this.mScroller.abortAnimation();
        stopNestedScroll(1);
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
        if (m23403n()) {
            super.computeScroll();
            return;
        }
        if (this.mScroller.isFinished()) {
            return;
        }
        this.mScroller.computeScrollOffset();
        int currY = this.mScroller.getCurrY();
        int i10 = currY - this.mLastScrollerY;
        this.mLastScrollerY = currY;
        int[] iArr = this.mScrollConsumed;
        iArr[1] = 0;
        dispatchNestedPreScroll(0, i10, iArr, null, 1);
        int i11 = i10 - this.mScrollConsumed[1];
        int scrollRange = getScrollRange();
        if (i11 != 0) {
            int scrollY = getScrollY();
            m23406q(0, i11, getScrollX(), scrollY, 0, scrollRange, 0, 0);
            int scrollY2 = getScrollY() - scrollY;
            int i12 = i11 - scrollY2;
            int[] iArr2 = this.mScrollConsumed;
            iArr2[1] = 0;
            dispatchNestedScroll(0, scrollY2, 0, i12, this.mScrollOffset, 1, iArr2);
            i11 = i12 - this.mScrollConsumed[1];
        }
        if (i11 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                if (i11 < 0) {
                    if (this.mEdgeGlowTop.isFinished()) {
                        this.mEdgeGlowTop.onAbsorb((int) this.mScroller.getCurrVelocity());
                    }
                } else if (this.mEdgeGlowBottom.isFinished()) {
                    this.mEdgeGlowBottom.onAbsorb((int) this.mScroller.getCurrVelocity());
                }
            }
            m23395c();
        }
        if (this.mScroller.isFinished()) {
            stopNestedScroll(1);
        } else {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m23396d(InterfaceC6638b listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.scrollChangedListeners.add(listener);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float velocityX, float velocityY, boolean consumed) {
        return this.mChildHelper.dispatchNestedFling(velocityX, velocityY, consumed);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float velocityX, float velocityY) {
        return this.mChildHelper.dispatchNestedPreFling(velocityX, velocityY);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedPreScroll(int dx, int dy, int[] consumed, int[] offsetInWindow, int type) {
        return this.mChildHelper.dispatchNestedPreScroll(dx, dy, consumed, offsetInWindow, type);
    }

    @Override // androidx.core.view.NestedScrollingChild3
    public void dispatchNestedScroll(int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int[] offsetInWindow, int type, int[] consumed) {
        Intrinsics3.m34267g(consumed, "consumed");
        this.mChildHelper.dispatchNestedScroll(dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, offsetInWindow, type, consumed);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(ViewStructure structure) {
        if (!AndroidVersion.f36465a.m33747d()) {
            super.dispatchProvideStructure(structure);
            return;
        }
        try {
            super.dispatchProvideStructure(structure);
        } catch (NullPointerException e10) {
            f24710B.error("Caught error on Android 9 in dispatchProvideStructure", e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m23397e(final BrowserEngine.c bundle, boolean isDarkTheme) {
        Intrinsics3.m34267g(bundle, "bundle");
        if (this.configured) {
            return;
        }
        getSettings().setJavaScriptEnabled(bundle.getBrowserSession().getConfiguration().getJavaScriptEnabled());
        getSettings().setDomStorageEnabled(bundle.getBrowserSession().getConfiguration().getDomStorageEnabled());
        getSettings().setMediaPlaybackRequiresUserGesture(bundle.getBrowserSession().getConfiguration().getMediaPlaybackRequiresUserGesture());
        getSettings().setLoadWithOverviewMode(bundle.getBrowserSession().getConfiguration().getLoadWithOverviewMode());
        getSettings().setJavaScriptCanOpenWindowsAutomatically(bundle.getBrowserSession().getConfiguration().getJavaScriptCanOpenWindowsAutomatically());
        getSettings().setSupportZoom(bundle.getBrowserSession().getConfiguration().getSupportZoom());
        getSettings().setBuiltInZoomControls(bundle.getBrowserSession().getConfiguration().getSupportZoom());
        getSettings().setDisplayZoomControls(false);
        WebSettings settings = getSettings();
        String userAgentString = getSettings().getUserAgentString();
        Intrinsics3.m34266f(userAgentString, "getUserAgentString(...)");
        settings.setUserAgentString(m23407r(userAgentString));
        m23401l(isDarkTheme);
        CoreWebViewClient webViewClient = bundle.getWebViewClient();
        webViewClient.prepareWebView(this);
        setWebViewClient(webViewClient);
        setWebChromeClient(bundle.getWebChromeClient());
        setDownloadListener(new DownloadListener() { // from class: F2.d
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
                BrowserWebView.m23392f(bundle, str, str2, str3, str4, j10);
            }
        });
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this, true);
        this.configured = true;
    }

    /* JADX INFO: renamed from: g */
    public final void m23398g(final InterfaceC10177a<Unit> action, final InterfaceC10177a<Unit> fallback) {
        Intrinsics3.m34267g(action, "action");
        Intrinsics3.m34267g(fallback, "fallback");
        evaluateJavascript(f24711C, new ValueCallback() { // from class: F2.c
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                BrowserWebView.m23393h(action, fallback, (String) obj);
            }
        });
    }

    public final boolean getConfigured() {
        return this.configured;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return 2;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean hasNestedScrollingParent(int type) {
        return this.mChildHelper.hasNestedScrollingParent(type);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m23399i(int velocityY) {
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowTop) != 0.0f) {
            this.mEdgeGlowTop.onAbsorb(velocityY);
        } else {
            if (EdgeEffectCompat.getDistance(this.mEdgeGlowBottom) == 0.0f) {
                return false;
            }
            this.mEdgeGlowBottom.onAbsorb(-velocityY);
        }
        return true;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.mChildHelper.isNestedScrollingEnabled();
    }

    /* JADX INFO: renamed from: j */
    public final void m23400j() {
        this.mIsBeingDragged = false;
        m23408s();
        stopNestedScroll(0);
        this.mEdgeGlowTop.onRelease();
        this.mEdgeGlowBottom.onRelease();
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: l */
    public final void m23401l(boolean isDarkTheme) {
        if (isDarkTheme) {
            if (!AndroidVersion.f36465a.m33752i()) {
                f24710B.debug("API < 33, skipping dark mode configuration");
                return;
            }
            try {
                getSettings().setAlgorithmicDarkeningAllowed(true);
                f24710B.debug("Algorithmic darkening enabled");
            } catch (Exception e10) {
                f24710B.mo1129m("Failed to configure dark mode for WebView", e10);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m23402m() {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m23403n() {
        return computeHorizontalScrollRange() > computeHorizontalScrollExtent();
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01c0  */
    /* JADX INFO: renamed from: o */
    public final void m23404o(MotionEvent ev) {
        ViewParent parent;
        m23402m();
        int actionMasked = ev.getActionMasked();
        if (actionMasked == 0) {
            this.mNestedYOffset = 0;
            this.mScrollOffset[1] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(ev);
        motionEventObtain.offsetLocation(0.0f, this.mNestedYOffset);
        if (actionMasked == 0) {
            if (this.mIsBeingDragged && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.mScroller.isFinished()) {
                m23395c();
            }
            this.mLastMotionY = (int) ev.getY();
            this.mActivePointerId = ev.getPointerId(0);
            startNestedScroll(2, 0);
        } else if (actionMasked == 1) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
            int yVelocity = (int) velocityTracker.getYVelocity(this.mActivePointerId);
            if (Math.abs(yVelocity) >= this.mMinimumVelocity) {
                if (!m23399i(yVelocity)) {
                    float f10 = -yVelocity;
                    if (!dispatchNestedPreFling(0.0f, f10)) {
                        dispatchNestedFling(0.0f, f10, true);
                        m23394k(-yVelocity);
                    }
                }
            } else if (this.mScroller.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                ViewCompat.postInvalidateOnAnimation(this);
            }
            this.mActivePointerId = -1;
            m23400j();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = ev.findPointerIndex(this.mActivePointerId);
            if (iFindPointerIndex == -1) {
                return;
            }
            int y9 = (int) ev.getY(iFindPointerIndex);
            int i10 = this.mLastMotionY - y9;
            int iM23409t = i10 - m23409t(i10, ev.getX(iFindPointerIndex));
            if (!this.mIsBeingDragged && Math.abs(iM23409t) > this.mTouchSlop) {
                ViewParent parent2 = getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(true);
                }
                this.mIsBeingDragged = true;
                iM23409t = iM23409t > 0 ? iM23409t - this.mTouchSlop : iM23409t + this.mTouchSlop;
            }
            int i11 = iM23409t;
            if (this.mIsBeingDragged) {
                if (dispatchNestedPreScroll(0, i11, this.mScrollConsumed, this.mScrollOffset, 0)) {
                    i11 -= this.mScrollConsumed[1];
                    this.mNestedYOffset += this.mScrollOffset[1];
                }
                int i12 = i11;
                this.mLastMotionY = y9 - this.mScrollOffset[1];
                int scrollY = getScrollY();
                int scrollRange = getScrollRange();
                int overScrollMode = getOverScrollMode();
                boolean z9 = overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0);
                boolean z10 = m23406q(0, i12, 0, getScrollY(), 0, scrollRange, 0, 0) && !hasNestedScrollingParent(0);
                int scrollY2 = getScrollY() - scrollY;
                int[] iArr = this.mScrollConsumed;
                iArr[1] = 0;
                dispatchNestedScroll(0, scrollY2, 0, i12 - scrollY2, this.mScrollOffset, 0, iArr);
                int i13 = this.mLastMotionY;
                int i14 = this.mScrollOffset[1];
                this.mLastMotionY = i13 - i14;
                this.mNestedYOffset += i14;
                if (z9) {
                    int i15 = i12 - this.mScrollConsumed[1];
                    int i16 = scrollY + i15;
                    if (i16 < 0) {
                        EdgeEffectCompat.onPullDistance(this.mEdgeGlowTop, (-i15) / getHeight(), ev.getX(iFindPointerIndex) / getWidth());
                        if (!this.mEdgeGlowBottom.isFinished()) {
                            this.mEdgeGlowBottom.onRelease();
                        }
                    } else if (i16 > scrollRange) {
                        EdgeEffectCompat.onPullDistance(this.mEdgeGlowBottom, i15 / getHeight(), 1.0f - (ev.getX(iFindPointerIndex) / getWidth()));
                        if (!this.mEdgeGlowTop.isFinished()) {
                            this.mEdgeGlowTop.onRelease();
                        }
                    }
                    if (!this.mEdgeGlowTop.isFinished() || !this.mEdgeGlowBottom.isFinished()) {
                        ViewCompat.postInvalidateOnAnimation(this);
                    } else if (z10) {
                        this.mVelocityTracker.clear();
                    }
                } else if (z10) {
                    this.mVelocityTracker.clear();
                }
            }
        } else if (actionMasked == 3) {
            if (this.mIsBeingDragged && this.mScroller.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                ViewCompat.postInvalidateOnAnimation(this);
            }
            this.mActivePointerId = -1;
            m23400j();
        } else if (actionMasked == 5) {
            int actionIndex = ev.getActionIndex();
            this.mLastMotionY = (int) ev.getY(actionIndex);
            this.mActivePointerId = ev.getPointerId(actionIndex);
        } else if (actionMasked == 6) {
            m23405p(ev);
            if (ev.findPointerIndex(this.mActivePointerId) == -1) {
                return;
            } else {
                this.mLastMotionY = (int) ev.getY(ev.findPointerIndex(this.mActivePointerId));
            }
        }
        VelocityTracker velocityTracker2 = this.mVelocityTracker;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.coordinatorLayoutChildHelper.m39183b(this);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onOverScrolled(int scrollX, int scrollY, boolean clampedX, boolean clampedY) {
        this.internalScrollDetector.m39210b();
        super.onOverScrolled(scrollX, scrollY, clampedX, clampedY);
        final CoordinatorLayoutChildHelper coordinatorLayoutChildHelper = this.coordinatorLayoutChildHelper;
        post(new Runnable() { // from class: F2.b
            @Override // java.lang.Runnable
            public final void run() {
                coordinatorLayoutChildHelper.m39182a();
            }
        });
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int l10, int t10, int oldl, int oldt) {
        this.internalScrollDetector.m39210b();
        super.onScrollChanged(l10, t10, oldl, oldt);
        Iterator<T> it = this.scrollChangedListeners.iterator();
        while (it.hasNext()) {
            ((InterfaceC6638b) it.next()).mo23411a(l10, t10, oldl, oldt);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics3.m34267g(event, "event");
        if (getScrollRange() <= getHeight()) {
            return super.onTouchEvent(event);
        }
        if (!m23403n() && event.getPointerCount() == 1 && !this.internalScrollDetector.m39211c(event)) {
            m23404o(event);
        }
        return super.onTouchEvent(event);
    }

    @Override // android.view.View
    public boolean overScrollBy(int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollX, int maxOverScrollY, boolean isTouchEvent) {
        if (m23403n()) {
            return super.overScrollBy(deltaX, deltaY, scrollX, scrollY, scrollRangeX, scrollRangeY, maxOverScrollX, maxOverScrollY, isTouchEvent);
        }
        if (this.mIsBeingDragged) {
            return true;
        }
        m23406q(deltaX, deltaY, scrollX, scrollY, scrollRangeX, scrollRangeY, maxOverScrollX, maxOverScrollY);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m23405p(MotionEvent ev) {
        int actionIndex = ev.getActionIndex();
        if (ev.getPointerId(actionIndex) == this.mActivePointerId) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.mLastMotionY = (int) ev.getY(i10);
            this.mActivePointerId = ev.getPointerId(i10);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m23406q(int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollXValue, int maxOverScrollYValue) {
        boolean z9;
        boolean z10;
        int overScrollMode = getOverScrollMode();
        boolean z11 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z12 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z13 = overScrollMode == 0 || (overScrollMode == 1 && z11);
        boolean z14 = overScrollMode == 0 || (overScrollMode == 1 && z12);
        int i10 = scrollX + deltaX;
        int i11 = !z13 ? 0 : maxOverScrollXValue;
        int i12 = scrollY + deltaY;
        int i13 = !z14 ? 0 : maxOverScrollYValue;
        int i14 = -i11;
        int i15 = i11 + scrollRangeX;
        int i16 = -i13;
        int i17 = i13 + scrollRangeY;
        if (i10 > i15) {
            i10 = i15;
            z9 = true;
        } else if (i10 < i14) {
            z9 = true;
            i10 = i14;
        } else {
            z9 = false;
        }
        if (i12 > i17) {
            i12 = i17;
            z10 = true;
        } else if (i12 < i16) {
            z10 = true;
            i12 = i16;
        } else {
            z10 = false;
        }
        if (z10 && !hasNestedScrollingParent(1)) {
            this.mScroller.springBack(i10, i12, 0, 0, 0, getScrollRange());
        }
        onOverScrolled(i10, i12, z9, z10);
        return z9 || z10;
    }

    /* JADX INFO: renamed from: r */
    public final String m23407r(String userAgent) {
        MatchResult groups;
        MatchGroup matchGroup;
        String value = null;
        MatchResult2 matchResult2M8867c = Regex4.m8867c(new Regex4("Chrome/(\\d+)"), userAgent, 0, 2, null);
        if (matchResult2M8867c != null && (groups = matchResult2M8867c.getGroups()) != null && (matchGroup = groups.get(1)) != null) {
            value = matchGroup.getValue();
        }
        if (value == null) {
            value = "100";
        }
        return "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/" + value + ".0.0.0 Mobile Safari/537.36";
    }

    /* JADX INFO: renamed from: s */
    public final void m23408s() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.mVelocityTracker = null;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean enabled) {
        this.mChildHelper.setNestedScrollingEnabled(enabled);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean startNestedScroll(int axes, int type) {
        return this.mChildHelper.startNestedScroll(axes, type);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public void stopNestedScroll(int type) {
        this.mChildHelper.stopNestedScroll(type);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0061  */
    /* JADX INFO: renamed from: t */
    public final int m23409t(int deltaY, float x9) {
        float fOnPullDistance;
        int iRound;
        float width = x9 / getWidth();
        float height = deltaY / getHeight();
        float f10 = 0.0f;
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowTop) == 0.0f) {
            if (EdgeEffectCompat.getDistance(this.mEdgeGlowBottom) != 0.0f) {
                fOnPullDistance = EdgeEffectCompat.onPullDistance(this.mEdgeGlowBottom, height, 1 - width);
                if (EdgeEffectCompat.getDistance(this.mEdgeGlowBottom) == 0.0f) {
                    this.mEdgeGlowBottom.onRelease();
                }
            }
            iRound = Math.round(f10 * getHeight());
            if (iRound != 0) {
                invalidate();
            }
            return iRound;
        }
        fOnPullDistance = -EdgeEffectCompat.onPullDistance(this.mEdgeGlowTop, -height, width);
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowTop) == 0.0f) {
            this.mEdgeGlowTop.onRelease();
        }
        f10 = fOnPullDistance;
        iRound = Math.round(f10 * getHeight());
        if (iRound != 0) {
            invalidate();
        }
        return iRound;
    }

    /* JADX INFO: renamed from: u */
    public final void m23410u(boolean participateInNestedScrolling) {
        if (participateInNestedScrolling) {
            startNestedScroll(2, 1);
        } else {
            stopNestedScroll(1);
        }
        this.mLastScrollerY = getScrollY();
        ViewCompat.postInvalidateOnAnimation(this);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int dx, int dy, int[] consumed, int[] offsetInWindow) {
        return dispatchNestedPreScroll(dx, dy, consumed, offsetInWindow, 0);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedScroll(int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int[] offsetInWindow, int type) {
        return this.mChildHelper.dispatchNestedScroll(dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, offsetInWindow, type);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return hasNestedScrollingParent(0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int axes) {
        return startNestedScroll(axes, 0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        stopNestedScroll(0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int[] offsetInWindow) {
        return this.mChildHelper.dispatchNestedScroll(dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, offsetInWindow);
    }
}
