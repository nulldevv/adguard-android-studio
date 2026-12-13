.class public final Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a;
.super LN4/s;
.source "StatisticsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/s<",
        "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u000f\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\u0010\u0007\u001a\u000c\u0012\u0008\u0012\u00060\u0006R\u00020\u00020\u0005\u0012\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R!\u0010\u0007\u001a\u000c\u0012\u0008\u0012\u00060\u0006R\u00020\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014R\u001d\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a;",
        "LN4/s;",
        "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;",
        "LW2/b;",
        "applicationStatistic",
        "",
        "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$l;",
        "appCompanies",
        "LC5/a;",
        "",
        "openedHolder",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LW2/b;Ljava/util/List;LC5/a;)V",
        "g",
        "LW2/b;",
        "i",
        "()LW2/b;",
        "h",
        "Ljava/util/List;",
        "getAppCompanies",
        "()Ljava/util/List;",
        "LC5/a;",
        "getOpenedHolder",
        "()LC5/a;",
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
.field public final g:LW2/b;

.field public final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$l;",
            ">;"
        }
    .end annotation
.end field

.field public final i:LC5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LW2/b;Ljava/util/List;LC5/a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LW2/b;",
            "Ljava/util/List<",
            "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$l;",
            ">;",
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "applicationStatistic"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "appCompanies"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "openedHolder"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a;->j:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 17
    .line 18
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;

    .line 19
    .line 20
    invoke-direct {v2, p1, p2, p4, p3}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LW2/b;LC5/a;Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$b;

    .line 24
    .line 25
    invoke-direct {v4, p2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$b;-><init>(LW2/b;)V

    .line 26
    .line 27
    .line 28
    new-instance v5, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$c;

    .line 29
    .line 30
    invoke-direct {v5, p2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a$c;-><init>(LW2/b;)V

    .line 31
    .line 32
    .line 33
    const/16 v7, 0x12

    .line 34
    .line 35
    const/4 v8, 0x0

    .line 36
    const/4 v3, 0x0

    .line 37
    const/4 v6, 0x0

    .line 38
    move-object v1, p0

    .line 39
    invoke-direct/range {v1 .. v8}, LN4/s;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 40
    .line 41
    .line 42
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a;->g:LW2/b;

    .line 43
    .line 44
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a;->h:Ljava/util/List;

    .line 45
    .line 46
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a;->i:LC5/a;

    .line 47
    .line 48
    return-void
.end method


# virtual methods
.method public final i()LW2/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a;->g:LW2/b;

    .line 2
    .line 3
    return-object v0
.end method
