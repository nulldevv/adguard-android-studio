.class public final LQ3/h;
.super Ljava/lang/Object;
.source "HttpRequestBuilder.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001f\u0010\u000c\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ%\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001e\u0010\u0013J\r\u0010\u001f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u001f\u0010 J\r\u0010\"\u001a\u00020!\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002\u00a2\u0006\u0004\u0008%\u0010&R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010\'R\"\u0010,\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008%\u0010(\u001a\u0004\u0008)\u0010*\"\u0004\u0008+\u0010\u0013R\"\u00103\u001a\u00020-8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010.\u001a\u0004\u0008/\u00100\"\u0004\u00081\u00102R&\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000605048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u00106R0\u0010;\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000608j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`98\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010:R0\u0010<\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000608j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`98\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010:R\u001a\u0010>\u001a\u0008\u0012\u0004\u0012\u00020=048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u00106R\u0018\u0010@\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010?R\u0016\u0010C\u001a\u00020A8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010B\u00a8\u0006D"
    }
    d2 = {
        "LQ3/h;",
        "",
        "LQ3/n;",
        "responseSink",
        "<init>",
        "(LQ3/n;)V",
        "",
        "name",
        "value",
        "Le7/E;",
        "m",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "g",
        "fileName",
        "path",
        "f",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
        "json",
        "h",
        "(Ljava/lang/String;)V",
        "",
        "timeoutMs",
        "i",
        "(I)V",
        "c",
        "",
        "limitBytes",
        "j",
        "(J)V",
        "domain",
        "e",
        "d",
        "()V",
        "LQ3/f;",
        "a",
        "()LQ3/f;",
        "LQ3/g;",
        "b",
        "()LQ3/g;",
        "LQ3/n;",
        "Ljava/lang/String;",
        "getUrl",
        "()Ljava/lang/String;",
        "l",
        "url",
        "LQ3/j;",
        "LQ3/j;",
        "getMethod",
        "()LQ3/j;",
        "k",
        "(LQ3/j;)V",
        "method",
        "",
        "Le7/n;",
        "Ljava/util/List;",
        "urlParams",
        "Ljava/util/LinkedHashMap;",
        "Lkotlin/collections/LinkedHashMap;",
        "Ljava/util/LinkedHashMap;",
        "headers",
        "formFields",
        "LQ3/e;",
        "files",
        "LQ3/g;",
        "body",
        "LQ3/k;",
        "LQ3/k;",
        "options",
        "http_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:LQ3/n;

.field public b:Ljava/lang/String;

.field public c:LQ3/j;

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Le7/n<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public final e:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LQ3/e;",
            ">;"
        }
    .end annotation
.end field

.field public h:LQ3/g;

.field public i:LQ3/k;


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 1
    invoke-direct {p0, v0, v1, v0}, LQ3/h;-><init>(LQ3/n;ILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(LQ3/n;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ3/h;->a:LQ3/n;

    .line 3
    const-string p1, ""

    iput-object p1, p0, LQ3/h;->b:Ljava/lang/String;

    .line 4
    sget-object p1, LQ3/j;->GET:LQ3/j;

    iput-object p1, p0, LQ3/h;->c:LQ3/j;

    .line 5
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LQ3/h;->d:Ljava/util/List;

    .line 6
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LQ3/h;->e:Ljava/util/LinkedHashMap;

    .line 7
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LQ3/h;->f:Ljava/util/LinkedHashMap;

    .line 8
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LQ3/h;->g:Ljava/util/List;

    .line 9
    sget-object p1, LQ3/k;->f:LQ3/k$a;

    invoke-virtual {p1}, LQ3/k$a;->a()LQ3/k;

    move-result-object p1

    iput-object p1, p0, LQ3/h;->i:LQ3/k;

    return-void
.end method

.method public synthetic constructor <init>(LQ3/n;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 10
    :cond_0
    invoke-direct {p0, p1}, LQ3/h;-><init>(LQ3/n;)V

    return-void
.end method


# virtual methods
.method public final a()LQ3/f;
    .locals 8

    .line 1
    new-instance v7, LQ3/f;

    .line 2
    .line 3
    iget-object v0, p0, LQ3/h;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, LQ3/h;->d:Ljava/util/List;

    .line 6
    .line 7
    invoke-static {v0, v1}, LQ3/p;->a(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, LQ3/h;->c:LQ3/j;

    .line 12
    .line 13
    iget-object v0, p0, LQ3/h;->e:Ljava/util/LinkedHashMap;

    .line 14
    .line 15
    invoke-static {v0}, Lf7/L;->u(Ljava/util/Map;)Ljava/util/Map;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {p0}, LQ3/h;->b()LQ3/g;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    iget-object v5, p0, LQ3/h;->i:LQ3/k;

    .line 24
    .line 25
    iget-object v6, p0, LQ3/h;->a:LQ3/n;

    .line 26
    .line 27
    move-object v0, v7

    .line 28
    invoke-direct/range {v0 .. v6}, LQ3/f;-><init>(Ljava/lang/String;LQ3/j;Ljava/util/Map;LQ3/g;LQ3/k;LQ3/n;)V

    .line 29
    .line 30
    .line 31
    return-object v7
.end method

.method public final b()LQ3/g;
    .locals 3

    .line 1
    iget-object v0, p0, LQ3/h;->h:LQ3/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, LQ3/h;->g:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    xor-int/lit8 v0, v0, 0x1

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    new-instance v0, LQ3/g$d;

    .line 17
    .line 18
    iget-object v1, p0, LQ3/h;->f:Ljava/util/LinkedHashMap;

    .line 19
    .line 20
    invoke-static {v1}, Lf7/L;->u(Ljava/util/Map;)Ljava/util/Map;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v2, p0, LQ3/h;->g:Ljava/util/List;

    .line 25
    .line 26
    invoke-static {v2}, Lf7/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-direct {v0, v1, v2}, LQ3/g$d;-><init>(Ljava/util/Map;Ljava/util/List;)V

    .line 31
    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_1
    iget-object v0, p0, LQ3/h;->f:Ljava/util/LinkedHashMap;

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    xor-int/lit8 v0, v0, 0x1

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    iget-object v0, p0, LQ3/h;->c:LQ3/j;

    .line 45
    .line 46
    sget-object v1, LQ3/j;->POST:LQ3/j;

    .line 47
    .line 48
    if-ne v0, v1, :cond_2

    .line 49
    .line 50
    new-instance v0, LQ3/g$b;

    .line 51
    .line 52
    iget-object v1, p0, LQ3/h;->f:Ljava/util/LinkedHashMap;

    .line 53
    .line 54
    invoke-static {v1}, Lf7/L;->u(Ljava/util/Map;)Ljava/util/Map;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-direct {v0, v1}, LQ3/g$b;-><init>(Ljava/util/Map;)V

    .line 59
    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_2
    sget-object v0, LQ3/g$a;->a:LQ3/g$a;

    .line 63
    .line 64
    return-object v0
.end method

.method public final c(I)V
    .locals 9

    .line 1
    iget-object v0, p0, LQ3/h;->i:LQ3/k;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    const/16 v7, 0x1d

    .line 8
    .line 9
    const/4 v8, 0x0

    .line 10
    const/4 v1, 0x0

    .line 11
    const-wide/16 v3, 0x0

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    invoke-static/range {v0 .. v8}, LQ3/k;->c(LQ3/k;Ljava/lang/Integer;Ljava/lang/Integer;JLjava/lang/String;ZILjava/lang/Object;)LQ3/k;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, LQ3/h;->i:LQ3/k;

    .line 20
    .line 21
    return-void
.end method

.method public final d()V
    .locals 9

    .line 1
    iget-object v0, p0, LQ3/h;->i:LQ3/k;

    .line 2
    .line 3
    const/16 v7, 0xf

    .line 4
    .line 5
    const/4 v8, 0x0

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const-wide/16 v3, 0x0

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x1

    .line 12
    invoke-static/range {v0 .. v8}, LQ3/k;->c(LQ3/k;Ljava/lang/Integer;Ljava/lang/Integer;JLjava/lang/String;ZILjava/lang/Object;)LQ3/k;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, LQ3/h;->i:LQ3/k;

    .line 17
    .line 18
    return-void
.end method

.method public final e(Ljava/lang/String;)V
    .locals 10

    .line 1
    const-string v0, "domain"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LQ3/h;->i:LQ3/k;

    .line 7
    .line 8
    const/16 v8, 0x17

    .line 9
    .line 10
    const/4 v9, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const-wide/16 v4, 0x0

    .line 14
    .line 15
    const/4 v7, 0x0

    .line 16
    move-object v6, p1

    .line 17
    invoke-static/range {v1 .. v9}, LQ3/k;->c(LQ3/k;Ljava/lang/Integer;Ljava/lang/Integer;JLjava/lang/String;ZILjava/lang/Object;)LQ3/k;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, LQ3/h;->i:LQ3/k;

    .line 22
    .line 23
    return-void
.end method

.method public final f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fileName"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "path"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LQ3/h;->g:Ljava/util/List;

    .line 17
    .line 18
    new-instance v1, LQ3/e;

    .line 19
    .line 20
    invoke-direct {v1, p1, p2, p3}, LQ3/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final g(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, LQ3/h;->f:Ljava/util/LinkedHashMap;

    .line 9
    .line 10
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final h(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LQ3/g$c;

    .line 7
    .line 8
    invoke-direct {v0, p1}, LQ3/g$c;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LQ3/h;->h:LQ3/g;

    .line 12
    .line 13
    return-void
.end method

.method public final i(I)V
    .locals 9

    .line 1
    iget-object v0, p0, LQ3/h;->i:LQ3/k;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/16 v7, 0x1e

    .line 8
    .line 9
    const/4 v8, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    const-wide/16 v3, 0x0

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    invoke-static/range {v0 .. v8}, LQ3/k;->c(LQ3/k;Ljava/lang/Integer;Ljava/lang/Integer;JLjava/lang/String;ZILjava/lang/Object;)LQ3/k;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, LQ3/h;->i:LQ3/k;

    .line 20
    .line 21
    return-void
.end method

.method public final j(J)V
    .locals 9

    .line 1
    iget-object v0, p0, LQ3/h;->i:LQ3/k;

    .line 2
    .line 3
    const/16 v7, 0x1b

    .line 4
    .line 5
    const/4 v8, 0x0

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    move-wide v3, p1

    .line 11
    invoke-static/range {v0 .. v8}, LQ3/k;->c(LQ3/k;Ljava/lang/Integer;Ljava/lang/Integer;JLjava/lang/String;ZILjava/lang/Object;)LQ3/k;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, LQ3/h;->i:LQ3/k;

    .line 16
    .line 17
    return-void
.end method

.method public final k(LQ3/j;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LQ3/h;->c:LQ3/j;

    .line 7
    .line 8
    return-void
.end method

.method public final l(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LQ3/h;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final m(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, LQ3/h;->d:Ljava/util/List;

    .line 9
    .line 10
    invoke-static {p1, p2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
