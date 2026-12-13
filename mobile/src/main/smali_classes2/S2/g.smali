.class public final LS2/g;
.super LI2/p;
.source "ProxyViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS2/g$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u00002\u00020\u0001:\u0001%B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0014\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR#\u0010!\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R\u001a\u0010$\u001a\u0008\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#\u00a8\u0006&"
    }
    d2 = {
        "LS2/g;",
        "LI2/p;",
        "LI0/d;",
        "outboundProxyManager",
        "Ln0/b;",
        "integrationManager",
        "Lo2/i0;",
        "catalog",
        "Lm3/e;",
        "bus",
        "LJ3/t;",
        "eventsManager",
        "Lo2/l;",
        "store",
        "Lm3/N;",
        "threading",
        "<init>",
        "(LI0/d;Ln0/b;Lo2/i0;Lm3/e;LJ3/t;Lo2/l;Lm3/N;)V",
        "Lo2/n;",
        "updated",
        "Le7/E;",
        "e",
        "(Lo2/n;)V",
        "c",
        "LI0/d;",
        "d",
        "Ln0/b;",
        "Lg5/l;",
        "LC5/b;",
        "LS2/g$a;",
        "Lg5/l;",
        "g",
        "()Lg5/l;",
        "configurationLiveData",
        "f",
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
.field public final c:LI0/d;

.field public final d:Ln0/b;

.field public final e:Lg5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg5/l<",
            "LC5/b<",
            "LS2/g$a;",
            ">;>;"
        }
    .end annotation
.end field

.field public final f:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LS2/g$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LI0/d;Ln0/b;Lo2/i0;Lm3/e;LJ3/t;Lo2/l;Lm3/N;)V
    .locals 8

    .line 1
    const-string v0, "outboundProxyManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "integrationManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "catalog"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "bus"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "eventsManager"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "store"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "threading"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v5, "proxy-view-model"

    .line 37
    .line 38
    move-object v1, p0

    .line 39
    move-object v2, p5

    .line 40
    move-object v3, p4

    .line 41
    move-object v4, p6

    .line 42
    move-object v6, p3

    .line 43
    move-object v7, p7

    .line 44
    invoke-direct/range {v1 .. v7}, LI2/p;-><init>(LJ3/t;Lm3/e;Lo2/l;Ljava/lang/String;Lo2/G0;Lm3/N;)V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, LS2/g;->c:LI0/d;

    .line 48
    .line 49
    iput-object p2, p0, LS2/g;->d:Ln0/b;

    .line 50
    .line 51
    new-instance p1, Lg5/l;

    .line 52
    .line 53
    invoke-direct {p1}, Lg5/l;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, LS2/g;->e:Lg5/l;

    .line 57
    .line 58
    new-instance p1, LC5/b;

    .line 59
    .line 60
    const/4 p2, 0x0

    .line 61
    const/4 p3, 0x1

    .line 62
    invoke-direct {p1, p2, p3, p2}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 63
    .line 64
    .line 65
    iput-object p1, p0, LS2/g;->f:LC5/b;

    .line 66
    .line 67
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
    iget-object v0, p0, LS2/g;->c:LI0/d;

    .line 7
    .line 8
    invoke-interface {v0}, LI0/d;->f0()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-object v1, p0, LS2/g;->d:Ln0/b;

    .line 13
    .line 14
    invoke-interface {v1}, Ln0/b;->A8()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    iget-object v2, p0, LS2/g;->f:LC5/b;

    .line 19
    .line 20
    new-instance v3, LS2/g$a;

    .line 21
    .line 22
    invoke-virtual {p1}, Lo2/n;->b()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v0, 0x0

    .line 33
    :goto_0
    invoke-static {v0}, LX4/b;->j(Z)LX4/a;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v4, p0, LS2/g;->c:LI0/d;

    .line 38
    .line 39
    invoke-interface {v4}, LI0/d;->F4()Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    invoke-direct {v3, p1, v0, v1, v4}, LS2/g$a;-><init>(Ljava/util/List;LX4/a;ZZ)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, v3}, LC5/b;->e(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, LS2/g;->e:Lg5/l;

    .line 50
    .line 51
    iget-object v0, p0, LS2/g;->f:LC5/b;

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final g()Lg5/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg5/l<",
            "LC5/b<",
            "LS2/g$a;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LS2/g;->e:Lg5/l;

    .line 2
    .line 3
    return-object v0
.end method
