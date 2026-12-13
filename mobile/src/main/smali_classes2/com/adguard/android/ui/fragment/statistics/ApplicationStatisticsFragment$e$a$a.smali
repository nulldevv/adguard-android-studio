.class public final Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e$a$a;
.super Lkotlin/jvm/internal/r;
.source "ApplicationStatisticsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e$a;->a(LN4/e0$a;Landroid/view/View;LN4/P$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lw4/b<",
        "Ljava/lang/Long;",
        "Ljava/lang/Long;",
        "Lm5/k;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Lw4/b;",
        "",
        "Lm5/k;",
        "Le7/E;",
        "a",
        "(Lw4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;

.field public final synthetic i:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e$a$a;->i:Landroid/view/View;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Lw4/b;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw4/b<",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "Lm5/k;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "$this$chart"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;->c()Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e$a$a$a;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e$a$a;->i:Landroid/view/View;

    .line 15
    .line 16
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;

    .line 17
    .line 18
    invoke-direct {v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e$a$a$a;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0, v1}, Lw4/b;->a(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)V

    .line 22
    .line 23
    .line 24
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e$a$a$b;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;

    .line 27
    .line 28
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e$a$a$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Lw4/b;->c(Lkotlin/jvm/functions/Function1;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lw4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e$a$a;->a(Lw4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
