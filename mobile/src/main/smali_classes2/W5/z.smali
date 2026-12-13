.class public LW5/z;
.super Ljava/lang/Object;
.source "PathKeyframeParser.java"


# direct methods
.method public static a(LX5/c;Lcom/airbnb/lottie/h;)LP5/i;
    .locals 7

    .line 1
    invoke-virtual {p0}, LX5/c;->K()LX5/c$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LX5/c$b;->BEGIN_OBJECT:LX5/c$b;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    :goto_0
    move v5, v0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_0

    .line 14
    :goto_1
    invoke-static {}, LY5/h;->e()F

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    sget-object v4, LW5/A;->a:LW5/A;

    .line 19
    .line 20
    const/4 v6, 0x0

    .line 21
    move-object v1, p0

    .line 22
    move-object v2, p1

    .line 23
    invoke-static/range {v1 .. v6}, LW5/t;->c(LX5/c;Lcom/airbnb/lottie/h;FLW5/N;ZZ)LZ5/a;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    new-instance v0, LP5/i;

    .line 28
    .line 29
    invoke-direct {v0, p1, p0}, LP5/i;-><init>(Lcom/airbnb/lottie/h;LZ5/a;)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method
