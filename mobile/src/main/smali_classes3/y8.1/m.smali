.class public final Ly8/m;
.super LM7/b;
.source "DeserializedTypeParameterDescriptor.kt"


# instance fields
.field public final r:Lw8/m;

.field public final s:Ld8/s;

.field public final t:Ly8/a;


# direct methods
.method public constructor <init>(Lw8/m;Ld8/s;I)V
    .locals 11

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "proto"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lw8/m;->h()Lz8/n;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p1}, Lw8/m;->e()LJ7/m;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    sget-object v0, LK7/g;->a:LK7/g$a;

    .line 20
    .line 21
    invoke-virtual {v0}, LK7/g$a;->b()LK7/g;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {p1}, Lw8/m;->g()Lf8/c;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p2}, Ld8/s;->N()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-static {v0, v1}, Lw8/y;->b(Lf8/c;I)Li8/f;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    sget-object v0, Lw8/B;->a:Lw8/B;

    .line 38
    .line 39
    invoke-virtual {p2}, Ld8/s;->T()Ld8/s$c;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string v6, "getVariance(...)"

    .line 44
    .line 45
    invoke-static {v1, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lw8/B;->d(Ld8/s$c;)LA8/x0;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    invoke-virtual {p2}, Ld8/s;->O()Z

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    sget-object v9, LJ7/b0;->a:LJ7/b0;

    .line 57
    .line 58
    sget-object v10, LJ7/e0$a;->a:LJ7/e0$a;

    .line 59
    .line 60
    move-object v1, p0

    .line 61
    move v8, p3

    .line 62
    invoke-direct/range {v1 .. v10}, LM7/b;-><init>(Lz8/n;LJ7/m;LK7/g;Li8/f;LA8/x0;ZILJ7/b0;LJ7/e0;)V

    .line 63
    .line 64
    .line 65
    iput-object p1, p0, Ly8/m;->r:Lw8/m;

    .line 66
    .line 67
    iput-object p2, p0, Ly8/m;->s:Ld8/s;

    .line 68
    .line 69
    new-instance p2, Ly8/a;

    .line 70
    .line 71
    invoke-virtual {p1}, Lw8/m;->h()Lz8/n;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    new-instance p3, Ly8/m$a;

    .line 76
    .line 77
    invoke-direct {p3, p0}, Ly8/m$a;-><init>(Ly8/m;)V

    .line 78
    .line 79
    .line 80
    invoke-direct {p2, p1, p3}, Ly8/a;-><init>(Lz8/n;Lt7/a;)V

    .line 81
    .line 82
    .line 83
    iput-object p2, p0, Ly8/m;->t:Ly8/a;

    .line 84
    .line 85
    return-void
.end method

.method public static final synthetic J0(Ly8/m;)Lw8/m;
    .locals 0

    .line 1
    iget-object p0, p0, Ly8/m;->r:Lw8/m;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public bridge synthetic H0(LA8/G;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ly8/m;->M0(LA8/G;)Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public I0()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LA8/G;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly8/m;->s:Ld8/s;

    .line 2
    .line 3
    iget-object v1, p0, Ly8/m;->r:Lw8/m;

    .line 4
    .line 5
    invoke-virtual {v1}, Lw8/m;->j()Lf8/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lf8/f;->s(Ld8/s;Lf8/g;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-static {p0}, Lq8/c;->j(LJ7/m;)LG7/h;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, LG7/h;->y()LA8/O;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0

    .line 32
    :cond_0
    iget-object v1, p0, Ly8/m;->r:Lw8/m;

    .line 33
    .line 34
    invoke-virtual {v1}, Lw8/m;->i()Lw8/E;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    new-instance v2, Ljava/util/ArrayList;

    .line 39
    .line 40
    const/16 v3, 0xa

    .line 41
    .line 42
    invoke-static {v0, v3}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 47
    .line 48
    .line 49
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_1

    .line 58
    .line 59
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    check-cast v3, Ld8/q;

    .line 64
    .line 65
    invoke-virtual {v1, v3}, Lw8/E;->q(Ld8/q;)LA8/G;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    return-object v2
.end method

.method public K0()Ly8/a;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/m;->t:Ly8/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final L0()Ld8/s;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/m;->s:Ld8/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public M0(LA8/G;)Ljava/lang/Void;
    .locals 2

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "There should be no cycles for deserialized type parameters, but found for: "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1
.end method

.method public bridge synthetic getAnnotations()LK7/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly8/m;->K0()Ly8/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
