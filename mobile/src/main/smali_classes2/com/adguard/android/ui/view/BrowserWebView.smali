.class public final Lcom/adguard/android/ui/view/BrowserWebView;
.super Landroid/webkit/WebView;
.source "BrowserWebView.kt"

# interfaces
.implements Landroidx/core/view/NestedScrollingChild3;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/view/BrowserWebView$a;,
        Lcom/adguard/android/ui/view/BrowserWebView$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ac\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0017\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0015\n\u0002\u0008,\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0016\u0018\u0000 \u00a5\u00012\u00020\u00012\u00020\u0002:\u0004\u00a6\u0001\u00a7\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u000bJ\u001f\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019JO\u0010!\u001a\u00020\u000c2\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010$\u001a\u00020\u000c2\u0006\u0010#\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010&\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010)\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008)\u0010*J\u000f\u0010+\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008+\u0010\u000bJ\u000f\u0010,\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008,\u0010\u000bJ\u0017\u0010-\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008-\u0010\u0012J\u0017\u00100\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0002\u00a2\u0006\u0004\u00080\u00101J\u0017\u00103\u001a\u00020\t2\u0006\u00102\u001a\u00020\u000cH\u0003\u00a2\u0006\u0004\u00083\u0010*J\u001d\u00106\u001a\u00020\t2\u0006\u00105\u001a\u0002042\u0006\u00102\u001a\u00020\u000c\u00a2\u0006\u0004\u00086\u00107J)\u0010;\u001a\u00020\t2\u000c\u00109\u001a\u0008\u0012\u0004\u0012\u00020\t082\u000c\u0010:\u001a\u0008\u0012\u0004\u0012\u00020\t08\u00a2\u0006\u0004\u0008;\u0010<J\u0015\u0010?\u001a\u00020\t2\u0006\u0010>\u001a\u00020=\u00a2\u0006\u0004\u0008?\u0010@J\u000f\u0010A\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008A\u0010\u000bJI\u0010J\u001a\u00020\t2\u0006\u0010B\u001a\u00020\u00142\u0006\u0010C\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00142\u0008\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010H\u001a\u00020\u00142\u0006\u0010I\u001a\u00020FH\u0016\u00a2\u0006\u0004\u0008J\u0010KJ\u001f\u0010M\u001a\u00020\u000c2\u0006\u0010L\u001a\u00020\u00142\u0006\u0010H\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008M\u0010NJ\u0017\u0010O\u001a\u00020\t2\u0006\u0010H\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008O\u0010\'J\u0017\u0010P\u001a\u00020\u000c2\u0006\u0010H\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008P\u0010%JA\u0010J\u001a\u00020\u000c2\u0006\u0010B\u001a\u00020\u00142\u0006\u0010C\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00142\u0008\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010H\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008J\u0010QJ;\u0010T\u001a\u00020\u000c2\u0006\u0010R\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\u00142\u0008\u0010I\u001a\u0004\u0018\u00010F2\u0008\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010H\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008T\u0010UJ\u0017\u0010W\u001a\u00020\t2\u0006\u0010V\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008W\u0010*J\u000f\u0010X\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008X\u0010\u000eJ\u0017\u0010M\u001a\u00020\u000c2\u0006\u0010L\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008M\u0010%J\u000f\u0010O\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008O\u0010\u000bJ\u000f\u0010P\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008P\u0010\u000eJ9\u0010J\u001a\u00020\u000c2\u0006\u0010B\u001a\u00020\u00142\u0006\u0010C\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00142\u0008\u0010G\u001a\u0004\u0018\u00010FH\u0016\u00a2\u0006\u0004\u0008J\u0010YJ3\u0010T\u001a\u00020\u000c2\u0006\u0010R\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\u00142\u0008\u0010I\u001a\u0004\u0018\u00010F2\u0008\u0010G\u001a\u0004\u0018\u00010FH\u0016\u00a2\u0006\u0004\u0008T\u0010ZJ\'\u0010\\\u001a\u00020\u000c2\u0006\u0010[\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00162\u0006\u0010I\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\\\u0010]J\u001f\u0010^\u001a\u00020\u000c2\u0006\u0010[\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008^\u0010_JW\u0010c\u001a\u00020\u000c2\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010`\u001a\u00020\u00142\u0006\u0010a\u001a\u00020\u00142\u0006\u0010b\u001a\u00020\u000cH\u0014\u00a2\u0006\u0004\u0008c\u0010dJ\u000f\u0010e\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008e\u0010fJ\u000f\u0010g\u001a\u00020\tH\u0014\u00a2\u0006\u0004\u0008g\u0010\u000bJ/\u0010j\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010h\u001a\u00020\u000c2\u0006\u0010i\u001a\u00020\u000cH\u0014\u00a2\u0006\u0004\u0008j\u0010kJ/\u0010n\u001a\u00020\t2\u0006\u00103\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010l\u001a\u00020\u00142\u0006\u0010m\u001a\u00020\u0014H\u0014\u00a2\u0006\u0004\u0008n\u0010oJ\u0017\u0010q\u001a\u00020\u000c2\u0006\u0010p\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008q\u0010rJ\u0019\u0010u\u001a\u00020\t2\u0008\u0010t\u001a\u0004\u0018\u00010sH\u0016\u00a2\u0006\u0004\u0008u\u0010vR$\u0010z\u001a\u00020\u000c2\u0006\u0010w\u001a\u00020\u000c8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u00086\u0010x\u001a\u0004\u0008y\u0010\u000eR\u0014\u0010}\u001a\u00020{8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010|R\u0015\u0010\u0080\u0001\u001a\u00020~8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010\u007fR\u0019\u0010\u0083\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008&\u0010\u0082\u0001R\u0019\u0010\u0086\u0001\u001a\u00030\u0084\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u00083\u0010\u0085\u0001R\u0019\u0010\u0089\u0001\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\n\u0010\u0088\u0001R\u0019\u0010\u008a\u0001\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\r\u0010\u0088\u0001R*\u0010\u008e\u0001\u001a\u0014\u0012\u0004\u0012\u00020=0\u008b\u0001j\t\u0012\u0004\u0012\u00020=`\u008c\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0011\u0010\u008d\u0001R\u0018\u0010\u0090\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008-\u0010\u008f\u0001R\u0017\u0010\u0091\u0001\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008!\u0010xR#\u0010\u0095\u0001\u001a\r \u0093\u0001*\u0005\u0018\u00010\u0092\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u00080\u0010\u0094\u0001R\u0018\u0010\u0096\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008,\u0010\u008f\u0001R\u0018\u0010\u0097\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0018\u0010\u008f\u0001R\u0018\u0010\u0098\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008)\u0010\u008f\u0001R\u0019\u0010\u009a\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0099\u0001\u0010\u008f\u0001R\u0017\u0010\u009d\u0001\u001a\u00020F8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009b\u0001\u0010\u009c\u0001R\u0016\u0010\u009e\u0001\u001a\u00020F8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0017\u0010\u009c\u0001R\u0019\u0010\u00a0\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009f\u0001\u0010\u008f\u0001R\u0019\u0010\u00a2\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a1\u0001\u0010\u008f\u0001R\u0016\u0010\u00a4\u0001\u001a\u00020\u00148BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00a3\u0001\u0010f\u00a8\u0006\u00a8\u0001"
    }
    d2 = {
        "Lcom/adguard/android/ui/view/BrowserWebView;",
        "Landroid/webkit/WebView;",
        "Landroidx/core/view/NestedScrollingChild3;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;)V",
        "Le7/E;",
        "m",
        "()V",
        "",
        "n",
        "()Z",
        "Landroid/view/MotionEvent;",
        "ev",
        "o",
        "(Landroid/view/MotionEvent;)V",
        "c",
        "",
        "deltaY",
        "",
        "x",
        "t",
        "(IF)I",
        "deltaX",
        "scrollX",
        "scrollY",
        "scrollRangeX",
        "scrollRangeY",
        "maxOverScrollXValue",
        "maxOverScrollYValue",
        "q",
        "(IIIIIIII)Z",
        "velocityY",
        "i",
        "(I)Z",
        "k",
        "(I)V",
        "participateInNestedScrolling",
        "u",
        "(Z)V",
        "j",
        "s",
        "p",
        "",
        "userAgent",
        "r",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "isDarkTheme",
        "l",
        "Lv2/c$c;",
        "bundle",
        "e",
        "(Lv2/c$c;Z)V",
        "Lkotlin/Function0;",
        "action",
        "fallback",
        "g",
        "(Lt7/a;Lt7/a;)V",
        "Lcom/adguard/android/ui/view/BrowserWebView$b;",
        "listener",
        "d",
        "(Lcom/adguard/android/ui/view/BrowserWebView$b;)V",
        "computeScroll",
        "dxConsumed",
        "dyConsumed",
        "dxUnconsumed",
        "dyUnconsumed",
        "",
        "offsetInWindow",
        "type",
        "consumed",
        "dispatchNestedScroll",
        "(IIII[II[I)V",
        "axes",
        "startNestedScroll",
        "(II)Z",
        "stopNestedScroll",
        "hasNestedScrollingParent",
        "(IIII[II)Z",
        "dx",
        "dy",
        "dispatchNestedPreScroll",
        "(II[I[II)Z",
        "enabled",
        "setNestedScrollingEnabled",
        "isNestedScrollingEnabled",
        "(IIII[I)Z",
        "(II[I[I)Z",
        "velocityX",
        "dispatchNestedFling",
        "(FFZ)Z",
        "dispatchNestedPreFling",
        "(FF)Z",
        "maxOverScrollX",
        "maxOverScrollY",
        "isTouchEvent",
        "overScrollBy",
        "(IIIIIIIIZ)Z",
        "getNestedScrollAxes",
        "()I",
        "onAttachedToWindow",
        "clampedX",
        "clampedY",
        "onOverScrolled",
        "(IIZZ)V",
        "oldl",
        "oldt",
        "onScrollChanged",
        "(IIII)V",
        "event",
        "onTouchEvent",
        "(Landroid/view/MotionEvent;)Z",
        "Landroid/view/ViewStructure;",
        "structure",
        "dispatchProvideStructure",
        "(Landroid/view/ViewStructure;)V",
        "<set-?>",
        "Z",
        "getConfigured",
        "configured",
        "Lv2/d;",
        "Lv2/d;",
        "coordinatorLayoutChildHelper",
        "Lv2/n;",
        "Lv2/n;",
        "internalScrollDetector",
        "Landroidx/core/view/NestedScrollingChildHelper;",
        "Landroidx/core/view/NestedScrollingChildHelper;",
        "mChildHelper",
        "Landroid/widget/OverScroller;",
        "Landroid/widget/OverScroller;",
        "mScroller",
        "Landroid/widget/EdgeEffect;",
        "Landroid/widget/EdgeEffect;",
        "mEdgeGlowTop",
        "mEdgeGlowBottom",
        "Ljava/util/HashSet;",
        "Lkotlin/collections/HashSet;",
        "Ljava/util/HashSet;",
        "scrollChangedListeners",
        "I",
        "mLastMotionY",
        "mIsBeingDragged",
        "Landroid/view/VelocityTracker;",
        "kotlin.jvm.PlatformType",
        "Landroid/view/VelocityTracker;",
        "mVelocityTracker",
        "mTouchSlop",
        "mMinimumVelocity",
        "mMaximumVelocity",
        "v",
        "mActivePointerId",
        "w",
        "[I",
        "mScrollOffset",
        "mScrollConsumed",
        "y",
        "mNestedYOffset",
        "z",
        "mLastScrollerY",
        "getScrollRange",
        "scrollRange",
        "A",
        "a",
        "b",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final A:Lcom/adguard/android/ui/view/BrowserWebView$a;

.field public static final B:LC3/a;

.field public static final C:Ljava/lang/String;


# instance fields
.field public e:Z

.field public final i:Lv2/d;

.field public final j:Lv2/n;

.field public k:Landroidx/core/view/NestedScrollingChildHelper;

.field public l:Landroid/widget/OverScroller;

.field public m:Landroid/widget/EdgeEffect;

.field public n:Landroid/widget/EdgeEffect;

.field public o:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Lcom/adguard/android/ui/view/BrowserWebView$b;",
            ">;"
        }
    .end annotation
.end field

.field public p:I

.field public q:Z

.field public r:Landroid/view/VelocityTracker;

.field public s:I

.field public t:I

.field public u:I

.field public v:I

.field public final w:[I

.field public final x:[I

.field public y:I

.field public z:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/view/BrowserWebView$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/view/BrowserWebView$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/view/BrowserWebView;->A:Lcom/adguard/android/ui/view/BrowserWebView$a;

    .line 8
    .line 9
    new-instance v0, LC3/a;

    .line 10
    .line 11
    sget-object v1, LC3/q;->a:LC3/q;

    .line 12
    .line 13
    const-class v2, Lcom/adguard/android/ui/view/BrowserWebView;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LC3/a;-><init>(LC3/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/adguard/android/ui/view/BrowserWebView;->B:LC3/a;

    .line 27
    .line 28
    const-string v0, "(function() {\n    var hasOnbeforeunload = typeof window.onbeforeunload === \'function\';\n    var hasEventListeners = false;\n    if (window.getEventListeners) {\n        var listeners = window.getEventListeners(window);\n        hasEventListeners = listeners && listeners.beforeunload && listeners.beforeunload.length > 0;\n    }\n    return hasOnbeforeunload || hasEventListeners;\n})();"

    .line 29
    .line 30
    sput-object v0, Lcom/adguard/android/ui/view/BrowserWebView;->C:Ljava/lang/String;

    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, p2}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lv2/d;

    .line 10
    .line 11
    invoke-direct {v0}, Lv2/d;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->i:Lv2/d;

    .line 15
    .line 16
    new-instance v1, Lv2/n;

    .line 17
    .line 18
    invoke-direct {v1}, Lv2/n;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lcom/adguard/android/ui/view/BrowserWebView;->j:Lv2/n;

    .line 22
    .line 23
    new-instance v2, Landroidx/core/view/NestedScrollingChildHelper;

    .line 24
    .line 25
    invoke-direct {v2, p0}, Landroidx/core/view/NestedScrollingChildHelper;-><init>(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    iput-object v2, p0, Lcom/adguard/android/ui/view/BrowserWebView;->k:Landroidx/core/view/NestedScrollingChildHelper;

    .line 29
    .line 30
    new-instance v2, Landroid/widget/OverScroller;

    .line 31
    .line 32
    invoke-direct {v2, p1}, Landroid/widget/OverScroller;-><init>(Landroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    iput-object v2, p0, Lcom/adguard/android/ui/view/BrowserWebView;->l:Landroid/widget/OverScroller;

    .line 36
    .line 37
    invoke-static {p1, p2}, Landroidx/core/widget/EdgeEffectCompat;->create(Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/widget/EdgeEffect;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const-string v3, "create(...)"

    .line 42
    .line 43
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iput-object v2, p0, Lcom/adguard/android/ui/view/BrowserWebView;->m:Landroid/widget/EdgeEffect;

    .line 47
    .line 48
    invoke-static {p1, p2}, Landroidx/core/widget/EdgeEffectCompat;->create(Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/widget/EdgeEffect;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-static {p2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iput-object p2, p0, Lcom/adguard/android/ui/view/BrowserWebView;->n:Landroid/widget/EdgeEffect;

    .line 56
    .line 57
    new-instance p2, Ljava/util/HashSet;

    .line 58
    .line 59
    invoke-direct {p2}, Ljava/util/HashSet;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object p2, p0, Lcom/adguard/android/ui/view/BrowserWebView;->o:Ljava/util/HashSet;

    .line 63
    .line 64
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    iput-object p2, p0, Lcom/adguard/android/ui/view/BrowserWebView;->r:Landroid/view/VelocityTracker;

    .line 69
    .line 70
    const/4 p2, -0x1

    .line 71
    iput p2, p0, Lcom/adguard/android/ui/view/BrowserWebView;->v:I

    .line 72
    .line 73
    const/4 p2, 0x2

    .line 74
    new-array v2, p2, [I

    .line 75
    .line 76
    iput-object v2, p0, Lcom/adguard/android/ui/view/BrowserWebView;->w:[I

    .line 77
    .line 78
    new-array v2, p2, [I

    .line 79
    .line 80
    iput-object v2, p0, Lcom/adguard/android/ui/view/BrowserWebView;->x:[I

    .line 81
    .line 82
    const/4 v2, 0x1

    .line 83
    invoke-virtual {v0, v2}, Lv2/d;->d(Z)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1, v2}, Lv2/n;->e(Z)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, p2}, Landroid/view/View;->setOverScrollMode(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v2}, Landroid/view/View;->setFocusable(Z)V

    .line 93
    .line 94
    .line 95
    const/high16 p2, 0x40000

    .line 96
    .line 97
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v2}, Lcom/adguard/android/ui/view/BrowserWebView;->setNestedScrollingEnabled(Z)V

    .line 101
    .line 102
    .line 103
    const/4 p2, 0x0

    .line 104
    invoke-virtual {p0, p2}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 105
    .line 106
    .line 107
    invoke-static {v2}, Landroid/webkit/WebView;->setWebContentsDebuggingEnabled(Z)V

    .line 108
    .line 109
    .line 110
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 115
    .line 116
    .line 117
    move-result p2

    .line 118
    iput p2, p0, Lcom/adguard/android/ui/view/BrowserWebView;->s:I

    .line 119
    .line 120
    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledMinimumFlingVelocity()I

    .line 121
    .line 122
    .line 123
    move-result p2

    .line 124
    iput p2, p0, Lcom/adguard/android/ui/view/BrowserWebView;->t:I

    .line 125
    .line 126
    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledMaximumFlingVelocity()I

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    iput p1, p0, Lcom/adguard/android/ui/view/BrowserWebView;->u:I

    .line 131
    .line 132
    return-void
.end method

.method public static synthetic a(Lt7/a;Lt7/a;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/view/BrowserWebView;->h(Lt7/a;Lt7/a;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lv2/c$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/adguard/android/ui/view/BrowserWebView;->f(Lv2/c$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final f(Lv2/c$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 0

    .line 1
    const-string p2, "$bundle"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p4, :cond_0

    .line 7
    .line 8
    invoke-static {p4}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const/4 p5, 0x1

    .line 13
    xor-int/2addr p2, p5

    .line 14
    if-ne p2, p5, :cond_0

    .line 15
    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    invoke-static {p3}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    xor-int/2addr p2, p5

    .line 23
    if-ne p2, p5, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Lv2/c$c;->a()Lkotlin/jvm/functions/Function1;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    if-eqz p0, :cond_0

    .line 30
    .line 31
    new-instance p2, Lv2/p$a;

    .line 32
    .line 33
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p3}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p4}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {p2, p1, p3, p4}, Lv2/p$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p0, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Ljava/lang/Boolean;

    .line 50
    .line 51
    :cond_0
    return-void
.end method

.method private final getScrollRange()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->computeVerticalScrollRange()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static final h(Lt7/a;Lt7/a;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "$action"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$fallback"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "true"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    invoke-interface {p0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-interface {p1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method private final k(I)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->l:Landroid/widget/OverScroller;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v9, 0x0

    .line 12
    const/4 v10, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v6, 0x0

    .line 16
    const/high16 v7, -0x80000000

    .line 17
    .line 18
    const v8, 0x7fffffff

    .line 19
    .line 20
    .line 21
    move v4, p1

    .line 22
    invoke-virtual/range {v0 .. v10}, Landroid/widget/OverScroller;->fling(IIIIIIIIII)V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/view/BrowserWebView;->u(Z)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->l:Landroid/widget/OverScroller;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/OverScroller;->abortAnimation()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/view/BrowserWebView;->stopNestedScroll(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public computeScroll()V
    .locals 14

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/BrowserWebView;->n()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0}, Landroid/webkit/WebView;->computeScroll()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->l:Landroid/widget/OverScroller;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/widget/OverScroller;->isFinished()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->l:Landroid/widget/OverScroller;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/widget/OverScroller;->computeScrollOffset()Z

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->l:Landroid/widget/OverScroller;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/widget/OverScroller;->getCurrY()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget v1, p0, Lcom/adguard/android/ui/view/BrowserWebView;->z:I

    .line 32
    .line 33
    sub-int v6, v0, v1

    .line 34
    .line 35
    iput v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->z:I

    .line 36
    .line 37
    iget-object v3, p0, Lcom/adguard/android/ui/view/BrowserWebView;->x:[I

    .line 38
    .line 39
    const/4 v9, 0x1

    .line 40
    const/4 v10, 0x0

    .line 41
    aput v10, v3, v9

    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    const/4 v5, 0x1

    .line 45
    const/4 v1, 0x0

    .line 46
    move-object v0, p0

    .line 47
    move v2, v6

    .line 48
    invoke-virtual/range {v0 .. v5}, Lcom/adguard/android/ui/view/BrowserWebView;->dispatchNestedPreScroll(II[I[II)Z

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->x:[I

    .line 52
    .line 53
    aget v0, v0, v9

    .line 54
    .line 55
    sub-int v11, v6, v0

    .line 56
    .line 57
    invoke-direct {p0}, Lcom/adguard/android/ui/view/BrowserWebView;->getScrollRange()I

    .line 58
    .line 59
    .line 60
    move-result v12

    .line 61
    if-eqz v11, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 64
    .line 65
    .line 66
    move-result v13

    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    const/4 v7, 0x0

    .line 72
    const/4 v8, 0x0

    .line 73
    const/4 v1, 0x0

    .line 74
    const/4 v5, 0x0

    .line 75
    move-object v0, p0

    .line 76
    move v2, v11

    .line 77
    move v4, v13

    .line 78
    move v6, v12

    .line 79
    invoke-virtual/range {v0 .. v8}, Lcom/adguard/android/ui/view/BrowserWebView;->q(IIIIIIII)Z

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    sub-int v2, v0, v13

    .line 87
    .line 88
    sub-int/2addr v11, v2

    .line 89
    iget-object v7, p0, Lcom/adguard/android/ui/view/BrowserWebView;->x:[I

    .line 90
    .line 91
    aput v10, v7, v9

    .line 92
    .line 93
    iget-object v5, p0, Lcom/adguard/android/ui/view/BrowserWebView;->w:[I

    .line 94
    .line 95
    const/4 v6, 0x1

    .line 96
    const/4 v3, 0x0

    .line 97
    move-object v0, p0

    .line 98
    move v4, v11

    .line 99
    invoke-virtual/range {v0 .. v7}, Lcom/adguard/android/ui/view/BrowserWebView;->dispatchNestedScroll(IIII[II[I)V

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->x:[I

    .line 103
    .line 104
    aget v0, v0, v9

    .line 105
    .line 106
    sub-int/2addr v11, v0

    .line 107
    :cond_2
    if-eqz v11, :cond_6

    .line 108
    .line 109
    invoke-virtual {p0}, Landroid/view/View;->getOverScrollMode()I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-eqz v0, :cond_3

    .line 114
    .line 115
    if-ne v0, v9, :cond_5

    .line 116
    .line 117
    if-lez v12, :cond_5

    .line 118
    .line 119
    :cond_3
    if-gez v11, :cond_4

    .line 120
    .line 121
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->m:Landroid/widget/EdgeEffect;

    .line 122
    .line 123
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_5

    .line 128
    .line 129
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->m:Landroid/widget/EdgeEffect;

    .line 130
    .line 131
    iget-object v1, p0, Lcom/adguard/android/ui/view/BrowserWebView;->l:Landroid/widget/OverScroller;

    .line 132
    .line 133
    invoke-virtual {v1}, Landroid/widget/OverScroller;->getCurrVelocity()F

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    float-to-int v1, v1

    .line 138
    invoke-virtual {v0, v1}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_4
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->n:Landroid/widget/EdgeEffect;

    .line 143
    .line 144
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-eqz v0, :cond_5

    .line 149
    .line 150
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->n:Landroid/widget/EdgeEffect;

    .line 151
    .line 152
    iget-object v1, p0, Lcom/adguard/android/ui/view/BrowserWebView;->l:Landroid/widget/OverScroller;

    .line 153
    .line 154
    invoke-virtual {v1}, Landroid/widget/OverScroller;->getCurrVelocity()F

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    float-to-int v1, v1

    .line 159
    invoke-virtual {v0, v1}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    .line 160
    .line 161
    .line 162
    :cond_5
    :goto_0
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/BrowserWebView;->c()V

    .line 163
    .line 164
    .line 165
    :cond_6
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->l:Landroid/widget/OverScroller;

    .line 166
    .line 167
    invoke-virtual {v0}, Landroid/widget/OverScroller;->isFinished()Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-nez v0, :cond_7

    .line 172
    .line 173
    invoke-static {p0}, Landroidx/core/view/ViewCompat;->postInvalidateOnAnimation(Landroid/view/View;)V

    .line 174
    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_7
    invoke-virtual {p0, v9}, Lcom/adguard/android/ui/view/BrowserWebView;->stopNestedScroll(I)V

    .line 178
    .line 179
    .line 180
    :goto_1
    return-void
.end method

.method public final d(Lcom/adguard/android/ui/view/BrowserWebView$b;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->o:Ljava/util/HashSet;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public dispatchNestedFling(FFZ)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->k:Landroidx/core/view/NestedScrollingChildHelper;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/core/view/NestedScrollingChildHelper;->dispatchNestedFling(FFZ)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public dispatchNestedPreFling(FF)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->k:Landroidx/core/view/NestedScrollingChildHelper;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/core/view/NestedScrollingChildHelper;->dispatchNestedPreFling(FF)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public dispatchNestedPreScroll(II[I[I)Z
    .locals 6

    const/4 v5, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 2
    invoke-virtual/range {v0 .. v5}, Lcom/adguard/android/ui/view/BrowserWebView;->dispatchNestedPreScroll(II[I[II)Z

    move-result p1

    return p1
.end method

.method public dispatchNestedPreScroll(II[I[II)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->k:Landroidx/core/view/NestedScrollingChildHelper;

    move v1, p1

    move v2, p2

    move-object v3, p3

    move-object v4, p4

    move v5, p5

    invoke-virtual/range {v0 .. v5}, Landroidx/core/view/NestedScrollingChildHelper;->dispatchNestedPreScroll(II[I[II)Z

    move-result p1

    return p1
.end method

.method public dispatchNestedScroll(IIII[II[I)V
    .locals 9

    const-string v0, "consumed"

    move-object/from16 v8, p7

    invoke-static {v8, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, p0

    .line 1
    iget-object v1, v0, Lcom/adguard/android/ui/view/BrowserWebView;->k:Landroidx/core/view/NestedScrollingChildHelper;

    move v2, p1

    move v3, p2

    move v4, p3

    move v5, p4

    move-object v6, p5

    move v7, p6

    invoke-virtual/range {v1 .. v8}, Landroidx/core/view/NestedScrollingChildHelper;->dispatchNestedScroll(IIII[II[I)V

    return-void
.end method

.method public dispatchNestedScroll(IIII[I)Z
    .locals 6

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->k:Landroidx/core/view/NestedScrollingChildHelper;

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move-object v5, p5

    invoke-virtual/range {v0 .. v5}, Landroidx/core/view/NestedScrollingChildHelper;->dispatchNestedScroll(IIII[I)Z

    move-result p1

    return p1
.end method

.method public dispatchNestedScroll(IIII[II)Z
    .locals 7

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->k:Landroidx/core/view/NestedScrollingChildHelper;

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move-object v5, p5

    move v6, p6

    invoke-virtual/range {v0 .. v6}, Landroidx/core/view/NestedScrollingChildHelper;->dispatchNestedScroll(IIII[II)Z

    move-result p1

    return p1
.end method

.method public dispatchProvideStructure(Landroid/view/ViewStructure;)V
    .locals 2

    .line 1
    sget-object v0, Lk3/a;->a:Lk3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lk3/a;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    :try_start_0
    invoke-super {p0, p1}, Landroid/view/View;->dispatchProvideStructure(Landroid/view/ViewStructure;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catch_0
    move-exception p1

    .line 14
    sget-object v0, Lcom/adguard/android/ui/view/BrowserWebView;->B:LC3/a;

    .line 15
    .line 16
    const-string v1, "Caught error on Android 9 in dispatchProvideStructure"

    .line 17
    .line 18
    invoke-virtual {v0, v1, p1}, LC3/a;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->dispatchProvideStructure(Landroid/view/ViewStructure;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void
.end method

.method public final e(Lv2/c$c;Z)V
    .locals 3

    .line 1
    const-string v0, "bundle"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->e:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1}, Lv2/c$c;->b()Ls1/a;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Ls1/a;->a()Ls1/b;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Ls1/b;->c()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p1}, Lv2/c$c;->b()Ls1/a;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Ls1/a;->a()Ls1/b;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Ls1/b;->a()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p1}, Lv2/c$c;->b()Ls1/a;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Ls1/a;->a()Ls1/b;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v1}, Ls1/b;->e()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setMediaPlaybackRequiresUserGesture(Z)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {p1}, Lv2/c$c;->b()Ls1/a;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1}, Ls1/a;->a()Ls1/b;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v1}, Ls1/b;->d()Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setLoadWithOverviewMode(Z)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {p1}, Lv2/c$c;->b()Ls1/a;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v1}, Ls1/a;->a()Ls1/b;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v1}, Ls1/b;->b()Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setJavaScriptCanOpenWindowsAutomatically(Z)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {p1}, Lv2/c$c;->b()Ls1/a;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {v1}, Ls1/a;->a()Ls1/b;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {v1}, Ls1/b;->f()Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setSupportZoom(Z)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {p1}, Lv2/c$c;->b()Ls1/a;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v1}, Ls1/a;->a()Ls1/b;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-virtual {v1}, Ls1/b;->f()Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setBuiltInZoomControls(Z)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    const/4 v1, 0x0

    .line 149
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setDisplayZoomControls(Z)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {p0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-virtual {v1}, Landroid/webkit/WebSettings;->getUserAgentString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    const-string v2, "getUserAgentString(...)"

    .line 165
    .line 166
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0, v1}, Lcom/adguard/android/ui/view/BrowserWebView;->r(Ljava/lang/String;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setUserAgentString(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/view/BrowserWebView;->l(Z)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p1}, Lv2/c$c;->e()Lv2/g;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    invoke-virtual {p2, p0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->prepareWebView(Landroid/webkit/WebView;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0, p2}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p1}, Lv2/c$c;->d()Lv2/e;

    .line 190
    .line 191
    .line 192
    move-result-object p2

    .line 193
    invoke-virtual {p0, p2}, Landroid/webkit/WebView;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V

    .line 194
    .line 195
    .line 196
    new-instance p2, LF2/d;

    .line 197
    .line 198
    invoke-direct {p2, p1}, LF2/d;-><init>(Lv2/c$c;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0, p2}, Landroid/webkit/WebView;->setDownloadListener(Landroid/webkit/DownloadListener;)V

    .line 202
    .line 203
    .line 204
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    const/4 p2, 0x1

    .line 209
    invoke-virtual {p1, p2}, Landroid/webkit/CookieManager;->setAcceptCookie(Z)V

    .line 210
    .line 211
    .line 212
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    invoke-virtual {p1, p0, p2}, Landroid/webkit/CookieManager;->setAcceptThirdPartyCookies(Landroid/webkit/WebView;Z)V

    .line 217
    .line 218
    .line 219
    iput-boolean p2, p0, Lcom/adguard/android/ui/view/BrowserWebView;->e:Z

    .line 220
    .line 221
    return-void
.end method

.method public final g(Lt7/a;Lt7/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "action"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fallback"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/adguard/android/ui/view/BrowserWebView;->C:Ljava/lang/String;

    .line 12
    .line 13
    new-instance v1, LF2/c;

    .line 14
    .line 15
    invoke-direct {v1, p1, p2}, LF2/c;-><init>(Lt7/a;Lt7/a;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0, v1}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final getConfigured()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public getNestedScrollAxes()I
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    return v0
.end method

.method public hasNestedScrollingParent()Z
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/view/BrowserWebView;->hasNestedScrollingParent(I)Z

    move-result v0

    return v0
.end method

.method public hasNestedScrollingParent(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->k:Landroidx/core/view/NestedScrollingChildHelper;

    invoke-virtual {v0, p1}, Landroidx/core/view/NestedScrollingChildHelper;->hasNestedScrollingParent(I)Z

    move-result p1

    return p1
.end method

.method public final i(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->m:Landroid/widget/EdgeEffect;

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/core/widget/EdgeEffectCompat;->getDistance(Landroid/widget/EdgeEffect;)F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    cmpg-float v0, v0, v1

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->n:Landroid/widget/EdgeEffect;

    .line 13
    .line 14
    invoke-static {v0}, Landroidx/core/widget/EdgeEffectCompat;->getDistance(Landroid/widget/EdgeEffect;)F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    cmpg-float v0, v0, v1

    .line 19
    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->n:Landroid/widget/EdgeEffect;

    .line 25
    .line 26
    neg-int p1, p1

    .line 27
    invoke-virtual {v0, p1}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->m:Landroid/widget/EdgeEffect;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    .line 34
    .line 35
    .line 36
    :goto_0
    const/4 p1, 0x1

    .line 37
    :goto_1
    return p1
.end method

.method public isNestedScrollingEnabled()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->k:Landroidx/core/view/NestedScrollingChildHelper;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/core/view/NestedScrollingChildHelper;->isNestedScrollingEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final j()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->q:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/BrowserWebView;->s()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/view/BrowserWebView;->stopNestedScroll(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->m:Landroid/widget/EdgeEffect;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->n:Landroid/widget/EdgeEffect;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final l(Z)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    sget-object p1, Lk3/a;->a:Lk3/a;

    .line 5
    .line 6
    invoke-virtual {p1}, Lk3/a;->i()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    sget-object p1, Lcom/adguard/android/ui/view/BrowserWebView;->B:LC3/a;

    .line 13
    .line 14
    const-string v0, "API < 33, skipping dark mode configuration"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, LC3/a;->debug(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    :try_start_0
    invoke-virtual {p0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const/4 v0, 0x1

    .line 25
    invoke-static {p1, v0}, LF2/a;->a(Landroid/webkit/WebSettings;Z)V

    .line 26
    .line 27
    .line 28
    sget-object p1, Lcom/adguard/android/ui/view/BrowserWebView;->B:LC3/a;

    .line 29
    .line 30
    const-string v0, "Algorithmic darkening enabled"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, LC3/a;->debug(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception p1

    .line 37
    sget-object v0, Lcom/adguard/android/ui/view/BrowserWebView;->B:LC3/a;

    .line 38
    .line 39
    const-string v1, "Failed to configure dark mode for WebView"

    .line 40
    .line 41
    invoke-virtual {v0, v1, p1}, LC3/a;->m(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    :goto_0
    return-void
.end method

.method public final m()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->r:Landroid/view/VelocityTracker;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->r:Landroid/view/VelocityTracker;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final n()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->computeHorizontalScrollRange()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->computeHorizontalScrollExtent()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-le v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public final o(Landroid/view/MotionEvent;)V
    .locals 22

    .line 1
    move-object/from16 v9, p0

    .line 2
    .line 3
    move-object/from16 v10, p1

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/view/BrowserWebView;->m()V

    .line 6
    .line 7
    .line 8
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v11, 0x0

    .line 13
    const/4 v12, 0x1

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    iput v11, v9, Lcom/adguard/android/ui/view/BrowserWebView;->y:I

    .line 17
    .line 18
    iget-object v1, v9, Lcom/adguard/android/ui/view/BrowserWebView;->w:[I

    .line 19
    .line 20
    aput v11, v1, v12

    .line 21
    .line 22
    :cond_0
    invoke-static/range {p1 .. p1}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 23
    .line 24
    .line 25
    move-result-object v13

    .line 26
    iget v1, v9, Lcom/adguard/android/ui/view/BrowserWebView;->y:I

    .line 27
    .line 28
    int-to-float v1, v1

    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-virtual {v13, v2, v1}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 31
    .line 32
    .line 33
    const/4 v1, 0x2

    .line 34
    if-eqz v0, :cond_16

    .line 35
    .line 36
    const/4 v3, -0x1

    .line 37
    if-eq v0, v12, :cond_13

    .line 38
    .line 39
    if-eq v0, v1, :cond_6

    .line 40
    .line 41
    const/4 v1, 0x3

    .line 42
    if-eq v0, v1, :cond_4

    .line 43
    .line 44
    const/4 v1, 0x5

    .line 45
    if-eq v0, v1, :cond_3

    .line 46
    .line 47
    const/4 v1, 0x6

    .line 48
    if-eq v0, v1, :cond_1

    .line 49
    .line 50
    goto/16 :goto_7

    .line 51
    .line 52
    :cond_1
    invoke-virtual/range {p0 .. p1}, Lcom/adguard/android/ui/view/BrowserWebView;->p(Landroid/view/MotionEvent;)V

    .line 53
    .line 54
    .line 55
    iget v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->v:I

    .line 56
    .line 57
    invoke-virtual {v10, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-ne v0, v3, :cond_2

    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    iget v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->v:I

    .line 65
    .line 66
    invoke-virtual {v10, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    invoke-virtual {v10, v0}, Landroid/view/MotionEvent;->getY(I)F

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    float-to-int v0, v0

    .line 75
    iput v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->p:I

    .line 76
    .line 77
    goto/16 :goto_7

    .line 78
    .line 79
    :cond_3
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    invoke-virtual {v10, v0}, Landroid/view/MotionEvent;->getY(I)F

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    float-to-int v1, v1

    .line 88
    iput v1, v9, Lcom/adguard/android/ui/view/BrowserWebView;->p:I

    .line 89
    .line 90
    invoke-virtual {v10, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    iput v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->v:I

    .line 95
    .line 96
    goto/16 :goto_7

    .line 97
    .line 98
    :cond_4
    iget-boolean v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->q:Z

    .line 99
    .line 100
    if-eqz v0, :cond_5

    .line 101
    .line 102
    iget-object v14, v9, Lcom/adguard/android/ui/view/BrowserWebView;->l:Landroid/widget/OverScroller;

    .line 103
    .line 104
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getScrollX()I

    .line 105
    .line 106
    .line 107
    move-result v15

    .line 108
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getScrollY()I

    .line 109
    .line 110
    .line 111
    move-result v16

    .line 112
    const/16 v19, 0x0

    .line 113
    .line 114
    invoke-direct/range {p0 .. p0}, Lcom/adguard/android/ui/view/BrowserWebView;->getScrollRange()I

    .line 115
    .line 116
    .line 117
    move-result v20

    .line 118
    const/16 v17, 0x0

    .line 119
    .line 120
    const/16 v18, 0x0

    .line 121
    .line 122
    invoke-virtual/range {v14 .. v20}, Landroid/widget/OverScroller;->springBack(IIIIII)Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_5

    .line 127
    .line 128
    invoke-static/range {p0 .. p0}, Landroidx/core/view/ViewCompat;->postInvalidateOnAnimation(Landroid/view/View;)V

    .line 129
    .line 130
    .line 131
    :cond_5
    iput v3, v9, Lcom/adguard/android/ui/view/BrowserWebView;->v:I

    .line 132
    .line 133
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/view/BrowserWebView;->j()V

    .line 134
    .line 135
    .line 136
    goto/16 :goto_7

    .line 137
    .line 138
    :cond_6
    iget v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->v:I

    .line 139
    .line 140
    invoke-virtual {v10, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 141
    .line 142
    .line 143
    move-result v14

    .line 144
    if-ne v14, v3, :cond_7

    .line 145
    .line 146
    return-void

    .line 147
    :cond_7
    invoke-virtual {v10, v14}, Landroid/view/MotionEvent;->getY(I)F

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    float-to-int v6, v0

    .line 152
    iget v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->p:I

    .line 153
    .line 154
    sub-int/2addr v0, v6

    .line 155
    invoke-virtual {v10, v14}, Landroid/view/MotionEvent;->getX(I)F

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    invoke-virtual {v9, v0, v1}, Lcom/adguard/android/ui/view/BrowserWebView;->t(IF)I

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    sub-int/2addr v0, v1

    .line 164
    iget-boolean v1, v9, Lcom/adguard/android/ui/view/BrowserWebView;->q:Z

    .line 165
    .line 166
    if-nez v1, :cond_9

    .line 167
    .line 168
    int-to-double v1, v0

    .line 169
    invoke-static {v1, v2}, Ljava/lang/Math;->abs(D)D

    .line 170
    .line 171
    .line 172
    move-result-wide v1

    .line 173
    iget v3, v9, Lcom/adguard/android/ui/view/BrowserWebView;->s:I

    .line 174
    .line 175
    int-to-double v3, v3

    .line 176
    cmpl-double v1, v1, v3

    .line 177
    .line 178
    if-lez v1, :cond_9

    .line 179
    .line 180
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    if-eqz v1, :cond_8

    .line 185
    .line 186
    invoke-interface {v1, v12}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 187
    .line 188
    .line 189
    :cond_8
    iput-boolean v12, v9, Lcom/adguard/android/ui/view/BrowserWebView;->q:Z

    .line 190
    .line 191
    if-lez v0, :cond_a

    .line 192
    .line 193
    iget v1, v9, Lcom/adguard/android/ui/view/BrowserWebView;->s:I

    .line 194
    .line 195
    sub-int/2addr v0, v1

    .line 196
    :cond_9
    :goto_0
    move v7, v0

    .line 197
    goto :goto_1

    .line 198
    :cond_a
    iget v1, v9, Lcom/adguard/android/ui/view/BrowserWebView;->s:I

    .line 199
    .line 200
    add-int/2addr v0, v1

    .line 201
    goto :goto_0

    .line 202
    :goto_1
    iget-boolean v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->q:Z

    .line 203
    .line 204
    if-eqz v0, :cond_19

    .line 205
    .line 206
    iget-object v3, v9, Lcom/adguard/android/ui/view/BrowserWebView;->x:[I

    .line 207
    .line 208
    iget-object v4, v9, Lcom/adguard/android/ui/view/BrowserWebView;->w:[I

    .line 209
    .line 210
    const/4 v5, 0x0

    .line 211
    const/4 v1, 0x0

    .line 212
    move-object/from16 v0, p0

    .line 213
    .line 214
    move v2, v7

    .line 215
    invoke-virtual/range {v0 .. v5}, Lcom/adguard/android/ui/view/BrowserWebView;->dispatchNestedPreScroll(II[I[II)Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    if-eqz v0, :cond_b

    .line 220
    .line 221
    iget-object v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->x:[I

    .line 222
    .line 223
    aget v0, v0, v12

    .line 224
    .line 225
    sub-int/2addr v7, v0

    .line 226
    iget v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->y:I

    .line 227
    .line 228
    iget-object v1, v9, Lcom/adguard/android/ui/view/BrowserWebView;->w:[I

    .line 229
    .line 230
    aget v1, v1, v12

    .line 231
    .line 232
    add-int/2addr v0, v1

    .line 233
    iput v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->y:I

    .line 234
    .line 235
    :cond_b
    move v15, v7

    .line 236
    iget-object v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->w:[I

    .line 237
    .line 238
    aget v0, v0, v12

    .line 239
    .line 240
    sub-int/2addr v6, v0

    .line 241
    iput v6, v9, Lcom/adguard/android/ui/view/BrowserWebView;->p:I

    .line 242
    .line 243
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getScrollY()I

    .line 244
    .line 245
    .line 246
    move-result v16

    .line 247
    invoke-direct/range {p0 .. p0}, Lcom/adguard/android/ui/view/BrowserWebView;->getScrollRange()I

    .line 248
    .line 249
    .line 250
    move-result v8

    .line 251
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getOverScrollMode()I

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    if-eqz v0, :cond_d

    .line 256
    .line 257
    if-ne v0, v12, :cond_c

    .line 258
    .line 259
    if-lez v8, :cond_c

    .line 260
    .line 261
    goto :goto_2

    .line 262
    :cond_c
    move/from16 v17, v11

    .line 263
    .line 264
    goto :goto_3

    .line 265
    :cond_d
    :goto_2
    move/from16 v17, v12

    .line 266
    .line 267
    :goto_3
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getScrollY()I

    .line 268
    .line 269
    .line 270
    move-result v4

    .line 271
    const/4 v7, 0x0

    .line 272
    const/16 v18, 0x0

    .line 273
    .line 274
    const/4 v1, 0x0

    .line 275
    const/4 v3, 0x0

    .line 276
    const/4 v5, 0x0

    .line 277
    move-object/from16 v0, p0

    .line 278
    .line 279
    move v2, v15

    .line 280
    move v6, v8

    .line 281
    move/from16 v21, v8

    .line 282
    .line 283
    move/from16 v8, v18

    .line 284
    .line 285
    invoke-virtual/range {v0 .. v8}, Lcom/adguard/android/ui/view/BrowserWebView;->q(IIIIIIII)Z

    .line 286
    .line 287
    .line 288
    move-result v0

    .line 289
    if-eqz v0, :cond_e

    .line 290
    .line 291
    invoke-virtual {v9, v11}, Lcom/adguard/android/ui/view/BrowserWebView;->hasNestedScrollingParent(I)Z

    .line 292
    .line 293
    .line 294
    move-result v0

    .line 295
    if-nez v0, :cond_e

    .line 296
    .line 297
    move v8, v12

    .line 298
    goto :goto_4

    .line 299
    :cond_e
    move v8, v11

    .line 300
    :goto_4
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getScrollY()I

    .line 301
    .line 302
    .line 303
    move-result v0

    .line 304
    sub-int v2, v0, v16

    .line 305
    .line 306
    sub-int v4, v15, v2

    .line 307
    .line 308
    iget-object v7, v9, Lcom/adguard/android/ui/view/BrowserWebView;->x:[I

    .line 309
    .line 310
    aput v11, v7, v12

    .line 311
    .line 312
    iget-object v5, v9, Lcom/adguard/android/ui/view/BrowserWebView;->w:[I

    .line 313
    .line 314
    const/4 v6, 0x0

    .line 315
    const/4 v1, 0x0

    .line 316
    const/4 v3, 0x0

    .line 317
    move-object/from16 v0, p0

    .line 318
    .line 319
    invoke-virtual/range {v0 .. v7}, Lcom/adguard/android/ui/view/BrowserWebView;->dispatchNestedScroll(IIII[II[I)V

    .line 320
    .line 321
    .line 322
    iget v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->p:I

    .line 323
    .line 324
    iget-object v1, v9, Lcom/adguard/android/ui/view/BrowserWebView;->w:[I

    .line 325
    .line 326
    aget v1, v1, v12

    .line 327
    .line 328
    sub-int/2addr v0, v1

    .line 329
    iput v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->p:I

    .line 330
    .line 331
    iget v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->y:I

    .line 332
    .line 333
    add-int/2addr v0, v1

    .line 334
    iput v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->y:I

    .line 335
    .line 336
    if-eqz v17, :cond_12

    .line 337
    .line 338
    iget-object v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->x:[I

    .line 339
    .line 340
    aget v0, v0, v12

    .line 341
    .line 342
    sub-int/2addr v15, v0

    .line 343
    add-int v0, v16, v15

    .line 344
    .line 345
    if-gez v0, :cond_f

    .line 346
    .line 347
    iget-object v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->m:Landroid/widget/EdgeEffect;

    .line 348
    .line 349
    int-to-float v1, v15

    .line 350
    neg-float v1, v1

    .line 351
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getHeight()I

    .line 352
    .line 353
    .line 354
    move-result v2

    .line 355
    int-to-float v2, v2

    .line 356
    div-float/2addr v1, v2

    .line 357
    invoke-virtual {v10, v14}, Landroid/view/MotionEvent;->getX(I)F

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    .line 362
    .line 363
    .line 364
    move-result v3

    .line 365
    int-to-float v3, v3

    .line 366
    div-float/2addr v2, v3

    .line 367
    invoke-static {v0, v1, v2}, Landroidx/core/widget/EdgeEffectCompat;->onPullDistance(Landroid/widget/EdgeEffect;FF)F

    .line 368
    .line 369
    .line 370
    iget-object v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->n:Landroid/widget/EdgeEffect;

    .line 371
    .line 372
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 373
    .line 374
    .line 375
    move-result v0

    .line 376
    if-nez v0, :cond_10

    .line 377
    .line 378
    iget-object v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->n:Landroid/widget/EdgeEffect;

    .line 379
    .line 380
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 381
    .line 382
    .line 383
    goto :goto_5

    .line 384
    :cond_f
    move/from16 v1, v21

    .line 385
    .line 386
    if-le v0, v1, :cond_10

    .line 387
    .line 388
    iget-object v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->n:Landroid/widget/EdgeEffect;

    .line 389
    .line 390
    int-to-float v1, v15

    .line 391
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getHeight()I

    .line 392
    .line 393
    .line 394
    move-result v2

    .line 395
    int-to-float v2, v2

    .line 396
    div-float/2addr v1, v2

    .line 397
    invoke-virtual {v10, v14}, Landroid/view/MotionEvent;->getX(I)F

    .line 398
    .line 399
    .line 400
    move-result v2

    .line 401
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    .line 402
    .line 403
    .line 404
    move-result v3

    .line 405
    int-to-float v3, v3

    .line 406
    div-float/2addr v2, v3

    .line 407
    const/high16 v3, 0x3f800000    # 1.0f

    .line 408
    .line 409
    sub-float/2addr v3, v2

    .line 410
    invoke-static {v0, v1, v3}, Landroidx/core/widget/EdgeEffectCompat;->onPullDistance(Landroid/widget/EdgeEffect;FF)F

    .line 411
    .line 412
    .line 413
    iget-object v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->m:Landroid/widget/EdgeEffect;

    .line 414
    .line 415
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 416
    .line 417
    .line 418
    move-result v0

    .line 419
    if-nez v0, :cond_10

    .line 420
    .line 421
    iget-object v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->m:Landroid/widget/EdgeEffect;

    .line 422
    .line 423
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 424
    .line 425
    .line 426
    :cond_10
    :goto_5
    iget-object v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->m:Landroid/widget/EdgeEffect;

    .line 427
    .line 428
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 429
    .line 430
    .line 431
    move-result v0

    .line 432
    if-eqz v0, :cond_11

    .line 433
    .line 434
    iget-object v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->n:Landroid/widget/EdgeEffect;

    .line 435
    .line 436
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 437
    .line 438
    .line 439
    move-result v0

    .line 440
    if-nez v0, :cond_12

    .line 441
    .line 442
    :cond_11
    invoke-static/range {p0 .. p0}, Landroidx/core/view/ViewCompat;->postInvalidateOnAnimation(Landroid/view/View;)V

    .line 443
    .line 444
    .line 445
    goto/16 :goto_7

    .line 446
    .line 447
    :cond_12
    if-eqz v8, :cond_19

    .line 448
    .line 449
    iget-object v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->r:Landroid/view/VelocityTracker;

    .line 450
    .line 451
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->clear()V

    .line 452
    .line 453
    .line 454
    goto/16 :goto_7

    .line 455
    .line 456
    :cond_13
    iget-object v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->r:Landroid/view/VelocityTracker;

    .line 457
    .line 458
    iget v1, v9, Lcom/adguard/android/ui/view/BrowserWebView;->u:I

    .line 459
    .line 460
    int-to-float v1, v1

    .line 461
    const/16 v4, 0x3e8

    .line 462
    .line 463
    invoke-virtual {v0, v4, v1}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    .line 464
    .line 465
    .line 466
    iget v1, v9, Lcom/adguard/android/ui/view/BrowserWebView;->v:I

    .line 467
    .line 468
    invoke-virtual {v0, v1}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    .line 469
    .line 470
    .line 471
    move-result v0

    .line 472
    float-to-int v0, v0

    .line 473
    int-to-double v4, v0

    .line 474
    invoke-static {v4, v5}, Ljava/lang/Math;->abs(D)D

    .line 475
    .line 476
    .line 477
    move-result-wide v4

    .line 478
    iget v1, v9, Lcom/adguard/android/ui/view/BrowserWebView;->t:I

    .line 479
    .line 480
    int-to-double v6, v1

    .line 481
    cmpl-double v1, v4, v6

    .line 482
    .line 483
    if-ltz v1, :cond_14

    .line 484
    .line 485
    invoke-virtual {v9, v0}, Lcom/adguard/android/ui/view/BrowserWebView;->i(I)Z

    .line 486
    .line 487
    .line 488
    move-result v1

    .line 489
    if-nez v1, :cond_15

    .line 490
    .line 491
    int-to-float v1, v0

    .line 492
    neg-float v1, v1

    .line 493
    invoke-virtual {v9, v2, v1}, Lcom/adguard/android/ui/view/BrowserWebView;->dispatchNestedPreFling(FF)Z

    .line 494
    .line 495
    .line 496
    move-result v4

    .line 497
    if-nez v4, :cond_15

    .line 498
    .line 499
    invoke-virtual {v9, v2, v1, v12}, Lcom/adguard/android/ui/view/BrowserWebView;->dispatchNestedFling(FFZ)Z

    .line 500
    .line 501
    .line 502
    neg-int v0, v0

    .line 503
    invoke-direct {v9, v0}, Lcom/adguard/android/ui/view/BrowserWebView;->k(I)V

    .line 504
    .line 505
    .line 506
    goto :goto_6

    .line 507
    :cond_14
    iget-object v14, v9, Lcom/adguard/android/ui/view/BrowserWebView;->l:Landroid/widget/OverScroller;

    .line 508
    .line 509
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getScrollX()I

    .line 510
    .line 511
    .line 512
    move-result v15

    .line 513
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getScrollY()I

    .line 514
    .line 515
    .line 516
    move-result v16

    .line 517
    const/16 v19, 0x0

    .line 518
    .line 519
    invoke-direct/range {p0 .. p0}, Lcom/adguard/android/ui/view/BrowserWebView;->getScrollRange()I

    .line 520
    .line 521
    .line 522
    move-result v20

    .line 523
    const/16 v17, 0x0

    .line 524
    .line 525
    const/16 v18, 0x0

    .line 526
    .line 527
    invoke-virtual/range {v14 .. v20}, Landroid/widget/OverScroller;->springBack(IIIIII)Z

    .line 528
    .line 529
    .line 530
    move-result v0

    .line 531
    if-eqz v0, :cond_15

    .line 532
    .line 533
    invoke-static/range {p0 .. p0}, Landroidx/core/view/ViewCompat;->postInvalidateOnAnimation(Landroid/view/View;)V

    .line 534
    .line 535
    .line 536
    :cond_15
    :goto_6
    iput v3, v9, Lcom/adguard/android/ui/view/BrowserWebView;->v:I

    .line 537
    .line 538
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/view/BrowserWebView;->j()V

    .line 539
    .line 540
    .line 541
    goto :goto_7

    .line 542
    :cond_16
    iget-boolean v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->q:Z

    .line 543
    .line 544
    if-eqz v0, :cond_17

    .line 545
    .line 546
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 547
    .line 548
    .line 549
    move-result-object v0

    .line 550
    if-eqz v0, :cond_17

    .line 551
    .line 552
    invoke-interface {v0, v12}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 553
    .line 554
    .line 555
    :cond_17
    iget-object v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->l:Landroid/widget/OverScroller;

    .line 556
    .line 557
    invoke-virtual {v0}, Landroid/widget/OverScroller;->isFinished()Z

    .line 558
    .line 559
    .line 560
    move-result v0

    .line 561
    if-nez v0, :cond_18

    .line 562
    .line 563
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/view/BrowserWebView;->c()V

    .line 564
    .line 565
    .line 566
    :cond_18
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 567
    .line 568
    .line 569
    move-result v0

    .line 570
    float-to-int v0, v0

    .line 571
    iput v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->p:I

    .line 572
    .line 573
    invoke-virtual {v10, v11}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 574
    .line 575
    .line 576
    move-result v0

    .line 577
    iput v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->v:I

    .line 578
    .line 579
    invoke-virtual {v9, v1, v11}, Lcom/adguard/android/ui/view/BrowserWebView;->startNestedScroll(II)Z

    .line 580
    .line 581
    .line 582
    :cond_19
    :goto_7
    iget-object v0, v9, Lcom/adguard/android/ui/view/BrowserWebView;->r:Landroid/view/VelocityTracker;

    .line 583
    .line 584
    if-eqz v0, :cond_1a

    .line 585
    .line 586
    invoke-virtual {v0, v13}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 587
    .line 588
    .line 589
    :cond_1a
    invoke-virtual {v13}, Landroid/view/MotionEvent;->recycle()V

    .line 590
    .line 591
    .line 592
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/webkit/WebView;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->i:Lv2/d;

    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lv2/d;->b(Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onOverScrolled(IIZZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->j:Lv2/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Lv2/n;->b()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3, p4}, Landroid/webkit/WebView;->onOverScrolled(IIZZ)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/adguard/android/ui/view/BrowserWebView;->i:Lv2/d;

    .line 10
    .line 11
    new-instance p2, LF2/b;

    .line 12
    .line 13
    invoke-direct {p2, p1}, LF2/b;-><init>(Lv2/d;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onScrollChanged(IIII)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->j:Lv2/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Lv2/n;->b()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3, p4}, Landroid/webkit/WebView;->onScrollChanged(IIII)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->o:Ljava/util/HashSet;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/adguard/android/ui/view/BrowserWebView$b;

    .line 26
    .line 27
    invoke-interface {v1, p1, p2, p3, p4}, Lcom/adguard/android/ui/view/BrowserWebView$b;->a(IIII)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/adguard/android/ui/view/BrowserWebView;->getScrollRange()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-gt v0, v1, :cond_0

    .line 15
    .line 16
    invoke-super {p0, p1}, Landroid/webkit/WebView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/BrowserWebView;->n()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/4 v1, 0x1

    .line 32
    if-ne v0, v1, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->j:Lv2/n;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Lv2/n;->c(Landroid/view/MotionEvent;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/view/BrowserWebView;->o(Landroid/view/MotionEvent;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    invoke-super {p0, p1}, Landroid/webkit/WebView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    return p1
.end method

.method public overScrollBy(IIIIIIIIZ)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/BrowserWebView;->n()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-super/range {p0 .. p9}, Landroid/view/View;->overScrollBy(IIIIIIIIZ)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    iget-boolean p9, p0, Lcom/adguard/android/ui/view/BrowserWebView;->q:Z

    .line 13
    .line 14
    if-nez p9, :cond_1

    .line 15
    .line 16
    invoke-virtual/range {p0 .. p8}, Lcom/adguard/android/ui/view/BrowserWebView;->q(IIIIIIII)Z

    .line 17
    .line 18
    .line 19
    :cond_1
    const/4 p1, 0x1

    .line 20
    return p1
.end method

.method public final p(Landroid/view/MotionEvent;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget v2, p0, Lcom/adguard/android/ui/view/BrowserWebView;->v:I

    .line 10
    .line 11
    if-ne v1, v2, :cond_1

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    float-to-int v1, v1

    .line 23
    iput v1, p0, Lcom/adguard/android/ui/view/BrowserWebView;->p:I

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iput p1, p0, Lcom/adguard/android/ui/view/BrowserWebView;->v:I

    .line 30
    .line 31
    iget-object p1, p0, Lcom/adguard/android/ui/view/BrowserWebView;->r:Landroid/view/VelocityTracker;

    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/view/VelocityTracker;->clear()V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public final q(IIIIIIII)Z
    .locals 12

    .line 1
    move-object v0, p0

    .line 2
    invoke-virtual {p0}, Landroid/view/View;->getOverScrollMode()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->computeHorizontalScrollRange()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->computeHorizontalScrollExtent()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x1

    .line 16
    if-le v2, v3, :cond_0

    .line 17
    .line 18
    move v2, v5

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v2, v4

    .line 21
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->computeVerticalScrollRange()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->computeVerticalScrollExtent()I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    if-le v3, v6, :cond_1

    .line 30
    .line 31
    move v3, v5

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v3, v4

    .line 34
    :goto_1
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-ne v1, v5, :cond_2

    .line 37
    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    move v2, v4

    .line 42
    goto :goto_3

    .line 43
    :cond_3
    :goto_2
    move v2, v5

    .line 44
    :goto_3
    if-eqz v1, :cond_5

    .line 45
    .line 46
    if-ne v1, v5, :cond_4

    .line 47
    .line 48
    if-eqz v3, :cond_4

    .line 49
    .line 50
    goto :goto_4

    .line 51
    :cond_4
    move v1, v4

    .line 52
    goto :goto_5

    .line 53
    :cond_5
    :goto_4
    move v1, v5

    .line 54
    :goto_5
    add-int v3, p3, p1

    .line 55
    .line 56
    if-nez v2, :cond_6

    .line 57
    .line 58
    move v2, v4

    .line 59
    goto :goto_6

    .line 60
    :cond_6
    move/from16 v2, p7

    .line 61
    .line 62
    :goto_6
    add-int v6, p4, p2

    .line 63
    .line 64
    if-nez v1, :cond_7

    .line 65
    .line 66
    move v1, v4

    .line 67
    goto :goto_7

    .line 68
    :cond_7
    move/from16 v1, p8

    .line 69
    .line 70
    :goto_7
    neg-int v7, v2

    .line 71
    add-int v2, v2, p5

    .line 72
    .line 73
    neg-int v8, v1

    .line 74
    add-int v1, v1, p6

    .line 75
    .line 76
    if-le v3, v2, :cond_8

    .line 77
    .line 78
    move v3, v2

    .line 79
    move v2, v5

    .line 80
    goto :goto_8

    .line 81
    :cond_8
    if-ge v3, v7, :cond_9

    .line 82
    .line 83
    move v2, v5

    .line 84
    move v3, v7

    .line 85
    goto :goto_8

    .line 86
    :cond_9
    move v2, v4

    .line 87
    :goto_8
    if-le v6, v1, :cond_a

    .line 88
    .line 89
    move v6, v1

    .line 90
    move v1, v5

    .line 91
    goto :goto_9

    .line 92
    :cond_a
    if-ge v6, v8, :cond_b

    .line 93
    .line 94
    move v1, v5

    .line 95
    move v6, v8

    .line 96
    goto :goto_9

    .line 97
    :cond_b
    move v1, v4

    .line 98
    :goto_9
    if-eqz v1, :cond_c

    .line 99
    .line 100
    invoke-virtual {p0, v5}, Lcom/adguard/android/ui/view/BrowserWebView;->hasNestedScrollingParent(I)Z

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    if-nez v7, :cond_c

    .line 105
    .line 106
    iget-object v7, v0, Lcom/adguard/android/ui/view/BrowserWebView;->l:Landroid/widget/OverScroller;

    .line 107
    .line 108
    const/4 v8, 0x0

    .line 109
    invoke-direct {p0}, Lcom/adguard/android/ui/view/BrowserWebView;->getScrollRange()I

    .line 110
    .line 111
    .line 112
    move-result v9

    .line 113
    const/4 v10, 0x0

    .line 114
    const/4 v11, 0x0

    .line 115
    move-object p1, v7

    .line 116
    move p2, v3

    .line 117
    move p3, v6

    .line 118
    move/from16 p4, v10

    .line 119
    .line 120
    move/from16 p5, v11

    .line 121
    .line 122
    move/from16 p6, v8

    .line 123
    .line 124
    move/from16 p7, v9

    .line 125
    .line 126
    invoke-virtual/range {p1 .. p7}, Landroid/widget/OverScroller;->springBack(IIIIII)Z

    .line 127
    .line 128
    .line 129
    :cond_c
    invoke-virtual {p0, v3, v6, v2, v1}, Lcom/adguard/android/ui/view/BrowserWebView;->onOverScrolled(IIZZ)V

    .line 130
    .line 131
    .line 132
    if-nez v2, :cond_d

    .line 133
    .line 134
    if-eqz v1, :cond_e

    .line 135
    .line 136
    :cond_d
    move v4, v5

    .line 137
    :cond_e
    return v4
.end method

.method public final r(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, LN8/k;

    .line 2
    .line 3
    const-string v1, "Chrome/(\\d+)"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LN8/k;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-static {v0, p1, v1, v2, v3}, LN8/k;->c(LN8/k;Ljava/lang/CharSequence;IILjava/lang/Object;)LN8/i;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-interface {p1}, LN8/i;->c()LN8/h;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    invoke-interface {p1, v0}, LN8/h;->get(I)LN8/g;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    invoke-virtual {p1}, LN8/g;->a()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    :cond_0
    if-nez v3, :cond_1

    .line 35
    .line 36
    const-string v3, "100"

    .line 37
    .line 38
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v0, "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/"

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v0, ".0.0.0 Mobile Safari/537.36"

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    return-object p1
.end method

.method public final s()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->r:Landroid/view/VelocityTracker;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->r:Landroid/view/VelocityTracker;

    .line 10
    .line 11
    return-void
.end method

.method public setNestedScrollingEnabled(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->k:Landroidx/core/view/NestedScrollingChildHelper;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/NestedScrollingChildHelper;->setNestedScrollingEnabled(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public startNestedScroll(I)Z
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/adguard/android/ui/view/BrowserWebView;->startNestedScroll(II)Z

    move-result p1

    return p1
.end method

.method public startNestedScroll(II)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->k:Landroidx/core/view/NestedScrollingChildHelper;

    invoke-virtual {v0, p1, p2}, Landroidx/core/view/NestedScrollingChildHelper;->startNestedScroll(II)Z

    move-result p1

    return p1
.end method

.method public stopNestedScroll()V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/view/BrowserWebView;->stopNestedScroll(I)V

    return-void
.end method

.method public stopNestedScroll(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->k:Landroidx/core/view/NestedScrollingChildHelper;

    invoke-virtual {v0, p1}, Landroidx/core/view/NestedScrollingChildHelper;->stopNestedScroll(I)V

    return-void
.end method

.method public final t(IF)I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    div-float/2addr p2, v0

    .line 7
    int-to-float p1, p1

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    int-to-float v0, v0

    .line 13
    div-float/2addr p1, v0

    .line 14
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->m:Landroid/widget/EdgeEffect;

    .line 15
    .line 16
    invoke-static {v0}, Landroidx/core/widget/EdgeEffectCompat;->getDistance(Landroid/widget/EdgeEffect;)F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    cmpg-float v0, v0, v1

    .line 22
    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->n:Landroid/widget/EdgeEffect;

    .line 26
    .line 27
    invoke-static {v0}, Landroidx/core/widget/EdgeEffectCompat;->getDistance(Landroid/widget/EdgeEffect;)F

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    cmpg-float v0, v0, v1

    .line 32
    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->n:Landroid/widget/EdgeEffect;

    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    int-to-float v2, v2

    .line 40
    sub-float/2addr v2, p2

    .line 41
    invoke-static {v0, p1, v2}, Landroidx/core/widget/EdgeEffectCompat;->onPullDistance(Landroid/widget/EdgeEffect;FF)F

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    iget-object p2, p0, Lcom/adguard/android/ui/view/BrowserWebView;->n:Landroid/widget/EdgeEffect;

    .line 46
    .line 47
    invoke-static {p2}, Landroidx/core/widget/EdgeEffectCompat;->getDistance(Landroid/widget/EdgeEffect;)F

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    cmpg-float p2, p2, v1

    .line 52
    .line 53
    if-nez p2, :cond_1

    .line 54
    .line 55
    iget-object p2, p0, Lcom/adguard/android/ui/view/BrowserWebView;->n:Landroid/widget/EdgeEffect;

    .line 56
    .line 57
    invoke-virtual {p2}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 58
    .line 59
    .line 60
    :cond_1
    :goto_0
    move v1, p1

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    iget-object v0, p0, Lcom/adguard/android/ui/view/BrowserWebView;->m:Landroid/widget/EdgeEffect;

    .line 63
    .line 64
    neg-float p1, p1

    .line 65
    invoke-static {v0, p1, p2}, Landroidx/core/widget/EdgeEffectCompat;->onPullDistance(Landroid/widget/EdgeEffect;FF)F

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    neg-float p1, p1

    .line 70
    iget-object p2, p0, Lcom/adguard/android/ui/view/BrowserWebView;->m:Landroid/widget/EdgeEffect;

    .line 71
    .line 72
    invoke-static {p2}, Landroidx/core/widget/EdgeEffectCompat;->getDistance(Landroid/widget/EdgeEffect;)F

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    cmpg-float p2, p2, v1

    .line 77
    .line 78
    if-nez p2, :cond_1

    .line 79
    .line 80
    iget-object p2, p0, Lcom/adguard/android/ui/view/BrowserWebView;->m:Landroid/widget/EdgeEffect;

    .line 81
    .line 82
    invoke-virtual {p2}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    int-to-float p1, p1

    .line 91
    mul-float/2addr v1, p1

    .line 92
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-eqz p1, :cond_3

    .line 97
    .line 98
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 99
    .line 100
    .line 101
    :cond_3
    return p1
.end method

.method public final u(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x2

    .line 5
    invoke-virtual {p0, p1, v0}, Lcom/adguard/android/ui/view/BrowserWebView;->startNestedScroll(II)Z

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/view/BrowserWebView;->stopNestedScroll(I)V

    .line 10
    .line 11
    .line 12
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iput p1, p0, Lcom/adguard/android/ui/view/BrowserWebView;->z:I

    .line 17
    .line 18
    invoke-static {p0}, Landroidx/core/view/ViewCompat;->postInvalidateOnAnimation(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
