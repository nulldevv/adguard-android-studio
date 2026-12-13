.class public LW5/d;
.super Ljava/lang/Object;
.source "AnimatableValueParser.java"


# direct methods
.method public static a(LX5/c;FLcom/airbnb/lottie/h;LW5/N;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LX5/c;",
            "F",
            "Lcom/airbnb/lottie/h;",
            "LW5/N<",
            "TT;>;)",
            "Ljava/util/List<",
            "LZ5/a<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p2, p1, p3, v0}, LW5/u;->a(LX5/c;Lcom/airbnb/lottie/h;FLW5/N;Z)Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static b(LX5/c;Lcom/airbnb/lottie/h;LW5/N;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LX5/c;",
            "Lcom/airbnb/lottie/h;",
            "LW5/N<",
            "TT;>;)",
            "Ljava/util/List<",
            "LZ5/a<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p0, p1, v0, p2, v1}, LW5/u;->a(LX5/c;Lcom/airbnb/lottie/h;FLW5/N;Z)Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public static c(LX5/c;Lcom/airbnb/lottie/h;)LS5/a;
    .locals 2

    .line 1
    new-instance v0, LS5/a;

    .line 2
    .line 3
    sget-object v1, LW5/g;->a:LW5/g;

    .line 4
    .line 5
    invoke-static {p0, p1, v1}, LW5/d;->b(LX5/c;Lcom/airbnb/lottie/h;LW5/N;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v0, p0}, LS5/a;-><init>(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public static d(LX5/c;Lcom/airbnb/lottie/h;)LS5/j;
    .locals 2

    .line 1
    new-instance v0, LS5/j;

    .line 2
    .line 3
    sget-object v1, LW5/i;->a:LW5/i;

    .line 4
    .line 5
    invoke-static {p0, p1, v1}, LW5/d;->b(LX5/c;Lcom/airbnb/lottie/h;LW5/N;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v0, p0}, LS5/j;-><init>(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public static e(LX5/c;Lcom/airbnb/lottie/h;)LS5/b;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p1, v0}, LW5/d;->f(LX5/c;Lcom/airbnb/lottie/h;Z)LS5/b;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static f(LX5/c;Lcom/airbnb/lottie/h;Z)LS5/b;
    .locals 2

    .line 1
    new-instance v0, LS5/b;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-static {}, LY5/h;->e()F

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/high16 p2, 0x3f800000    # 1.0f

    .line 11
    .line 12
    :goto_0
    sget-object v1, LW5/l;->a:LW5/l;

    .line 13
    .line 14
    invoke-static {p0, p2, p1, v1}, LW5/d;->a(LX5/c;FLcom/airbnb/lottie/h;LW5/N;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-direct {v0, p0}, LS5/b;-><init>(Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public static g(LX5/c;Lcom/airbnb/lottie/h;I)LS5/c;
    .locals 2

    .line 1
    new-instance v0, LS5/c;

    .line 2
    .line 3
    new-instance v1, LW5/o;

    .line 4
    .line 5
    invoke-direct {v1, p2}, LW5/o;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0, p1, v1}, LW5/d;->b(LX5/c;Lcom/airbnb/lottie/h;LW5/N;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-direct {v0, p0}, LS5/c;-><init>(Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public static h(LX5/c;Lcom/airbnb/lottie/h;)LS5/d;
    .locals 2

    .line 1
    new-instance v0, LS5/d;

    .line 2
    .line 3
    sget-object v1, LW5/r;->a:LW5/r;

    .line 4
    .line 5
    invoke-static {p0, p1, v1}, LW5/d;->b(LX5/c;Lcom/airbnb/lottie/h;LW5/N;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v0, p0}, LS5/d;-><init>(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public static i(LX5/c;Lcom/airbnb/lottie/h;)LS5/f;
    .locals 4

    .line 1
    new-instance v0, LS5/f;

    .line 2
    .line 3
    invoke-static {}, LY5/h;->e()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    sget-object v2, LW5/B;->a:LW5/B;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    invoke-static {p0, p1, v1, v2, v3}, LW5/u;->a(LX5/c;Lcom/airbnb/lottie/h;FLW5/N;Z)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-direct {v0, p0}, LS5/f;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public static j(LX5/c;Lcom/airbnb/lottie/h;)LS5/g;
    .locals 2

    .line 1
    new-instance v0, LS5/g;

    .line 2
    .line 3
    sget-object v1, LW5/G;->a:LW5/G;

    .line 4
    .line 5
    invoke-static {p0, p1, v1}, LW5/d;->b(LX5/c;Lcom/airbnb/lottie/h;LW5/N;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v0, p0}, LS5/g;-><init>(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public static k(LX5/c;Lcom/airbnb/lottie/h;)LS5/h;
    .locals 3

    .line 1
    new-instance v0, LS5/h;

    .line 2
    .line 3
    invoke-static {}, LY5/h;->e()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    sget-object v2, LW5/H;->a:LW5/H;

    .line 8
    .line 9
    invoke-static {p0, v1, p1, v2}, LW5/d;->a(LX5/c;FLcom/airbnb/lottie/h;LW5/N;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {v0, p0}, LS5/h;-><init>(Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
