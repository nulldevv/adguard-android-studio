.class public final Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g$a;
.super Lkotlin/jvm/internal/r;
.source "RequestDetailsFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;IIZLH/w;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/o<",
        "LN4/e0$a;",
        "Landroid/view/View;",
        "LN4/P$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0008\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n\u00a2\u0006\u0004\u0008\u0008\u0010\t"
    }
    d2 = {
        "LN4/e0$a;",
        "LN4/e0;",
        "Landroid/view/View;",
        "<anonymous parameter 0>",
        "LN4/P$b;",
        "LN4/P;",
        "<anonymous parameter 1>",
        "Le7/E;",
        "b",
        "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:I

.field public final synthetic i:Z

.field public final synthetic j:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

.field public final synthetic k:LH/w;

.field public final synthetic l:I


# direct methods
.method public constructor <init>(IZLcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LH/w;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g$a;->e:I

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g$a;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g$a;->j:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g$a;->k:LH/w;

    .line 8
    .line 9
    iput p5, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g$a;->l:I

    .line 10
    .line 11
    const/4 p1, 0x3

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ZLH/w;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g$a;->c(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ZLH/w;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ZLH/w;ILandroid/view/View;)V
    .locals 7

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$firewallBlockingStrategy"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    sget v0, Le/l;->ix:I

    .line 14
    .line 15
    :goto_0
    move v2, v0

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    sget v0, Le/l;->fx:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :goto_1
    if-eqz p1, :cond_1

    .line 21
    .line 22
    sget p1, Le/l;->hx:I

    .line 23
    .line 24
    :goto_2
    move v3, p1

    .line 25
    goto :goto_3

    .line 26
    :cond_1
    sget p1, Le/l;->ex:I

    .line 27
    .line 28
    goto :goto_2

    .line 29
    :goto_3
    invoke-static {p4}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    move-object v1, p0

    .line 33
    move-object v4, p2

    .line 34
    move v5, p3

    .line 35
    move-object v6, p4

    .line 36
    invoke-static/range {v1 .. v6}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->R(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;IILH/w;ILandroid/view/View;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V
    .locals 3

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "<anonymous parameter 0>"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p2, "<anonymous parameter 1>"

    .line 12
    .line 13
    invoke-static {p3, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget p2, Le/f;->r8:I

    .line 17
    .line 18
    invoke-virtual {p1, p2}, LN4/e0$a;->b(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 23
    .line 24
    if-eqz p2, :cond_0

    .line 25
    .line 26
    iget p3, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g$a;->e:I

    .line 27
    .line 28
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, "getContext(...)"

    .line 33
    .line 34
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    sget v2, Le/b;->G:I

    .line 38
    .line 39
    invoke-static {v0, v2}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-static {v0, v2}, Ly3/c;->c(IZ)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sget v1, Le/l;->jx:I

    .line 56
    .line 57
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {v2, v1, v0}, Ly3/k;->a(Landroid/content/Context;I[Ljava/lang/Object;)Ljava/lang/CharSequence;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(Ljava/lang/CharSequence;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(I)V

    .line 69
    .line 70
    .line 71
    :cond_0
    sget p2, Le/f;->C1:I

    .line 72
    .line 73
    invoke-virtual {p1, p2}, LN4/e0$a;->b(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Landroid/widget/Button;

    .line 78
    .line 79
    if-eqz p1, :cond_2

    .line 80
    .line 81
    iget-boolean p2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g$a;->i:Z

    .line 82
    .line 83
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g$a;->j:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 84
    .line 85
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g$a;->k:LH/w;

    .line 86
    .line 87
    iget v1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g$a;->l:I

    .line 88
    .line 89
    if-eqz p2, :cond_1

    .line 90
    .line 91
    sget v2, Le/l;->gx:I

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_1
    sget v2, Le/l;->dx:I

    .line 95
    .line 96
    :goto_0
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 97
    .line 98
    .line 99
    new-instance v2, Ll2/l0;

    .line 100
    .line 101
    invoke-direct {v2, p3, p2, v0, v1}, Ll2/l0;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ZLH/w;I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 105
    .line 106
    .line 107
    :cond_2
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Landroid/view/View;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g$a;->b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
