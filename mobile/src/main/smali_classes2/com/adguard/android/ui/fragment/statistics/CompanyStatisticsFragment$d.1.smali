.class public final Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d;
.super LN4/S;
.source "CompanyStatisticsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0003R\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0018\u0010\u0004\u001a\u00060\u0003R\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d;",
        "LN4/S;",
        "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;",
        "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$c;",
        "chartConfiguration",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$c;)V",
        "g",
        "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$c;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final g:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$c;

.field public final synthetic h:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$c;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$c;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "chartConfiguration"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d;->h:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    .line 7
    .line 8
    sget v2, Le/g;->V2:I

    .line 9
    .line 10
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d$a;

    .line 11
    .line 12
    invoke-direct {v3, p2}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$c;)V

    .line 13
    .line 14
    .line 15
    sget-object v5, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d$b;->e:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d$b;

    .line 16
    .line 17
    new-instance v6, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d$c;

    .line 18
    .line 19
    invoke-direct {v6, p2}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d$c;-><init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$c;)V

    .line 20
    .line 21
    .line 22
    const/16 v8, 0x24

    .line 23
    .line 24
    const/4 v9, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v7, 0x0

    .line 27
    move-object v1, p0

    .line 28
    invoke-direct/range {v1 .. v9}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 29
    .line 30
    .line 31
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d;->g:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$c;

    .line 32
    .line 33
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d;)Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d;->g:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$c;

    .line 2
    .line 3
    return-object p0
.end method
