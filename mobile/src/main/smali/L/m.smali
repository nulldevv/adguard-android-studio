.class public final LL/m;
.super Ljava/lang/Object;
.source "ImpExMigrationStorageImpl.kt"

# interfaces
.implements LL/j;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R0\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a`\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001d\u00a8\u0006\u001f"
    }
    d2 = {
        "LL/m;",
        "LL/j;",
        "Ll4/c;",
        "fsAdapter",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Ll4/c;Lm3/N;)V",
        "Lr0/a;",
        "b",
        "()Lr0/a;",
        "Le7/E;",
        "a",
        "()V",
        "Ll4/c;",
        "Lm3/N;",
        "Ll4/e;",
        "c",
        "Ll4/e;",
        "tempRootDir",
        "Le4/f;",
        "d",
        "Le4/f;",
        "systemCallConfiguration",
        "Ljava/util/HashMap;",
        "",
        "LP/a;",
        "Lkotlin/collections/HashMap;",
        "e",
        "Ljava/util/HashMap;",
        "preferencesMap",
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
.field public final a:Ll4/c;

.field public final b:Lm3/N;

.field public final c:Ll4/e;

.field public final d:Le4/f;

.field public final e:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "LP/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ll4/c;Lm3/N;)V
    .locals 3

    .line 1
    const-string v0, "fsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "threading"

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
    iput-object p1, p0, LL/m;->a:Ll4/c;

    .line 15
    .line 16
    iput-object p2, p0, LL/m;->b:Lm3/N;

    .line 17
    .line 18
    invoke-interface {p1}, Ll4/c;->s()Ll4/e;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    new-instance p2, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v2, "impex_space_"

    .line 32
    .line 33
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-interface {p1, p2}, Ll4/e;->b(Ljava/lang/String;)Ll4/e;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, LL/m;->c:Ll4/e;

    .line 48
    .line 49
    new-instance p1, Le4/f;

    .line 50
    .line 51
    invoke-direct {p1}, Le4/f;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, LL/m;->d:Le4/f;

    .line 55
    .line 56
    new-instance p1, Ljava/util/HashMap;

    .line 57
    .line 58
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object p1, p0, LL/m;->e:Ljava/util/HashMap;

    .line 62
    .line 63
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, LL/m;->d:Le4/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Le4/f;->b()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lt7/a;

    .line 22
    .line 23
    invoke-interface {v1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, LL/m;->a:Ll4/c;

    .line 28
    .line 29
    iget-object v1, p0, LL/m;->c:Ll4/e;

    .line 30
    .line 31
    invoke-interface {v0, v1}, Ll4/c;->m(Ll4/e;)Z

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public b()Lr0/a;
    .locals 7

    .line 1
    new-instance v6, LO/a;

    .line 2
    .line 3
    iget-object v1, p0, LL/m;->c:Ll4/e;

    .line 4
    .line 5
    iget-object v2, p0, LL/m;->d:Le4/f;

    .line 6
    .line 7
    iget-object v3, p0, LL/m;->e:Ljava/util/HashMap;

    .line 8
    .line 9
    iget-object v4, p0, LL/m;->a:Ll4/c;

    .line 10
    .line 11
    iget-object v5, p0, LL/m;->b:Lm3/N;

    .line 12
    .line 13
    move-object v0, v6

    .line 14
    invoke-direct/range {v0 .. v5}, LO/a;-><init>(Ll4/e;Le4/f;Ljava/util/Map;Ll4/c;Lm3/N;)V

    .line 15
    .line 16
    .line 17
    return-object v6
.end method
