.class public final Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;
.super Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
.source "SuperBottomSheetBehavior.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;,
        Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$c;,
        Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$d;,
        Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;,
        Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$f;,
        Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;,
        Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$g;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Landroid/view/View;",
        "P:",
        "Landroid/view/View;",
        "C:",
        "Landroid/view/View;",
        ">",
        "Lcom/google/android/material/bottomsheet/BottomSheetBehavior<",
        "TV;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008(\n\u0002\u0010\u0007\n\u0002\u00082\u0018\u0000 ^*\u0008\u0008\u0000\u0010\u0002*\u00020\u0001*\u0008\u0008\u0001\u0010\u0003*\u00020\u0001*\u0008\u0008\u0002\u0010\u0004*\u00020\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0005:\u0008:AGKN\u008c\u0001QB\u0019\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ;\u0010\u0013\u001a\u00020\u000c*\u00020\u00012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000c0\u000fH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u000c2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u000c*\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020\u000c*\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008 \u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000c2\u0006\u0010!\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u0013\u0010$\u001a\u00020\u000c*\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008$\u0010\u001fJ#\u0010(\u001a\u00020\'*\u00020\u00012\u0006\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008(\u0010)J\'\u0010,\u001a\u00020\'2\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010*\u001a\u00028\u00002\u0006\u0010+\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008,\u0010-J\'\u00100\u001a\u00020\'2\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010*\u001a\u00028\u00002\u0006\u0010/\u001a\u00020.H\u0016\u00a2\u0006\u0004\u00080\u00101J\u001f\u00103\u001a\u0002022\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010*\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u00083\u00104J\'\u00106\u001a\u00020\u000c2\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010*\u001a\u00028\u00002\u0006\u00105\u001a\u000202H\u0016\u00a2\u0006\u0004\u00086\u00107R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00109R0\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008:\u0010;\u001a\u0004\u0008<\u0010=\"\u0004\u0008>\u0010?R\"\u0010F\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008A\u0010$\u001a\u0004\u0008B\u0010C\"\u0004\u0008D\u0010ER\"\u0010J\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008G\u0010$\u001a\u0004\u0008H\u0010C\"\u0004\u0008I\u0010ER\"\u0010M\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008K\u0010$\u001a\u0004\u0008L\u0010C\"\u0004\u0008&\u0010ER\"\u0010P\u001a\u00020\u00108\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0012\n\u0004\u0008N\u0010$\u001a\u0004\u0008O\u0010C\"\u0004\u0008\u0004\u0010ER\"\u0010W\u001a\u00020\'8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008Q\u0010R\u001a\u0004\u0008S\u0010T\"\u0004\u0008U\u0010VR\"\u0010Z\u001a\u00020\'8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010R\u001a\u0004\u0008X\u0010T\"\u0004\u0008Y\u0010VR\"\u0010`\u001a\u00020[8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0017\u0010\u001e\u001a\u0004\u0008\\\u0010]\"\u0004\u0008^\u0010_R\"\u0010d\u001a\u00020\'8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008a\u0010R\u001a\u0004\u0008b\u0010T\"\u0004\u0008c\u0010VR\"\u0010h\u001a\u00020\u00108\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0012\n\u0004\u0008e\u0010$\u001a\u0004\u0008f\u0010C\"\u0004\u0008g\u0010ER\"\u0010l\u001a\u00020\u00108\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0012\n\u0004\u0008i\u0010$\u001a\u0004\u0008j\u0010C\"\u0004\u0008k\u0010ER0\u0010p\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008m\u0010;\u001a\u0004\u0008n\u0010=\"\u0004\u0008o\u0010?R0\u0010r\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008n\u0010;\u001a\u0004\u0008e\u0010=\"\u0004\u0008q\u0010?R0\u0010t\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008<\u0010;\u001a\u0004\u0008m\u0010=\"\u0004\u0008s\u0010?R0\u0010v\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008(\u0010;\u001a\u0004\u0008a\u0010=\"\u0004\u0008u\u0010?R0\u0010y\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u0010;\u001a\u0004\u0008w\u0010=\"\u0004\u0008x\u0010?R\u0018\u0010{\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008g\u0010zR\u0016\u0010|\u001a\u00020\'8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008c\u0010RR\u0014\u0010}\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008k\u0010$R\u0016\u0010~\u001a\u00020[8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008I\u0010\u001eR\u0016\u0010\u007f\u001a\u00020\'8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Y\u0010RR-\u0010\u0084\u0001\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e\u00a2\u0006\u001c\n\u0004\u0008\u001b\u0010$\u0012\u0006\u0008\u0082\u0001\u0010\u0083\u0001\u001a\u0005\u0008\u0080\u0001\u0010C\"\u0005\u0008\u0081\u0001\u0010ER#\u0010\u0085\u0001\u001a\u00020[8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0012\n\u0004\u0008%\u0010\u001e\u001a\u0004\u0008i\u0010]\"\u0004\u0008%\u0010_R-\u0010\u0089\u0001\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e\u00a2\u0006\u001c\n\u0004\u0008&\u0010$\u0012\u0006\u0008\u0088\u0001\u0010\u0083\u0001\u001a\u0005\u0008\u0086\u0001\u0010C\"\u0005\u0008\u0087\u0001\u0010ER\u0017\u0010\u008a\u0001\u001a\u00028\u00018\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008D\u0010zR\u0018\u0010\u008b\u0001\u001a\u00028\u00028\u0002@\u0002X\u0082.\u00a2\u0006\u0007\n\u0005\u0008\u0087\u0001\u0010z\u00a8\u0006\u008d\u0001"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;",
        "Landroid/view/View;",
        "V",
        "P",
        "C",
        "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attributeSet",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;)V",
        "Le7/E;",
        "q",
        "(Landroid/content/Context;)V",
        "Lkotlin/Function1;",
        "",
        "sizeGetter",
        "configurator",
        "h",
        "(Landroid/view/View;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V",
        "slideAnimation",
        "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;",
        "i",
        "(I)Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;",
        "contentHeight",
        "parentHeight",
        "w",
        "(II)V",
        "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
        "F",
        "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V",
        "G",
        "parent",
        "J",
        "(Landroid/view/View;)V",
        "I",
        "x",
        "y",
        "",
        "p",
        "(Landroid/view/View;II)Z",
        "child",
        "layoutDirection",
        "onLayoutChild",
        "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z",
        "Landroid/view/MotionEvent;",
        "event",
        "onInterceptTouchEvent",
        "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z",
        "Landroid/os/Parcelable;",
        "onSaveInstanceState",
        "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Landroid/os/Parcelable;",
        "state",
        "onRestoreInstanceState",
        "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/os/Parcelable;)V",
        "a",
        "Landroid/util/AttributeSet;",
        "b",
        "Lkotlin/jvm/functions/Function1;",
        "o",
        "()Lkotlin/jvm/functions/Function1;",
        "setShadowLambda",
        "(Lkotlin/jvm/functions/Function1;)V",
        "shadowLambda",
        "c",
        "getPreviewId$common_release",
        "()I",
        "z",
        "(I)V",
        "previewId",
        "d",
        "getContentId$common_release",
        "u",
        "contentId",
        "e",
        "getMarginTop$common_release",
        "marginTop",
        "f",
        "getShadowColor$common_release",
        "shadowColor",
        "g",
        "Z",
        "getShadowDisabled$common_release",
        "()Z",
        "D",
        "(Z)V",
        "shadowDisabled",
        "getExpandOnClick$common_release",
        "v",
        "expandOnClick",
        "",
        "getShadowAlphaFactor$common_release",
        "()F",
        "B",
        "(F)V",
        "shadowAlphaFactor",
        "j",
        "getCollapseOnExpandedAppBarDrag$common_release",
        "s",
        "collapseOnExpandedAppBarDrag",
        "k",
        "getCollapseDragSourceId$common_release",
        "r",
        "collapseDragSourceId",
        "l",
        "getCollapseScrollableChildId$common_release",
        "t",
        "collapseScrollableChildId",
        "m",
        "n",
        "setPreviewExpandLambda$common_release",
        "previewExpandLambda",
        "setContentExpandLambda$common_release",
        "contentExpandLambda",
        "setPreviewCollapseLambda$common_release",
        "previewCollapseLambda",
        "setContentCollapseLambda$common_release",
        "contentCollapseLambda",
        "getPeekHeightChangeLambda$common_release",
        "setPeekHeightChangeLambda$common_release",
        "peekHeightChangeLambda",
        "Landroid/view/View;",
        "shadowView",
        "expandToTopMargin",
        "touchSlop",
        "initialTouchY",
        "wasAppBarTouched",
        "getVzhuhAnimation$common_release",
        "E",
        "getVzhuhAnimation$common_release$annotations",
        "()V",
        "vzhuhAnimation",
        "fadeRatio",
        "getRelativePosition$common_release",
        "A",
        "getRelativePosition$common_release$annotations",
        "relativePosition",
        "preview",
        "content",
        "SavedState",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final B:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;

.field public static final C:Le7/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Le7/g<",
            "LC3/a;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public A:Landroid/view/View;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TC;"
        }
    .end annotation
.end field

.field public final a:Landroid/util/AttributeSet;

.field public b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/view/View;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public c:I

.field public d:I

.field public e:I

.field public f:I
    .annotation build Landroidx/annotation/ColorInt;
    .end annotation
.end field

.field public g:Z

.field public h:Z

.field public i:F

.field public j:Z

.field public k:I
    .annotation build Landroidx/annotation/IdRes;
    .end annotation
.end field

.field public l:I
    .annotation build Landroidx/annotation/IdRes;
    .end annotation
.end field

.field public m:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-TP;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public n:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-TC;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public o:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-TP;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public p:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-TC;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public q:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public r:Landroid/view/View;

.field public s:Z

.field public final t:I

.field public u:F

.field public v:Z

.field public w:I

.field public x:F
    .annotation build Landroidx/annotation/FloatRange;
        from = 0.0
        fromInclusive = false
        to = 1.0
        toInclusive = false
    .end annotation
.end field

.field public y:I

.field public z:Landroid/view/View;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TP;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->B:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;

    .line 8
    .line 9
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$a;->e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$a;

    .line 10
    .line 11
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->C:Le7/g;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->a:Landroid/util/AttributeSet;

    .line 10
    .line 11
    const/high16 p2, -0x1000000

    .line 12
    .line 13
    iput p2, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->f:I

    .line 14
    .line 15
    const/4 p2, 0x1

    .line 16
    iput-boolean p2, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->h:Z

    .line 17
    .line 18
    const v0, 0x3f4ccccd    # 0.8f

    .line 19
    .line 20
    .line 21
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->i:F

    .line 22
    .line 23
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->t:I

    .line 32
    .line 33
    const v0, 0x3e4ccccd    # 0.2f

    .line 34
    .line 35
    .line 36
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->x:F

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->q(Landroid/content/Context;)V

    .line 39
    .line 40
    .line 41
    const/4 p1, 0x0

    .line 42
    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->setPeekHeight(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, p2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->setGestureInsetBottomIgnored(Z)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->setFitToContents(Z)V

    .line 49
    .line 50
    .line 51
    const p2, 0x38d1b717    # 1.0E-4f

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, p2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->setHalfExpandedRatio(F)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->setHideable(Z)V

    .line 58
    .line 59
    .line 60
    iget p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->w:I

    .line 61
    .line 62
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->i(I)Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->addBottomSheetCallback(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public static final H(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x3

    .line 7
    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->setState(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->H(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic b(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->A:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c()Le7/g;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->C:Le7/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic d(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->z:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->r:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->s:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic g(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->w(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->y:I

    .line 2
    .line 3
    return-void
.end method

.method public final B(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->i:F

    .line 2
    .line 3
    return-void
.end method

.method public final C(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->f:I

    .line 2
    .line 3
    return-void
.end method

.method public final D(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->g:Z

    .line 2
    .line 3
    return-void
.end method

.method public final E(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->w:I

    .line 2
    .line 3
    return-void
.end method

.method public final F(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->d:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->B:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;

    .line 6
    .line 7
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;->a(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;)LC3/a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, "Content ID has not been specified"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, LC3/a;->debug(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->A:Landroid/view/View;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->B:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;->a(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;)LC3/a;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string v0, "Content already has been initialized"

    .line 28
    .line 29
    invoke-virtual {p1, v0}, LC3/a;->debug(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 39
    .line 40
    .line 41
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    new-instance v1, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$k;

    .line 45
    .line 46
    invoke-direct {v1, v0}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$k;-><init>(Landroid/view/View;)V

    .line 47
    .line 48
    .line 49
    new-instance v2, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$l;

    .line 50
    .line 51
    invoke-direct {v2, p0, p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$l;-><init>(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v0, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->h(Landroid/view/View;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 55
    .line 56
    .line 57
    const-string p1, "apply(...)"

    .line 58
    .line 59
    invoke-static {v0, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->A:Landroid/view/View;

    .line 63
    .line 64
    return-void
.end method

.method public final G(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->c:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->B:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;

    .line 6
    .line 7
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;->a(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;)LC3/a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, "Preview ID has not been specified"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, LC3/a;->debug(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->z:Landroid/view/View;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->B:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;->a(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;)LC3/a;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string v0, "Preview already has been initialized"

    .line 28
    .line 29
    invoke-virtual {p1, v0}, LC3/a;->debug(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->h:Z

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/behavior/b;

    .line 42
    .line 43
    invoke-direct {v0, p0}, Lcom/adguard/mobile/multikit/common/ui/behavior/b;-><init>(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    const-string v0, "apply(...)"

    .line 50
    .line 51
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->z:Landroid/view/View;

    .line 55
    .line 56
    return-void
.end method

.method public final I(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->B:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;

    .line 6
    .line 7
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;->a(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;)LC3/a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, "Shadow is disabled"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, LC3/a;->debug(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x0

    .line 22
    :goto_0
    const/4 v2, -0x1

    .line 23
    if-ge v1, v0, :cond_1

    .line 24
    .line 25
    :try_start_0
    sget-object v3, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->B:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;

    .line 26
    .line 27
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    const-string v5, "null cannot be cast to non-null type V of com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior"

    .line 32
    .line 33
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3, v4}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;->b(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :catchall_0
    add-int/lit8 v1, v1, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    move v1, v2

    .line 44
    :goto_1
    if-ne v1, v2, :cond_2

    .line 45
    .line 46
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->B:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;

    .line 47
    .line 48
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;->a(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;)LC3/a;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    const-string v0, "Failed to find current child idx"

    .line 53
    .line 54
    invoke-virtual {p1, v0}, LC3/a;->debug(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    const/4 v0, 0x0

    .line 59
    if-lez v1, :cond_6

    .line 60
    .line 61
    add-int/lit8 v3, v1, -0x1

    .line 62
    .line 63
    invoke-virtual {p1, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    instance-of v4, v3, Landroid/widget/FrameLayout;

    .line 68
    .line 69
    if-eqz v4, :cond_3

    .line 70
    .line 71
    check-cast v3, Landroid/widget/FrameLayout;

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_3
    move-object v3, v0

    .line 75
    :goto_2
    if-eqz v3, :cond_5

    .line 76
    .line 77
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    instance-of v4, v3, Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;

    .line 82
    .line 83
    if-eqz v4, :cond_4

    .line 84
    .line 85
    check-cast v3, Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_4
    move-object v3, v0

    .line 89
    :goto_3
    if-eqz v3, :cond_5

    .line 90
    .line 91
    invoke-virtual {v3}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;->getBehavior()Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    instance-of v4, v3, Lcom/adguard/mobile/multikit/common/ui/behavior/ShadowBehavior;

    .line 96
    .line 97
    if-eqz v4, :cond_5

    .line 98
    .line 99
    check-cast v3, Lcom/adguard/mobile/multikit/common/ui/behavior/ShadowBehavior;

    .line 100
    .line 101
    goto :goto_4

    .line 102
    :cond_5
    move-object v3, v0

    .line 103
    :goto_4
    if-eqz v3, :cond_6

    .line 104
    .line 105
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->B:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;

    .line 106
    .line 107
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;->a(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b;)LC3/a;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    const-string v0, "Shadow has been added before"

    .line 112
    .line 113
    invoke-virtual {p1, v0}, LC3/a;->debug(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_6
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-static {v3}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    sget v4, Li3/g;->c:I

    .line 126
    .line 127
    invoke-virtual {v3, v4, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    new-instance v4, Landroid/view/ViewGroup$LayoutParams;

    .line 132
    .line 133
    invoke-direct {v4, v2, v2}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v3, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 137
    .line 138
    .line 139
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->f:I

    .line 140
    .line 141
    invoke-virtual {v3, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p1, v3, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    instance-of v1, p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;

    .line 152
    .line 153
    if-eqz v1, :cond_7

    .line 154
    .line 155
    move-object v0, p1

    .line 156
    check-cast v0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;

    .line 157
    .line 158
    :cond_7
    if-nez v0, :cond_8

    .line 159
    .line 160
    goto :goto_5

    .line 161
    :cond_8
    new-instance p1, Lcom/adguard/mobile/multikit/common/ui/behavior/ShadowBehavior;

    .line 162
    .line 163
    iget v1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->i:F

    .line 164
    .line 165
    invoke-direct {p1, v1}, Lcom/adguard/mobile/multikit/common/ui/behavior/ShadowBehavior;-><init>(F)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0, p1}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;->setBehavior(Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;)V

    .line 169
    .line 170
    .line 171
    :goto_5
    iput-object v3, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->r:Landroid/view/View;

    .line 172
    .line 173
    return-void
.end method

.method public final J(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->z:Landroid/view/View;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const-string v0, "preview"

    .line 10
    .line 11
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    move-object v0, v1

    .line 15
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-lez v2, :cond_2

    .line 28
    .line 29
    move-object v1, v0

    .line 30
    :cond_2
    if-eqz v1, :cond_6

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {p0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->getPeekHeight()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eq v0, v2, :cond_3

    .line 41
    .line 42
    invoke-virtual {p0, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->setPeekHeight(I)V

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->q:Lkotlin/jvm/functions/Function1;

    .line 46
    .line 47
    if-eqz v2, :cond_3

    .line 48
    .line 49
    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    const v1, 0x38d1b717    # 1.0E-4f

    .line 57
    .line 58
    .line 59
    if-lez p1, :cond_4

    .line 60
    .line 61
    int-to-float v0, v0

    .line 62
    int-to-float p1, p1

    .line 63
    div-float/2addr v0, p1

    .line 64
    const p1, 0x3f7ff972    # 0.9999f

    .line 65
    .line 66
    .line 67
    invoke-static {v0, v1, p1}, Lz7/l;->i(FFF)F

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    :cond_4
    invoke-virtual {p0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->getHalfExpandedRatio()F

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    cmpg-float p1, p1, v1

    .line 76
    .line 77
    if-nez p1, :cond_5

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_5
    invoke-virtual {p0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->setHalfExpandedRatio(F)V

    .line 81
    .line 82
    .line 83
    :cond_6
    :goto_0
    return-void
.end method

.method public final h(Landroid/view/View;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/view/View;",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$h;

    .line 14
    .line 15
    invoke-direct {v0, p3, p2}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$h;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0}, LW4/f;->b(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void
.end method

.method public final i(I)Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    new-instance p1, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$c;

    .line 10
    .line 11
    invoke-direct {p1, p0}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$c;-><init>(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 16
    .line 17
    const-string v0, "Unknown animation type"

    .line 18
    .line 19
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1

    .line 23
    :cond_1
    new-instance p1, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$g;

    .line 24
    .line 25
    invoke-direct {p1, p0}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$g;-><init>(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    iget p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->y:I

    .line 30
    .line 31
    if-eqz p1, :cond_4

    .line 32
    .line 33
    if-ne p1, v0, :cond_3

    .line 34
    .line 35
    new-instance p1, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;

    .line 36
    .line 37
    invoke-direct {p1, p0}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;-><init>(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 42
    .line 43
    const-string v0, "Unknown relative position type"

    .line 44
    .line 45
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p1

    .line 49
    :cond_4
    new-instance p1, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$d;

    .line 50
    .line 51
    invoke-direct {p1, p0}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$d;-><init>(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    return-object p1
.end method

.method public final j()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "TC;",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->p:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "TC;",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->n:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final l()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->x:F

    .line 2
    .line 3
    return v0
.end method

.method public final m()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "TP;",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->o:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "TP;",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->m:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroid/view/View;",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->b:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method

.method public onInterceptTouchEvent(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;",
            "Landroid/view/MotionEvent;",
            ")Z"
        }
    .end annotation

    .line 1
    const-string v0, "parent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "child"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "event"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->j:Z

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-super {p0, p1, p2, p3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->onInterceptTouchEvent(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1

    .line 25
    :cond_0
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x0

    .line 30
    const/4 v2, 0x0

    .line 31
    if-eqz v0, :cond_8

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eq v0, v3, :cond_7

    .line 35
    .line 36
    const/4 v4, 0x2

    .line 37
    const/4 v5, 0x3

    .line 38
    if-eq v0, v4, :cond_1

    .line 39
    .line 40
    if-eq v0, v5, :cond_7

    .line 41
    .line 42
    goto/16 :goto_4

    .line 43
    .line 44
    :cond_1
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getRawY()F

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    iget v4, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->u:F

    .line 49
    .line 50
    sub-float/2addr v0, v4

    .line 51
    iget v4, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->t:I

    .line 52
    .line 53
    int-to-float v4, v4

    .line 54
    cmpl-float v0, v0, v4

    .line 55
    .line 56
    if-lez v0, :cond_2

    .line 57
    .line 58
    move v0, v3

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    move v0, v2

    .line 61
    :goto_0
    invoke-virtual {p0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->getState()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    if-ne v4, v5, :cond_3

    .line 66
    .line 67
    move v2, v3

    .line 68
    :cond_3
    iget v4, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->l:I

    .line 69
    .line 70
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-eqz v5, :cond_4

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_4
    move-object v4, v1

    .line 82
    :goto_1
    if-eqz v4, :cond_6

    .line 83
    .line 84
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    iget-object v5, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->A:Landroid/view/View;

    .line 89
    .line 90
    if-nez v5, :cond_5

    .line 91
    .line 92
    const-string v5, "content"

    .line 93
    .line 94
    invoke-static {v5}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_5
    move-object v1, v5

    .line 99
    :goto_2
    invoke-virtual {v1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    if-eqz v1, :cond_6

    .line 104
    .line 105
    const/4 v4, -0x1

    .line 106
    invoke-virtual {v1, v4}, Landroid/view/View;->canScrollVertically(I)Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    goto :goto_3

    .line 111
    :cond_6
    move v1, v3

    .line 112
    :goto_3
    iget-boolean v4, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->v:Z

    .line 113
    .line 114
    if-eqz v4, :cond_b

    .line 115
    .line 116
    if-eqz v0, :cond_b

    .line 117
    .line 118
    if-eqz v2, :cond_b

    .line 119
    .line 120
    if-nez v1, :cond_b

    .line 121
    .line 122
    const/4 p1, 0x4

    .line 123
    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->setState(I)V

    .line 124
    .line 125
    .line 126
    return v3

    .line 127
    :cond_7
    iput-boolean v2, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->v:Z

    .line 128
    .line 129
    const/4 v0, 0x0

    .line 130
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->u:F

    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_8
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getRawY()F

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->u:F

    .line 138
    .line 139
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->k:I

    .line 140
    .line 141
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    if-eqz v3, :cond_9

    .line 150
    .line 151
    move-object v1, v0

    .line 152
    :cond_9
    if-eqz v1, :cond_a

    .line 153
    .line 154
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    if-eqz v0, :cond_a

    .line 163
    .line 164
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getRawX()F

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    float-to-int v1, v1

    .line 169
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getRawY()F

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    float-to-int v2, v2

    .line 174
    invoke-virtual {p0, v0, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->p(Landroid/view/View;II)Z

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    :cond_a
    iput-boolean v2, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->v:Z

    .line 179
    .line 180
    :cond_b
    :goto_4
    invoke-super {p0, p1, p2, p3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->onInterceptTouchEvent(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 181
    .line 182
    .line 183
    move-result p1

    .line 184
    return p1
.end method

.method public onLayoutChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;I)Z"
        }
    .end annotation

    .line 1
    const-string v0, "parent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "child"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->I(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->G(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->F(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->J(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    invoke-super {p0, p1, p2, p3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->onLayoutChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1
.end method

.method public onRestoreInstanceState(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/os/Parcelable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;",
            "Landroid/os/Parcelable;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "parent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "child"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "state"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    instance-of p1, p3, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    check-cast p3, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p3, 0x0

    .line 24
    :goto_0
    if-eqz p3, :cond_2

    .line 25
    .line 26
    invoke-virtual {p3}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;->a()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    const/4 p3, 0x3

    .line 31
    if-ne p1, p3, :cond_2

    .line 32
    .line 33
    invoke-virtual {p2}, Landroid/view/View;->isLaidOut()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    invoke-virtual {p2}, Landroid/view/View;->isLayoutRequested()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-nez p1, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0, p3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->setState(I)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance p1, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$j;

    .line 50
    .line 51
    invoke-direct {p1, p0}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$j;-><init>(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2, p1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    :goto_1
    return-void
.end method

.method public onSaveInstanceState(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Landroid/os/Parcelable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;)",
            "Landroid/os/Parcelable;"
        }
    .end annotation

    .line 1
    const-string v0, "parent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "child"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p1, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->getState()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    invoke-direct {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;-><init>(I)V

    .line 18
    .line 19
    .line 20
    return-object p1
.end method

.method public final p(Landroid/view/View;II)Z
    .locals 5

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    aget v2, v0, v1

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    aget v0, v0, v3

    .line 12
    .line 13
    if-lt p2, v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    add-int/2addr v2, v4

    .line 20
    if-ge p2, v2, :cond_0

    .line 21
    .line 22
    if-lt p3, v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    add-int/2addr v0, p1

    .line 29
    if-ge p3, v0, :cond_0

    .line 30
    .line 31
    move v1, v3

    .line 32
    :cond_0
    return v1
.end method

.method public final q(Landroid/content/Context;)V
    .locals 8

    .line 1
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->a:Landroid/util/AttributeSet;

    .line 2
    .line 3
    sget-object v2, Li3/j;->z5:[I

    .line 4
    .line 5
    const-string v0, "SuperBottomSheetBehavior"

    .line 6
    .line 7
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v5, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;

    .line 11
    .line 12
    invoke-direct {v5, p0}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;-><init>(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V

    .line 13
    .line 14
    .line 15
    const/16 v6, 0xc

    .line 16
    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    move-object v0, p1

    .line 21
    invoke-static/range {v0 .. v7}, Ly3/j;->e(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final r(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->k:I

    .line 2
    .line 3
    return-void
.end method

.method public final s(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->j:Z

    .line 2
    .line 3
    return-void
.end method

.method public final t(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->l:I

    .line 2
    .line 3
    return-void
.end method

.method public final u(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->d:I

    .line 2
    .line 3
    return-void
.end method

.method public final v(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->h:Z

    .line 2
    .line 3
    return-void
.end method

.method public final w(II)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->e:I

    .line 2
    .line 3
    add-int v1, p1, v0

    .line 4
    .line 5
    if-ge v1, p2, :cond_1

    .line 6
    .line 7
    iget-boolean v1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->s:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sub-int/2addr p2, p1

    .line 13
    invoke-virtual {p0, p2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->setExpandedOffset(I)V

    .line 14
    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_1
    :goto_0
    invoke-virtual {p0, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->setExpandedOffset(I)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->A:Landroid/view/View;

    .line 21
    .line 22
    const/4 p2, 0x0

    .line 23
    const-string v0, "content"

    .line 24
    .line 25
    if-nez p1, :cond_2

    .line 26
    .line 27
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    move-object p1, p2

    .line 31
    :cond_2
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->A:Landroid/view/View;

    .line 32
    .line 33
    if-nez v1, :cond_3

    .line 34
    .line 35
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    move-object v1, p2

    .line 39
    :cond_3
    invoke-virtual {v1}, Landroid/view/View;->getPaddingLeft()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->A:Landroid/view/View;

    .line 44
    .line 45
    if-nez v2, :cond_4

    .line 46
    .line 47
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    move-object v2, p2

    .line 51
    :cond_4
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    iget-object v3, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->A:Landroid/view/View;

    .line 56
    .line 57
    if-nez v3, :cond_5

    .line 58
    .line 59
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    move-object v3, p2

    .line 63
    :cond_5
    invoke-virtual {v3}, Landroid/view/View;->getPaddingRight()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    iget-object v4, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->A:Landroid/view/View;

    .line 68
    .line 69
    if-nez v4, :cond_6

    .line 70
    .line 71
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_6
    move-object p2, v4

    .line 76
    :goto_1
    invoke-virtual {p2}, Landroid/view/View;->getPaddingBottom()I

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->e:I

    .line 81
    .line 82
    add-int/2addr p2, v0

    .line 83
    invoke-virtual {p1, v1, v2, v3, p2}, Landroid/view/View;->setPadding(IIII)V

    .line 84
    .line 85
    .line 86
    :goto_2
    return-void
.end method

.method public final x(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->x:F

    .line 2
    .line 3
    return-void
.end method

.method public final y(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->e:I

    .line 2
    .line 3
    return-void
.end method

.method public final z(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->c:I

    .line 2
    .line 3
    return-void
.end method
