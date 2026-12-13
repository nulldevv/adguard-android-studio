.class public final Lcom/adguard/android/ui/fragment/HomeFragment$s;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/G$n;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LI2/G$n;",
        "it",
        "Le7/E;",
        "a",
        "(LI2/G$n;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/HomeFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$s;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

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
.method public final a(LI2/G$n;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    const-string v4, "it"

    .line 8
    .line 9
    invoke-static {v1, v4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual/range {p1 .. p1}, LI2/G$n;->f()Z

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sget-object v5, Lh5/a;->a:Lh5/a;

    .line 19
    .line 20
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/HomeFragment$s;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 21
    .line 22
    invoke-static {v4}, Lcom/adguard/android/ui/fragment/HomeFragment;->C(Lcom/adguard/android/ui/fragment/HomeFragment;)Landroid/widget/ImageView;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    new-array v6, v3, [Landroid/view/View;

    .line 27
    .line 28
    aput-object v4, v6, v2

    .line 29
    .line 30
    const/4 v10, 0x4

    .line 31
    const/4 v11, 0x0

    .line 32
    const/4 v7, 0x1

    .line 33
    const-wide/16 v8, 0x0

    .line 34
    .line 35
    invoke-static/range {v5 .. v11}, Lh5/a;->h(Lh5/a;[Landroid/view/View;ZJILjava/lang/Object;)Landroid/animation/Animator;

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    sget-object v12, Lh5/a;->a:Lh5/a;

    .line 40
    .line 41
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/HomeFragment$s;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 42
    .line 43
    invoke-static {v4}, Lcom/adguard/android/ui/fragment/HomeFragment;->C(Lcom/adguard/android/ui/fragment/HomeFragment;)Landroid/widget/ImageView;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    new-array v13, v3, [Landroid/view/View;

    .line 48
    .line 49
    aput-object v4, v13, v2

    .line 50
    .line 51
    const/16 v18, 0xc

    .line 52
    .line 53
    const/16 v19, 0x0

    .line 54
    .line 55
    const/4 v14, 0x0

    .line 56
    const-wide/16 v15, 0x0

    .line 57
    .line 58
    const/16 v17, 0x0

    .line 59
    .line 60
    invoke-static/range {v12 .. v19}, Lh5/a;->l(Lh5/a;[Landroid/view/View;ZJLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 61
    .line 62
    .line 63
    :goto_0
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/HomeFragment$s;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 64
    .line 65
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/HomeFragment;->G(Lcom/adguard/android/ui/fragment/HomeFragment;)Lcom/adguard/android/ui/fragment/HomeFragment$h;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    if-eqz v2, :cond_1

    .line 70
    .line 71
    invoke-virtual {v2, v1}, Lcom/adguard/android/ui/fragment/HomeFragment$h;->y(LI2/G$n;)V

    .line 72
    .line 73
    .line 74
    :cond_1
    invoke-virtual/range {p1 .. p1}, LI2/G$n;->k()LL0/b;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    instance-of v2, v1, LL0/b$d;

    .line 79
    .line 80
    if-eqz v2, :cond_2

    .line 81
    .line 82
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/HomeFragment$s;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 83
    .line 84
    sget-object v2, Lcom/adguard/android/ui/fragment/HomeFragment$j$b;->a:Lcom/adguard/android/ui/fragment/HomeFragment$j$b;

    .line 85
    .line 86
    invoke-static {v1, v2}, Lcom/adguard/android/ui/fragment/HomeFragment;->N(Lcom/adguard/android/ui/fragment/HomeFragment;Lcom/adguard/android/ui/fragment/HomeFragment$j;)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    instance-of v2, v1, LL0/b$b;

    .line 91
    .line 92
    if-eqz v2, :cond_3

    .line 93
    .line 94
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/HomeFragment$s;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 95
    .line 96
    sget-object v2, Lcom/adguard/android/ui/fragment/HomeFragment$j$a;->a:Lcom/adguard/android/ui/fragment/HomeFragment$j$a;

    .line 97
    .line 98
    invoke-static {v1, v2}, Lcom/adguard/android/ui/fragment/HomeFragment;->N(Lcom/adguard/android/ui/fragment/HomeFragment;Lcom/adguard/android/ui/fragment/HomeFragment$j;)V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_3
    instance-of v1, v1, LL0/b$c;

    .line 103
    .line 104
    if-nez v1, :cond_4

    .line 105
    .line 106
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/HomeFragment$s;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 107
    .line 108
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/HomeFragment;->K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v1}, LI2/G;->W()Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-nez v1, :cond_4

    .line 117
    .line 118
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/HomeFragment$s;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 119
    .line 120
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/HomeFragment;->O(Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 121
    .line 122
    .line 123
    :cond_4
    :goto_1
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/G$n;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$s;->a(LI2/G$n;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
