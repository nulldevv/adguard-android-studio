.class public final Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$c;
.super LN4/A;
.source "StatisticsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/A<",
        "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0008\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$c;",
        "LN4/A;",
        "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;",
        "",
        "batteryUsageMah",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;D)V",
        "g",
        "D",
        "i",
        "()D",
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
.field public final g:D

.field public final synthetic h:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;D)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(D)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$c;->h:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 2
    .line 3
    sget v1, Le/g;->z4:I

    .line 4
    .line 5
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$c$a;

    .line 6
    .line 7
    invoke-direct {v2, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$c$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;D)V

    .line 8
    .line 9
    .line 10
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$c$b;

    .line 11
    .line 12
    invoke-direct {v4, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$c$b;-><init>(D)V

    .line 13
    .line 14
    .line 15
    const/16 v7, 0x34

    .line 16
    .line 17
    const/4 v8, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    move-object v0, p0

    .line 22
    invoke-direct/range {v0 .. v8}, LN4/A;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 23
    .line 24
    .line 25
    iput-wide p2, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$c;->g:D

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final i()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$c;->g:D

    .line 2
    .line 3
    return-wide v0
.end method
