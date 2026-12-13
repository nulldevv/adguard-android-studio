.class public final LN4/N;
.super Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;
.source "RVFastScroller.kt"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$OnItemTouchListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN4/N$c;,
        LN4/N$d;,
        LN4/N$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008,\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0003:\u0012<B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0010\u0008\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0011J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\'\u0010\'\u001a\u00020\t2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020&H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\r\u0010)\u001a\u00020\t\u00a2\u0006\u0004\u0008)\u0010\u000eJ\u0017\u0010*\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008*\u0010+J\u0017\u0010,\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u0017\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008/\u00100J\u000f\u00101\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u00081\u0010\u000eJ\u0017\u00103\u001a\u00020\t2\u0006\u00102\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u00083\u0010\u0011J\u000f\u00104\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u00084\u0010\u000eJ\u0017\u00105\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u00085\u00100R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u00107R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u00109R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010;R\u0014\u0010=\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u00109R\u0014\u0010?\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u00109R\u0014\u0010A\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u00109R\u0016\u0010D\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR\u0016\u0010F\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u00109R\u0016\u0010G\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00084\u0010CR\u0016\u0010I\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008H\u00109R\u0016\u0010J\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u00109R\u0016\u0010K\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u00109R\u0016\u0010M\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u00109R\u0016\u0010N\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u00109R\u0016\u0010O\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00085\u00109R\u0016\u0010R\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u001b\u0010W\u001a\u00020S8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008T\u0010U\u001a\u0004\u0008H\u0010VR\u0016\u0010Y\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008X\u0010CR\u001c\u0010^\u001a\n [*\u0004\u0018\u00010Z0Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\\\u0010]R\u0016\u0010`\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008_\u00109R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008b\u0010cR\u0016\u0010f\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008e\u0010CR\u0016\u0010g\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010C\u00a8\u0006h"
    }
    d2 = {
        "LN4/N;",
        "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;",
        "Landroidx/recyclerview/widget/RecyclerView$OnItemTouchListener;",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "rv",
        "",
        "colorNormal",
        "colorPressed",
        "Lkotlin/Function0;",
        "Le7/E;",
        "onScrollStarted",
        "<init>",
        "(Landroidx/recyclerview/widget/RecyclerView;IILt7/a;)V",
        "requestRedraw",
        "()V",
        "st",
        "setState",
        "(I)V",
        "d",
        "hide",
        "",
        "x",
        "y",
        "",
        "isPointInsideVerticalThumb",
        "(FF)Z",
        "Landroid/view/MotionEvent;",
        "me",
        "onInterceptTouchEvent",
        "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z",
        "onTouchEvent",
        "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V",
        "disallowIntercept",
        "onRequestDisallowInterceptTouchEvent",
        "(Z)V",
        "Landroid/graphics/Canvas;",
        "canvas",
        "parent",
        "Landroidx/recyclerview/widget/RecyclerView$State;",
        "onDrawOver",
        "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V",
        "show",
        "l",
        "(Landroid/view/MotionEvent;)Z",
        "m",
        "(Landroid/view/MotionEvent;)V",
        "ratio",
        "o",
        "(F)V",
        "cancelHide",
        "delay",
        "resetHideDelay",
        "j",
        "p",
        "a",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "b",
        "I",
        "c",
        "Lt7/a;",
        "e",
        "thumbWidth",
        "f",
        "touchWidth",
        "g",
        "padding",
        "h",
        "F",
        "thumbY",
        "i",
        "thumbHeight",
        "thumbScrollRange",
        "k",
        "rvWidth",
        "rvHeight",
        "rvPaddingTop",
        "n",
        "rvPaddingBottom",
        "scrollableRange",
        "state",
        "q",
        "Z",
        "needRecompute",
        "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;",
        "r",
        "Le7/g;",
        "()Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;",
        "layoutManager",
        "s",
        "alpha",
        "Landroid/animation/ValueAnimator;",
        "kotlin.jvm.PlatformType",
        "t",
        "Landroid/animation/ValueAnimator;",
        "showHideAnimator",
        "u",
        "animationState",
        "Ljava/lang/Runnable;",
        "v",
        "Ljava/lang/Runnable;",
        "hideRunnable",
        "w",
        "lastRawY",
        "pendingScrollOffset",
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
.field public static final y:LN4/N$e;


# instance fields
.field public final a:Landroidx/recyclerview/widget/RecyclerView;

.field public final b:I

.field public final c:I

.field public final d:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final e:I

.field public final f:I

.field public final g:I

.field public h:F

.field public i:I

.field public j:F

.field public k:I

.field public l:I

.field public m:I

.field public n:I

.field public o:I

.field public p:I

.field public q:Z

.field public final r:Le7/g;

.field public s:F

.field public final t:Landroid/animation/ValueAnimator;

.field public u:I

.field public final v:Ljava/lang/Runnable;

.field public w:F

.field public x:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LN4/N$e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LN4/N$e;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LN4/N;->y:LN4/N$e;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView;IILt7/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "II",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "rv"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    iput p2, p0, LN4/N;->b:I

    .line 12
    .line 13
    iput p3, p0, LN4/N;->c:I

    .line 14
    .line 15
    iput-object p4, p0, LN4/N;->d:Lt7/a;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    const-string p3, "getContext(...)"

    .line 22
    .line 23
    invoke-static {p2, p3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sget p4, Li3/b;->r1:I

    .line 27
    .line 28
    invoke-static {p2, p4}, Ly3/f;->b(Landroid/content/Context;I)F

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    float-to-int p2, p2

    .line 33
    iput p2, p0, LN4/N;->e:I

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-static {p2, p3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    sget p4, Li3/b;->s1:I

    .line 43
    .line 44
    invoke-static {p2, p4}, Ly3/f;->b(Landroid/content/Context;I)F

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    float-to-int p2, p2

    .line 49
    iput p2, p0, LN4/N;->f:I

    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-static {p2, p3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    sget p3, Li3/b;->t1:I

    .line 59
    .line 60
    invoke-static {p2, p3}, Ly3/f;->b(Landroid/content/Context;I)F

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    float-to-int p2, p2

    .line 65
    iput p2, p0, LN4/N;->g:I

    .line 66
    .line 67
    const/4 p2, 0x1

    .line 68
    iput-boolean p2, p0, LN4/N;->q:Z

    .line 69
    .line 70
    new-instance p2, LN4/N$f;

    .line 71
    .line 72
    invoke-direct {p2, p0}, LN4/N$f;-><init>(LN4/N;)V

    .line 73
    .line 74
    .line 75
    invoke-static {p2}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    iput-object p2, p0, LN4/N;->r:Le7/g;

    .line 80
    .line 81
    const/high16 p2, 0x3f800000    # 1.0f

    .line 82
    .line 83
    iput p2, p0, LN4/N;->s:F

    .line 84
    .line 85
    const/4 p2, 0x2

    .line 86
    new-array p2, p2, [F

    .line 87
    .line 88
    fill-array-data p2, :array_0

    .line 89
    .line 90
    .line 91
    invoke-static {p2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    new-instance p3, LN4/N$c;

    .line 96
    .line 97
    invoke-direct {p3, p0}, LN4/N$c;-><init>(LN4/N;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p2, p3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 101
    .line 102
    .line 103
    new-instance p3, LN4/N$d;

    .line 104
    .line 105
    invoke-direct {p3, p0}, LN4/N$d;-><init>(LN4/N;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p2, p3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 109
    .line 110
    .line 111
    iput-object p2, p0, LN4/N;->t:Landroid/animation/ValueAnimator;

    .line 112
    .line 113
    new-instance p2, LN4/M;

    .line 114
    .line 115
    invoke-direct {p2, p0}, LN4/M;-><init>(LN4/N;)V

    .line 116
    .line 117
    .line 118
    iput-object p2, p0, LN4/N;->v:Ljava/lang/Runnable;

    .line 119
    .line 120
    const/4 p2, 0x0

    .line 121
    invoke-virtual {p1, p2}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1, p0}, Landroidx/recyclerview/widget/RecyclerView;->addItemDecoration(Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1, p0}, Landroidx/recyclerview/widget/RecyclerView;->addOnItemTouchListener(Landroidx/recyclerview/widget/RecyclerView$OnItemTouchListener;)V

    .line 128
    .line 129
    .line 130
    new-instance p2, LN4/N$a;

    .line 131
    .line 132
    invoke-direct {p2, p0}, LN4/N$a;-><init>(LN4/N;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->addOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$Adapter;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    if-eqz p1, :cond_0

    .line 143
    .line 144
    new-instance p2, LN4/N$b;

    .line 145
    .line 146
    invoke-direct {p2, p0}, LN4/N$b;-><init>(LN4/N;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->registerAdapterDataObserver(Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver;)V

    .line 150
    .line 151
    .line 152
    :cond_0
    return-void

    .line 153
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public static synthetic a(LN4/N;)V
    .locals 0

    .line 1
    invoke-static {p0}, LN4/N;->n(LN4/N;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic b(LN4/N;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LN4/N;->j()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic c(LN4/N;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(LN4/N;)Landroid/animation/ValueAnimator;
    .locals 0

    .line 1
    iget-object p0, p0, LN4/N;->t:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LN4/N;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LN4/N;->requestRedraw()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic f(LN4/N;F)V
    .locals 0

    .line 1
    iput p1, p0, LN4/N;->s:F

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic g(LN4/N;I)V
    .locals 0

    .line 1
    iput p1, p0, LN4/N;->u:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic h(LN4/N;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LN4/N;->q:Z

    .line 2
    .line 3
    return-void
.end method

.method private final hide(I)V
    .locals 5

    .line 1
    iget-object v0, p0, LN4/N;->t:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    iget v1, p0, LN4/N;->u:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x2

    .line 7
    if-ne v1, v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 10
    .line 11
    .line 12
    iput v3, p0, LN4/N;->u:I

    .line 13
    .line 14
    :cond_0
    iget v1, p0, LN4/N;->u:I

    .line 15
    .line 16
    if-ne v1, v3, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x3

    .line 19
    iput v1, p0, LN4/N;->u:I

    .line 20
    .line 21
    iget v1, p0, LN4/N;->s:F

    .line 22
    .line 23
    new-array v3, v3, [F

    .line 24
    .line 25
    const/4 v4, 0x0

    .line 26
    aput v1, v3, v4

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    aput v1, v3, v2

    .line 30
    .line 31
    invoke-virtual {v0, v3}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 32
    .line 33
    .line 34
    int-to-long v1, p1

    .line 35
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public static final synthetic i(LN4/N;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LN4/N;->setState(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final isPointInsideVerticalThumb(FF)Z
    .locals 3

    .line 1
    iget v0, p0, LN4/N;->m:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p0, LN4/N;->h:F

    .line 5
    .line 6
    add-float/2addr v0, v1

    .line 7
    iget v1, p0, LN4/N;->k:I

    .line 8
    .line 9
    iget v2, p0, LN4/N;->f:I

    .line 10
    .line 11
    sub-int/2addr v1, v2

    .line 12
    int-to-float v1, v1

    .line 13
    cmpl-float p1, p1, v1

    .line 14
    .line 15
    if-ltz p1, :cond_0

    .line 16
    .line 17
    cmpl-float p1, p2, v0

    .line 18
    .line 19
    if-ltz p1, :cond_0

    .line 20
    .line 21
    iget p1, p0, LN4/N;->i:I

    .line 22
    .line 23
    int-to-float p1, p1

    .line 24
    add-float/2addr v0, p1

    .line 25
    cmpg-float p1, p2, v0

    .line 26
    .line 27
    if-gez p1, :cond_0

    .line 28
    .line 29
    const/4 p1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p1, 0x0

    .line 32
    :goto_0
    return p1
.end method

.method public static final n(LN4/N;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/16 v0, 0x1f4

    .line 7
    .line 8
    invoke-direct {p0, v0}, LN4/N;->hide(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private final requestRedraw()V
    .locals 1

    .line 1
    iget-object v0, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final setState(I)V
    .locals 3

    .line 1
    iget v0, p0, LN4/N;->p:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x2

    .line 5
    if-ne v0, v2, :cond_0

    .line 6
    .line 7
    if-eq p1, v2, :cond_0

    .line 8
    .line 9
    iput-boolean v1, p0, LN4/N;->q:Z

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, LN4/N;->x:F

    .line 13
    .line 14
    :cond_0
    if-nez p1, :cond_1

    .line 15
    .line 16
    invoke-direct {p0}, LN4/N;->requestRedraw()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {p0}, LN4/N;->show()V

    .line 21
    .line 22
    .line 23
    :goto_0
    iget v0, p0, LN4/N;->p:I

    .line 24
    .line 25
    if-ne v0, v2, :cond_2

    .line 26
    .line 27
    if-eq p1, v2, :cond_2

    .line 28
    .line 29
    const/16 v0, 0xbb8

    .line 30
    .line 31
    invoke-virtual {p0, v0}, LN4/N;->resetHideDelay(I)V

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    if-ne p1, v1, :cond_3

    .line 36
    .line 37
    const/16 v0, 0x5dc

    .line 38
    .line 39
    invoke-virtual {p0, v0}, LN4/N;->resetHideDelay(I)V

    .line 40
    .line 41
    .line 42
    :cond_3
    :goto_1
    iput p1, p0, LN4/N;->p:I

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final cancelHide()V
    .locals 2

    .line 1
    iget-object v0, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    iget-object v1, p0, LN4/N;->v:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final j()V
    .locals 4

    .line 1
    iget v0, p0, LN4/N;->k:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, LN4/N;->l:I

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, LN4/N;->k:I

    .line 16
    .line 17
    iget-object v0, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, LN4/N;->l:I

    .line 24
    .line 25
    :cond_1
    iget-object v0, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput v0, p0, LN4/N;->m:I

    .line 32
    .line 33
    iget-object v0, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iput v0, p0, LN4/N;->n:I

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    iput-boolean v0, p0, LN4/N;->q:Z

    .line 43
    .line 44
    iget-object v1, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 45
    .line 46
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->computeVerticalScrollOffset()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    iget-object v2, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 51
    .line 52
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->computeVerticalScrollRange()I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    iget-object v3, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 57
    .line 58
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView;->computeVerticalScrollExtent()I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    sub-int/2addr v2, v3

    .line 63
    iput v2, p0, LN4/N;->o:I

    .line 64
    .line 65
    if-gtz v2, :cond_2

    .line 66
    .line 67
    invoke-direct {p0, v0}, LN4/N;->setState(I)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_2
    int-to-float v1, v1

    .line 72
    int-to-float v2, v2

    .line 73
    div-float/2addr v1, v2

    .line 74
    iget v2, p0, LN4/N;->l:I

    .line 75
    .line 76
    iget v3, p0, LN4/N;->m:I

    .line 77
    .line 78
    sub-int/2addr v2, v3

    .line 79
    iget v3, p0, LN4/N;->n:I

    .line 80
    .line 81
    sub-int/2addr v2, v3

    .line 82
    div-int/lit8 v3, v2, 0x3

    .line 83
    .line 84
    iput v3, p0, LN4/N;->i:I

    .line 85
    .line 86
    sub-int/2addr v2, v3

    .line 87
    if-gtz v2, :cond_3

    .line 88
    .line 89
    invoke-direct {p0, v0}, LN4/N;->setState(I)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_3
    int-to-float v0, v2

    .line 94
    iput v0, p0, LN4/N;->j:F

    .line 95
    .line 96
    invoke-virtual {p0, v1}, LN4/N;->p(F)V

    .line 97
    .line 98
    .line 99
    iget v0, p0, LN4/N;->p:I

    .line 100
    .line 101
    const/4 v1, 0x1

    .line 102
    if-eqz v0, :cond_4

    .line 103
    .line 104
    if-ne v0, v1, :cond_5

    .line 105
    .line 106
    :cond_4
    invoke-direct {p0, v1}, LN4/N;->setState(I)V

    .line 107
    .line 108
    .line 109
    :cond_5
    return-void
.end method

.method public final k()Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;
    .locals 1

    .line 1
    iget-object v0, p0, LN4/N;->r:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;

    .line 8
    .line 9
    return-object v0
.end method

.method public final l(Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    iget v0, p0, LN4/N;->p:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eq v0, v2, :cond_0

    .line 6
    .line 7
    return v1

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    invoke-direct {p0, v0, v3}, LN4/N;->isPointInsideVerticalThumb(FF)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    return v1

    .line 23
    :cond_1
    invoke-virtual {p0}, LN4/N;->cancelHide()V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x2

    .line 27
    invoke-direct {p0, v0}, LN4/N;->setState(I)V

    .line 28
    .line 29
    .line 30
    invoke-direct {p0}, LN4/N;->requestRedraw()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iput p1, p0, LN4/N;->w:F

    .line 38
    .line 39
    iget-object p1, p0, LN4/N;->d:Lt7/a;

    .line 40
    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    invoke-interface {p1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    :cond_2
    return v2
.end method

.method public final m(Landroid/view/MotionEvent;)V
    .locals 3

    .line 1
    iget v0, p0, LN4/N;->p:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_3

    .line 5
    .line 6
    iget v0, p0, LN4/N;->j:F

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    cmpg-float v0, v0, v1

    .line 10
    .line 11
    if-gtz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, LN4/N;->show()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget v0, p0, LN4/N;->w:F

    .line 22
    .line 23
    sub-float v0, p1, v0

    .line 24
    .line 25
    iput p1, p0, LN4/N;->w:F

    .line 26
    .line 27
    iget p1, p0, LN4/N;->h:F

    .line 28
    .line 29
    add-float/2addr v0, p1

    .line 30
    iget v2, p0, LN4/N;->j:F

    .line 31
    .line 32
    invoke-static {v0, v1, v2}, Lz7/l;->i(FFF)F

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    iput v0, p0, LN4/N;->h:F

    .line 37
    .line 38
    invoke-direct {p0}, LN4/N;->requestRedraw()V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 42
    .line 43
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->computeVerticalScrollRange()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    iget v1, p0, LN4/N;->l:I

    .line 48
    .line 49
    iget v2, p0, LN4/N;->m:I

    .line 50
    .line 51
    sub-int/2addr v1, v2

    .line 52
    iget v2, p0, LN4/N;->n:I

    .line 53
    .line 54
    sub-int/2addr v1, v2

    .line 55
    sub-int/2addr v0, v1

    .line 56
    if-gtz v0, :cond_1

    .line 57
    .line 58
    return-void

    .line 59
    :cond_1
    iget v1, p0, LN4/N;->x:F

    .line 60
    .line 61
    iget v2, p0, LN4/N;->h:F

    .line 62
    .line 63
    sub-float/2addr v2, p1

    .line 64
    iget p1, p0, LN4/N;->j:F

    .line 65
    .line 66
    div-float/2addr v2, p1

    .line 67
    int-to-float p1, v0

    .line 68
    mul-float/2addr v2, p1

    .line 69
    add-float/2addr v1, v2

    .line 70
    float-to-int p1, v1

    .line 71
    int-to-float v0, p1

    .line 72
    sub-float/2addr v1, v0

    .line 73
    iput v1, p0, LN4/N;->x:F

    .line 74
    .line 75
    if-eqz p1, :cond_3

    .line 76
    .line 77
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    iget v1, p0, LN4/N;->l:I

    .line 82
    .line 83
    if-le v0, v1, :cond_2

    .line 84
    .line 85
    iget p1, p0, LN4/N;->h:F

    .line 86
    .line 87
    iget v0, p0, LN4/N;->j:F

    .line 88
    .line 89
    div-float/2addr p1, v0

    .line 90
    invoke-virtual {p0, p1}, LN4/N;->o(F)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_2
    iget-object v0, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 95
    .line 96
    const/4 v1, 0x0

    .line 97
    invoke-virtual {v0, v1, p1}, Landroidx/recyclerview/widget/RecyclerView;->scrollBy(II)V

    .line 98
    .line 99
    .line 100
    :cond_3
    :goto_0
    return-void
.end method

.method public final o(F)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LN4/N;->k()Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, LN4/N;->k()Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastVisibleItemPosition()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    sub-int/2addr v1, v0

    .line 18
    iget-object v0, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$Adapter;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v2, 0x0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->getItemCount()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move v0, v2

    .line 33
    :goto_0
    sub-int/2addr v0, v1

    .line 34
    if-gtz v0, :cond_1

    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    int-to-float v1, v0

    .line 38
    mul-float/2addr v1, p1

    .line 39
    invoke-static {v1}, Lv7/a;->d(F)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-static {p1, v2, v0}, Lz7/l;->j(III)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    invoke-virtual {p0}, LN4/N;->k()Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0, p1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->scrollToPositionWithOffset(II)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public onDrawOver(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V
    .locals 8

    .line 1
    const-string v0, "canvas"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "parent"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p2, "st"

    .line 12
    .line 13
    invoke-static {p3, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget p2, p0, LN4/N;->k:I

    .line 17
    .line 18
    iget-object p3, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 19
    .line 20
    invoke-virtual {p3}, Landroid/view/View;->getWidth()I

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    const/4 v0, 0x1

    .line 25
    if-ne p2, p3, :cond_0

    .line 26
    .line 27
    iget p2, p0, LN4/N;->l:I

    .line 28
    .line 29
    iget-object p3, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 30
    .line 31
    invoke-virtual {p3}, Landroid/view/View;->getHeight()I

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    if-eq p2, p3, :cond_1

    .line 36
    .line 37
    :cond_0
    iget-object p2, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 38
    .line 39
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    iput p2, p0, LN4/N;->k:I

    .line 44
    .line 45
    iget-object p2, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 46
    .line 47
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    iput p2, p0, LN4/N;->l:I

    .line 52
    .line 53
    iput-boolean v0, p0, LN4/N;->q:Z

    .line 54
    .line 55
    :cond_1
    iget p2, p0, LN4/N;->m:I

    .line 56
    .line 57
    iget-object p3, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 58
    .line 59
    invoke-virtual {p3}, Landroid/view/View;->getPaddingTop()I

    .line 60
    .line 61
    .line 62
    move-result p3

    .line 63
    if-ne p2, p3, :cond_2

    .line 64
    .line 65
    iget p2, p0, LN4/N;->n:I

    .line 66
    .line 67
    iget-object p3, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 68
    .line 69
    invoke-virtual {p3}, Landroid/view/View;->getPaddingBottom()I

    .line 70
    .line 71
    .line 72
    move-result p3

    .line 73
    if-eq p2, p3, :cond_3

    .line 74
    .line 75
    :cond_2
    iput-boolean v0, p0, LN4/N;->q:Z

    .line 76
    .line 77
    :cond_3
    iget-boolean p2, p0, LN4/N;->q:Z

    .line 78
    .line 79
    if-eqz p2, :cond_4

    .line 80
    .line 81
    invoke-virtual {p0}, LN4/N;->j()V

    .line 82
    .line 83
    .line 84
    :cond_4
    iget p2, p0, LN4/N;->u:I

    .line 85
    .line 86
    if-eqz p2, :cond_7

    .line 87
    .line 88
    iget p2, p0, LN4/N;->p:I

    .line 89
    .line 90
    if-eqz p2, :cond_7

    .line 91
    .line 92
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 93
    .line 94
    .line 95
    iget p2, p0, LN4/N;->k:I

    .line 96
    .line 97
    iget p3, p0, LN4/N;->e:I

    .line 98
    .line 99
    sub-int/2addr p2, p3

    .line 100
    iget v0, p0, LN4/N;->g:I

    .line 101
    .line 102
    sub-int/2addr p2, v0

    .line 103
    int-to-float p2, p2

    .line 104
    iget v0, p0, LN4/N;->m:I

    .line 105
    .line 106
    int-to-float v0, v0

    .line 107
    iget v1, p0, LN4/N;->h:F

    .line 108
    .line 109
    add-float/2addr v0, v1

    .line 110
    iget v1, p0, LN4/N;->i:I

    .line 111
    .line 112
    int-to-float v1, v1

    .line 113
    add-float/2addr v1, v0

    .line 114
    int-to-float p3, p3

    .line 115
    add-float/2addr p3, p2

    .line 116
    invoke-virtual {p1, p2, v0, p3, v1}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    .line 117
    .line 118
    .line 119
    iget v2, p0, LN4/N;->p:I

    .line 120
    .line 121
    const/4 v3, 0x2

    .line 122
    if-ne v2, v3, :cond_5

    .line 123
    .line 124
    iget v2, p0, LN4/N;->c:I

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_5
    iget v2, p0, LN4/N;->b:I

    .line 128
    .line 129
    :goto_0
    iget v3, p0, LN4/N;->s:F

    .line 130
    .line 131
    const/high16 v4, 0x3f800000    # 1.0f

    .line 132
    .line 133
    cmpg-float v4, v3, v4

    .line 134
    .line 135
    if-nez v4, :cond_6

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_6
    const v4, 0xffffff

    .line 139
    .line 140
    .line 141
    and-int/2addr v4, v2

    .line 142
    ushr-int/lit8 v2, v2, 0x18

    .line 143
    .line 144
    int-to-float v2, v2

    .line 145
    mul-float/2addr v2, v3

    .line 146
    float-to-int v2, v2

    .line 147
    shl-int/lit8 v2, v2, 0x18

    .line 148
    .line 149
    or-int/2addr v2, v4

    .line 150
    :goto_1
    new-instance v3, Landroid/graphics/Paint;

    .line 151
    .line 152
    invoke-direct {v3}, Landroid/graphics/Paint;-><init>()V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 156
    .line 157
    .line 158
    iget v2, p0, LN4/N;->e:I

    .line 159
    .line 160
    int-to-float v2, v2

    .line 161
    new-instance v4, Landroid/graphics/Path;

    .line 162
    .line 163
    invoke-direct {v4}, Landroid/graphics/Path;-><init>()V

    .line 164
    .line 165
    .line 166
    new-instance v5, Landroid/graphics/RectF;

    .line 167
    .line 168
    iget v6, p0, LN4/N;->g:I

    .line 169
    .line 170
    int-to-float v7, v6

    .line 171
    add-float/2addr v0, v7

    .line 172
    int-to-float v6, v6

    .line 173
    sub-float/2addr v1, v6

    .line 174
    invoke-direct {v5, p2, v0, p3, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 175
    .line 176
    .line 177
    sget-object p2, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 178
    .line 179
    invoke-virtual {v4, v5, v2, v2, p2}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Path$Direction;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p1, v4, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 186
    .line 187
    .line 188
    :cond_7
    return-void
.end method

.method public onInterceptTouchEvent(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    const-string v0, "rv"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "me"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    const/4 p2, 0x0

    .line 18
    const/4 v0, 0x2

    .line 19
    const/4 v1, 0x1

    .line 20
    if-eq p1, v1, :cond_1

    .line 21
    .line 22
    if-eq p1, v0, :cond_0

    .line 23
    .line 24
    const/4 v2, 0x3

    .line 25
    if-eq p1, v2, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    iget p1, p0, LN4/N;->p:I

    .line 29
    .line 30
    if-ne p1, v0, :cond_3

    .line 31
    .line 32
    :goto_0
    move p2, v1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget p1, p0, LN4/N;->p:I

    .line 35
    .line 36
    if-ne p1, v0, :cond_3

    .line 37
    .line 38
    invoke-direct {p0, v1}, LN4/N;->setState(I)V

    .line 39
    .line 40
    .line 41
    invoke-direct {p0}, LN4/N;->requestRedraw()V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-virtual {p0, p2}, LN4/N;->l(Landroid/view/MotionEvent;)Z

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    :cond_3
    :goto_1
    return p2
.end method

.method public onRequestDisallowInterceptTouchEvent(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public onTouchEvent(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V
    .locals 2

    .line 1
    const-string v0, "rv"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "me"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, LN4/N;->p:I

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    if-eq v0, v1, :cond_2

    .line 24
    .line 25
    const/4 v1, 0x2

    .line 26
    if-eq v0, v1, :cond_1

    .line 27
    .line 28
    const/4 v1, 0x3

    .line 29
    if-eq v0, v1, :cond_2

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {p0, p2}, LN4/N;->m(Landroid/view/MotionEvent;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-virtual {p0, p1, p2}, LN4/N;->onInterceptTouchEvent(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z

    .line 37
    .line 38
    .line 39
    :goto_0
    return-void
.end method

.method public final p(F)V
    .locals 2

    .line 1
    iget v0, p0, LN4/N;->p:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget p1, p0, LN4/N;->h:F

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iget v1, p0, LN4/N;->j:F

    .line 10
    .line 11
    invoke-static {p1, v0, v1}, Lz7/l;->i(FFF)F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, LN4/N;->h:F

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget v0, p0, LN4/N;->j:F

    .line 19
    .line 20
    mul-float/2addr p1, v0

    .line 21
    iput p1, p0, LN4/N;->h:F

    .line 22
    .line 23
    return-void
.end method

.method public final resetHideDelay(I)V
    .locals 4

    .line 1
    invoke-virtual {p0}, LN4/N;->cancelHide()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LN4/N;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    iget-object v1, p0, LN4/N;->v:Ljava/lang/Runnable;

    .line 7
    .line 8
    int-to-long v2, p1

    .line 9
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final show()V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LN4/N;->t:Landroid/animation/ValueAnimator;

    .line 4
    .line 5
    iget v3, p0, LN4/N;->u:I

    .line 6
    .line 7
    const/4 v4, 0x3

    .line 8
    if-ne v3, v4, :cond_0

    .line 9
    .line 10
    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->cancel()V

    .line 11
    .line 12
    .line 13
    iput v1, p0, LN4/N;->u:I

    .line 14
    .line 15
    :cond_0
    iget v3, p0, LN4/N;->u:I

    .line 16
    .line 17
    if-nez v3, :cond_1

    .line 18
    .line 19
    iput v0, p0, LN4/N;->u:I

    .line 20
    .line 21
    iget v3, p0, LN4/N;->s:F

    .line 22
    .line 23
    const/4 v4, 0x2

    .line 24
    new-array v4, v4, [F

    .line 25
    .line 26
    aput v3, v4, v1

    .line 27
    .line 28
    const/high16 v1, 0x3f800000    # 1.0f

    .line 29
    .line 30
    aput v1, v4, v0

    .line 31
    .line 32
    invoke-virtual {v2, v4}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 33
    .line 34
    .line 35
    const-wide/16 v0, 0xc8

    .line 36
    .line 37
    invoke-virtual {v2, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 38
    .line 39
    .line 40
    const-wide/16 v0, 0x0

    .line 41
    .line 42
    invoke-virtual {v2, v0, v1}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->start()V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void
.end method
