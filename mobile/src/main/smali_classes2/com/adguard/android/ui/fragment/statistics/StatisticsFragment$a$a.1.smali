.class public final Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;
.super Lkotlin/jvm/internal/r;
.source "StatisticsFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LW2/b;Ljava/util/List;LC5/a;)V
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;",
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;",
        "view",
        "LN4/P$b;",
        "LN4/P;",
        "assistant",
        "Le7/E;",
        "b",
        "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

.field public final synthetic i:LW2/b;

.field public final synthetic j:LC5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$l;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LW2/b;LC5/a;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;",
            "LW2/b;",
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/util/List<",
            "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$l;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->i:LW2/b;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->j:LC5/a;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->k:Ljava/util/List;

    .line 8
    .line 9
    const/4 p1, 0x3

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static synthetic a(LC5/a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;LN4/P$b;LN4/e0$a;Ljava/util/List;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->d(LC5/a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;LN4/P$b;LN4/e0$a;Ljava/util/List;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(LC5/a;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;)I"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LC5/a;->a()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    sget p0, Le/e;->k0:I

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget p0, Le/e;->h0:I

    .line 17
    .line 18
    :goto_0
    return p0
.end method

.method public static final d(LC5/a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;LN4/P$b;LN4/e0$a;Ljava/util/List;Landroid/view/View;)V
    .locals 3

    .line 1
    const-string p5, "$openedHolder"

    .line 2
    .line 3
    invoke-static {p0, p5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p5, "$view"

    .line 7
    .line 8
    invoke-static {p1, p5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p5, "$assistant"

    .line 12
    .line 13
    invoke-static {p2, p5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p5, "$this_null"

    .line 17
    .line 18
    invoke-static {p3, p5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p5, "$appCompanies"

    .line 22
    .line 23
    invoke-static {p4, p5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, LC5/a;->a()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p5

    .line 30
    check-cast p5, Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-virtual {p5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    .line 34
    .line 35
    move-result p5

    .line 36
    xor-int/lit8 p5, p5, 0x1

    .line 37
    .line 38
    invoke-static {p5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 39
    .line 40
    .line 41
    move-result-object p5

    .line 42
    invoke-virtual {p0, p5}, LC5/a;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->c(LC5/a;)I

    .line 46
    .line 47
    .line 48
    move-result p5

    .line 49
    const/4 v0, 0x2

    .line 50
    const/4 v1, 0x0

    .line 51
    const/4 v2, 0x0

    .line 52
    invoke-static {p1, p5, v2, v0, v1}, Lp5/i$a;->a(Lp5/i;IZILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, LC5/a;->a()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, Ljava/lang/Boolean;

    .line 60
    .line 61
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-eqz p0, :cond_0

    .line 66
    .line 67
    invoke-virtual {p2, p3, p4}, LN4/P$b;->d(LN4/e0$a;Ljava/util/List;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    invoke-virtual {p2, p3, p0}, LN4/P$b;->m(LN4/e0$a;I)V

    .line 76
    .line 77
    .line 78
    :goto_0
    return-void
.end method


# virtual methods
.method public final b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;LN4/P$b;)V
    .locals 12

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "view"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "assistant"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->D(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)Lx5/n;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->i:LW2/b;

    .line 23
    .line 24
    invoke-virtual {v1}, LW2/b;->d()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Lx5/n;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, LE5/b;

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {v0}, LE5/b;->a()Landroid/graphics/drawable/Drawable;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move-object v0, v1

    .line 43
    :goto_0
    const/4 v2, 0x0

    .line 44
    const/4 v3, 0x2

    .line 45
    invoke-static {p2, v0, v2, v3, v1}, Lp5/l$a;->b(Lp5/l;Landroid/graphics/drawable/Drawable;ZILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->j:LC5/a;

    .line 49
    .line 50
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->c(LC5/a;)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    invoke-static {p2, v0, v2, v3, v1}, Lp5/i$a;->a(Lp5/i;IZILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->i:LW2/b;

    .line 58
    .line 59
    invoke-virtual {v0}, LW2/b;->a()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;->setMiddleTitle(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const/4 v0, 0x1

    .line 67
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;->setMiddleTitleSingleLine(Z)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    const-string v0, "getContext(...)"

    .line 75
    .line 76
    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 80
    .line 81
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->E(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)LF5/f;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->i:LW2/b;

    .line 86
    .line 87
    invoke-virtual {v0}, LW2/b;->b()J

    .line 88
    .line 89
    .line 90
    move-result-wide v6

    .line 91
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->i:LW2/b;

    .line 92
    .line 93
    invoke-virtual {v0}, LW2/b;->c()J

    .line 94
    .line 95
    .line 96
    move-result-wide v8

    .line 97
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->i:LW2/b;

    .line 98
    .line 99
    invoke-virtual {v0}, LW2/b;->e()J

    .line 100
    .line 101
    .line 102
    move-result-wide v10

    .line 103
    invoke-static/range {v4 .. v11}, Lm2/c;->a(Landroid/content/Context;LF5/f;JJJ)Ljava/lang/CharSequence;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;->setMiddleSummary(Ljava/lang/CharSequence;)V

    .line 108
    .line 109
    .line 110
    sget v0, Le/e;->j0:I

    .line 111
    .line 112
    invoke-static {p2, v0, v2, v3, v1}, Lp5/d$a;->a(Lp5/d;IZILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a$a;

    .line 116
    .line 117
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 118
    .line 119
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->i:LW2/b;

    .line 120
    .line 121
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LW2/b;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;->setEndIconClickListener(Lt7/a;)V

    .line 125
    .line 126
    .line 127
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->j:LC5/a;

    .line 128
    .line 129
    iget-object v8, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->k:Ljava/util/List;

    .line 130
    .line 131
    new-instance v0, Ll2/x0;

    .line 132
    .line 133
    move-object v3, v0

    .line 134
    move-object v5, p2

    .line 135
    move-object v6, p3

    .line 136
    move-object v7, p1

    .line 137
    invoke-direct/range {v3 .. v8}, Ll2/x0;-><init>(LC5/a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;LN4/P$b;LN4/e0$a;Ljava/util/List;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 141
    .line 142
    .line 143
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;->b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
