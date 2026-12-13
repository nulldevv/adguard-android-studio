.class public final LN2/a$f;
.super Lkotlin/jvm/internal/r;
.source "ExportViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN2/a;->y(LO2/d$e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LO2/e;",
        "LO2/e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LO2/e;",
        "state",
        "a",
        "(LO2/e;)LO2/e;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LO2/d$e;


# direct methods
.method public constructor <init>(LO2/d$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN2/a$f;->e:LO2/d$e;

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
.method public final a(LO2/e;)LO2/e;
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "state"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual/range {p1 .. p1}, LO2/e;->d()LO2/f;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    instance-of v2, v1, LO2/f$a;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    check-cast v1, LO2/f$a;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v1, v3

    .line 21
    :goto_0
    if-eqz v1, :cond_2

    .line 22
    .line 23
    invoke-virtual {v1}, LO2/f$a;->c()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object v1, v3

    .line 31
    :goto_1
    if-nez v1, :cond_3

    .line 32
    .line 33
    :cond_2
    move-object/from16 v4, p0

    .line 34
    .line 35
    goto :goto_3

    .line 36
    :cond_3
    invoke-virtual {v1}, LO2/f$a;->d()Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    move-object/from16 v4, p0

    .line 41
    .line 42
    iget-object v5, v4, LN2/a$f;->e:LO2/d$e;

    .line 43
    .line 44
    new-instance v6, Ljava/util/ArrayList;

    .line 45
    .line 46
    const/16 v7, 0xa

    .line 47
    .line 48
    invoke-static {v2, v7}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 53
    .line 54
    .line 55
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    if-eqz v7, :cond_5

    .line 64
    .line 65
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    move-object v8, v7

    .line 70
    check-cast v8, LO2/a;

    .line 71
    .line 72
    invoke-virtual {v8}, LO2/a;->c()LL/a;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    invoke-virtual {v5}, LO2/d$e;->a()LL/a;

    .line 77
    .line 78
    .line 79
    move-result-object v9

    .line 80
    if-ne v7, v9, :cond_4

    .line 81
    .line 82
    invoke-virtual {v5}, LO2/d$e;->b()Z

    .line 83
    .line 84
    .line 85
    move-result v10

    .line 86
    const/16 v15, 0x3d

    .line 87
    .line 88
    const/16 v16, 0x0

    .line 89
    .line 90
    const/4 v9, 0x0

    .line 91
    const/4 v11, 0x0

    .line 92
    const/4 v12, 0x0

    .line 93
    const/4 v13, 0x0

    .line 94
    const/4 v14, 0x0

    .line 95
    invoke-static/range {v8 .. v16}, LO2/a;->b(LO2/a;LL/a;ZZLjava/lang/Integer;Ljava/lang/Integer;ZILjava/lang/Object;)LO2/a;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    :cond_4
    invoke-interface {v6, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_5
    const/4 v2, 0x0

    .line 104
    const/4 v5, 0x2

    .line 105
    invoke-static {v1, v6, v2, v5, v3}, LO2/f$a;->b(LO2/f$a;Ljava/util/List;ZILjava/lang/Object;)LO2/f$a;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    const/4 v2, 0x1

    .line 110
    invoke-static {v0, v3, v1, v2, v3}, LO2/e;->b(LO2/e;LO2/b;LO2/f;ILjava/lang/Object;)LO2/e;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    :goto_3
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LO2/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN2/a$f;->a(LO2/e;)LO2/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
