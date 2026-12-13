.class public final LZ0/b;
.super Ljava/lang/Object;
.source "SamsungPayManagerImpl.kt"

# interfaces
.implements LZ0/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ0/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u00002\u00020\u0001:\u0001!B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR$\u0010 \u001a\u00020\u00082\u0006\u0010\u001c\u001a\u00020\u00088V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001d\u0010\n\"\u0004\u0008\u001e\u0010\u001f\u00a8\u0006\""
    }
    d2 = {
        "LZ0/b;",
        "LZ0/a;",
        "Landroid/content/Context;",
        "context",
        "LE1/S;",
        "storage",
        "<init>",
        "(Landroid/content/Context;LE1/S;)V",
        "",
        "Y7",
        "()Z",
        "Le7/E;",
        "S5",
        "()V",
        "Lf0/a;",
        "D",
        "()Lf0/a;",
        "params",
        "z",
        "(Lf0/a;)V",
        "c",
        "Landroid/content/Context;",
        "d",
        "LE1/S;",
        "LZ0/b$a;",
        "e",
        "LZ0/b$a;",
        "assistant",
        "value",
        "B0",
        "A9",
        "(Z)V",
        "enableSamsungPayDetection",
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
.field public final c:Landroid/content/Context;

.field public final d:LE1/S;

.field public final e:LZ0/b$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;LE1/S;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "storage"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LZ0/b;->c:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, LZ0/b;->d:LE1/S;

    .line 17
    .line 18
    new-instance p1, LZ0/b$a;

    .line 19
    .line 20
    invoke-direct {p1}, LZ0/b$a;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LZ0/b;->e:LZ0/b$a;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public A9(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ0/b;->d:LE1/S;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/S;->C0(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public B0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LZ0/b;->d:LE1/S;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/S;->B0()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LZ0/b;->e:LZ0/b$a;

    .line 15
    .line 16
    invoke-virtual {v0}, LZ0/b$a;->a()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public D()Lf0/a;
    .locals 2

    .line 1
    new-instance v0, Lf0/a;

    .line 2
    .line 3
    invoke-virtual {p0}, LZ0/b;->B0()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, Lf0/a;-><init>(Ljava/lang/Boolean;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public S5()V
    .locals 2

    .line 1
    iget-object v0, p0, LZ0/b;->d:LE1/S;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/S;->C0(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public Y7()Z
    .locals 5

    .line 1
    sget-object v0, LZ0/a;->a:LZ0/a$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LZ0/a$a;->a()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Ljava/util/Collection;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Ljava/lang/String;

    .line 34
    .line 35
    sget-object v3, LT3/c;->a:LT3/c;

    .line 36
    .line 37
    iget-object v4, p0, LZ0/b;->c:Landroid/content/Context;

    .line 38
    .line 39
    invoke-virtual {v3, v4, v1}, LT3/c;->j(Landroid/content/Context;Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    const/4 v2, 0x1

    .line 46
    :cond_2
    :goto_0
    return v2
.end method

.method public bridge synthetic nb(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lf0/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LZ0/b;->z(Lf0/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic sb()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LZ0/b;->D()Lf0/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public z(Lf0/a;)V
    .locals 1

    .line 1
    const-string v0, "params"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lf0/a;->b()Ljava/lang/Boolean;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0}, LZ0/b;->B0()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eq v0, p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, p1}, LZ0/b;->A9(Z)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
