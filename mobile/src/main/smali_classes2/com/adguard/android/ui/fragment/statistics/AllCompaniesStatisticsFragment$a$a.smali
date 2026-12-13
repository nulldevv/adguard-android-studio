.class public final Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment$a$a;
.super Lkotlin/jvm/internal/r;
.source "AllCompaniesStatisticsFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;LV2/b$a;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;

.field public final synthetic i:LV2/b$a;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;LV2/b$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment$a$a;->i:LV2/b$a;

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

.method public static synthetic a(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;LV2/b$a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment$a$a;->c(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;LV2/b$a;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;LV2/b$a;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string p2, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "$companyData"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget p2, Le/f;->J:I

    .line 12
    .line 13
    new-instance v0, Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v1, "company name"

    .line 19
    .line 20
    invoke-virtual {p1}, LV2/b$a;->e()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sget-object p1, Le7/E;->a:Le7/E;

    .line 28
    .line 29
    invoke-static {p0, p2, v0}, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;->H(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;ILandroid/os/Bundle;)V

    .line 30
    .line 31
    .line 32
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
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;

    .line 22
    .line 23
    invoke-static {p3}, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;->G(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;)LV2/b;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment$a$a;->i:LV2/b$a;

    .line 28
    .line 29
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment$a$a$a;

    .line 30
    .line 31
    invoke-direct {v1, p1}, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment$a$a$a;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p3, v0, v1}, LV2/b;->f(LV2/b$a;Lkotlin/jvm/functions/Function1;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment$a$a;->i:LV2/b$a;

    .line 38
    .line 39
    invoke-virtual {p1}, LV2/b$a;->c()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const-string p1, "getContext(...)"

    .line 51
    .line 52
    invoke-static {v0, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;

    .line 56
    .line 57
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;->B(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;)LF5/f;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment$a$a;->i:LV2/b$a;

    .line 62
    .line 63
    invoke-virtual {p1}, LV2/b$a;->a()J

    .line 64
    .line 65
    .line 66
    move-result-wide v2

    .line 67
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment$a$a;->i:LV2/b$a;

    .line 68
    .line 69
    invoke-virtual {p1}, LV2/b$a;->b()J

    .line 70
    .line 71
    .line 72
    move-result-wide v4

    .line 73
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment$a$a;->i:LV2/b$a;

    .line 74
    .line 75
    invoke-virtual {p1}, LV2/b$a;->f()J

    .line 76
    .line 77
    .line 78
    move-result-wide v6

    .line 79
    invoke-static/range {v0 .. v7}, Lm2/c;->a(Landroid/content/Context;LF5/f;JJJ)Ljava/lang/CharSequence;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/CharSequence;)V

    .line 84
    .line 85
    .line 86
    sget p1, Le/e;->j0:I

    .line 87
    .line 88
    const/4 p3, 0x2

    .line 89
    const/4 v0, 0x0

    .line 90
    const/4 v1, 0x0

    .line 91
    invoke-static {p2, p1, v1, p3, v0}, Lp5/d$a;->a(Lp5/d;IZILjava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;

    .line 95
    .line 96
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment$a$a;->i:LV2/b$a;

    .line 97
    .line 98
    new-instance v0, Ll2/g;

    .line 99
    .line 100
    invoke-direct {v0, p1, p3}, Ll2/g;-><init>(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;LV2/b$a;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 104
    .line 105
    .line 106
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
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment$a$a;->b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
