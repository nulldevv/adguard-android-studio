.class public final LZ3/o;
.super Landroidx/lifecycle/ViewModel;
.source "StoryViewerViewModel.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0014\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "LZ3/o;",
        "Landroidx/lifecycle/ViewModel;",
        "LZ3/n;",
        "integration",
        "LZ3/j;",
        "scheduler",
        "Lkotlin/Function0;",
        "",
        "timeProvider",
        "<init>",
        "(LZ3/n;LZ3/j;LB6/a;)V",
        "Lm6/E;",
        "onCleared",
        "()V",
        "Lb4/b;",
        "a",
        "Lb4/b;",
        "getConfig",
        "()Lb4/b;",
        "config",
        "LZ3/g;",
        "b",
        "LZ3/g;",
        "getPlayer",
        "()LZ3/g;",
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
.field public final a:Lb4/b;

.field public final b:LZ3/g;


# direct methods
.method public constructor <init>(LZ3/n;LZ3/j;LB6/a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ3/n;",
            "LZ3/j;",
            "LB6/a<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "integration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "scheduler"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "timeProvider"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Landroidx/lifecycle/ViewModel;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, LZ3/n;->a()Lb4/b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, LZ3/o;->a:Lb4/b;

    .line 24
    .line 25
    new-instance v0, LZ3/a;

    .line 26
    .line 27
    invoke-virtual {p1}, LZ3/n;->b()La4/b;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, LZ3/n;->c()La4/c;

    .line 31
    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-virtual {p1}, LZ3/n;->a()Lb4/b;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    const/4 v2, 0x0

    .line 39
    move-object v1, v0

    .line 40
    move-object v5, p2

    .line 41
    move-object v6, p3

    .line 42
    invoke-direct/range {v1 .. v6}, LZ3/a;-><init>(La4/b;La4/c;Lb4/b;LZ3/j;LB6/a;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, LZ3/o;->b:LZ3/g;

    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public onCleared()V
    .locals 2

    .line 1
    iget-object v0, p0, LZ3/o;->b:LZ3/g;

    .line 2
    .line 3
    sget-object v1, La4/a;->HostRequest:La4/a;

    .line 4
    .line 5
    invoke-interface {v0, v1}, LZ3/g;->a(La4/a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
