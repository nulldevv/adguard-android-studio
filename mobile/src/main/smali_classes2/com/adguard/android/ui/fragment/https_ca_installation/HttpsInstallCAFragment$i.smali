.class public final Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$i;
.super Lkotlin/jvm/internal/r;
.source "HttpsInstallCAFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/I$c;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LI2/I$c;",
        "configuration",
        "Le7/E;",
        "b",
        "(LI2/I$c;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic j:Landroid/widget/TextView;

.field public final synthetic k:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/widget/TextView;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$i;->e:Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$i;->i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$i;->j:Landroid/widget/TextView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$i;->k:Landroidx/recyclerview/widget/RecyclerView;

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

.method public static synthetic a(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;LI2/I$c;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$i;->c(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;LI2/I$c;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;LI2/I$c;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string p2, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "$configuration"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;->E(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;)LI2/I;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    sget-object v0, Lz/d;->OpenSettingsInstallationInstructionsClick:Lz/d;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;->I()Lz/e;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p2, v0, v1}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, LI2/I$c;->h()LI2/I$e;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;->G(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;LI2/I$e;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final b(LI2/I$c;)V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "configuration"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$i;->e:Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;->D(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;)Landroid/widget/Button;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    sget-object v2, Lh5/a;->a:Lh5/a;

    .line 17
    .line 18
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$i;->i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 19
    .line 20
    const-string v4, "$progress"

    .line 21
    .line 22
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$i;->j:Landroid/widget/TextView;

    .line 26
    .line 27
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$i;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 28
    .line 29
    const/4 v6, 0x3

    .line 30
    new-array v6, v6, [Landroid/view/View;

    .line 31
    .line 32
    const/4 v7, 0x0

    .line 33
    aput-object v4, v6, v7

    .line 34
    .line 35
    aput-object v1, v6, v0

    .line 36
    .line 37
    const/4 v4, 0x2

    .line 38
    aput-object v5, v6, v4

    .line 39
    .line 40
    const/4 v7, 0x4

    .line 41
    const/4 v8, 0x0

    .line 42
    const/4 v5, 0x0

    .line 43
    move-object v4, v6

    .line 44
    move v6, v7

    .line 45
    move-object v7, v8

    .line 46
    invoke-static/range {v2 .. v7}, Lh5/a;->q(Lh5/a;Landroid/view/View;[Landroid/view/View;Lt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 47
    .line 48
    .line 49
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$i;->e:Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;

    .line 50
    .line 51
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    const/4 v3, 0x0

    .line 56
    if-eqz v2, :cond_1

    .line 57
    .line 58
    const-string v4, "cert_type"

    .line 59
    .line 60
    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    goto :goto_0

    .line 65
    :cond_1
    move-object v2, v3

    .line 66
    :goto_0
    instance-of v4, v2, LJ/q;

    .line 67
    .line 68
    if-eqz v4, :cond_2

    .line 69
    .line 70
    move-object v3, v2

    .line 71
    check-cast v3, LJ/q;

    .line 72
    .line 73
    :cond_2
    if-nez v3, :cond_3

    .line 74
    .line 75
    sget-object v3, LJ/q;->Personal:LJ/q;

    .line 76
    .line 77
    :cond_3
    invoke-virtual {p1}, LI2/I$c;->e()Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_4

    .line 82
    .line 83
    sget-object v2, LJ/q;->Personal:LJ/q;

    .line 84
    .line 85
    if-eq v3, v2, :cond_5

    .line 86
    .line 87
    :cond_4
    invoke-virtual {p1}, LI2/I$c;->d()Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-eqz v2, :cond_6

    .line 92
    .line 93
    sget-object v2, LJ/q;->Intermediate:LJ/q;

    .line 94
    .line 95
    if-ne v3, v2, :cond_6

    .line 96
    .line 97
    :cond_5
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$i;->e:Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;

    .line 98
    .line 99
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    if-eqz v2, :cond_6

    .line 104
    .line 105
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$i;->e:Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;

    .line 106
    .line 107
    invoke-static {v3}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;->E(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;)LI2/I;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    invoke-virtual {v3, v0}, LI2/I;->n(Z)V

    .line 112
    .line 113
    .line 114
    const/4 v0, -0x1

    .line 115
    invoke-virtual {v2, v0}, Landroid/app/Activity;->setResult(I)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2}, Landroid/app/Activity;->finish()V

    .line 119
    .line 120
    .line 121
    :cond_6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$i;->e:Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;

    .line 122
    .line 123
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$i;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 124
    .line 125
    const-string v3, "$recycler"

    .line 126
    .line 127
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-static {v0, v2, p1}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;->H(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;Landroidx/recyclerview/widget/RecyclerView;LI2/I$c;)LN4/Q;

    .line 131
    .line 132
    .line 133
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$i;->e:Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;

    .line 134
    .line 135
    new-instance v2, LR1/d;

    .line 136
    .line 137
    invoke-direct {v2, v0, p1}, LR1/d;-><init>(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;LI2/I$c;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 141
    .line 142
    .line 143
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/I$c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$i;->b(LI2/I$c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
