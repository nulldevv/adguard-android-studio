.class public final Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;
.super Lkotlin/jvm/internal/r;
.source "CompanyStatisticsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LV2/f$f;",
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
        "LV2/f$f;",
        "it",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

.field public final synthetic i:Landroid/widget/TextView;

.field public final synthetic j:Landroid/widget/TextView;

.field public final synthetic k:Landroid/widget/ImageView;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

.field public final synthetic n:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/ImageView;Ljava/lang/String;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->e:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->i:Landroid/widget/TextView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->j:Landroid/widget/TextView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->k:Landroid/widget/ImageView;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->l:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->n:Landroid/widget/ImageView;

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a(LC5/b;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LV2/f$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "it"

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
    check-cast v0, LV2/f$f;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->n:Landroid/widget/ImageView;

    .line 15
    .line 16
    invoke-virtual {v0}, LV2/f$f;->i()Lcom/adguard/android/storage/DatePeriod;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Lm2/a;->a(Lcom/adguard/android/storage/DatePeriod;)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->e:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;->D(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;)LN4/Q;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0}, LN4/Q;->a()V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    invoke-virtual {p1}, LC5/b;->a()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, LV2/f$f;

    .line 44
    .line 45
    if-eqz v0, :cond_5

    .line 46
    .line 47
    invoke-virtual {v0}, LV2/f$f;->g()Lt1/c;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-nez v0, :cond_2

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->i:Landroid/widget/TextView;

    .line 55
    .line 56
    invoke-virtual {v0}, Lt1/c;->c()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 61
    .line 62
    .line 63
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->j:Landroid/widget/TextView;

    .line 64
    .line 65
    invoke-virtual {v0}, Lt1/c;->c()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 73
    .line 74
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->k:Landroid/widget/ImageView;

    .line 75
    .line 76
    invoke-direct {v1, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->e:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    .line 80
    .line 81
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;->E(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;)LV2/f;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r$a;

    .line 86
    .line 87
    invoke-direct {v3, v1}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r$a;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2, v0, v3}, LV2/f;->k(Lt1/c;Lkotlin/jvm/functions/Function1;)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->e:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    .line 94
    .line 95
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->l:Ljava/lang/String;

    .line 96
    .line 97
    invoke-static {v0, p1, v1}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;->I(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;LC5/b;Ljava/lang/String;)LN4/Q;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;->H(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;LN4/Q;)V

    .line 102
    .line 103
    .line 104
    sget-object p1, Lh5/a;->a:Lh5/a;

    .line 105
    .line 106
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->e:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    .line 107
    .line 108
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;->B(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    const/4 v1, 0x0

    .line 113
    if-nez v0, :cond_3

    .line 114
    .line 115
    const-string v0, "progress"

    .line 116
    .line 117
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    move-object v0, v1

    .line 121
    :cond_3
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->e:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    .line 122
    .line 123
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;->C(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    if-nez v2, :cond_4

    .line 128
    .line 129
    const-string v2, "recycler"

    .line 130
    .line 131
    invoke-static {v2}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_4
    move-object v1, v2

    .line 136
    :goto_0
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 137
    .line 138
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->n:Landroid/widget/ImageView;

    .line 139
    .line 140
    const/4 v4, 0x3

    .line 141
    new-array v4, v4, [Landroid/view/View;

    .line 142
    .line 143
    const/4 v5, 0x0

    .line 144
    aput-object v1, v4, v5

    .line 145
    .line 146
    const/4 v1, 0x1

    .line 147
    aput-object v2, v4, v1

    .line 148
    .line 149
    const/4 v1, 0x2

    .line 150
    aput-object v3, v4, v1

    .line 151
    .line 152
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r$b;

    .line 153
    .line 154
    invoke-direct {v1, v3}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r$b;-><init>(Landroid/widget/ImageView;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1, v0, v4, v1}, Lh5/a;->n(Landroid/view/View;[Landroid/view/View;Lt7/a;)Landroid/animation/Animator;

    .line 158
    .line 159
    .line 160
    :cond_5
    :goto_1
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$r;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
