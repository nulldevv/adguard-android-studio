.class public final Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;
.super LN4/S;
.source "StatisticsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "s"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;",
        "LN4/S;",
        "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;",
        "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;",
        "type",
        "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;",
        "networkType",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V",
        "g",
        "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;",
        "j",
        "()Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;",
        "h",
        "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;",
        "i",
        "()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;",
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
.field public final g:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

.field public final h:Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;",
            "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "networkType"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;->i:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 12
    .line 13
    sget v2, Le/g;->x4:I

    .line 14
    .line 15
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s$a;

    .line 16
    .line 17
    invoke-direct {v3, p2, p3, p1}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V

    .line 18
    .line 19
    .line 20
    new-instance v5, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s$b;

    .line 21
    .line 22
    invoke-direct {v5, p2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;)V

    .line 23
    .line 24
    .line 25
    new-instance v6, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s$c;

    .line 26
    .line 27
    invoke-direct {v6, p3}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s$c;-><init>(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 28
    .line 29
    .line 30
    const/16 v8, 0x24

    .line 31
    .line 32
    const/4 v9, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v7, 0x0

    .line 35
    move-object v1, p0

    .line 36
    invoke-direct/range {v1 .. v9}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 37
    .line 38
    .line 39
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;->g:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 40
    .line 41
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;->h:Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final i()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;->h:Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;->g:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 2
    .line 3
    return-object v0
.end method
