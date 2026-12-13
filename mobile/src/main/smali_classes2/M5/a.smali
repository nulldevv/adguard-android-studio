.class public LM5/a;
.super LM5/c;
.source "TelemetryViewModel.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "LM5/a;",
        "LM5/c;",
        "LJ3/t;",
        "eventsManager",
        "<init>",
        "(LJ3/t;)V",
        "LJ3/g;",
        "eventName",
        "LJ3/k;",
        "refPage",
        "Le7/E;",
        "a",
        "(LJ3/g;LJ3/k;)V",
        "page",
        "b",
        "(LJ3/k;LJ3/k;)V",
        "LJ3/t;",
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
.field public final a:LJ3/t;


# direct methods
.method public constructor <init>(LJ3/t;)V
    .locals 1

    .line 1
    const-string v0, "eventsManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LM5/c;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LM5/a;->a:LJ3/t;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LJ3/g;LJ3/k;)V
    .locals 2

    .line 1
    const-string v0, "eventName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM5/a;->a:LJ3/t;

    .line 7
    .line 8
    new-instance v1, LJ3/b;

    .line 9
    .line 10
    invoke-interface {p1}, LJ3/g;->getTitle()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    invoke-interface {p2}, LJ3/k;->getTitle()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p2, 0x0

    .line 22
    :goto_0
    invoke-direct {v1, p1, p2}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, LJ3/t;->c(LJ3/b;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final b(LJ3/k;LJ3/k;)V
    .locals 2

    .line 1
    const-string v0, "page"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM5/a;->a:LJ3/t;

    .line 7
    .line 8
    new-instance v1, LJ3/h;

    .line 9
    .line 10
    invoke-interface {p1}, LJ3/k;->getTitle()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    invoke-interface {p2}, LJ3/k;->getTitle()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p2, 0x0

    .line 22
    :goto_0
    invoke-direct {v1, p1, p2}, LJ3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, LJ3/t;->b(LJ3/h;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
