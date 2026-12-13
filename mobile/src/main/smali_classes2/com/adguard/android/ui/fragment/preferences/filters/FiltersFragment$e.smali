.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;
.super Lkotlin/jvm/internal/r;
.source "FiltersFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC5/b<",
        "LI2/A$a;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LC5/b;",
        "LI2/A$a;",
        "holder",
        "Le7/E;",
        "b",
        "(LC5/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic k:Landroid/view/View;

.field public final synthetic l:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;Landroid/view/View;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->k:Landroid/view/View;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->l:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic a(LI2/A$a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->c(LI2/A$a;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(LI2/A$a;Landroid/view/View;)V
    .locals 8

    .line 1
    const-string v0, "$config"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lg5/k;->a:Lg5/k;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const-string p1, "getContext(...)"

    .line 13
    .line 14
    invoke-static {v2, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, LI2/A$a;->a()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const/16 v6, 0xc

    .line 22
    .line 23
    const/4 v7, 0x0

    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x0

    .line 26
    invoke-static/range {v1 .. v7}, Lg5/k;->F(Lg5/k;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final b(LC5/b;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/A$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC5/b;->a()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, LI2/A$a;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;

    .line 16
    .line 17
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->E(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;)LN4/Q;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, LN4/Q;->a()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;

    .line 28
    .line 29
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->F(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;

    .line 36
    .line 37
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->l:Landroidx/recyclerview/widget/RecyclerView;

    .line 38
    .line 39
    invoke-static {v3}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-static {v2, v3, v1, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->I(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;)LN4/Q;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {v2, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->H(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;LN4/Q;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->i:Landroid/view/View;

    .line 50
    .line 51
    sget v1, Le/f;->E3:I

    .line 52
    .line 53
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Landroid/widget/ImageView;

    .line 58
    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    new-instance v1, LX1/h;

    .line 62
    .line 63
    invoke-direct {v1, v0}, LX1/h;-><init>(LI2/A$a;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    sget-object v2, Lh5/a;->a:Lh5/a;

    .line 70
    .line 71
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 72
    .line 73
    const-string p1, "$preloader"

    .line 74
    .line 75
    invoke-static {v3, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->k:Landroid/view/View;

    .line 79
    .line 80
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->l:Landroidx/recyclerview/widget/RecyclerView;

    .line 81
    .line 82
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 83
    .line 84
    const/4 v4, 0x3

    .line 85
    new-array v4, v4, [Landroid/view/View;

    .line 86
    .line 87
    const/4 v5, 0x0

    .line 88
    aput-object p1, v4, v5

    .line 89
    .line 90
    const/4 p1, 0x1

    .line 91
    aput-object v0, v4, p1

    .line 92
    .line 93
    const/4 p1, 0x2

    .line 94
    aput-object v1, v4, p1

    .line 95
    .line 96
    const/4 v6, 0x4

    .line 97
    const/4 v7, 0x0

    .line 98
    const/4 v5, 0x0

    .line 99
    invoke-static/range {v2 .. v7}, Lh5/a;->q(Lh5/a;Landroid/view/View;[Landroid/view/View;Lt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->b(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
