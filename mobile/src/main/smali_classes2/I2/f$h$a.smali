.class public final LI2/f$h$a;
.super Lkotlin/jvm/internal/r;
.source "AddFilterRuleViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/f$h;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/f$a;",
        "LI2/f$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LI2/f$a;",
        "config",
        "a",
        "(LI2/f$a;)LI2/f$a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LT2/c;

.field public final synthetic i:LT2/j;

.field public final synthetic j:LI2/f;


# direct methods
.method public constructor <init>(LT2/c;LT2/j;LI2/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/f$h$a;->e:LT2/c;

    .line 2
    .line 3
    iput-object p2, p0, LI2/f$h$a;->i:LT2/j;

    .line 4
    .line 5
    iput-object p3, p0, LI2/f$h$a;->j:LI2/f;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LI2/f$a;)LI2/f$a;
    .locals 12

    .line 1
    const-string v0, "config"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LI2/f$a;->c()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, LI2/f$h$a;->e:LT2/c;

    .line 11
    .line 12
    invoke-interface {v1}, LT2/c;->U()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {v0, v1}, Lf7/V;->l(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, LI2/f$h$a;->i:LT2/j;

    .line 21
    .line 22
    invoke-interface {v1, v0}, LT2/j;->b(Ljava/util/Collection;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, LI2/f$h$a;->j:LI2/f;

    .line 27
    .line 28
    invoke-static {v1, v0}, LI2/f;->n(LI2/f;Ljava/lang/String;)LI2/f$b;

    .line 29
    .line 30
    .line 31
    move-result-object v9

    .line 32
    iget-object v1, p0, LI2/f$h$a;->j:LI2/f;

    .line 33
    .line 34
    invoke-static {v1, v0}, LI2/f;->u(LI2/f;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, LI2/f$a;->i()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p0, LI2/f$h$a;->i:LT2/j;

    .line 42
    .line 43
    new-instance v7, Ljava/util/ArrayList;

    .line 44
    .line 45
    const/16 v2, 0xa

    .line 46
    .line 47
    invoke-static {v0, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-direct {v7, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_0

    .line 63
    .line 64
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    check-cast v2, LI2/f$d;

    .line 69
    .line 70
    invoke-virtual {v2}, LI2/f$d;->d()LT2/j;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-interface {v3}, LT2/j;->a()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-interface {v1}, LT2/j;->a()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    const/4 v4, 0x1

    .line 87
    const/4 v5, 0x0

    .line 88
    invoke-static {v2, v5, v3, v4, v5}, LI2/f$d;->b(LI2/f$d;LT2/j;ZILjava/lang/Object;)LI2/f$d;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-interface {v7, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_0
    iget-object v5, p0, LI2/f$h$a;->i:LT2/j;

    .line 97
    .line 98
    const/16 v10, 0x2b

    .line 99
    .line 100
    const/4 v11, 0x0

    .line 101
    const/4 v3, 0x0

    .line 102
    const/4 v4, 0x0

    .line 103
    const/4 v6, 0x0

    .line 104
    const/4 v8, 0x0

    .line 105
    move-object v2, p1

    .line 106
    invoke-static/range {v2 .. v11}, LI2/f$a;->b(LI2/f$a;LT2/k;LC5/a;LT2/j;Ljava/util/Set;Ljava/util/List;Ljava/util/List;LI2/f$b;ILjava/lang/Object;)LI2/f$a;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/f$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI2/f$h$a;->a(LI2/f$a;)LI2/f$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
