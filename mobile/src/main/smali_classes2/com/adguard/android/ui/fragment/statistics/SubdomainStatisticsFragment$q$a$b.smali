.class public final Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q$a$b;
.super Lkotlin/jvm/internal/r;
.source "SubdomainStatisticsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q$a;->a(LD4/q;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Lcom/adguard/android/storage/DatePeriod;",
        "Ly4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Lcom/adguard/android/storage/DatePeriod;",
        "newPeriod",
        "Ly4/b;",
        "dialog",
        "Le7/E;",
        "a",
        "(Lcom/adguard/android/storage/DatePeriod;Ly4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/storage/DatePeriod;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q$a$b;->e:Lcom/adguard/android/storage/DatePeriod;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q$a$b;->i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q$a$b;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q$a$b;->k:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q$a$b;->l:Ljava/lang/String;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Lcom/adguard/android/storage/DatePeriod;Ly4/b;)V
    .locals 4

    .line 1
    const-string v0, "newPeriod"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dialog"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q$a$b;->e:Lcom/adguard/android/storage/DatePeriod;

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q$a$b;->i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;->D(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)LV2/n;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q$a$b;->j:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q$a$b;->k:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q$a$b;->l:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, p1, v1, v2, v3}, LV2/n;->j(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p2}, Ly4/d;->dismiss()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/android/storage/DatePeriod;

    .line 2
    .line 3
    check-cast p2, Ly4/b;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q$a$b;->a(Lcom/adguard/android/storage/DatePeriod;Ly4/b;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Le7/E;->a:Le7/E;

    .line 9
    .line 10
    return-object p1
.end method
