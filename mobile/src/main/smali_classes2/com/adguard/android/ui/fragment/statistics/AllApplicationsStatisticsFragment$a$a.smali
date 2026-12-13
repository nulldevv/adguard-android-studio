.class public final Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;
.super Lkotlin/jvm/internal/r;
.source "AllApplicationsStatisticsFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:J

.field public final synthetic l:J

.field public final synthetic m:J


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-wide p4, p0, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;->k:J

    .line 8
    .line 9
    iput-wide p6, p0, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;->l:J

    .line 10
    .line 11
    iput-wide p8, p0, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;->m:J

    .line 12
    .line 13
    const/4 p1, 0x3

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;->c(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;Ljava/lang/String;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;Ljava/lang/String;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string p2, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "$packageName"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget p2, Le/f;->K:I

    .line 12
    .line 13
    new-instance v0, Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v1, "package_name"

    .line 19
    .line 20
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object p1, Le7/E;->a:Le7/E;

    .line 24
    .line 25
    invoke-static {p0, p2, v0}, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;->I(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;ILandroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V
    .locals 10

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
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;->B(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;)Lx5/n;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;->i:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p1, p3}, Lx5/n;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, LE5/b;

    .line 29
    .line 30
    const/4 p3, 0x0

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1}, LE5/b;->a()Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move-object p1, p3

    .line 39
    :goto_0
    const/4 v0, 0x0

    .line 40
    const/4 v1, 0x2

    .line 41
    invoke-static {p2, p1, v0, v1, p3}, Lp5/l$a;->b(Lp5/l;Landroid/graphics/drawable/Drawable;ZILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;->j:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    const-string p1, "getContext(...)"

    .line 54
    .line 55
    invoke-static {v2, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;

    .line 59
    .line 60
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;->C(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;)LF5/f;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    iget-wide v4, p0, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;->k:J

    .line 65
    .line 66
    iget-wide v6, p0, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;->l:J

    .line 67
    .line 68
    iget-wide v8, p0, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;->m:J

    .line 69
    .line 70
    invoke-static/range {v2 .. v9}, Lm2/c;->a(Landroid/content/Context;LF5/f;JJJ)Ljava/lang/CharSequence;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/CharSequence;)V

    .line 75
    .line 76
    .line 77
    sget p1, Le/e;->j0:I

    .line 78
    .line 79
    invoke-static {p2, p1, v0, v1, p3}, Lp5/d$a;->a(Lp5/d;IZILjava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;

    .line 83
    .line 84
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;->i:Ljava/lang/String;

    .line 85
    .line 86
    new-instance v0, Ll2/d;

    .line 87
    .line 88
    invoke-direct {v0, p1, p3}, Ll2/d;-><init>(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 92
    .line 93
    .line 94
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
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;->b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
