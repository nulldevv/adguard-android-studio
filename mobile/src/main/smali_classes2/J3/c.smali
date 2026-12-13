.class public final LJ3/c;
.super Ljava/lang/Object;
.source "EventInfo.kt"

# interfaces
.implements LX3/b;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u001a\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0015\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0016\u001a\u0004\u0008\u0019\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u0016\u001a\u0004\u0008\u001b\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010!\u001a\u0004\u0008\"\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008(\u0010)\u001a\u0004\u0008*\u0010+\u00a8\u0006,"
    }
    d2 = {
        "LJ3/c;",
        "LX3/b;",
        "",
        "syntheticId",
        "appType",
        "version",
        "LJ3/o;",
        "userAgent",
        "LJ3/h;",
        "pageView",
        "LJ3/b;",
        "event",
        "LJ3/d;",
        "properties",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LJ3/o;LJ3/h;LJ3/b;LJ3/d;)V",
        "Lc4/b;",
        "view",
        "Le7/E;",
        "serialize",
        "(Lc4/b;)V",
        "e",
        "Ljava/lang/String;",
        "()Ljava/lang/String;",
        "i",
        "a",
        "j",
        "g",
        "k",
        "LJ3/o;",
        "f",
        "()LJ3/o;",
        "l",
        "LJ3/h;",
        "c",
        "()LJ3/h;",
        "m",
        "LJ3/b;",
        "b",
        "()LJ3/b;",
        "n",
        "LJ3/d;",
        "d",
        "()LJ3/d;",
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
.field public final e:Ljava/lang/String;

.field public final i:Ljava/lang/String;

.field public final j:Ljava/lang/String;

.field public final k:LJ3/o;

.field public final l:LJ3/h;

.field public final m:LJ3/b;

.field public final n:LJ3/d;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LJ3/o;LJ3/h;LJ3/b;LJ3/d;)V
    .locals 1

    .line 1
    const-string v0, "syntheticId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "appType"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "version"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "userAgent"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LJ3/c;->e:Ljava/lang/String;

    .line 25
    .line 26
    iput-object p2, p0, LJ3/c;->i:Ljava/lang/String;

    .line 27
    .line 28
    iput-object p3, p0, LJ3/c;->j:Ljava/lang/String;

    .line 29
    .line 30
    iput-object p4, p0, LJ3/c;->k:LJ3/o;

    .line 31
    .line 32
    iput-object p5, p0, LJ3/c;->l:LJ3/h;

    .line 33
    .line 34
    iput-object p6, p0, LJ3/c;->m:LJ3/b;

    .line 35
    .line 36
    iput-object p7, p0, LJ3/c;->n:LJ3/d;

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/c;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LJ3/b;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/c;->m:LJ3/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()LJ3/h;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/c;->l:LJ3/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()LJ3/d;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/c;->n:LJ3/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/c;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()LJ3/o;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/c;->k:LJ3/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/c;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public serialize(Lc4/b;)V
    .locals 2

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "synthetic_id"

    .line 7
    .line 8
    iget-object v1, p0, LJ3/c;->e:Ljava/lang/String;

    .line 9
    .line 10
    invoke-interface {p1, v0, v1}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v0, "app_type"

    .line 14
    .line 15
    iget-object v1, p0, LJ3/c;->i:Ljava/lang/String;

    .line 16
    .line 17
    invoke-interface {p1, v0, v1}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "version"

    .line 21
    .line 22
    iget-object v1, p0, LJ3/c;->j:Ljava/lang/String;

    .line 23
    .line 24
    invoke-interface {p1, v0, v1}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v0, "user_agent"

    .line 28
    .line 29
    iget-object v1, p0, LJ3/c;->k:LJ3/o;

    .line 30
    .line 31
    invoke-interface {p1, v0, v1}, Lc4/b;->c(Ljava/lang/String;LX3/b;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, LJ3/c;->l:LJ3/h;

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    const-string v1, "pageview"

    .line 39
    .line 40
    invoke-interface {p1, v1, v0}, Lc4/b;->c(Ljava/lang/String;LX3/b;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object v0, p0, LJ3/c;->m:LJ3/b;

    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    const-string v1, "event"

    .line 48
    .line 49
    invoke-interface {p1, v1, v0}, Lc4/b;->c(Ljava/lang/String;LX3/b;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    iget-object v0, p0, LJ3/c;->n:LJ3/d;

    .line 53
    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    const-string v1, "props"

    .line 57
    .line 58
    invoke-interface {p1, v1, v0}, Lc4/b;->c(Ljava/lang/String;LX3/b;)V

    .line 59
    .line 60
    .line 61
    :cond_2
    return-void
.end method
