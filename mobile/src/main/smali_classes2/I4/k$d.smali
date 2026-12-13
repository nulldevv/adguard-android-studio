.class public final LI4/k$d;
.super Ljava/lang/Object;
.source "Animator.kt"

# interfaces
.implements Landroid/animation/Animator$AnimatorListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI4/k;->A(Landroid/view/ViewGroup;Ly4/p;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\u0017\u0010\u0008\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0006\u00a8\u0006\u000b\u00b8\u0006\n"
    }
    d2 = {
        "androidx/core/animation/AnimatorKt$addListener$listener$1",
        "Landroid/animation/Animator$AnimatorListener;",
        "Landroid/animation/Animator;",
        "animator",
        "Le7/E;",
        "onAnimationRepeat",
        "(Landroid/animation/Animator;)V",
        "onAnimationEnd",
        "onAnimationCancel",
        "onAnimationStart",
        "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1",
        "core-ktx_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic a:LI4/k;

.field public final synthetic b:Landroid/animation/Animator;

.field public final synthetic c:Landroid/view/ViewGroup;

.field public final synthetic d:Ly4/p;

.field public final synthetic e:I


# direct methods
.method public constructor <init>(LI4/k;Landroid/animation/Animator;Landroid/view/ViewGroup;Ly4/p;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LI4/k$d;->a:LI4/k;

    .line 2
    .line 3
    iput-object p2, p0, LI4/k$d;->b:Landroid/animation/Animator;

    .line 4
    .line 5
    iput-object p3, p0, LI4/k$d;->c:Landroid/view/ViewGroup;

    .line 6
    .line 7
    iput-object p4, p0, LI4/k$d;->d:Ly4/p;

    .line 8
    .line 9
    iput p5, p0, LI4/k$d;->e:I

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 4

    .line 1
    iget-object p1, p0, LI4/k$d;->a:LI4/k;

    .line 2
    .line 3
    invoke-static {p1}, LI4/k;->p(LI4/k;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    const-string p1, "inflaters"

    .line 11
    .line 12
    invoke-static {p1}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    move-object p1, v0

    .line 16
    :cond_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    move-object v2, v1

    .line 31
    check-cast v2, LB4/a;

    .line 32
    .line 33
    invoke-virtual {v2}, LB4/a;->b()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    iget v3, p0, LI4/k$d;->e:I

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    move-object v0, v1

    .line 42
    :cond_2
    check-cast v0, LB4/a;

    .line 43
    .line 44
    if-nez v0, :cond_3

    .line 45
    .line 46
    iget-object p1, p0, LI4/k$d;->a:LI4/k;

    .line 47
    .line 48
    invoke-static {p1}, LI4/k;->o(LI4/k;)Lt7/a;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-eqz p1, :cond_4

    .line 53
    .line 54
    invoke-interface {p1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    iget-object p1, p0, LI4/k$d;->c:Landroid/view/ViewGroup;

    .line 59
    .line 60
    invoke-virtual {v0}, LB4/a;->d()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    iget-object v2, p0, LI4/k$d;->c:Landroid/view/ViewGroup;

    .line 65
    .line 66
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-static {p1, v1, v2}, Landroid/transition/Scene;->getSceneForLayout(Landroid/view/ViewGroup;ILandroid/content/Context;)Landroid/transition/Scene;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    new-instance v1, Lv4/a;

    .line 75
    .line 76
    sget v2, Li3/f;->A:I

    .line 77
    .line 78
    sget-object v3, LI4/k$c;->e:LI4/k$c;

    .line 79
    .line 80
    invoke-direct {v1, v2, v3}, Lv4/a;-><init>(ILt7/a;)V

    .line 81
    .line 82
    .line 83
    const-wide/16 v2, 0x12c

    .line 84
    .line 85
    invoke-virtual {v1, v2, v3}, Lv4/a;->d(J)V

    .line 86
    .line 87
    .line 88
    invoke-static {p1, v1}, Landroid/transition/TransitionManager;->go(Landroid/transition/Scene;Landroid/transition/Transition;)V

    .line 89
    .line 90
    .line 91
    iget-object p1, p0, LI4/k$d;->c:Landroid/view/ViewGroup;

    .line 92
    .line 93
    invoke-virtual {p1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 94
    .line 95
    .line 96
    iget-object p1, p0, LI4/k$d;->a:LI4/k;

    .line 97
    .line 98
    iget-object v1, p0, LI4/k$d;->c:Landroid/view/ViewGroup;

    .line 99
    .line 100
    iget-object v2, p0, LI4/k$d;->d:Ly4/p;

    .line 101
    .line 102
    invoke-static {p1, v0, v1, v2}, LI4/k;->s(LI4/k;LB4/a;Landroid/view/ViewGroup;Ly4/p;)V

    .line 103
    .line 104
    .line 105
    :cond_4
    :goto_0
    return-void
.end method

.method public onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method
