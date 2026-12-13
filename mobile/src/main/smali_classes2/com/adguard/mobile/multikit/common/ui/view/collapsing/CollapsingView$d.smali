.class public final Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$d;
.super Lkotlin/jvm/internal/r;
.source "CollapsingView.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->k(Landroid/content/Context;Landroid/util/AttributeSet;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/content/res/TypedArray;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroid/content/res/TypedArray;",
        "Le7/E;",
        "a",
        "(Landroid/content/res/TypedArray;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$d;->e:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/res/TypedArray;)V
    .locals 6

    .line 1
    const-string v0, "$this$useStyledAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$d;->e:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 7
    .line 8
    sget v1, Li3/j;->M:I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->d(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;I)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$d;->e:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 19
    .line 20
    sget v1, Li3/j;->K:I

    .line 21
    .line 22
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->c(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;I)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$d;->e:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 30
    .line 31
    sget v1, Li3/j;->N:I

    .line 32
    .line 33
    sget-object v3, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 34
    .line 35
    new-instance v4, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$d$a;

    .line 36
    .line 37
    sget-object v5, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->Companion:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy$Companion;

    .line 38
    .line 39
    invoke-direct {v4, v5}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$d$a;-><init>(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p1, v1, v3, v4}, Lcom/adguard/mobile/multikit/common/ui/extension/o;->g(Landroid/content/res/TypedArray;ILx5/e;Lkotlin/jvm/functions/Function1;)Lx5/e;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 47
    .line 48
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->e(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$d;->e:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 52
    .line 53
    sget v1, Li3/j;->L:I

    .line 54
    .line 55
    const/4 v3, 0x0

    .line 56
    invoke-virtual {p1, v1, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->f(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;F)V

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$d;->e:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 64
    .line 65
    sget v1, Li3/j;->O:I

    .line 66
    .line 67
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    const/16 v2, 0x30

    .line 72
    .line 73
    if-eqz v1, :cond_1

    .line 74
    .line 75
    const/4 v3, 0x1

    .line 76
    if-eq v1, v3, :cond_0

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    const/16 v2, 0x50

    .line 80
    .line 81
    :cond_1
    :goto_0
    invoke-static {v0, v2}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->h(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;I)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$d;->e:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 85
    .line 86
    sget v1, Li3/j;->P:I

    .line 87
    .line 88
    const/4 v2, -0x1

    .line 89
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-eq v1, v2, :cond_2

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_2
    const/4 p1, 0x0

    .line 105
    :goto_1
    invoke-static {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->g(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Ljava/lang/Integer;)V

    .line 106
    .line 107
    .line 108
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/content/res/TypedArray;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$d;->a(Landroid/content/res/TypedArray;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
