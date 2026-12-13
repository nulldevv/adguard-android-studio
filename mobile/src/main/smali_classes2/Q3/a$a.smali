.class public final LQ3/a$a;
.super Ljava/lang/Object;
.source "HttpClient.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LQ3/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static a(LQ3/a;LQ3/j;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LQ3/n;)LQ3/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQ3/a;",
            "LQ3/j;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LQ3/h;",
            "Le7/E;",
            ">;",
            "LQ3/n;",
            ")",
            "LQ3/f;"
        }
    .end annotation

    .line 1
    new-instance p0, LQ3/h;

    .line 2
    .line 3
    invoke-direct {p0, p4}, LQ3/h;-><init>(LQ3/n;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LQ3/h;->k(LQ3/j;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p2}, LQ3/h;->l(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p3, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, LQ3/h;->a()LQ3/f;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static synthetic b(LQ3/a;LQ3/j;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LQ3/n;ILjava/lang/Object;)LQ3/f;
    .locals 0

    .line 1
    if-nez p6, :cond_1

    .line 2
    .line 3
    and-int/lit8 p5, p5, 0x8

    .line 4
    .line 5
    if-eqz p5, :cond_0

    .line 6
    .line 7
    const/4 p4, 0x0

    .line 8
    :cond_0
    invoke-static {p0, p1, p2, p3, p4}, LQ3/a$a;->a(LQ3/a;LQ3/j;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LQ3/n;)LQ3/f;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: buildRequest"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method

.method public static c(LQ3/a;Ljava/lang/String;LQ3/n;Lkotlin/jvm/functions/Function1;)LQ3/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQ3/a;",
            "Ljava/lang/String;",
            "LQ3/n;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LQ3/h;",
            "Le7/E;",
            ">;)",
            "LQ3/l;"
        }
    .end annotation

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "sink"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "block"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, LQ3/j;->GET:LQ3/j;

    .line 17
    .line 18
    invoke-static {p0, v0, p1, p3, p2}, LQ3/a$a;->a(LQ3/a;LQ3/j;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LQ3/n;)LQ3/f;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p0, p1}, LQ3/a;->a(LQ3/f;)LQ3/l;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static synthetic d(LQ3/a;Ljava/lang/String;LQ3/n;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LQ3/l;
    .locals 0

    .line 1
    if-nez p5, :cond_1

    .line 2
    .line 3
    and-int/lit8 p4, p4, 0x4

    .line 4
    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    sget-object p3, LQ3/a$a$a;->e:LQ3/a$a$a;

    .line 8
    .line 9
    :cond_0
    invoke-interface {p0, p1, p2, p3}, LQ3/a;->c(Ljava/lang/String;LQ3/n;Lkotlin/jvm/functions/Function1;)LQ3/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    .line 16
    const-string p1, "Super calls with default arguments not supported in this target, function: download"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method

.method public static e(LQ3/a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LQ3/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQ3/a;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LQ3/h;",
            "Le7/E;",
            ">;)",
            "LQ3/l;"
        }
    .end annotation

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "block"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v2, LQ3/j;->GET:LQ3/j;

    .line 12
    .line 13
    const/16 v6, 0x8

    .line 14
    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    move-object v1, p0

    .line 18
    move-object v3, p1

    .line 19
    move-object v4, p2

    .line 20
    invoke-static/range {v1 .. v7}, LQ3/a$a;->b(LQ3/a;LQ3/j;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LQ3/n;ILjava/lang/Object;)LQ3/f;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {p0, p1}, LQ3/a;->a(LQ3/f;)LQ3/l;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static synthetic f(LQ3/a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LQ3/l;
    .locals 0

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    sget-object p2, LQ3/a$a$b;->e:LQ3/a$a$b;

    .line 8
    .line 9
    :cond_0
    invoke-interface {p0, p1, p2}, LQ3/a;->d(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LQ3/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    .line 16
    const-string p1, "Super calls with default arguments not supported in this target, function: get"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method

.method public static g(LQ3/a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LQ3/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQ3/a;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LQ3/h;",
            "Le7/E;",
            ">;)",
            "LQ3/l;"
        }
    .end annotation

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "block"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v2, LQ3/j;->POST:LQ3/j;

    .line 12
    .line 13
    const/16 v6, 0x8

    .line 14
    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    move-object v1, p0

    .line 18
    move-object v3, p1

    .line 19
    move-object v4, p2

    .line 20
    invoke-static/range {v1 .. v7}, LQ3/a$a;->b(LQ3/a;LQ3/j;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LQ3/n;ILjava/lang/Object;)LQ3/f;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {p0, p1}, LQ3/a;->a(LQ3/f;)LQ3/l;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method
