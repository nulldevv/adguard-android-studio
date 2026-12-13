.class public final Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h$a;
.super Lkotlin/jvm/internal/r;
.source "ApplicationStatisticsFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lc1/e;)V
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "view",
        "LN4/P$b;",
        "LN4/P;",
        "<anonymous parameter 1>",
        "Le7/E;",
        "b",
        "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

.field public final synthetic i:Lc1/e;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lc1/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h$a;->e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h$a;->i:Lc1/e;

    .line 4
    .line 5
    const/4 p1, 0x3

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lc1/e;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h$a;->c(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lc1/e;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lc1/e;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string p2, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "$companyStatistic"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget p2, Le/f;->f:I

    .line 12
    .line 13
    new-instance v0, Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Lc1/e;->c()Lt1/c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Lt1/c;->e()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const-string v1, "company name"

    .line 27
    .line 28
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sget-object p1, Le7/E;->a:Le7/E;

    .line 32
    .line 33
    invoke-static {p0, p2, v0}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;->I(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;ILandroid/os/Bundle;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V
    .locals 8

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "view"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "<anonymous parameter 1>"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 17
    .line 18
    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h$a;->e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 22
    .line 23
    invoke-static {p3}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;->H(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)LV2/e;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h$a;->i:Lc1/e;

    .line 28
    .line 29
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h$a$a;

    .line 30
    .line 31
    invoke-direct {v1, p1}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h$a$a;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p3, v0, v1}, LV2/e;->l(Lc1/e;Lkotlin/jvm/functions/Function1;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h$a;->i:Lc1/e;

    .line 38
    .line 39
    invoke-virtual {p1}, Lc1/e;->c()Lt1/c;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Lt1/c;->c()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const-string p1, "getContext(...)"

    .line 55
    .line 56
    invoke-static {v0, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h$a;->e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;->D(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)LF5/f;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h$a;->i:Lc1/e;

    .line 66
    .line 67
    invoke-virtual {p1}, Lc1/e;->a()J

    .line 68
    .line 69
    .line 70
    move-result-wide v2

    .line 71
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h$a;->i:Lc1/e;

    .line 72
    .line 73
    invoke-virtual {p1}, Lc1/e;->b()J

    .line 74
    .line 75
    .line 76
    move-result-wide v4

    .line 77
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h$a;->i:Lc1/e;

    .line 78
    .line 79
    invoke-virtual {p1}, Lc1/e;->e()J

    .line 80
    .line 81
    .line 82
    move-result-wide v6

    .line 83
    invoke-static/range {v0 .. v7}, Lm2/c;->a(Landroid/content/Context;LF5/f;JJJ)Ljava/lang/CharSequence;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/CharSequence;)V

    .line 88
    .line 89
    .line 90
    sget p1, Le/e;->j0:I

    .line 91
    .line 92
    const/4 p3, 0x2

    .line 93
    const/4 v0, 0x0

    .line 94
    const/4 v1, 0x0

    .line 95
    invoke-static {p2, p1, v1, p3, v0}, Lp5/d$a;->a(Lp5/d;IZILjava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h$a;->e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 99
    .line 100
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h$a;->i:Lc1/e;

    .line 101
    .line 102
    new-instance v0, Ll2/q;

    .line 103
    .line 104
    invoke-direct {v0, p1, p3}, Ll2/q;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lc1/e;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h$a;->b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
