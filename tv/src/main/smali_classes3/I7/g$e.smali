.class public final LI7/g$e;
.super Lkotlin/jvm/internal/r;
.source "AbstractTypeConstructor.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI7/g;-><init>(LH7/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI7/g$b;",
        "Lm6/E;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LI7/g;


# direct methods
.method public constructor <init>(LI7/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI7/g$e;->e:LI7/g;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(LI7/g$b;)V
    .locals 7

    .line 1
    const-string v0, "supertypes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI7/g$e;->e:LI7/g;

    .line 7
    .line 8
    invoke-virtual {v0}, LI7/g;->l()LR6/e0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, LI7/g$e;->e:LI7/g;

    .line 13
    .line 14
    invoke-virtual {p1}, LI7/g$b;->a()Ljava/util/Collection;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    new-instance v3, LI7/g$e$c;

    .line 19
    .line 20
    iget-object v4, p0, LI7/g$e;->e:LI7/g;

    .line 21
    .line 22
    invoke-direct {v3, v4}, LI7/g$e$c;-><init>(LI7/g;)V

    .line 23
    .line 24
    .line 25
    new-instance v4, LI7/g$e$d;

    .line 26
    .line 27
    iget-object v5, p0, LI7/g$e;->e:LI7/g;

    .line 28
    .line 29
    invoke-direct {v4, v5}, LI7/g$e$d;-><init>(LI7/g;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {v0, v1, v2, v3, v4}, LR6/e0;->a(LI7/h0;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    const/4 v2, 0x0

    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    iget-object v0, p0, LI7/g$e;->e:LI7/g;

    .line 44
    .line 45
    invoke-virtual {v0}, LI7/g;->i()LI7/G;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    invoke-static {v0}, Ln6/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    move-object v0, v2

    .line 57
    :goto_0
    if-nez v0, :cond_1

    .line 58
    .line 59
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    :cond_1
    iget-object v1, p0, LI7/g$e;->e:LI7/g;

    .line 64
    .line 65
    invoke-virtual {v1}, LI7/g;->k()Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_2

    .line 70
    .line 71
    iget-object v1, p0, LI7/g$e;->e:LI7/g;

    .line 72
    .line 73
    invoke-virtual {v1}, LI7/g;->l()LR6/e0;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    iget-object v3, p0, LI7/g$e;->e:LI7/g;

    .line 78
    .line 79
    new-instance v4, LI7/g$e$a;

    .line 80
    .line 81
    invoke-direct {v4, v3}, LI7/g$e$a;-><init>(LI7/g;)V

    .line 82
    .line 83
    .line 84
    new-instance v5, LI7/g$e$b;

    .line 85
    .line 86
    iget-object v6, p0, LI7/g$e;->e:LI7/g;

    .line 87
    .line 88
    invoke-direct {v5, v6}, LI7/g$e$b;-><init>(LI7/g;)V

    .line 89
    .line 90
    .line 91
    invoke-interface {v1, v3, v0, v4, v5}, LR6/e0;->a(LI7/h0;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    .line 92
    .line 93
    .line 94
    :cond_2
    iget-object v1, p0, LI7/g$e;->e:LI7/g;

    .line 95
    .line 96
    instance-of v3, v0, Ljava/util/List;

    .line 97
    .line 98
    if-eqz v3, :cond_3

    .line 99
    .line 100
    move-object v2, v0

    .line 101
    check-cast v2, Ljava/util/List;

    .line 102
    .line 103
    :cond_3
    if-nez v2, :cond_4

    .line 104
    .line 105
    invoke-static {v0}, Ln6/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    :cond_4
    invoke-virtual {v1, v2}, LI7/g;->s(Ljava/util/List;)Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {p1, v0}, LI7/g$b;->c(Ljava/util/List;)V

    .line 114
    .line 115
    .line 116
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI7/g$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI7/g$e;->a(LI7/g$b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
