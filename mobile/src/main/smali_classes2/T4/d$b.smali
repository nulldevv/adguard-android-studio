.class public final LT4/d$b;
.super Landroidx/core/view/WindowInsetsAnimationCompat$Callback;
.source "SymbioticActivity.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT4/d;->z()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0008\u0005*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J%\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u00072\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u0006\u00a8\u0006\u000e"
    }
    d2 = {
        "T4/d$b",
        "Landroidx/core/view/WindowInsetsAnimationCompat$Callback;",
        "Landroidx/core/view/WindowInsetsAnimationCompat;",
        "animation",
        "Le7/E;",
        "onPrepare",
        "(Landroidx/core/view/WindowInsetsAnimationCompat;)V",
        "Landroidx/core/view/WindowInsetsCompat;",
        "insets",
        "",
        "runningAnimations",
        "onProgress",
        "(Landroidx/core/view/WindowInsetsCompat;Ljava/util/List;)Landroidx/core/view/WindowInsetsCompat;",
        "onEnd",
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
.field public final synthetic a:Lkotlin/jvm/internal/D;

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:LT4/d;

.field public final synthetic d:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Landroidx/core/graphics/Insets;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/D;Landroid/view/View;LT4/d;Lkotlin/jvm/internal/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/D;",
            "Landroid/view/View;",
            "LT4/d;",
            "Lkotlin/jvm/internal/G<",
            "Landroidx/core/graphics/Insets;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LT4/d$b;->a:Lkotlin/jvm/internal/D;

    .line 2
    .line 3
    iput-object p2, p0, LT4/d$b;->b:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, LT4/d$b;->c:LT4/d;

    .line 6
    .line 7
    iput-object p4, p0, LT4/d$b;->d:Lkotlin/jvm/internal/G;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Landroidx/core/view/WindowInsetsAnimationCompat$Callback;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public onEnd(Landroidx/core/view/WindowInsetsAnimationCompat;)V
    .locals 1

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroidx/core/view/WindowInsetsAnimationCompat;->getTypeMask()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-static {}, Landroidx/core/view/WindowInsetsCompat$Type;->ime()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    and-int/2addr p1, v0

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, LT4/d$b;->a:Lkotlin/jvm/internal/D;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p1, Lkotlin/jvm/internal/D;->e:Z

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public onPrepare(Landroidx/core/view/WindowInsetsAnimationCompat;)V
    .locals 1

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroidx/core/view/WindowInsetsAnimationCompat;->getTypeMask()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-static {}, Landroidx/core/view/WindowInsetsCompat$Type;->ime()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    and-int/2addr p1, v0

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, LT4/d$b;->a:Lkotlin/jvm/internal/D;

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p1, Lkotlin/jvm/internal/D;->e:Z

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public onProgress(Landroidx/core/view/WindowInsetsCompat;Ljava/util/List;)Landroidx/core/view/WindowInsetsCompat;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/core/view/WindowInsetsCompat;",
            "Ljava/util/List<",
            "Landroidx/core/view/WindowInsetsAnimationCompat;",
            ">;)",
            "Landroidx/core/view/WindowInsetsCompat;"
        }
    .end annotation

    .line 1
    const-string v0, "insets"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "runningAnimations"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Landroidx/core/view/WindowInsetsCompat$Type;->ime()I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    invoke-virtual {p1, p2}, Landroidx/core/view/WindowInsetsCompat;->getInsets(I)Landroidx/core/graphics/Insets;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    const-string v0, "getInsets(...)"

    .line 20
    .line 21
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LT4/d$b;->b:Landroid/view/View;

    .line 25
    .line 26
    iget-object v1, p0, LT4/d$b;->c:LT4/d;

    .line 27
    .line 28
    invoke-virtual {v1}, LT4/d;->C()LT4/d$a;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, LT4/d$a;->b()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    const/4 v2, 0x0

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    iget-object v1, p0, LT4/d$b;->d:Lkotlin/jvm/internal/G;

    .line 40
    .line 41
    iget-object v1, v1, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v1, Landroidx/core/graphics/Insets;

    .line 44
    .line 45
    iget v1, v1, Landroidx/core/graphics/Insets;->left:I

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move v1, v2

    .line 49
    :goto_0
    iget-object v3, p0, LT4/d$b;->c:LT4/d;

    .line 50
    .line 51
    invoke-virtual {v3}, LT4/d;->C()LT4/d$a;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v3}, LT4/d$a;->d()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    iget-object v3, p0, LT4/d$b;->d:Lkotlin/jvm/internal/G;

    .line 62
    .line 63
    iget-object v3, v3, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v3, Landroidx/core/graphics/Insets;

    .line 66
    .line 67
    iget v3, v3, Landroidx/core/graphics/Insets;->top:I

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    move v3, v2

    .line 71
    :goto_1
    iget-object v4, p0, LT4/d$b;->c:LT4/d;

    .line 72
    .line 73
    invoke-virtual {v4}, LT4/d;->C()LT4/d$a;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v4}, LT4/d$a;->c()Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-eqz v4, :cond_2

    .line 82
    .line 83
    iget-object v4, p0, LT4/d$b;->d:Lkotlin/jvm/internal/G;

    .line 84
    .line 85
    iget-object v4, v4, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v4, Landroidx/core/graphics/Insets;

    .line 88
    .line 89
    iget v4, v4, Landroidx/core/graphics/Insets;->right:I

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_2
    move v4, v2

    .line 93
    :goto_2
    iget-object v5, p0, LT4/d$b;->c:LT4/d;

    .line 94
    .line 95
    invoke-virtual {v5}, LT4/d;->C()LT4/d$a;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    invoke-virtual {v5}, LT4/d$a;->a()Z

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    if-eqz v5, :cond_3

    .line 104
    .line 105
    iget-object v2, p0, LT4/d$b;->d:Lkotlin/jvm/internal/G;

    .line 106
    .line 107
    iget-object v2, v2, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v2, Landroidx/core/graphics/Insets;

    .line 110
    .line 111
    iget v2, v2, Landroidx/core/graphics/Insets;->bottom:I

    .line 112
    .line 113
    iget p2, p2, Landroidx/core/graphics/Insets;->bottom:I

    .line 114
    .line 115
    invoke-static {v2, p2}, Ljava/lang/Math;->max(II)I

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    :cond_3
    invoke-virtual {v0, v1, v3, v4, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 120
    .line 121
    .line 122
    return-object p1
.end method
