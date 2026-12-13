.class public final Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q;
.super Lkotlin/jvm/internal/r;
.source "SubdomainStatisticsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;->O(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/k<",
        "Lcom/adguard/android/storage/DatePeriod;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LC4/k;",
        "Lcom/adguard/android/storage/DatePeriod;",
        "Le7/E;",
        "a",
        "(LC4/k;)V"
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
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q;->e:Lcom/adguard/android/storage/DatePeriod;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q;->i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q;->k:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q;->l:Ljava/lang/String;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LC4/k;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC4/k<",
            "Lcom/adguard/android/storage/DatePeriod;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "$this$singleChoiceDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->EA:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget v1, Le/l;->FA:I

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LC4/f;->g(I)V

    .line 22
    .line 23
    .line 24
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q$a;

    .line 25
    .line 26
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q;->e:Lcom/adguard/android/storage/DatePeriod;

    .line 27
    .line 28
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q;->i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

    .line 29
    .line 30
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q;->j:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q;->k:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q;->l:Ljava/lang/String;

    .line 35
    .line 36
    move-object v2, v0

    .line 37
    invoke-direct/range {v2 .. v7}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q$a;-><init>(Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, LC4/k;->A(Lkotlin/jvm/functions/Function1;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/k;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$q;->a(LC4/k;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
