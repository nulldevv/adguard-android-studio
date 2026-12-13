.class public final LR6/K$c;
.super Lkotlin/jvm/internal/r;
.source "NotFoundClasses.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR6/K;-><init>(LH7/n;LR6/H;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LR6/K$a;",
        "LR6/e;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LR6/K;


# direct methods
.method public constructor <init>(LR6/K;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR6/K$c;->e:LR6/K;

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
.method public final a(LR6/K$a;)LR6/e;
    .locals 8

    .line 1
    const-string v0, "<name for destructuring parameter 0>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LR6/K$a;->a()Lq7/b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, LR6/K$a;->b()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0}, Lq7/b;->k()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_2

    .line 19
    .line 20
    invoke-virtual {v0}, Lq7/b;->g()Lq7/b;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iget-object v2, p0, LR6/K$c;->e:LR6/K;

    .line 27
    .line 28
    const/4 v3, 0x1

    .line 29
    invoke-static {p1, v3}, Ln6/q;->d0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v2, v1, v3}, LR6/K;->d(Lq7/b;Ljava/util/List;)LR6/e;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    :goto_0
    move-object v4, v1

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    iget-object v1, p0, LR6/K$c;->e:LR6/K;

    .line 42
    .line 43
    invoke-static {v1}, LR6/K;->b(LR6/K;)LH7/g;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0}, Lq7/b;->h()Lq7/c;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    const-string v3, "getPackageFqName(...)"

    .line 52
    .line 53
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, LR6/g;

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :goto_1
    invoke-virtual {v0}, Lq7/b;->l()Z

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    new-instance v1, LR6/K$b;

    .line 68
    .line 69
    iget-object v2, p0, LR6/K$c;->e:LR6/K;

    .line 70
    .line 71
    invoke-static {v2}, LR6/K;->c(LR6/K;)LH7/n;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {v0}, Lq7/b;->j()Lq7/f;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    const-string v0, "getShortClassName(...)"

    .line 80
    .line 81
    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-static {p1}, Ln6/q;->o0(Ljava/util/List;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    check-cast p1, Ljava/lang/Integer;

    .line 89
    .line 90
    if-eqz p1, :cond_1

    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    :goto_2
    move v7, p1

    .line 97
    goto :goto_3

    .line 98
    :cond_1
    const/4 p1, 0x0

    .line 99
    goto :goto_2

    .line 100
    :goto_3
    move-object v2, v1

    .line 101
    invoke-direct/range {v2 .. v7}, LR6/K$b;-><init>(LH7/n;LR6/m;Lq7/f;ZI)V

    .line 102
    .line 103
    .line 104
    return-object v1

    .line 105
    :cond_2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 106
    .line 107
    new-instance v1, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 110
    .line 111
    .line 112
    const-string v2, "Unresolved local class: "

    .line 113
    .line 114
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LR6/K$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LR6/K$c;->a(LR6/K$a;)LR6/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
