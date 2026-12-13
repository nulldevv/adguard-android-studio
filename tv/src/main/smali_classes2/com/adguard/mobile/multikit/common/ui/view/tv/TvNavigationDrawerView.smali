.class public final Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;
.super Lcom/google/android/material/navigation/NavigationView;
.source "TvNavigationDrawerView.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008)\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u008b\u0001B\'\u0008\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJI\u0010\u0018\u001a\u00020\r2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00102\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00102\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00072\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\"\u0010!J#\u0010$\u001a\u00020\r2\u0008\u0010#\u001a\u0004\u0018\u00010\u00052\u0008\u0008\u0001\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u000f\u0010&\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008&\u0010!J)\u0010\'\u001a\u00020\r2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J=\u0010-\u001a\u00020\r2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00102\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0008\u0010+\u001a\u0004\u0018\u00010*2\u0008\u0010,\u001a\u0004\u0018\u00010*H\u0002\u00a2\u0006\u0004\u0008-\u0010.J#\u00102\u001a\u0004\u0018\u00010/2\u0008\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u00082\u00103J\u0019\u00106\u001a\u00020\r2\u0008\u00105\u001a\u0004\u0018\u000104H\u0002\u00a2\u0006\u0004\u00086\u00107J5\u0010<\u001a\u00020\r2\u0006\u00108\u001a\u0002042\u0008\u0008\u0001\u00109\u001a\u00020\u00072\u0008\u0008\u0001\u0010:\u001a\u00020\u00072\u0008\u0008\u0001\u0010;\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008<\u0010=J\u000f\u0010>\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008>\u0010!J\u000f\u0010?\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008?\u0010!J\u0017\u0010A\u001a\u00020\r2\u0006\u0010@\u001a\u00020/H\u0002\u00a2\u0006\u0004\u0008A\u0010BJ7\u0010G\u001a\u0002042\u0008\u0008\u0001\u0010C\u001a\u00020\u00072\u0008\u0008\u0001\u0010D\u001a\u00020\u00072\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\r0EH\u0002\u00a2\u0006\u0004\u0008G\u0010HJ9\u0010L\u001a\u0002042\u0008\u0008\u0001\u0010C\u001a\u00020\u00072\n\u0008\u0001\u0010I\u001a\u0004\u0018\u00010\u00072\u0008\u0010K\u001a\u0004\u0018\u00010J2\u0008\u0008\u0001\u0010D\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008L\u0010MJA\u0010R\u001a\u00020Q2\u0008\u0008\u0001\u0010D\u001a\u00020\u00072\u0008\u0008\u0001\u0010N\u001a\u00020\u00072\u0008\u0008\u0001\u0010O\u001a\u00020\u00072\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0008\u0008\u0001\u0010P\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008R\u0010SR\u0018\u0010V\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008T\u0010UR\u0018\u0010X\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008W\u0010UR\u0018\u0010Z\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Y\u0010UR\u0018\u0010\\\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008[\u0010UR\u0018\u0010^\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008]\u0010UR\u0018\u0010`\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008_\u0010UR8\u0010g\u001a\u001e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020b0aj\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020b`c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008d\u0010e\u0012\u0004\u0008f\u0010!R\u0018\u0010j\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008h\u0010iR\u0016\u0010l\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008k\u0010\'R\u0016\u0010n\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008m\u0010\'R\u0016\u0010p\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008o\u0010\'R\u0016\u0010r\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008q\u0010\'R\u0016\u0010t\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008s\u0010\'R\u0016\u0010v\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008u\u0010\'R\u0016\u0010x\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008w\u0010\'R\u0016\u0010z\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008y\u0010\'R\u0016\u0010|\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008{\u0010\'R\u0016\u0010~\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008}\u0010\'R\u0016\u0010\u007f\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008>\u0010\'R\u0017\u0010\u0080\u0001\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008R\u0010\'R\u0018\u0010\u0082\u0001\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0081\u0001\u0010\'R\u0016\u00109\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008G\u0010\'R\u0018\u0010\u0084\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0083\u0001\u0010\'R\u0017\u0010:\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0085\u0001\u0010\'R\u0017\u0010\u0086\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010\'R\u0017\u0010\u0087\u0001\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010\'R\u0017\u0010\u0088\u0001\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008-\u0010\'R\u0017\u0010\u0089\u0001\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010\'R\u0017\u0010\u008a\u0001\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008?\u0010\'\u00a8\u0006\u008c\u0001"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;",
        "Lcom/google/android/material/navigation/NavigationView;",
        "",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;I)V",
        "Landroidx/navigation/NavController;",
        "controller",
        "Lm6/E;",
        "setupWithNavController",
        "(Landroidx/navigation/NavController;)V",
        "",
        "Ls4/e;",
        "topMenuItems",
        "Ls4/f;",
        "middleMenuItems",
        "bottomMenuItems",
        "Landroidx/drawerlayout/widget/DrawerLayout;",
        "navDrawer",
        "Q",
        "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Landroidx/drawerlayout/widget/DrawerLayout;)V",
        "keyCode",
        "Landroid/view/KeyEvent;",
        "event",
        "",
        "N",
        "(ILandroid/view/KeyEvent;Landroidx/drawerlayout/widget/DrawerLayout;)Z",
        "O",
        "()V",
        "P",
        "set",
        "G",
        "(Landroid/util/AttributeSet;I)V",
        "K",
        "I",
        "(Ljava/util/List;Landroidx/drawerlayout/widget/DrawerLayout;)V",
        "itemList",
        "Landroid/widget/LinearLayout;",
        "menu",
        "sideBar",
        "H",
        "(Ljava/util/List;Landroidx/drawerlayout/widget/DrawerLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;)V",
        "Landroid/view/View;",
        "currentView",
        "moveDown",
        "M",
        "(Landroid/view/View;Z)Landroid/view/View;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "newItem",
        "T",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V",
        "view",
        "menuItemBackground",
        "sideBarItemBackground",
        "sideBarIconColorFilter",
        "S",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;III)V",
        "z",
        "J",
        "rootView",
        "L",
        "(Landroid/view/View;)V",
        "title",
        "menuIcon",
        "Lkotlin/Function1;",
        "payload",
        "C",
        "(IILkotlin/jvm/functions/Function1;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "summary",
        "",
        "email",
        "F",
        "(ILjava/lang/Integer;Ljava/lang/String;I)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "marginVertical",
        "marginHorizontal",
        "iconSize",
        "Landroid/widget/FrameLayout;",
        "A",
        "(IIILandroidx/drawerlayout/widget/DrawerLayout;I)Landroid/widget/FrameLayout;",
        "e",
        "Landroid/widget/LinearLayout;",
        "topMenu",
        "i",
        "middleMenu",
        "j",
        "bottomMenu",
        "k",
        "topSideBar",
        "l",
        "middleSideBar",
        "m",
        "bottomSideBar",
        "Ljava/util/LinkedHashMap;",
        "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$a;",
        "Lkotlin/collections/LinkedHashMap;",
        "n",
        "Ljava/util/LinkedHashMap;",
        "getMenuItemMap$annotations",
        "menuItemMap",
        "o",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "selectedMenuItem",
        "p",
        "sideBarItemVerticalMargin",
        "q",
        "sideBarIconVerticalMargin",
        "r",
        "sideBarIconHorizontalMargin",
        "s",
        "topSideBarIconVerticalMargin",
        "t",
        "topSideBarIconHorizontalMargin",
        "u",
        "sideBarIconVerticalPadding",
        "v",
        "sideBarIconHorizontalPadding",
        "w",
        "sideBarIconSize",
        "x",
        "topSideBarIconSize",
        "y",
        "sideBarPaddingTop",
        "sideBarPaddingBottom",
        "sideBarPaddingStart",
        "B",
        "sideBarPaddingEnd",
        "D",
        "menuItemSelectedBackground",
        "E",
        "sideBarItemSelectedBackground",
        "itemLayout",
        "topItemLayout",
        "selectedIconColor",
        "topSideBarSummaryColor",
        "a",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public A:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public B:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public C:I

.field public D:I

.field public E:I

.field public F:I

.field public G:I
    .annotation build Landroidx/annotation/LayoutRes;
    .end annotation
.end field

.field public H:I
    .annotation build Landroidx/annotation/LayoutRes;
    .end annotation
.end field

.field public I:I
    .annotation build Landroidx/annotation/ColorInt;
    .end annotation
.end field

.field public J:I
    .annotation build Landroidx/annotation/ColorRes;
    .end annotation
.end field

.field public e:Landroid/widget/LinearLayout;

.field public i:Landroid/widget/LinearLayout;

.field public j:Landroid/widget/LinearLayout;

.field public k:Landroid/widget/LinearLayout;

.field public l:Landroid/widget/LinearLayout;

.field public m:Landroid/widget/LinearLayout;

.field public n:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
            "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$a;",
            ">;"
        }
    .end annotation
.end field

.field public o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

.field public p:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public q:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public r:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public s:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public t:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public u:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public v:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public w:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public x:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public y:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public z:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/material/navigation/NavigationView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->n:Ljava/util/LinkedHashMap;

    .line 5
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    .line 6
    sget v0, Ll2/f;->n:I

    invoke-virtual {p1, v0, p0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 7
    invoke-virtual {p0, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->G(Landroid/util/AttributeSet;I)V

    .line 8
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->J()V

    .line 9
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->K()V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    const/4 p3, 0x0

    .line 2
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public static final B(Landroidx/drawerlayout/widget/DrawerLayout;Landroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    const p1, 0x800003

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroidx/drawerlayout/widget/DrawerLayout;->openDrawer(I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public static final D(Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Landroid/view/View;)V
    .locals 1

    .line 1
    const-string v0, "$payload"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "this$0"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$this_apply"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p3}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p0, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->T(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static final E(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;Landroid/view/View;Z)V
    .locals 0

    .line 1
    const-string p2, "$this_apply"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "this$0"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    if-eqz p3, :cond_0

    .line 12
    .line 13
    iget p1, p1, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->C:I

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object p2, p1, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 20
    .line 21
    invoke-static {p2, p0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-eqz p2, :cond_1

    .line 26
    .line 27
    iget p1, p1, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->D:I

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 30
    .line 31
    .line 32
    :cond_1
    :goto_0
    return-void
.end method

.method public static final R(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    const-string p3, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p3, "<anonymous parameter 0>"

    .line 7
    .line 8
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "destination"

    .line 12
    .line 13
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->n:Ljava/util/LinkedHashMap;

    .line 17
    .line 18
    new-instance p3, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$d;

    .line 19
    .line 20
    invoke-direct {p3, p2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$d;-><init>(Landroidx/navigation/NavDestination;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p1, p3}, LA2/o;->a(Ljava/util/Map;Lkotlin/jvm/functions/Function2;)Ljava/util/Map$Entry;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 p1, 0x0

    .line 37
    :goto_0
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->T(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public static synthetic a(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;Landroid/view/View;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->E(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;Landroid/view/View;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->D(Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->R(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Landroidx/drawerlayout/widget/DrawerLayout;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->B(Landroidx/drawerlayout/widget/DrawerLayout;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic e(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->G:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic f(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->C:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic g(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->D:I

    .line 2
    .line 3
    return-void
.end method

.method private static synthetic getMenuItemMap$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic h(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->I:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->r:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic j(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->v:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic k(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->w:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic l(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->q:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic m(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->u:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic n(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->E:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic o(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->F:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic p(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->p:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic q(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->z:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic r(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->B:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic s(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->A:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic t(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->y:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic u(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->H:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic v(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->t:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic w(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->x:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic x(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->s:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic y(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->J:I

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final A(IIILandroidx/drawerlayout/widget/DrawerLayout;I)Landroid/widget/FrameLayout;
    .locals 4
    .param p1    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/DimenRes;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/DimenRes;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Landroidx/annotation/DimenRes;
        .end annotation
    .end param

    .line 1
    new-instance v0, Landroid/widget/FrameLayout;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->u:I

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    iget v3, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->v:I

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    invoke-virtual {v0, v2, v1, v2, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 39
    .line 40
    .line 41
    new-instance v1, Landroid/widget/ImageView;

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-direct {v1, v2}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 51
    .line 52
    .line 53
    new-instance p1, Ls4/b;

    .line 54
    .line 55
    invoke-direct {p1, p4}, Ls4/b;-><init>(Landroidx/drawerlayout/widget/DrawerLayout;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 59
    .line 60
    .line 61
    const/4 p1, 0x0

    .line 62
    invoke-virtual {v1, p1}, Landroid/view/View;->setFocusable(Z)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, p1}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1, p5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object p4

    .line 84
    invoke-virtual {p4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 85
    .line 86
    .line 87
    move-result-object p4

    .line 88
    invoke-virtual {p4, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 93
    .line 94
    .line 95
    move-result-object p4

    .line 96
    invoke-virtual {p4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 97
    .line 98
    .line 99
    move-result-object p4

    .line 100
    invoke-virtual {p4, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 101
    .line 102
    .line 103
    move-result p3

    .line 104
    new-instance p4, Landroid/widget/FrameLayout$LayoutParams;

    .line 105
    .line 106
    invoke-direct {p4, p1, p1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p4, p3, p2, p3, p2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v1, p4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 113
    .line 114
    .line 115
    return-object v0
.end method

.method public final C(IILkotlin/jvm/functions/Function1;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;
    .locals 10
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/view/View;",
            "Lm6/E;",
            ">;)",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->G:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, v2

    .line 16
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1, v0, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move-object v0, v2

    .line 36
    :goto_1
    instance-of v1, v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 37
    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    move-object v0, v2

    .line 44
    :goto_2
    if-nez v0, :cond_3

    .line 45
    .line 46
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    const-string v1, "getContext(...)"

    .line 53
    .line 54
    invoke-static {v4, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const/16 v8, 0xe

    .line 58
    .line 59
    const/4 v9, 0x0

    .line 60
    const/4 v5, 0x0

    .line 61
    const/4 v6, 0x0

    .line 62
    const/4 v7, 0x0

    .line 63
    move-object v3, v0

    .line 64
    invoke-direct/range {v3 .. v9}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    const/4 v1, 0x0

    .line 68
    const/4 v3, 0x2

    .line 69
    invoke-static {v0, p2, v1, v3, v2}, Lj4/d$a;->a(Lj4/d;IZILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitleSingleLine(Z)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitleMaxLines(I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(I)V

    .line 79
    .line 80
    .line 81
    iget p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->C:I

    .line 82
    .line 83
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 84
    .line 85
    .line 86
    const/4 p1, 0x1

    .line 87
    invoke-virtual {v0, p1}, Landroid/view/View;->setFocusable(Z)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, p1}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v2}, Landroid/view/View;->setStateListAnimator(Landroid/animation/StateListAnimator;)V

    .line 94
    .line 95
    .line 96
    new-instance p1, Ls4/c;

    .line 97
    .line 98
    invoke-direct {p1, p3, p0, v0}, Ls4/c;-><init>(Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 102
    .line 103
    .line 104
    new-instance p1, Ls4/d;

    .line 105
    .line 106
    invoke-direct {p1, v0, p0}, Ls4/d;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 110
    .line 111
    .line 112
    return-object v0
.end method

.method public final F(ILjava/lang/Integer;Ljava/lang/String;I)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;
    .locals 10
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Integer;
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param

    .line 1
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->H:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, v2

    .line 16
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1, v0, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move-object v0, v2

    .line 36
    :goto_1
    instance-of v1, v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 37
    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    move-object v0, v2

    .line 44
    :goto_2
    if-nez v0, :cond_3

    .line 45
    .line 46
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    const-string v1, "getContext(...)"

    .line 53
    .line 54
    invoke-static {v4, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const/16 v8, 0xe

    .line 58
    .line 59
    const/4 v9, 0x0

    .line 60
    const/4 v5, 0x0

    .line 61
    const/4 v6, 0x0

    .line 62
    const/4 v7, 0x0

    .line 63
    move-object v3, v0

    .line 64
    invoke-direct/range {v3 .. v9}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    const/4 v1, 0x2

    .line 68
    const/4 v3, 0x0

    .line 69
    invoke-static {v0, p4, v3, v1, v2}, Lj4/d$a;->a(Lj4/d;IZILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(I)V

    .line 73
    .line 74
    .line 75
    iget p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->x:I

    .line 76
    .line 77
    if-eqz p1, :cond_4

    .line 78
    .line 79
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iget p4, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->x:I

    .line 88
    .line 89
    invoke-virtual {p1, p4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setStartIconSize(I)V

    .line 94
    .line 95
    .line 96
    :cond_4
    iget p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->J:I

    .line 97
    .line 98
    if-eqz p1, :cond_5

    .line 99
    .line 100
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummaryColor(I)V

    .line 101
    .line 102
    .line 103
    :cond_5
    if-eqz p3, :cond_6

    .line 104
    .line 105
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    if-lez p1, :cond_6

    .line 110
    .line 111
    invoke-virtual {v0, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_6
    if-eqz p2, :cond_7

    .line 116
    .line 117
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-virtual {p2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    :cond_7
    :goto_3
    iget p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->C:I

    .line 133
    .line 134
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0, v3}, Landroid/view/View;->setFocusable(Z)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0, v3}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 141
    .line 142
    .line 143
    return-object v0
.end method

.method public final G(Landroid/util/AttributeSet;I)V
    .locals 8
    .param p2    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "getContext(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v2, Ll2/i;->d6:[I

    .line 11
    .line 12
    const-string v1, "TvNavigationDrawerView"

    .line 13
    .line 14
    invoke-static {v2, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v5, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$b;

    .line 18
    .line 19
    invoke-direct {v5, p0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$b;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;)V

    .line 20
    .line 21
    .line 22
    const/16 v6, 0x8

    .line 23
    .line 24
    const/4 v7, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    move-object v1, p1

    .line 27
    move v3, p2

    .line 28
    invoke-static/range {v0 .. v7}, LB2/j;->d(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final H(Ljava/util/List;Landroidx/drawerlayout/widget/DrawerLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ls4/f;",
            ">;",
            "Landroidx/drawerlayout/widget/DrawerLayout;",
            "Landroid/widget/LinearLayout;",
            "Landroid/widget/LinearLayout;",
            ")V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    move v1, v0

    .line 9
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_4

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    add-int/lit8 v3, v1, 0x1

    .line 20
    .line 21
    if-gez v1, :cond_0

    .line 22
    .line 23
    invoke-static {}, Ln6/q;->w()V

    .line 24
    .line 25
    .line 26
    :cond_0
    check-cast v2, Ls4/f;

    .line 27
    .line 28
    invoke-virtual {v2}, Ls4/f;->d()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    invoke-virtual {v2}, Ls4/f;->a()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    new-instance v6, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$c;

    .line 37
    .line 38
    invoke-direct {v6, v2, p2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$c;-><init>(Ls4/f;Landroidx/drawerlayout/widget/DrawerLayout;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v4, v5, v6}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->C(IILkotlin/jvm/functions/Function1;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v2}, Ls4/f;->a()I

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    iget v7, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->q:I

    .line 50
    .line 51
    iget v8, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->r:I

    .line 52
    .line 53
    iget v10, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->w:I

    .line 54
    .line 55
    move-object v5, p0

    .line 56
    move-object v9, p2

    .line 57
    invoke-virtual/range {v5 .. v10}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->A(IIILandroidx/drawerlayout/widget/DrawerLayout;I)Landroid/widget/FrameLayout;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    iget v7, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->p:I

    .line 70
    .line 71
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    new-instance v7, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 76
    .line 77
    const/4 v8, -0x1

    .line 78
    const/4 v9, -0x2

    .line 79
    invoke-direct {v7, v8, v9}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(II)V

    .line 80
    .line 81
    .line 82
    if-nez v1, :cond_1

    .line 83
    .line 84
    move v6, v0

    .line 85
    :cond_1
    invoke-virtual {v7, v0, v6, v0, v0}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 86
    .line 87
    .line 88
    if-eqz p3, :cond_2

    .line 89
    .line 90
    invoke-virtual {p3, v4, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 91
    .line 92
    .line 93
    :cond_2
    if-eqz p4, :cond_3

    .line 94
    .line 95
    invoke-virtual {p4, v5, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 96
    .line 97
    .line 98
    :cond_3
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->n:Ljava/util/LinkedHashMap;

    .line 99
    .line 100
    new-instance v6, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$a;

    .line 101
    .line 102
    invoke-virtual {v2}, Ls4/f;->c()Lkotlin/jvm/functions/Function1;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    invoke-virtual {v2}, Ls4/f;->b()Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-direct {v6, v7, v5, v2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$a;-><init>(Lkotlin/jvm/functions/Function1;Landroid/view/View;Ljava/lang/Integer;)V

    .line 111
    .line 112
    .line 113
    invoke-interface {v1, v4, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move v1, v3

    .line 117
    goto :goto_0

    .line 118
    :cond_4
    return-void
.end method

.method public final I(Ljava/util/List;Landroidx/drawerlayout/widget/DrawerLayout;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ls4/e;",
            ">;",
            "Landroidx/drawerlayout/widget/DrawerLayout;",
            ")V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ls4/e;

    .line 18
    .line 19
    invoke-virtual {v0}, Ls4/e;->d()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-virtual {v0}, Ls4/e;->c()Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v0}, Ls4/e;->a()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v0}, Ls4/e;->b()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    invoke-virtual {p0, v1, v2, v3, v4}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->F(ILjava/lang/Integer;Ljava/lang/String;I)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->x:I

    .line 40
    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    :goto_1
    move v8, v2

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->w:I

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :goto_2
    invoke-virtual {v0}, Ls4/e;->b()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    iget v5, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->s:I

    .line 53
    .line 54
    iget v6, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->t:I

    .line 55
    .line 56
    move-object v3, p0

    .line 57
    move-object v7, p2

    .line 58
    invoke-virtual/range {v3 .. v8}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->A(IIILandroidx/drawerlayout/widget/DrawerLayout;I)Landroid/widget/FrameLayout;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->e:Landroid/widget/LinearLayout;

    .line 63
    .line 64
    if-eqz v2, :cond_2

    .line 65
    .line 66
    new-instance v3, Landroid/view/ViewGroup$LayoutParams;

    .line 67
    .line 68
    const/4 v4, -0x1

    .line 69
    const/4 v5, -0x2

    .line 70
    invoke-direct {v3, v4, v5}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2, v1, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 74
    .line 75
    .line 76
    :cond_2
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->k:Landroid/widget/LinearLayout;

    .line 77
    .line 78
    if-eqz v1, :cond_0

    .line 79
    .line 80
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    return-void
.end method

.method public final J()V
    .locals 1

    .line 1
    sget v0, Ll2/e;->c0:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/widget/LinearLayout;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->e:Landroid/widget/LinearLayout;

    .line 10
    .line 11
    sget v0, Ll2/e;->H:I

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroid/widget/LinearLayout;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->i:Landroid/widget/LinearLayout;

    .line 20
    .line 21
    sget v0, Ll2/e;->b:I

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroid/widget/LinearLayout;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->j:Landroid/widget/LinearLayout;

    .line 30
    .line 31
    return-void
.end method

.method public final K()V
    .locals 6

    .line 1
    sget v0, Ll2/e;->E:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->A:I

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget v3, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->y:I

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    iget v4, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->B:I

    .line 46
    .line 47
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    iget v5, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->z:I

    .line 60
    .line 61
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/view/View;->setPadding(IIII)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final L(Landroid/view/View;)V
    .locals 1

    .line 1
    sget v0, Ll2/e;->b0:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/widget/LinearLayout;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->k:Landroid/widget/LinearLayout;

    .line 10
    .line 11
    sget v0, Ll2/e;->F:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroid/widget/LinearLayout;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->l:Landroid/widget/LinearLayout;

    .line 20
    .line 21
    sget v0, Ll2/e;->a:I

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Landroid/widget/LinearLayout;

    .line 28
    .line 29
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->m:Landroid/widget/LinearLayout;

    .line 30
    .line 31
    return-void
.end method

.method public final M(Landroid/view/View;Z)Landroid/view/View;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->n:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return-object v1

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->n:Ljava/util/LinkedHashMap;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/AbstractMap;->size()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v2, 0x1

    .line 18
    if-ne v0, v2, :cond_1

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->n:Ljava/util/LinkedHashMap;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v3, "<get-keys>(...)"

    .line 28
    .line 29
    invoke-static {v0, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0, p1}, Ln6/q;->q0(Ljava/lang/Iterable;Ljava/lang/Object;)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    const/4 v0, 0x0

    .line 37
    if-eqz p2, :cond_2

    .line 38
    .line 39
    add-int/2addr p1, v2

    .line 40
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->n:Ljava/util/LinkedHashMap;

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/util/AbstractMap;->size()I

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    sub-int/2addr p2, v2

    .line 47
    invoke-static {p1, v0, p2}, LH6/l;->i(III)I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    sub-int/2addr p1, v2

    .line 53
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->n:Ljava/util/LinkedHashMap;

    .line 54
    .line 55
    invoke-virtual {p2}, Ljava/util/AbstractMap;->size()I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    sub-int/2addr p2, v2

    .line 60
    invoke-static {p1, v0, p2}, LH6/l;->i(III)I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    :goto_0
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->n:Ljava/util/LinkedHashMap;

    .line 65
    .line 66
    invoke-virtual {p2}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-static {p2, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-static {p2, p1}, Ln6/q;->h0(Ljava/lang/Iterable;I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 78
    .line 79
    if-eqz p1, :cond_3

    .line 80
    .line 81
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 82
    .line 83
    .line 84
    move-object v1, p1

    .line 85
    :cond_3
    return-object v1
.end method

.method public N(ILandroid/view/KeyEvent;Landroidx/drawerlayout/widget/DrawerLayout;)Z
    .locals 6

    .line 1
    const p1, 0x800003

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    invoke-virtual {p3, p1}, Landroidx/drawerlayout/widget/DrawerLayout;->isDrawerVisible(I)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    return v0

    .line 14
    :cond_0
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->n:Ljava/util/LinkedHashMap;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, "<get-keys>(...)"

    .line 21
    .line 22
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    const/4 v4, 0x0

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    move-object v5, v3

    .line 41
    check-cast v5, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 42
    .line 43
    invoke-virtual {v5}, Landroid/view/View;->hasFocus()Z

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    if-eqz v5, :cond_1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    move-object v3, v4

    .line 51
    :goto_0
    check-cast v3, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 52
    .line 53
    if-eqz v3, :cond_3

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    iget-object v3, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 57
    .line 58
    if-eqz v3, :cond_4

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_4
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->n:Ljava/util/LinkedHashMap;

    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-static {v1}, Ln6/q;->n0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    move-object v3, v1

    .line 75
    check-cast v3, Landroid/view/View;

    .line 76
    .line 77
    :goto_1
    if-eqz p2, :cond_5

    .line 78
    .line 79
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    goto :goto_2

    .line 88
    :cond_5
    move-object p2, v4

    .line 89
    :goto_2
    const/4 v1, 0x1

    .line 90
    if-nez p2, :cond_6

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    const/16 v5, 0x14

    .line 98
    .line 99
    if-ne v2, v5, :cond_7

    .line 100
    .line 101
    invoke-virtual {p0, v3, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->M(Landroid/view/View;Z)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    return v1

    .line 105
    :cond_7
    :goto_3
    if-nez p2, :cond_8

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_8
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    const/16 v5, 0x13

    .line 113
    .line 114
    if-ne v2, v5, :cond_9

    .line 115
    .line 116
    invoke-virtual {p0, v3, v0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->M(Landroid/view/View;Z)Landroid/view/View;

    .line 117
    .line 118
    .line 119
    return v1

    .line 120
    :cond_9
    :goto_4
    if-nez p2, :cond_a

    .line 121
    .line 122
    goto :goto_5

    .line 123
    :cond_a
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    const/16 v5, 0x17

    .line 128
    .line 129
    if-ne v2, v5, :cond_b

    .line 130
    .line 131
    goto :goto_6

    .line 132
    :cond_b
    :goto_5
    if-nez p2, :cond_c

    .line 133
    .line 134
    goto :goto_7

    .line 135
    :cond_c
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 136
    .line 137
    .line 138
    move-result p2

    .line 139
    const/16 v2, 0x42

    .line 140
    .line 141
    if-ne p2, v2, :cond_10

    .line 142
    .line 143
    :goto_6
    if-eqz v3, :cond_e

    .line 144
    .line 145
    instance-of p2, v3, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 146
    .line 147
    if-eqz p2, :cond_d

    .line 148
    .line 149
    move-object v4, v3

    .line 150
    check-cast v4, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 151
    .line 152
    :cond_d
    invoke-virtual {p0, v4}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->T(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V

    .line 153
    .line 154
    .line 155
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->n:Ljava/util/LinkedHashMap;

    .line 156
    .line 157
    invoke-interface {p2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p2

    .line 161
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$a;

    .line 162
    .line 163
    if-eqz p2, :cond_e

    .line 164
    .line 165
    invoke-virtual {p2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$a;->b()Lkotlin/jvm/functions/Function1;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    if-eqz p2, :cond_e

    .line 170
    .line 171
    invoke-interface {p2, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    :cond_e
    if-eqz p3, :cond_f

    .line 175
    .line 176
    invoke-virtual {p3, p1}, Landroidx/drawerlayout/widget/DrawerLayout;->closeDrawer(I)V

    .line 177
    .line 178
    .line 179
    :cond_f
    return v1

    .line 180
    :cond_10
    :goto_7
    return v0
.end method

.method public O()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->n:Ljava/util/LinkedHashMap;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "<get-keys>(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Ln6/q;->n0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroid/view/View;

    .line 22
    .line 23
    :goto_0
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public P()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->n:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "<get-keys>(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Ln6/q;->n0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->callOnClick()Z

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->T(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public Q(Ljava/util/List;Ljava/util/List;Ljava/util/List;Landroidx/drawerlayout/widget/DrawerLayout;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ls4/e;",
            ">;",
            "Ljava/util/List<",
            "Ls4/f;",
            ">;",
            "Ljava/util/List<",
            "Ls4/f;",
            ">;",
            "Landroidx/drawerlayout/widget/DrawerLayout;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->z()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v1, "getRootView(...)"

    .line 9
    .line 10
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->L(Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1, p4}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->I(Ljava/util/List;Landroidx/drawerlayout/widget/DrawerLayout;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->i:Landroid/widget/LinearLayout;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->l:Landroid/widget/LinearLayout;

    .line 22
    .line 23
    invoke-virtual {p0, p2, p4, p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->H(Ljava/util/List;Landroidx/drawerlayout/widget/DrawerLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->j:Landroid/widget/LinearLayout;

    .line 27
    .line 28
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->m:Landroid/widget/LinearLayout;

    .line 29
    .line 30
    invoke-virtual {p0, p3, p4, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->H(Ljava/util/List;Landroidx/drawerlayout/widget/DrawerLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->n:Ljava/util/LinkedHashMap;

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-string p2, "<get-keys>(...)"

    .line 40
    .line 41
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p1}, Ln6/q;->n0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 49
    .line 50
    if-eqz p1, :cond_0

    .line 51
    .line 52
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->T(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V

    .line 55
    .line 56
    .line 57
    :cond_0
    return-void
.end method

.method public final S(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;III)V
    .locals 1
    .param p2    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/ColorInt;
        .end annotation
    .end param

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setSelected(Z)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->n:Ljava/util/LinkedHashMap;

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$a;

    .line 19
    .line 20
    if-eqz p1, :cond_4

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$a;->c()Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_4

    .line 27
    .line 28
    invoke-virtual {p1, p3}, Landroid/view/View;->setBackgroundResource(I)V

    .line 29
    .line 30
    .line 31
    instance-of p2, p1, Landroid/view/ViewGroup;

    .line 32
    .line 33
    const/4 p3, 0x0

    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    check-cast p1, Landroid/view/ViewGroup;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move-object p1, p3

    .line 40
    :goto_1
    if-eqz p1, :cond_2

    .line 41
    .line 42
    invoke-static {p1}, Landroidx/core/view/ViewGroupKt;->getChildren(Landroid/view/ViewGroup;)LU7/h;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    invoke-static {p1}, LU7/k;->r(LU7/h;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Landroid/view/View;

    .line 53
    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    instance-of p2, p1, Landroid/widget/ImageView;

    .line 57
    .line 58
    if-eqz p2, :cond_2

    .line 59
    .line 60
    move-object p3, p1

    .line 61
    check-cast p3, Landroid/widget/ImageView;

    .line 62
    .line 63
    :cond_2
    if-eqz p4, :cond_3

    .line 64
    .line 65
    if-eqz p3, :cond_4

    .line 66
    .line 67
    invoke-virtual {p3, p4}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_3
    if-eqz p3, :cond_4

    .line 72
    .line 73
    invoke-virtual {p3}, Landroid/widget/ImageView;->clearColorFilter()V

    .line 74
    .line 75
    .line 76
    :cond_4
    :goto_2
    return-void
.end method

.method public final T(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->C:I

    .line 9
    .line 10
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->E:I

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-virtual {p0, v0, v1, v2, v3}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->S(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;III)V

    .line 14
    .line 15
    .line 16
    :cond_1
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->D:I

    .line 17
    .line 18
    iget v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->F:I

    .line 19
    .line 20
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->I:I

    .line 21
    .line 22
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->S(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;III)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 26
    .line 27
    return-void
.end method

.method public setupWithNavController(Landroidx/navigation/NavController;)V
    .locals 1

    .line 1
    const-string v0, "controller"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls4/a;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Ls4/a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroidx/navigation/NavController;->addOnDestinationChangedListener(Landroidx/navigation/NavController$OnDestinationChangedListener;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final z()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->e:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->i:Landroid/widget/LinearLayout;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->j:Landroid/widget/LinearLayout;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 20
    .line 21
    .line 22
    :cond_2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->k:Landroid/widget/LinearLayout;

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 27
    .line 28
    .line 29
    :cond_3
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->l:Landroid/widget/LinearLayout;

    .line 30
    .line 31
    if-eqz v0, :cond_4

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 34
    .line 35
    .line 36
    :cond_4
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->m:Landroid/widget/LinearLayout;

    .line 37
    .line 38
    if-eqz v0, :cond_5

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 41
    .line 42
    .line 43
    :cond_5
    return-void
.end method
