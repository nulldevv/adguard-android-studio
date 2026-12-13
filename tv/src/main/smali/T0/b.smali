.class public final LT0/b;
.super Ljava/lang/Object;
.source "SamsungPayManagerImpl.kt"

# interfaces
.implements LT0/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LT0/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u00002\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R$\u0010\u001a\u001a\u00020\u00082\u0006\u0010\u0016\u001a\u00020\u00088V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0017\u0010\n\"\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001c"
    }
    d2 = {
        "LT0/b;",
        "LT0/a;",
        "Landroid/content/Context;",
        "context",
        "Lt1/S;",
        "storage",
        "<init>",
        "(Landroid/content/Context;Lt1/S;)V",
        "",
        "n1",
        "()Z",
        "Lb0/a;",
        "z0",
        "()Lb0/a;",
        "c",
        "Landroid/content/Context;",
        "d",
        "Lt1/S;",
        "LT0/b$a;",
        "e",
        "LT0/b$a;",
        "assistant",
        "value",
        "w",
        "setEnableSamsungPayDetection",
        "(Z)V",
        "enableSamsungPayDetection",
        "a",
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
.field public final c:Landroid/content/Context;

.field public final d:Lt1/S;

.field public final e:LT0/b$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lt1/S;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "storage"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LT0/b;->c:Landroid/content/Context;

    .line 16
    .line 17
    iput-object p2, p0, LT0/b;->d:Lt1/S;

    .line 18
    .line 19
    new-instance p1, LT0/b$a;

    .line 20
    .line 21
    invoke-direct {p1}, LT0/b$a;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LT0/b;->e:LT0/b$a;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public bridge synthetic P1()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LT0/b;->z0()Lb0/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public n1()Z
    .locals 5

    .line 1
    sget-object v0, LT0/a;->a:LT0/a$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LT0/a$a;->a()Ljava/util/Set;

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
    sget-object v3, LW2/c;->a:LW2/c;

    .line 36
    .line 37
    iget-object v4, p0, LT0/b;->c:Landroid/content/Context;

    .line 38
    .line 39
    invoke-virtual {v3, v4, v1}, LW2/c;->j(Landroid/content/Context;Ljava/lang/String;)Z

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

.method public w()Z
    .locals 1

    .line 1
    iget-object v0, p0, LT0/b;->d:Lt1/S;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/S;->w()Ljava/lang/Boolean;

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
    iget-object v0, p0, LT0/b;->e:LT0/b$a;

    .line 15
    .line 16
    invoke-virtual {v0}, LT0/b$a;->a()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public z0()Lb0/a;
    .locals 2

    .line 1
    new-instance v0, Lb0/a;

    .line 2
    .line 3
    invoke-virtual {p0}, LT0/b;->w()Z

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
    invoke-direct {v0, v1}, Lb0/a;-><init>(Ljava/lang/Boolean;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
