.class public final LO7/b;
.super Ljava/lang/Object;
.source "CapturedTypeApproximation.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO7/b$a;
    }
.end annotation


# direct methods
.method public static final a(LI7/G;)LO7/a;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI7/G;",
            ")",
            "LO7/a<",
            "LI7/G;",
            ">;"
        }
    .end annotation

    const-string v0, "type"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p0}, LI7/D;->b(LI7/G;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-static {p0}, LI7/D;->c(LI7/G;)LI7/O;

    move-result-object v0

    invoke-static {v0}, LO7/b;->a(LI7/G;)LO7/a;

    move-result-object v0

    .line 3
    invoke-static {p0}, LI7/D;->d(LI7/G;)LI7/O;

    move-result-object v1

    invoke-static {v1}, LO7/b;->a(LI7/G;)LO7/a;

    move-result-object v1

    .line 4
    new-instance v2, LO7/a;

    .line 5
    invoke-virtual {v0}, LO7/a;->c()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LI7/G;

    invoke-static {v3}, LI7/D;->c(LI7/G;)LI7/O;

    move-result-object v3

    .line 6
    invoke-virtual {v1}, LO7/a;->c()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LI7/G;

    invoke-static {v4}, LI7/D;->d(LI7/G;)LI7/O;

    move-result-object v4

    .line 7
    invoke-static {v3, v4}, LI7/H;->d(LI7/O;LI7/O;)LI7/w0;

    move-result-object v3

    .line 8
    invoke-static {v3, p0}, LI7/v0;->b(LI7/w0;LI7/G;)LI7/w0;

    move-result-object v3

    .line 9
    invoke-virtual {v0}, LO7/a;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI7/G;

    invoke-static {v0}, LI7/D;->c(LI7/G;)LI7/O;

    move-result-object v0

    .line 10
    invoke-virtual {v1}, LO7/a;->d()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LI7/G;

    invoke-static {v1}, LI7/D;->d(LI7/G;)LI7/O;

    move-result-object v1

    .line 11
    invoke-static {v0, v1}, LI7/H;->d(LI7/O;LI7/O;)LI7/w0;

    move-result-object v0

    .line 12
    invoke-static {v0, p0}, LI7/v0;->b(LI7/w0;LI7/G;)LI7/w0;

    move-result-object p0

    .line 13
    invoke-direct {v2, v3, p0}, LO7/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v2

    .line 14
    :cond_0
    invoke-virtual {p0}, LI7/G;->J0()LI7/h0;

    move-result-object v0

    .line 15
    invoke-static {p0}, Lv7/d;->d(LI7/G;)Z

    move-result v1

    const-string v2, "getNothingType(...)"

    if-eqz v1, :cond_3

    .line 16
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lv7/b;

    invoke-interface {v0}, Lv7/b;->b()LI7/l0;

    move-result-object v0

    .line 17
    invoke-interface {v0}, LI7/l0;->getType()LI7/G;

    move-result-object v1

    const-string v3, "getType(...)"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, p0}, LO7/b;->b(LI7/G;LI7/G;)LI7/G;

    move-result-object v1

    .line 18
    invoke-interface {v0}, LI7/l0;->a()LI7/x0;

    move-result-object v3

    sget-object v4, LO7/b$a;->a:[I

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v3, v4, v3

    const/4 v4, 0x2

    if-eq v3, v4, :cond_2

    const/4 v4, 0x3

    if-ne v3, v4, :cond_1

    .line 19
    new-instance v0, LO7/a;

    invoke-static {p0}, LN7/a;->i(LI7/G;)LO6/h;

    move-result-object v3

    invoke-virtual {v3}, LO6/h;->H()LI7/O;

    move-result-object v3

    invoke-static {v3, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3, p0}, LO7/b;->b(LI7/G;LI7/G;)LI7/G;

    move-result-object p0

    invoke-direct {v0, p0, v1}, LO7/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    .line 20
    :cond_1
    new-instance p0, Ljava/lang/AssertionError;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Only nontrivial projections should have been captured, not: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p0

    .line 21
    :cond_2
    new-instance v0, LO7/a;

    invoke-static {p0}, LN7/a;->i(LI7/G;)LO6/h;

    move-result-object p0

    invoke-virtual {p0}, LO6/h;->I()LI7/O;

    move-result-object p0

    const-string v2, "getNullableAnyType(...)"

    invoke-static {p0, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, v1, p0}, LO7/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_0
    return-object v0

    .line 22
    :cond_3
    invoke-virtual {p0}, LI7/G;->H0()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_b

    invoke-virtual {p0}, LI7/G;->H0()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    invoke-interface {v0}, LI7/h0;->getParameters()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-eq v1, v3, :cond_4

    goto/16 :goto_4

    .line 23
    :cond_4
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 24
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 25
    invoke-virtual {p0}, LI7/G;->H0()Ljava/util/List;

    move-result-object v4

    invoke-interface {v0}, LI7/h0;->getParameters()Ljava/util/List;

    move-result-object v0

    const-string v5, "getParameters(...)"

    invoke-static {v0, v5}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4, v0}, Ln6/q;->h1(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lm6/n;

    invoke-virtual {v4}, Lm6/n;->a()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LI7/l0;

    invoke-virtual {v4}, Lm6/n;->b()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LR6/g0;

    .line 26
    invoke-static {v4}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    invoke-static {v5, v4}, LO7/b;->g(LI7/l0;LR6/g0;)LO7/c;

    move-result-object v4

    .line 27
    invoke-interface {v5}, LI7/l0;->b()Z

    move-result v5

    if-eqz v5, :cond_5

    .line 28
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 30
    :cond_5
    invoke-static {v4}, LO7/b;->d(LO7/c;)LO7/a;

    move-result-object v4

    invoke-virtual {v4}, LO7/a;->a()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LO7/c;

    invoke-virtual {v4}, LO7/a;->b()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LO7/c;

    .line 31
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 33
    :cond_6
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    const/4 v4, 0x0

    if-eqz v0, :cond_7

    goto :goto_2

    .line 34
    :cond_7
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LO7/c;

    .line 35
    invoke-virtual {v5}, LO7/c;->d()Z

    move-result v5

    const/4 v6, 0x1

    xor-int/2addr v5, v6

    if-eqz v5, :cond_8

    move v4, v6

    .line 36
    :cond_9
    :goto_2
    new-instance v0, LO7/a;

    if-eqz v4, :cond_a

    .line 37
    invoke-static {p0}, LN7/a;->i(LI7/G;)LO6/h;

    move-result-object v1

    invoke-virtual {v1}, LO6/h;->H()LI7/O;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_3

    :cond_a
    invoke-static {p0, v1}, LO7/b;->e(LI7/G;Ljava/util/List;)LI7/G;

    move-result-object v1

    .line 38
    :goto_3
    invoke-static {p0, v3}, LO7/b;->e(LI7/G;Ljava/util/List;)LI7/G;

    move-result-object p0

    .line 39
    invoke-direct {v0, v1, p0}, LO7/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0

    .line 40
    :cond_b
    :goto_4
    new-instance v0, LO7/a;

    invoke-direct {v0, p0, p0}, LO7/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0
.end method

.method public static final b(LI7/G;LI7/G;)LI7/G;
    .locals 0

    .line 1
    invoke-virtual {p1}, LI7/G;->K0()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p0, p1}, LI7/t0;->q(LI7/G;Z)LI7/G;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string p1, "makeNullableIfNeeded(...)"

    .line 10
    .line 11
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public static final c(LI7/l0;Z)LI7/l0;
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    invoke-interface {p0}, LI7/l0;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_1
    invoke-interface {p0}, LI7/l0;->getType()LI7/G;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "getType(...)"

    .line 17
    .line 18
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, LO7/b$b;->e:LO7/b$b;

    .line 22
    .line 23
    invoke-static {v0, v1}, LI7/t0;->c(LI7/G;Lkotlin/jvm/functions/Function1;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_2
    invoke-interface {p0}, LI7/l0;->a()LI7/x0;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const-string v2, "getProjectionKind(...)"

    .line 35
    .line 36
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sget-object v2, LI7/x0;->OUT_VARIANCE:LI7/x0;

    .line 40
    .line 41
    if-ne v1, v2, :cond_3

    .line 42
    .line 43
    invoke-static {v0}, LO7/b;->a(LI7/G;)LO7/a;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    new-instance p1, LI7/n0;

    .line 48
    .line 49
    invoke-virtual {p0}, LO7/a;->d()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, LI7/G;

    .line 54
    .line 55
    invoke-direct {p1, v1, p0}, LI7/n0;-><init>(LI7/x0;LI7/G;)V

    .line 56
    .line 57
    .line 58
    return-object p1

    .line 59
    :cond_3
    if-eqz p1, :cond_4

    .line 60
    .line 61
    invoke-static {v0}, LO7/b;->a(LI7/G;)LO7/a;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {p0}, LO7/a;->c()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    check-cast p0, LI7/G;

    .line 70
    .line 71
    new-instance p1, LI7/n0;

    .line 72
    .line 73
    invoke-direct {p1, v1, p0}, LI7/n0;-><init>(LI7/x0;LI7/G;)V

    .line 74
    .line 75
    .line 76
    return-object p1

    .line 77
    :cond_4
    invoke-static {p0}, LO7/b;->f(LI7/l0;)LI7/l0;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0
.end method

.method public static final d(LO7/c;)LO7/a;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO7/c;",
            ")",
            "LO7/a<",
            "LO7/c;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LO7/c;->a()LI7/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LO7/b;->a(LI7/G;)LO7/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, LO7/a;->a()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, LI7/G;

    .line 14
    .line 15
    invoke-virtual {v0}, LO7/a;->b()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, LI7/G;

    .line 20
    .line 21
    invoke-virtual {p0}, LO7/c;->b()LI7/G;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-static {v2}, LO7/b;->a(LI7/G;)LO7/a;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, LO7/a;->a()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, LI7/G;

    .line 34
    .line 35
    invoke-virtual {v2}, LO7/a;->b()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, LI7/G;

    .line 40
    .line 41
    new-instance v4, LO7/a;

    .line 42
    .line 43
    new-instance v5, LO7/c;

    .line 44
    .line 45
    invoke-virtual {p0}, LO7/c;->c()LR6/g0;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    invoke-direct {v5, v6, v0, v3}, LO7/c;-><init>(LR6/g0;LI7/G;LI7/G;)V

    .line 50
    .line 51
    .line 52
    new-instance v0, LO7/c;

    .line 53
    .line 54
    invoke-virtual {p0}, LO7/c;->c()LR6/g0;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-direct {v0, p0, v1, v2}, LO7/c;-><init>(LR6/g0;LI7/G;LI7/G;)V

    .line 59
    .line 60
    .line 61
    invoke-direct {v4, v5, v0}, LO7/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    return-object v4
.end method

.method public static final e(LI7/G;Ljava/util/List;)LI7/G;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI7/G;",
            "Ljava/util/List<",
            "LO7/c;",
            ">;)",
            "LI7/G;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI7/G;->H0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    new-instance v2, Ljava/util/ArrayList;

    .line 12
    .line 13
    const/16 v0, 0xa

    .line 14
    .line 15
    invoke-static {p1, v0}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, LO7/c;

    .line 37
    .line 38
    invoke-static {v0}, LO7/b;->h(LO7/c;)LI7/l0;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-interface {v2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    const/4 v5, 0x6

    .line 47
    const/4 v6, 0x0

    .line 48
    const/4 v3, 0x0

    .line 49
    const/4 v4, 0x0

    .line 50
    move-object v1, p0

    .line 51
    invoke-static/range {v1 .. v6}, LI7/p0;->e(LI7/G;Ljava/util/List;LS6/g;Ljava/util/List;ILjava/lang/Object;)LI7/G;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method public static final f(LI7/l0;)LI7/l0;
    .locals 2

    .line 1
    new-instance v0, LO7/b$c;

    .line 2
    .line 3
    invoke-direct {v0}, LO7/b$c;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LI7/q0;->g(LI7/o0;)LI7/q0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "create(...)"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p0}, LI7/q0;->t(LI7/l0;)LI7/l0;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static final g(LI7/l0;LR6/g0;)LO7/c;
    .locals 4

    .line 1
    invoke-interface {p1}, LR6/g0;->m()LI7/x0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p0}, LI7/q0;->c(LI7/x0;LI7/l0;)LI7/x0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, LO7/b$a;->a:[I

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    aget v0, v1, v0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    const-string v2, "getType(...)"

    .line 19
    .line 20
    if-eq v0, v1, :cond_2

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    if-eq v0, v1, :cond_1

    .line 24
    .line 25
    const/4 v1, 0x3

    .line 26
    if-ne v0, v1, :cond_0

    .line 27
    .line 28
    new-instance v0, LO7/c;

    .line 29
    .line 30
    invoke-static {p1}, Ly7/c;->j(LR6/m;)LO6/h;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, LO6/h;->H()LI7/O;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v3, "getNothingType(...)"

    .line 39
    .line 40
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p0}, LI7/l0;->getType()LI7/G;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {v0, p1, v1, p0}, LO7/c;-><init>(LR6/g0;LI7/G;LI7/G;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    new-instance p0, Lm6/l;

    .line 55
    .line 56
    invoke-direct {p0}, Lm6/l;-><init>()V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_1
    new-instance v0, LO7/c;

    .line 61
    .line 62
    invoke-interface {p0}, LI7/l0;->getType()LI7/G;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-static {p0, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-static {p1}, Ly7/c;->j(LR6/m;)LO6/h;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v1}, LO6/h;->I()LI7/O;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    const-string v2, "getNullableAnyType(...)"

    .line 78
    .line 79
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-direct {v0, p1, p0, v1}, LO7/c;-><init>(LR6/g0;LI7/G;LI7/G;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_2
    new-instance v0, LO7/c;

    .line 87
    .line 88
    invoke-interface {p0}, LI7/l0;->getType()LI7/G;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-interface {p0}, LI7/l0;->getType()LI7/G;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-static {p0, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-direct {v0, p1, v1, p0}, LO7/c;-><init>(LR6/g0;LI7/G;LI7/G;)V

    .line 103
    .line 104
    .line 105
    :goto_0
    return-object v0
.end method

.method public static final h(LO7/c;)LI7/l0;
    .locals 2

    .line 1
    invoke-virtual {p0}, LO7/c;->d()Z

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LO7/c;->a()LI7/G;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0}, LO7/c;->b()LI7/G;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_3

    .line 17
    .line 18
    invoke-virtual {p0}, LO7/c;->c()LR6/g0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, LR6/g0;->m()LI7/x0;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget-object v1, LI7/x0;->IN_VARIANCE:LI7/x0;

    .line 27
    .line 28
    if-ne v0, v1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {p0}, LO7/c;->a()LI7/G;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, LO6/h;->n0(LI7/G;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0}, LO7/c;->c()LR6/g0;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v0}, LR6/g0;->m()LI7/x0;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eq v0, v1, :cond_1

    .line 50
    .line 51
    new-instance v0, LI7/n0;

    .line 52
    .line 53
    sget-object v1, LI7/x0;->OUT_VARIANCE:LI7/x0;

    .line 54
    .line 55
    invoke-static {p0, v1}, LO7/b;->i(LO7/c;LI7/x0;)LI7/x0;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {p0}, LO7/c;->b()LI7/G;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-direct {v0, v1, p0}, LI7/n0;-><init>(LI7/x0;LI7/G;)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    invoke-virtual {p0}, LO7/c;->b()LI7/G;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {v0}, LO6/h;->p0(LI7/G;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    new-instance v0, LI7/n0;

    .line 78
    .line 79
    invoke-static {p0, v1}, LO7/b;->i(LO7/c;LI7/x0;)LI7/x0;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {p0}, LO7/c;->a()LI7/G;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-direct {v0, v1, p0}, LI7/n0;-><init>(LI7/x0;LI7/G;)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_2
    new-instance v0, LI7/n0;

    .line 92
    .line 93
    sget-object v1, LI7/x0;->OUT_VARIANCE:LI7/x0;

    .line 94
    .line 95
    invoke-static {p0, v1}, LO7/b;->i(LO7/c;LI7/x0;)LI7/x0;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {p0}, LO7/c;->b()LI7/G;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    invoke-direct {v0, v1, p0}, LI7/n0;-><init>(LI7/x0;LI7/G;)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_3
    :goto_0
    new-instance v0, LI7/n0;

    .line 108
    .line 109
    invoke-virtual {p0}, LO7/c;->a()LI7/G;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-direct {v0, p0}, LI7/n0;-><init>(LI7/G;)V

    .line 114
    .line 115
    .line 116
    :goto_1
    return-object v0
.end method

.method public static final i(LO7/c;LI7/x0;)LI7/x0;
    .locals 0

    .line 1
    invoke-virtual {p0}, LO7/c;->c()LR6/g0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LR6/g0;->m()LI7/x0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-ne p1, p0, :cond_0

    .line 10
    .line 11
    sget-object p1, LI7/x0;->INVARIANT:LI7/x0;

    .line 12
    .line 13
    :cond_0
    return-object p1
.end method
