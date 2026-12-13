.class public final Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$f;
.super Lkotlin/jvm/internal/r;
.source "ImportSettingsByLinkFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/L$a;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LI2/L$a;",
        "it",
        "Le7/E;",
        "a",
        "(LI2/L$a;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic j:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$f;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$f;->i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$f;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$f;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LI2/L$a;)V
    .locals 8

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LI2/L$b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$f;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->O(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    instance-of v0, p1, LI2/L$e;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$f;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->P(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    instance-of v0, p1, LI2/L$f;

    .line 27
    .line 28
    if-eqz v0, :cond_4

    .line 29
    .line 30
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$f;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    .line 31
    .line 32
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$f;->i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 33
    .line 34
    const-string v0, "$preloader"

    .line 35
    .line 36
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$f;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 40
    .line 41
    const-string v0, "$recyclerView"

    .line 42
    .line 43
    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$f;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    .line 47
    .line 48
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->G(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)Landroid/widget/Button;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const/4 v4, 0x0

    .line 53
    if-nez v0, :cond_2

    .line 54
    .line 55
    const-string v0, "button"

    .line 56
    .line 57
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    move-object v0, v4

    .line 61
    :cond_2
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$f;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 62
    .line 63
    const-string v6, "$collapsingView"

    .line 64
    .line 65
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$f;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    .line 69
    .line 70
    invoke-static {v6}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->H(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)Landroid/widget/ProgressBar;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    if-nez v6, :cond_3

    .line 75
    .line 76
    const-string v6, "progressBar"

    .line 77
    .line 78
    invoke-static {v6}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    move-object v6, v4

    .line 82
    :cond_3
    move-object v7, p1

    .line 83
    check-cast v7, LI2/L$f;

    .line 84
    .line 85
    move-object v4, v0

    .line 86
    invoke-static/range {v1 .. v7}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->M(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroid/widget/Button;Landroid/view/View;Landroid/widget/ProgressBar;LI2/L$f;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_4
    instance-of p1, p1, LI2/L$c;

    .line 91
    .line 92
    if-eqz p1, :cond_5

    .line 93
    .line 94
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$f;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    .line 95
    .line 96
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->N(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)V

    .line 97
    .line 98
    .line 99
    :cond_5
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/L$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$f;->a(LI2/L$a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
