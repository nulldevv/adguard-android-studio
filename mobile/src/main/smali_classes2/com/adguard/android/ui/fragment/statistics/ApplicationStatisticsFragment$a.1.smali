.class public final Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;
.super LN4/w;
.source "ApplicationStatisticsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/w<",
        "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\r\u001a\u0004\u0008\u0011\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0016\u001a\u0004\u0008\u0012\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;",
        "LN4/w;",
        "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;",
        "",
        "packageName",
        "appName",
        "",
        "uid",
        "LV2/e$a;",
        "settings",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;Ljava/lang/String;ILV2/e$a;)V",
        "g",
        "Ljava/lang/String;",
        "getPackageName",
        "()Ljava/lang/String;",
        "h",
        "getAppName",
        "i",
        "I",
        "j",
        "()I",
        "LV2/e$a;",
        "()LV2/e$a;",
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
.field public final g:Ljava/lang/String;

.field public final h:Ljava/lang/String;

.field public final i:I

.field public final j:LV2/e$a;

.field public final synthetic k:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;Ljava/lang/String;ILV2/e$a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "I",
            "LV2/e$a;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "packageName"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "appName"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "settings"

    .line 12
    .line 13
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;->k:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;

    .line 19
    .line 20
    move-object v1, v0

    .line 21
    move-object v2, p1

    .line 22
    move-object v3, p2

    .line 23
    move-object v4, p3

    .line 24
    move-object v5, p5

    .line 25
    move v6, p4

    .line 26
    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;Ljava/lang/String;LV2/e$a;I)V

    .line 27
    .line 28
    .line 29
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$b;

    .line 30
    .line 31
    invoke-direct {v4, p4}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$b;-><init>(I)V

    .line 32
    .line 33
    .line 34
    new-instance v5, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$c;

    .line 35
    .line 36
    invoke-direct {v5, p5}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a$c;-><init>(LV2/e$a;)V

    .line 37
    .line 38
    .line 39
    const/16 v7, 0x12

    .line 40
    .line 41
    const/4 v8, 0x0

    .line 42
    const/4 v3, 0x0

    .line 43
    const/4 v6, 0x0

    .line 44
    move-object v1, p0

    .line 45
    move-object v2, v0

    .line 46
    invoke-direct/range {v1 .. v8}, LN4/w;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 47
    .line 48
    .line 49
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;->g:Ljava/lang/String;

    .line 50
    .line 51
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;->h:Ljava/lang/String;

    .line 52
    .line 53
    iput p4, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;->i:I

    .line 54
    .line 55
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;->j:LV2/e$a;

    .line 56
    .line 57
    return-void
.end method


# virtual methods
.method public final i()LV2/e$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;->j:LV2/e$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;->i:I

    .line 2
    .line 3
    return v0
.end method
