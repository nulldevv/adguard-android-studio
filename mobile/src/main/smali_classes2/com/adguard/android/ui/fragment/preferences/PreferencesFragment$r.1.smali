.class public final Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;
.super Lkotlin/jvm/internal/r;
.source "PreferencesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LR2/c$b;",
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
        "LR2/c$b;",
        "holder",
        "Le7/E;",
        "a",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;

.field public final synthetic i:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$b;

.field public final synthetic k:Landroid/view/View;

.field public final synthetic l:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$b;Landroid/view/View;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->e:Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->j:Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$b;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->k:Landroid/view/View;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->l:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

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


# virtual methods
.method public final a(LC5/b;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LR2/c$b;",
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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->e:Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->A(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)LN4/Q;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->j:Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$b;

    .line 15
    .line 16
    invoke-virtual {v0}, LN4/Q;->a()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$b;->c()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->e:Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 26
    .line 27
    const-string v2, "$recyclerView"

    .line 28
    .line 29
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->K(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->H(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;LN4/Q;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->j:Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$b;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$b;->c()V

    .line 42
    .line 43
    .line 44
    new-instance p1, LN4/N;

    .line 45
    .line 46
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 47
    .line 48
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->k:Landroid/view/View;

    .line 52
    .line 53
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const-string v2, "getContext(...)"

    .line 58
    .line 59
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    sget v3, Le/b;->z:I

    .line 63
    .line 64
    invoke-static {v1, v3}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->k:Landroid/view/View;

    .line 69
    .line 70
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-static {v3, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    sget v2, Le/b;->A:I

    .line 78
    .line 79
    invoke-static {v3, v2}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r$a;

    .line 84
    .line 85
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 86
    .line 87
    invoke-direct {v3, v4}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 88
    .line 89
    .line 90
    invoke-direct {p1, v0, v1, v2, v3}, LN4/N;-><init>(Landroidx/recyclerview/widget/RecyclerView;IILt7/a;)V

    .line 91
    .line 92
    .line 93
    sget-object v5, Lh5/a;->a:Lh5/a;

    .line 94
    .line 95
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->l:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 96
    .line 97
    const-string p1, "$preloader"

    .line 98
    .line 99
    invoke-static {v6, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 103
    .line 104
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 105
    .line 106
    const/4 v1, 0x2

    .line 107
    new-array v7, v1, [Landroid/view/View;

    .line 108
    .line 109
    const/4 v1, 0x0

    .line 110
    aput-object p1, v7, v1

    .line 111
    .line 112
    const/4 p1, 0x1

    .line 113
    aput-object v0, v7, p1

    .line 114
    .line 115
    const/4 v9, 0x4

    .line 116
    const/4 v10, 0x0

    .line 117
    const/4 v8, 0x0

    .line 118
    invoke-static/range {v5 .. v10}, Lh5/a;->q(Lh5/a;Landroid/view/View;[Landroid/view/View;Lt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 119
    .line 120
    .line 121
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
