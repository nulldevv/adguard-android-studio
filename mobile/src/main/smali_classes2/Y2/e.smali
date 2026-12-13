.class public final LY2/e;
.super Ljava/lang/Object;
.source "CoreLibsHttpRequestHelper.kt"

# interfaces
.implements Lcom/adguard/corelibs/HttpRequestHelper;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\'\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ \u0010\u000f\u001a\u00020\u000c2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0016R4\u0010\u001d\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\u000e\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00188\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001a\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "LY2/e;",
        "Lcom/adguard/corelibs/HttpRequestHelper;",
        "LQ3/a;",
        "httpClient",
        "<init>",
        "(LQ3/a;)V",
        "",
        "url",
        "",
        "body",
        "Ljava/io/OutputStream;",
        "out",
        "",
        "post",
        "(Ljava/lang/String;[BLjava/io/OutputStream;)I",
        "get",
        "(Ljava/lang/String;Ljava/io/OutputStream;)I",
        "LQ3/l;",
        "response",
        "method",
        "a",
        "(LQ3/l;Ljava/lang/String;)I",
        "LQ3/a;",
        "Ljava/lang/Exception;",
        "Lkotlin/Exception;",
        "<set-?>",
        "b",
        "Ljava/lang/Exception;",
        "()Ljava/lang/Exception;",
        "exception",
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
.field public final a:LQ3/a;

.field public b:Ljava/lang/Exception;


# direct methods
.method public constructor <init>(LQ3/a;)V
    .locals 1

    .line 1
    const-string v0, "httpClient"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LY2/e;->a:LQ3/a;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LQ3/l;Ljava/lang/String;)I
    .locals 3

    .line 1
    invoke-virtual {p1}, LQ3/l;->b()Ljava/lang/Exception;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p1}, LQ3/l;->c()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-lez v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    :cond_1
    new-instance v0, Ljava/io/IOException;

    .line 31
    .line 32
    invoke-virtual {p1}, LQ3/l;->c()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    new-instance v1, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v2, "Unknown response code for "

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string p2, " request: "

    .line 50
    .line 51
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v0

    .line 65
    :cond_2
    invoke-virtual {p1}, LQ3/l;->b()Ljava/lang/Exception;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    iput-object p2, p0, LY2/e;->b:Ljava/lang/Exception;

    .line 70
    .line 71
    new-instance p2, Ljava/io/IOException;

    .line 72
    .line 73
    invoke-virtual {p1}, LQ3/l;->b()Ljava/lang/Exception;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    throw p2
.end method

.method public final b()Ljava/lang/Exception;
    .locals 1

    .line 1
    iget-object v0, p0, LY2/e;->b:Ljava/lang/Exception;

    .line 2
    .line 3
    return-object v0
.end method

.method public get(Ljava/lang/String;Ljava/io/OutputStream;)I
    .locals 7

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "out"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    iget-object v1, p0, LY2/e;->a:LQ3/a;

    .line 12
    .line 13
    new-instance v3, LQ3/s;

    .line 14
    .line 15
    invoke-direct {v3, p2}, LQ3/s;-><init>(Ljava/io/OutputStream;)V

    .line 16
    .line 17
    .line 18
    const/4 v5, 0x4

    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    move-object v2, p1

    .line 22
    invoke-static/range {v1 .. v6}, LQ3/a$a;->d(LQ3/a;Ljava/lang/String;LQ3/n;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LQ3/l;

    .line 23
    .line 24
    .line 25
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    invoke-static {p2}, Lx3/f;->a(Ljava/io/Closeable;)V

    .line 27
    .line 28
    .line 29
    const-string p2, "GET"

    .line 30
    .line 31
    invoke-virtual {p0, p1, p2}, LY2/e;->a(LQ3/l;Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    return p1

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    invoke-static {p2}, Lx3/f;->a(Ljava/io/Closeable;)V

    .line 38
    .line 39
    .line 40
    throw p1
.end method

.method public post(Ljava/lang/String;[BLjava/io/OutputStream;)I
    .locals 11

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "body"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "out"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :try_start_0
    iget-object v0, p0, LY2/e;->a:LQ3/a;

    .line 17
    .line 18
    new-instance v10, LQ3/f;

    .line 19
    .line 20
    sget-object v3, LQ3/j;->POST:LQ3/j;

    .line 21
    .line 22
    new-instance v5, LQ3/g$e;

    .line 23
    .line 24
    const/4 v1, 0x2

    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-direct {v5, p2, v2, v1, v2}, LQ3/g$e;-><init>([BLjava/lang/String;ILkotlin/jvm/internal/h;)V

    .line 27
    .line 28
    .line 29
    new-instance v7, LQ3/s;

    .line 30
    .line 31
    invoke-direct {v7, p3}, LQ3/s;-><init>(Ljava/io/OutputStream;)V

    .line 32
    .line 33
    .line 34
    const/16 v8, 0x14

    .line 35
    .line 36
    const/4 v9, 0x0

    .line 37
    const/4 v4, 0x0

    .line 38
    const/4 v6, 0x0

    .line 39
    move-object v1, v10

    .line 40
    move-object v2, p1

    .line 41
    invoke-direct/range {v1 .. v9}, LQ3/f;-><init>(Ljava/lang/String;LQ3/j;Ljava/util/Map;LQ3/g;LQ3/k;LQ3/n;ILkotlin/jvm/internal/h;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {v0, v10}, LQ3/a;->a(LQ3/f;)LQ3/l;

    .line 45
    .line 46
    .line 47
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    invoke-static {p3}, Lx3/f;->a(Ljava/io/Closeable;)V

    .line 49
    .line 50
    .line 51
    const-string p2, "POST"

    .line 52
    .line 53
    invoke-virtual {p0, p1, p2}, LY2/e;->a(LQ3/l;Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    return p1

    .line 58
    :catchall_0
    move-exception p1

    .line 59
    invoke-static {p3}, Lx3/f;->a(Ljava/io/Closeable;)V

    .line 60
    .line 61
    .line 62
    throw p1
.end method
