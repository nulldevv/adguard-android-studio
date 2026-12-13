.class public final Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;
.super Lkotlin/jvm/internal/r;
.source "TvDnsProtectionFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;->t(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lb2/v$b;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lb2/v$b;",
        "configuration",
        "Lm6/E;",
        "c",
        "(Lb2/v$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic i:Landroid/widget/ScrollView;

.field public final synthetic j:Landroid/view/View;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

.field public final synthetic l:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

.field public final synthetic m:Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/widget/ScrollView;Landroid/view/View;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->i:Landroid/widget/ScrollView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->j:Landroid/view/View;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->l:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->m:Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;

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

.method public static synthetic a(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->e(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->d(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final d(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;Landroid/view/View;)V
    .locals 10

    .line 1
    const-string/jumbo v0, "this$0"

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    const-string p0, "<get-lifecycle>(...)"

    .line 19
    .line 20
    invoke-static {v3, p0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget v4, Le/g;->G:I

    .line 24
    .line 25
    new-instance v6, Landroid/os/Bundle;

    .line 26
    .line 27
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string/jumbo p0, "tv_user_filter_mode"

    .line 31
    .line 32
    .line 33
    sget-object v0, Lc2/a;->DnsFilter:Lc2/a;

    .line 34
    .line 35
    invoke-virtual {v6, p0, v0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lm6/E;->a:Lm6/E;

    .line 39
    .line 40
    const/16 v8, 0x10

    .line 41
    .line 42
    const/4 v9, 0x0

    .line 43
    const-string v1, "DNS user rules"

    .line 44
    .line 45
    const/4 v5, 0x0

    .line 46
    move-object v7, p1

    .line 47
    invoke-static/range {v1 .. v9}, LG3/d;->d(Ljava/lang/String;Landroid/app/Activity;Landroidx/lifecycle/Lifecycle;IILandroid/os/Bundle;Landroid/view/View;ILjava/lang/Object;)LG3/c;

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public static final e(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string/jumbo v0, "this$0"

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-static {p0, v0, p1, v1, v0}, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;->y(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;Landroid/os/Bundle;Landroid/view/View;ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final c(Lb2/v$b;)V
    .locals 7

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v1, Ld4/a;->a:Ld4/a;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 9
    .line 10
    const-string v0, "$progress"

    .line 11
    .line 12
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->i:Landroid/widget/ScrollView;

    .line 16
    .line 17
    const-string v0, "$scrollView"

    .line 18
    .line 19
    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const/4 v5, 0x4

    .line 23
    const/4 v6, 0x0

    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-static/range {v1 .. v6}, Ld4/a;->o(Ld4/a;Landroid/view/View;Landroid/view/View;LB6/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Lb2/v$b;->b()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->j:Landroid/view/View;

    .line 33
    .line 34
    sget v2, Le/e;->n0:I

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->m:Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;

    .line 41
    .line 42
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 43
    .line 44
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->l:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 45
    .line 46
    check-cast v1, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 47
    .line 48
    new-instance v5, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a$a;

    .line 49
    .line 50
    invoke-direct {v5, v2, v3, v4}, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a$a;-><init>(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v0, v5}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;->k(ZLkotlin/jvm/functions/Function1;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 57
    .line 58
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->m:Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;

    .line 59
    .line 60
    invoke-static {v1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1}, Lb2/v$b;->a()Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    new-instance v4, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a$b;

    .line 68
    .line 69
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a$b;-><init>(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;)V

    .line 70
    .line 71
    .line 72
    invoke-static {v1, v3, v0, v4}, LU3/b;->c(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;ZZLkotlin/jvm/functions/Function1;)V

    .line 73
    .line 74
    .line 75
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->l:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 76
    .line 77
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->m:Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;

    .line 78
    .line 79
    invoke-static {v1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1}, Lb2/v$b;->c()Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    new-instance v4, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a$c;

    .line 87
    .line 88
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a$c;-><init>(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;)V

    .line 89
    .line 90
    .line 91
    invoke-static {v1, v3, v0, v4}, LU3/b;->c(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;ZZLkotlin/jvm/functions/Function1;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->j:Landroid/view/View;

    .line 95
    .line 96
    sget v1, Le/e;->s0:I

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->m:Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;

    .line 103
    .line 104
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 105
    .line 106
    new-instance v2, LK1/c;

    .line 107
    .line 108
    invoke-direct {v2, v1}, LK1/c;-><init>(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->j:Landroid/view/View;

    .line 115
    .line 116
    sget v1, Le/e;->o0:I

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->m:Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;

    .line 123
    .line 124
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 125
    .line 126
    invoke-static {v0}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1}, Lb2/v$b;->d()Lb2/v$c;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-static {v1, v0, p1}, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;->p(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lb2/v$c;)V

    .line 134
    .line 135
    .line 136
    new-instance p1, LK1/d;

    .line 137
    .line 138
    invoke-direct {p1, v1}, LK1/d;-><init>(Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 142
    .line 143
    .line 144
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lb2/v$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment$a;->c(Lb2/v$b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
