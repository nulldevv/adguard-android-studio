.class public final Ly/h;
.super Ljava/lang/Object;
.source "SessionStartRequestDto.kt"

# interfaces
.implements La3/b;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0017\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0014\u001a\u0004\u0008\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u0014\u001a\u0004\u0008\u001a\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"R#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008#\u0010$\u001a\u0004\u0008%\u0010&\u00a8\u0006\'"
    }
    d2 = {
        "Ly/h;",
        "La3/b;",
        "",
        "syntheticId",
        "appType",
        "version",
        "Ly/e;",
        "userAgent",
        "Ly/c;",
        "props",
        "",
        "tests",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ly/e;Ly/c;Ljava/util/Map;)V",
        "Lf3/b;",
        "view",
        "Lm6/E;",
        "serialize",
        "(Lf3/b;)V",
        "e",
        "Ljava/lang/String;",
        "getSyntheticId",
        "()Ljava/lang/String;",
        "i",
        "getAppType",
        "j",
        "getVersion",
        "k",
        "Ly/e;",
        "getUserAgent",
        "()Ly/e;",
        "l",
        "Ly/c;",
        "getProps",
        "()Ly/c;",
        "m",
        "Ljava/util/Map;",
        "a",
        "()Ljava/util/Map;",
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
.field public final e:Ljava/lang/String;

.field public final i:Ljava/lang/String;

.field public final j:Ljava/lang/String;

.field public final k:Ly/e;

.field public final l:Ly/c;

.field public final m:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ly/e;Ly/c;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ly/e;",
            "Ly/c;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "syntheticId"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "appType"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string/jumbo v0, "version"

    .line 13
    .line 14
    .line 15
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string/jumbo v0, "userAgent"

    .line 19
    .line 20
    .line 21
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string/jumbo v0, "tests"

    .line 25
    .line 26
    .line 27
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Ly/h;->e:Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Ly/h;->i:Ljava/lang/String;

    .line 36
    .line 37
    iput-object p3, p0, Ly/h;->j:Ljava/lang/String;

    .line 38
    .line 39
    iput-object p4, p0, Ly/h;->k:Ly/e;

    .line 40
    .line 41
    iput-object p5, p0, Ly/h;->l:Ly/c;

    .line 42
    .line 43
    iput-object p6, p0, Ly/h;->m:Ljava/util/Map;

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly/h;->m:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public serialize(Lf3/b;)V
    .locals 2

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string/jumbo v0, "synthetic_id"

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Ly/h;->e:Ljava/lang/String;

    .line 11
    .line 12
    invoke-interface {p1, v0, v1}, Lf3/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "app_type"

    .line 16
    .line 17
    iget-object v1, p0, Ly/h;->i:Ljava/lang/String;

    .line 18
    .line 19
    invoke-interface {p1, v0, v1}, Lf3/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string/jumbo v0, "version"

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Ly/h;->j:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {p1, v0, v1}, Lf3/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string/jumbo v0, "user_agent"

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Ly/h;->k:Ly/e;

    .line 34
    .line 35
    invoke-interface {p1, v0, v1}, Lf3/b;->n(Ljava/lang/String;La3/b;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Ly/h;->l:Ly/c;

    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    const-string v1, "props"

    .line 43
    .line 44
    invoke-interface {p1, v1, v0}, Lf3/b;->n(Ljava/lang/String;La3/b;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    iget-object v0, p0, Ly/h;->m:Ljava/util/Map;

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    xor-int/lit8 v0, v0, 0x1

    .line 54
    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    new-instance v0, Ly/h$a;

    .line 58
    .line 59
    invoke-direct {v0, p0}, Ly/h$a;-><init>(Ly/h;)V

    .line 60
    .line 61
    .line 62
    const-string/jumbo v1, "tests"

    .line 63
    .line 64
    .line 65
    invoke-interface {p1, v1, v0}, Lf3/b;->a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    return-void
.end method
