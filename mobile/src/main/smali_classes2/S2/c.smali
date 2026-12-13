.class public final LS2/c;
.super LI2/p;
.source "HttpsFilteredWebsitesViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS2/c$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u00002\u00020\u0001:\u0001!B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R#\u0010\u001e\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00190\u00180\u00178\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR\u001a\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u001f\u00a8\u0006\""
    }
    d2 = {
        "LS2/c;",
        "LI2/p;",
        "Lo2/K;",
        "catalog",
        "LJ/i;",
        "httpsFilteringManager",
        "Lm3/e;",
        "bus",
        "LJ3/t;",
        "eventsManager",
        "Lo2/l;",
        "store",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Lo2/K;LJ/i;Lm3/e;LJ3/t;Lo2/l;Lm3/N;)V",
        "Lo2/n;",
        "updated",
        "Le7/E;",
        "e",
        "(Lo2/n;)V",
        "c",
        "LJ/i;",
        "Lg5/l;",
        "LC5/b;",
        "LS2/c$a;",
        "d",
        "Lg5/l;",
        "g",
        "()Lg5/l;",
        "configurationLiveData",
        "LC5/b;",
        "configurationHolder",
        "a",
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
.field public final c:LJ/i;

.field public final d:Lg5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg5/l<",
            "LC5/b<",
            "LS2/c$a;",
            ">;>;"
        }
    .end annotation
.end field

.field public final e:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LS2/c$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lo2/K;LJ/i;Lm3/e;LJ3/t;Lo2/l;Lm3/N;)V
    .locals 8

    .line 1
    const-string v0, "catalog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "httpsFilteringManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "bus"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "eventsManager"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "store"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "threading"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v5, "https-filtered-websites"

    .line 32
    .line 33
    move-object v1, p0

    .line 34
    move-object v2, p4

    .line 35
    move-object v3, p3

    .line 36
    move-object v4, p5

    .line 37
    move-object v6, p1

    .line 38
    move-object v7, p6

    .line 39
    invoke-direct/range {v1 .. v7}, LI2/p;-><init>(LJ3/t;Lm3/e;Lo2/l;Ljava/lang/String;Lo2/G0;Lm3/N;)V

    .line 40
    .line 41
    .line 42
    iput-object p2, p0, LS2/c;->c:LJ/i;

    .line 43
    .line 44
    new-instance p1, Lg5/l;

    .line 45
    .line 46
    invoke-direct {p1}, Lg5/l;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, LS2/c;->d:Lg5/l;

    .line 50
    .line 51
    new-instance p1, LC5/b;

    .line 52
    .line 53
    const/4 p2, 0x0

    .line 54
    const/4 p3, 0x1

    .line 55
    invoke-direct {p1, p2, p3, p2}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 56
    .line 57
    .line 58
    iput-object p1, p0, LS2/c;->e:LC5/b;

    .line 59
    .line 60
    return-void
.end method


# virtual methods
.method public e(Lo2/n;)V
    .locals 5

    .line 1
    const-string v0, "updated"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS2/c;->c:LJ/i;

    .line 7
    .line 8
    invoke-interface {v0}, LJ/i;->B4()LJ/l;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, LJ/l;->f()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {v0}, LJ/l;->d()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget-object v2, p0, LS2/c;->e:LC5/b;

    .line 21
    .line 22
    new-instance v3, LS2/c$a;

    .line 23
    .line 24
    invoke-virtual {p1}, Lo2/n;->b()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    const/4 v4, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v4, 0x0

    .line 35
    :goto_0
    invoke-static {v4}, LX4/b;->j(Z)LX4/a;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-direct {v3, p1, v1, v0, v4}, LS2/c$a;-><init>(Ljava/util/List;ZZLX4/a;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2, v3}, LC5/b;->e(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, LS2/c;->d:Lg5/l;

    .line 46
    .line 47
    iget-object v0, p0, LS2/c;->e:LC5/b;

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final g()Lg5/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg5/l<",
            "LC5/b<",
            "LS2/c$a;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LS2/c;->d:Lg5/l;

    .line 2
    .line 3
    return-object v0
.end method
