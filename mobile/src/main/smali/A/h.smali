.class public final LA/h;
.super Ljava/lang/Object;
.source "SessionStartRequestDto.kt"

# interfaces
.implements LX3/b;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0017\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0014\u001a\u0004\u0008\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u0014\u001a\u0004\u0008\u001a\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"R#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008#\u0010$\u001a\u0004\u0008%\u0010&\u00a8\u0006\'"
    }
    d2 = {
        "LA/h;",
        "LX3/b;",
        "",
        "syntheticId",
        "appType",
        "version",
        "LA/e;",
        "userAgent",
        "LA/c;",
        "props",
        "",
        "tests",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LA/e;LA/c;Ljava/util/Map;)V",
        "Lc4/b;",
        "view",
        "Le7/E;",
        "serialize",
        "(Lc4/b;)V",
        "e",
        "Ljava/lang/String;",
        "getSyntheticId",
        "()Ljava/lang/String;",
        "i",
        "getAppType",
        "j",
        "getVersion",
        "k",
        "LA/e;",
        "getUserAgent",
        "()LA/e;",
        "l",
        "LA/c;",
        "getProps",
        "()LA/c;",
        "m",
        "Ljava/util/Map;",
        "a",
        "()Ljava/util/Map;",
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
.field public final e:Ljava/lang/String;

.field public final i:Ljava/lang/String;

.field public final j:Ljava/lang/String;

.field public final k:LA/e;

.field public final l:LA/c;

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
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LA/e;LA/c;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LA/e;",
            "LA/c;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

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
    const-string/jumbo v0, "version"

    .line 12
    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string/jumbo v0, "userAgent"

    .line 18
    .line 19
    .line 20
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v0, "tests"

    .line 24
    .line 25
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, LA/h;->e:Ljava/lang/String;

    .line 32
    .line 33
    iput-object p2, p0, LA/h;->i:Ljava/lang/String;

    .line 34
    .line 35
    iput-object p3, p0, LA/h;->j:Ljava/lang/String;

    .line 36
    .line 37
    iput-object p4, p0, LA/h;->k:LA/e;

    .line 38
    .line 39
    iput-object p5, p0, LA/h;->l:LA/c;

    .line 40
    .line 41
    iput-object p6, p0, LA/h;->m:Ljava/util/Map;

    .line 42
    .line 43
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
    iget-object v0, p0, LA/h;->m:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public serialize(Lc4/b;)V
    .locals 2

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "synthetic_id"

    .line 8
    .line 9
    iget-object v1, p0, LA/h;->e:Ljava/lang/String;

    .line 10
    .line 11
    invoke-interface {p1, v0, v1}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "app_type"

    .line 15
    .line 16
    iget-object v1, p0, LA/h;->i:Ljava/lang/String;

    .line 17
    .line 18
    invoke-interface {p1, v0, v1}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string/jumbo v0, "version"

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, LA/h;->j:Ljava/lang/String;

    .line 25
    .line 26
    invoke-interface {p1, v0, v1}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string/jumbo v0, "user_agent"

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, LA/h;->k:LA/e;

    .line 33
    .line 34
    invoke-interface {p1, v0, v1}, Lc4/b;->c(Ljava/lang/String;LX3/b;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, LA/h;->l:LA/c;

    .line 38
    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    const-string v1, "props"

    .line 42
    .line 43
    invoke-interface {p1, v1, v0}, Lc4/b;->c(Ljava/lang/String;LX3/b;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    iget-object v0, p0, LA/h;->m:Ljava/util/Map;

    .line 47
    .line 48
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    xor-int/lit8 v0, v0, 0x1

    .line 53
    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    new-instance v0, LA/h$a;

    .line 57
    .line 58
    invoke-direct {v0, p0}, LA/h$a;-><init>(LA/h;)V

    .line 59
    .line 60
    .line 61
    const-string v1, "tests"

    .line 62
    .line 63
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    return-void
.end method
