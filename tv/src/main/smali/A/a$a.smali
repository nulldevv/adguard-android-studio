.class public final LA/a$a;
.super Ljava/lang/Object;
.source "Extension.kt"

# interfaces
.implements La3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "La3/a<",
        "LA/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008JA\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\t2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "LA/a$a;",
        "La3/a;",
        "LA/a;",
        "<init>",
        "()V",
        "Lf3/a;",
        "view",
        "c",
        "(Lf3/a;)LA/a;",
        "La3/c;",
        "jsonSerializer",
        "",
        "url",
        "",
        "enabled",
        "source",
        "metaInJson",
        "",
        "lastTimeDownloaded",
        "b",
        "(La3/c;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;J)LA/a;",
        "LF2/n;",
        "LOG",
        "LF2/n;",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LA/a$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lf3/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA/a$a;->c(Lf3/a;)LA/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final b(La3/c;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;J)LA/a;
    .locals 9

    .line 1
    move-object v0, p1

    .line 2
    move-object v4, p5

    .line 3
    const-string v1, "jsonSerializer"

    .line 4
    .line 5
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string/jumbo v1, "source"

    .line 9
    .line 10
    .line 11
    move-object v3, p4

    .line 12
    invoke-static {p4, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v1, "metaInJson"

    .line 16
    .line 17
    invoke-static {p5, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, LA/a;->a()LF2/n;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/4 v2, 0x0

    .line 25
    :try_start_0
    sget-object v5, LA/c;->u:LA/c$a;

    .line 26
    .line 27
    invoke-interface {p1, p5, v5}, La3/c;->a(Ljava/lang/String;La3/a;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, LA/c;

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    move-object v5, v0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 38
    .line 39
    const-string v5, "Invalid ExtensionMeta JSON"

    .line 40
    .line 41
    invoke-direct {v0, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    :catchall_0
    move-exception v0

    .line 46
    const-string v5, "The error occurred while analyzing userscript meta"

    .line 47
    .line 48
    invoke-interface {v1, v5, v0}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    move-object v5, v2

    .line 52
    :goto_0
    if-eqz v5, :cond_2

    .line 53
    .line 54
    invoke-virtual {v5}, LA/c;->g()Ljava/lang/Boolean;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    if-nez v0, :cond_1

    .line 59
    .line 60
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 61
    .line 62
    :cond_1
    invoke-virtual {v5, v0}, LA/c;->i(Ljava/lang/Boolean;)V

    .line 63
    .line 64
    .line 65
    new-instance v8, LA/a;

    .line 66
    .line 67
    move-object v0, v8

    .line 68
    move-object v1, p2

    .line 69
    move v2, p3

    .line 70
    move-object v3, p4

    .line 71
    move-object v4, p5

    .line 72
    move-wide v6, p6

    .line 73
    invoke-direct/range {v0 .. v7}, LA/a;-><init>(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;LA/c;J)V

    .line 74
    .line 75
    .line 76
    return-object v8

    .line 77
    :cond_2
    return-object v2
.end method

.method public c(Lf3/a;)LA/a;
    .locals 9

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string/jumbo v0, "url"

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, v0}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const-string v0, "enabled"

    .line 15
    .line 16
    invoke-interface {p1, v0}, Lf3/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    :goto_0
    move v3, v0

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    goto :goto_0

    .line 30
    :goto_1
    const-string/jumbo v0, "source"

    .line 31
    .line 32
    .line 33
    invoke-interface {p1, v0}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-string v1, ""

    .line 38
    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    move-object v4, v1

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    move-object v4, v0

    .line 44
    :goto_2
    const-string v0, "metaInJson"

    .line 45
    .line 46
    invoke-interface {p1, v0}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    move-object v5, v1

    .line 53
    goto :goto_3

    .line 54
    :cond_2
    move-object v5, v0

    .line 55
    :goto_3
    const-string v0, "lastTimeDownloaded"

    .line 56
    .line 57
    invoke-interface {p1, v0}, Lf3/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 64
    .line 65
    .line 66
    move-result-wide v0

    .line 67
    :goto_4
    move-wide v7, v0

    .line 68
    goto :goto_5

    .line 69
    :cond_3
    const-wide/16 v0, 0x0

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :goto_5
    const-string v0, "meta"

    .line 73
    .line 74
    sget-object v1, LA/c;->u:LA/c$a;

    .line 75
    .line 76
    invoke-interface {p1, v0, v1}, Lf3/a;->p(Ljava/lang/String;La3/a;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    move-object v6, p1

    .line 84
    check-cast v6, LA/c;

    .line 85
    .line 86
    new-instance p1, LA/a;

    .line 87
    .line 88
    move-object v1, p1

    .line 89
    invoke-direct/range {v1 .. v8}, LA/a;-><init>(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;LA/c;J)V

    .line 90
    .line 91
    .line 92
    return-object p1
.end method
