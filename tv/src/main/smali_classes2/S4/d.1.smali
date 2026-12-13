.class public LS4/d;
.super Ljava/lang/Object;
.source "AnimatableValueParser.java"


# direct methods
.method public static a(LT4/c;FLcom/airbnb/lottie/h;LS4/N;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LT4/c;",
            "F",
            "Lcom/airbnb/lottie/h;",
            "LS4/N<",
            "TT;>;)",
            "Ljava/util/List<",
            "LV4/a<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p2, p1, p3, v0}, LS4/u;->a(LT4/c;Lcom/airbnb/lottie/h;FLS4/N;Z)Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static b(LT4/c;Lcom/airbnb/lottie/h;LS4/N;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LT4/c;",
            "Lcom/airbnb/lottie/h;",
            "LS4/N<",
            "TT;>;)",
            "Ljava/util/List<",
            "LV4/a<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p0, p1, v0, p2, v1}, LS4/u;->a(LT4/c;Lcom/airbnb/lottie/h;FLS4/N;Z)Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public static c(LT4/c;Lcom/airbnb/lottie/h;)LO4/a;
    .locals 2

    .line 1
    new-instance v0, LO4/a;

    .line 2
    .line 3
    sget-object v1, LS4/g;->a:LS4/g;

    .line 4
    .line 5
    invoke-static {p0, p1, v1}, LS4/d;->b(LT4/c;Lcom/airbnb/lottie/h;LS4/N;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v0, p0}, LO4/a;-><init>(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public static d(LT4/c;Lcom/airbnb/lottie/h;)LO4/j;
    .locals 2

    .line 1
    new-instance v0, LO4/j;

    .line 2
    .line 3
    sget-object v1, LS4/i;->a:LS4/i;

    .line 4
    .line 5
    invoke-static {p0, p1, v1}, LS4/d;->b(LT4/c;Lcom/airbnb/lottie/h;LS4/N;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v0, p0}, LO4/j;-><init>(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public static e(LT4/c;Lcom/airbnb/lottie/h;)LO4/b;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p1, v0}, LS4/d;->f(LT4/c;Lcom/airbnb/lottie/h;Z)LO4/b;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static f(LT4/c;Lcom/airbnb/lottie/h;Z)LO4/b;
    .locals 2

    .line 1
    new-instance v0, LO4/b;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-static {}, LU4/h;->e()F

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
    sget-object v1, LS4/l;->a:LS4/l;

    .line 13
    .line 14
    invoke-static {p0, p2, p1, v1}, LS4/d;->a(LT4/c;FLcom/airbnb/lottie/h;LS4/N;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-direct {v0, p0}, LO4/b;-><init>(Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public static g(LT4/c;Lcom/airbnb/lottie/h;I)LO4/c;
    .locals 2

    .line 1
    new-instance v0, LO4/c;

    .line 2
    .line 3
    new-instance v1, LS4/o;

    .line 4
    .line 5
    invoke-direct {v1, p2}, LS4/o;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0, p1, v1}, LS4/d;->b(LT4/c;Lcom/airbnb/lottie/h;LS4/N;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-direct {v0, p0}, LO4/c;-><init>(Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public static h(LT4/c;Lcom/airbnb/lottie/h;)LO4/d;
    .locals 2

    .line 1
    new-instance v0, LO4/d;

    .line 2
    .line 3
    sget-object v1, LS4/r;->a:LS4/r;

    .line 4
    .line 5
    invoke-static {p0, p1, v1}, LS4/d;->b(LT4/c;Lcom/airbnb/lottie/h;LS4/N;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v0, p0}, LO4/d;-><init>(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public static i(LT4/c;Lcom/airbnb/lottie/h;)LO4/f;
    .locals 4

    .line 1
    new-instance v0, LO4/f;

    .line 2
    .line 3
    invoke-static {}, LU4/h;->e()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    sget-object v2, LS4/B;->a:LS4/B;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    invoke-static {p0, p1, v1, v2, v3}, LS4/u;->a(LT4/c;Lcom/airbnb/lottie/h;FLS4/N;Z)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-direct {v0, p0}, LO4/f;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public static j(LT4/c;Lcom/airbnb/lottie/h;)LO4/g;
    .locals 2

    .line 1
    new-instance v0, LO4/g;

    .line 2
    .line 3
    sget-object v1, LS4/G;->a:LS4/G;

    .line 4
    .line 5
    invoke-static {p0, p1, v1}, LS4/d;->b(LT4/c;Lcom/airbnb/lottie/h;LS4/N;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v0, p0}, LO4/g;-><init>(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public static k(LT4/c;Lcom/airbnb/lottie/h;)LO4/h;
    .locals 3

    .line 1
    new-instance v0, LO4/h;

    .line 2
    .line 3
    invoke-static {}, LU4/h;->e()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    sget-object v2, LS4/H;->a:LS4/H;

    .line 8
    .line 9
    invoke-static {p0, v1, p1, v2}, LS4/d;->a(LT4/c;FLcom/airbnb/lottie/h;LS4/N;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {v0, p0}, LO4/h;-><init>(Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
