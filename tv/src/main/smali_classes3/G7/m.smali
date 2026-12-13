.class public final LG7/m;
.super LU6/b;
.source "DeserializedTypeParameterDescriptor.kt"


# instance fields
.field public final r:LE7/m;

.field public final s:Ll7/s;

.field public final t:LG7/a;


# direct methods
.method public constructor <init>(LE7/m;Ll7/s;I)V
    .locals 11

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "proto"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LE7/m;->h()LH7/n;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p1}, LE7/m;->e()LR6/m;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    sget-object v0, LS6/g;->b:LS6/g$a;

    .line 20
    .line 21
    invoke-virtual {v0}, LS6/g$a;->b()LS6/g;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {p1}, LE7/m;->g()Ln7/c;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p2}, Ll7/s;->N()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-static {v0, v1}, LE7/y;->b(Ln7/c;I)Lq7/f;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    sget-object v0, LE7/B;->a:LE7/B;

    .line 38
    .line 39
    invoke-virtual {p2}, Ll7/s;->T()Ll7/s$c;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string v6, "getVariance(...)"

    .line 44
    .line 45
    invoke-static {v1, v6}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, LE7/B;->d(Ll7/s$c;)LI7/x0;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    invoke-virtual {p2}, Ll7/s;->O()Z

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    sget-object v9, LR6/b0;->a:LR6/b0;

    .line 57
    .line 58
    sget-object v10, LR6/e0$a;->a:LR6/e0$a;

    .line 59
    .line 60
    move-object v1, p0

    .line 61
    move v8, p3

    .line 62
    invoke-direct/range {v1 .. v10}, LU6/b;-><init>(LH7/n;LR6/m;LS6/g;Lq7/f;LI7/x0;ZILR6/b0;LR6/e0;)V

    .line 63
    .line 64
    .line 65
    iput-object p1, p0, LG7/m;->r:LE7/m;

    .line 66
    .line 67
    iput-object p2, p0, LG7/m;->s:Ll7/s;

    .line 68
    .line 69
    new-instance p2, LG7/a;

    .line 70
    .line 71
    invoke-virtual {p1}, LE7/m;->h()LH7/n;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    new-instance p3, LG7/m$a;

    .line 76
    .line 77
    invoke-direct {p3, p0}, LG7/m$a;-><init>(LG7/m;)V

    .line 78
    .line 79
    .line 80
    invoke-direct {p2, p1, p3}, LG7/a;-><init>(LH7/n;LB6/a;)V

    .line 81
    .line 82
    .line 83
    iput-object p2, p0, LG7/m;->t:LG7/a;

    .line 84
    .line 85
    return-void
.end method

.method public static final synthetic J0(LG7/m;)LE7/m;
    .locals 0

    .line 1
    iget-object p0, p0, LG7/m;->r:LE7/m;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public bridge synthetic H0(LI7/G;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LG7/m;->M0(LI7/G;)Ljava/lang/Void;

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
            "LI7/G;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/m;->s:Ll7/s;

    .line 2
    .line 3
    iget-object v1, p0, LG7/m;->r:LE7/m;

    .line 4
    .line 5
    invoke-virtual {v1}, LE7/m;->j()Ln7/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Ln7/f;->s(Ll7/s;Ln7/g;)Ljava/util/List;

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
    invoke-static {p0}, Ly7/c;->j(LR6/m;)LO6/h;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, LO6/h;->y()LI7/O;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Ln6/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0

    .line 32
    :cond_0
    iget-object v1, p0, LG7/m;->r:LE7/m;

    .line 33
    .line 34
    invoke-virtual {v1}, LE7/m;->i()LE7/E;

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
    invoke-static {v0, v3}, Ln6/q;->x(Ljava/lang/Iterable;I)I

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
    check-cast v3, Ll7/q;

    .line 64
    .line 65
    invoke-virtual {v1, v3}, LE7/E;->q(Ll7/q;)LI7/G;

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

.method public K0()LG7/a;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/m;->t:LG7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final L0()Ll7/s;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/m;->s:Ll7/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public M0(LI7/G;)Ljava/lang/Void;
    .locals 2

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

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

.method public bridge synthetic getAnnotations()LS6/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG7/m;->K0()LG7/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
