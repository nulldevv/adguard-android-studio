.class public final Lb2/m;
.super Landroidx/lifecycle/ViewModel;
.source "TvDialogClearStatisticsViewModel.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "Lb2/m;",
        "Landroidx/lifecycle/ViewModel;",
        "Ln/a;",
        "batteryManager",
        "LW0/d;",
        "statisticsManager",
        "LE/l;",
        "filteringLogManager",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Ln/a;LW0/d;LE/l;Lp2/M;)V",
        "Lm6/E;",
        "d",
        "()V",
        "a",
        "Ln/a;",
        "b",
        "LW0/d;",
        "c",
        "LE/l;",
        "Lp2/K;",
        "Lp2/K;",
        "singleThread",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Ln/a;

.field public final b:LW0/d;

.field public final c:LE/l;

.field public final d:Lp2/K;


# direct methods
.method public constructor <init>(Ln/a;LW0/d;LE/l;Lp2/M;)V
    .locals 1

    .line 1
    const-string v0, "batteryManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "statisticsManager"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "filteringLogManager"

    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string/jumbo v0, "threading"

    .line 18
    .line 19
    .line 20
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0}, Landroidx/lifecycle/ViewModel;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lb2/m;->a:Ln/a;

    .line 27
    .line 28
    iput-object p2, p0, Lb2/m;->b:LW0/d;

    .line 29
    .line 30
    iput-object p3, p0, Lb2/m;->c:LE/l;

    .line 31
    .line 32
    const-string/jumbo p1, "tv-clear-statistics-dialog-view-model"

    .line 33
    .line 34
    .line 35
    invoke-interface {p4, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Lb2/m;->d:Lp2/K;

    .line 40
    .line 41
    return-void
.end method

.method public static final synthetic a(Lb2/m;)Ln/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/m;->a:Ln/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(Lb2/m;)LE/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/m;->c:LE/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(Lb2/m;)LW0/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/m;->b:LW0/d;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final d()V
    .locals 2

    .line 1
    iget-object v0, p0, Lb2/m;->d:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lb2/m$a;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lb2/m$a;-><init>(Lb2/m;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
