.class public final Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i$c;
.super Lkotlin/jvm/internal/r;
.source "CompanyStatisticsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;-><init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;",
        "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;",
        "it",
        "",
        "a",
        "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;)Ljava/lang/Boolean;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:J

.field public final synthetic i:J

.field public final synthetic j:J


# direct methods
.method public constructor <init>(JJJ)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i$c;->e:J

    .line 2
    .line 3
    iput-wide p3, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i$c;->i:J

    .line 4
    .line 5
    iput-wide p5, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i$c;->j:J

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
.method public final a(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;)Ljava/lang/Boolean;
    .locals 4

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i$c;->e:J

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;->i()J

    .line 9
    .line 10
    .line 11
    move-result-wide v2

    .line 12
    cmp-long v0, v0, v2

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    iget-wide v0, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i$c;->i:J

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;->j()J

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    cmp-long v0, v0, v2

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    iget-wide v0, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i$c;->j:J

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;->l()J

    .line 29
    .line 30
    .line 31
    move-result-wide v2

    .line 32
    cmp-long p1, v0, v2

    .line 33
    .line 34
    if-nez p1, :cond_0

    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i$c;->a(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
