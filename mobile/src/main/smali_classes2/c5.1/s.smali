.class public final Lc5/s;
.super Landroidx/lifecycle/ViewModel;
.source "StoryViewerViewModel.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0014\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0012\u001a\u00020\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u000f\u0010\u0011R\u0017\u0010\u0017\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0014\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "Lc5/s;",
        "Landroidx/lifecycle/ViewModel;",
        "Lc5/r;",
        "integration",
        "Lc5/o;",
        "scheduler",
        "Lkotlin/Function0;",
        "",
        "timeProvider",
        "<init>",
        "(Lc5/r;Lc5/o;Lt7/a;)V",
        "Le7/E;",
        "onCleared",
        "()V",
        "Le5/d;",
        "a",
        "Le5/d;",
        "()Le5/d;",
        "config",
        "Lc5/h;",
        "b",
        "Lc5/h;",
        "()Lc5/h;",
        "player",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Le5/d;

.field public final b:Lc5/h;


# direct methods
.method public constructor <init>(Lc5/r;Lc5/o;Lt7/a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc5/r;",
            "Lc5/o;",
            "Lt7/a<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "integration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "scheduler"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "timeProvider"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Landroidx/lifecycle/ViewModel;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Lc5/r;->a()Le5/d;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lc5/s;->a:Le5/d;

    .line 24
    .line 25
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/stories/a;

    .line 26
    .line 27
    invoke-virtual {p1}, Lc5/r;->b()Ld5/c;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {p1}, Lc5/r;->c()Ld5/d;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {p1}, Lc5/r;->a()Le5/d;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    move-object v1, v0

    .line 40
    move-object v5, p2

    .line 41
    move-object v6, p3

    .line 42
    invoke-direct/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/stories/a;-><init>(Ld5/c;Ld5/d;Le5/d;Lc5/o;Lt7/a;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lc5/s;->b:Lc5/h;

    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public final a()Le5/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lc5/s;->a:Le5/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Lc5/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lc5/s;->b:Lc5/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public onCleared()V
    .locals 2

    .line 1
    iget-object v0, p0, Lc5/s;->b:Lc5/h;

    .line 2
    .line 3
    sget-object v1, Ld5/b;->HostRequest:Ld5/b;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lc5/h;->i(Ld5/b;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
