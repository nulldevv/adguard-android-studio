.class public final Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment$a;
.super Lkotlin/jvm/internal/r;
.source "TvDialogRenewFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;->z(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lb2/s$a;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lb2/s$a;",
        "it",
        "Lm6/E;",
        "a",
        "(Lb2/s$a;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;

.field public final synthetic i:Landroid/widget/ImageView;

.field public final synthetic j:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;Landroid/widget/ImageView;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment$a;->i:Landroid/widget/ImageView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment$a;->j:Landroid/view/View;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Lb2/s$a;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "it"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;

    .line 11
    .line 12
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;->t(Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;)Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;->m()V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;

    .line 22
    .line 23
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;->u(Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;)LY3/a;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {v2}, LY3/b;->a()V

    .line 30
    .line 31
    .line 32
    :cond_1
    instance-of v2, v1, Lb2/s$a$c;

    .line 33
    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    sget-object v3, Lc4/g;->a:Lc4/g;

    .line 37
    .line 38
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment$a;->i:Landroid/widget/ImageView;

    .line 39
    .line 40
    const-string v2, "$qrCode"

    .line 41
    .line 42
    invoke-static {v4, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    check-cast v1, Lb2/s$a$c;

    .line 46
    .line 47
    invoke-virtual {v1}, Lb2/s$a$c;->a()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    const/4 v7, 0x4

    .line 52
    const/4 v8, 0x0

    .line 53
    const/4 v6, 0x0

    .line 54
    invoke-static/range {v3 .. v8}, Lc4/g;->d(Lc4/g;Landroid/widget/ImageView;Ljava/lang/String;IILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    sget-object v9, Ld4/a;->a:Ld4/a;

    .line 58
    .line 59
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment$a;->j:Landroid/view/View;

    .line 60
    .line 61
    filled-new-array {v1}, [Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v10

    .line 65
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment$a;->i:Landroid/widget/ImageView;

    .line 66
    .line 67
    const/4 v2, 0x1

    .line 68
    new-array v12, v2, [Landroid/view/View;

    .line 69
    .line 70
    const/4 v2, 0x0

    .line 71
    aput-object v1, v12, v2

    .line 72
    .line 73
    const/16 v15, 0x1a

    .line 74
    .line 75
    const/16 v16, 0x0

    .line 76
    .line 77
    const/4 v11, 0x0

    .line 78
    const/4 v13, 0x0

    .line 79
    const/4 v14, 0x0

    .line 80
    invoke-static/range {v9 .. v16}, Ld4/a;->p(Ld4/a;[Landroid/view/View;Z[Landroid/view/View;ZLB6/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    sget-object v2, Lb2/s$a$d;->a:Lb2/s$a$d;

    .line 85
    .line 86
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_3

    .line 91
    .line 92
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;

    .line 93
    .line 94
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;->s(Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;)V

    .line 95
    .line 96
    .line 97
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;

    .line 98
    .line 99
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;->v(Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_3
    sget-object v2, Lb2/s$a$a;->a:Lb2/s$a$a;

    .line 104
    .line 105
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-eqz v2, :cond_4

    .line 110
    .line 111
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;

    .line 112
    .line 113
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;->t(Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;)Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    if-eqz v1, :cond_5

    .line 118
    .line 119
    invoke-virtual {v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;->k()V

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_4
    sget-object v2, Lb2/s$a$b;->a:Lb2/s$a$b;

    .line 124
    .line 125
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-eqz v1, :cond_5

    .line 130
    .line 131
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;

    .line 132
    .line 133
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;->w(Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment;)V

    .line 134
    .line 135
    .line 136
    :cond_5
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lb2/s$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogRenewFragment$a;->a(Lb2/s$a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
