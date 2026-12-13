.class public final LU6/J$b;
.super Lkotlin/jvm/internal/r;
.source "TypeAliasConstructorDescriptor.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU6/J;-><init>(LH7/n;LR6/f0;LR6/d;LU6/I;LS6/g;LR6/b$a;LR6/b0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LU6/J;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LU6/J;

.field public final synthetic i:LR6/d;


# direct methods
.method public constructor <init>(LU6/J;LR6/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU6/J$b;->e:LU6/J;

    .line 2
    .line 3
    iput-object p2, p0, LU6/J$b;->i:LR6/d;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()LU6/J;
    .locals 11

    .line 1
    new-instance v9, LU6/J;

    .line 2
    .line 3
    iget-object v0, p0, LU6/J$b;->e:LU6/J;

    .line 4
    .line 5
    invoke-virtual {v0}, LU6/J;->e0()LH7/n;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v0, p0, LU6/J$b;->e:LU6/J;

    .line 10
    .line 11
    invoke-virtual {v0}, LU6/J;->l1()LR6/f0;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p0, LU6/J$b;->i:LR6/d;

    .line 16
    .line 17
    iget-object v4, p0, LU6/J$b;->e:LU6/J;

    .line 18
    .line 19
    invoke-interface {v3}, LS6/a;->getAnnotations()LS6/g;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    iget-object v0, p0, LU6/J$b;->i:LR6/d;

    .line 24
    .line 25
    invoke-interface {v0}, LR6/b;->j()LR6/b$a;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    const-string v0, "getKind(...)"

    .line 30
    .line 31
    invoke-static {v6, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, LU6/J$b;->e:LU6/J;

    .line 35
    .line 36
    invoke-virtual {v0}, LU6/J;->l1()LR6/f0;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {v0}, LR6/p;->getSource()LR6/b0;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    const-string v0, "getSource(...)"

    .line 45
    .line 46
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const/4 v8, 0x0

    .line 50
    move-object v0, v9

    .line 51
    invoke-direct/range {v0 .. v8}, LU6/J;-><init>(LH7/n;LR6/f0;LR6/d;LU6/I;LS6/g;LR6/b$a;LR6/b0;Lkotlin/jvm/internal/h;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, LU6/J$b;->e:LU6/J;

    .line 55
    .line 56
    iget-object v1, p0, LU6/J$b;->i:LR6/d;

    .line 57
    .line 58
    sget-object v2, LU6/J;->P:LU6/J$a;

    .line 59
    .line 60
    invoke-virtual {v0}, LU6/J;->l1()LR6/f0;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-static {v2, v3}, LU6/J$a;->a(LU6/J$a;LR6/f0;)LI7/q0;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    const/4 v3, 0x0

    .line 69
    if-nez v2, :cond_0

    .line 70
    .line 71
    return-object v3

    .line 72
    :cond_0
    invoke-interface {v1}, LR6/a;->b0()LR6/Y;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    if-eqz v4, :cond_1

    .line 77
    .line 78
    invoke-interface {v4, v2}, LR6/Y;->c(LI7/q0;)LR6/Y;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    :cond_1
    invoke-interface {v1}, LR6/a;->m0()Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    const-string v4, "getContextReceiverParameters(...)"

    .line 87
    .line 88
    invoke-static {v1, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    new-instance v4, Ljava/util/ArrayList;

    .line 92
    .line 93
    const/16 v5, 0xa

    .line 94
    .line 95
    invoke-static {v1, v5}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 100
    .line 101
    .line 102
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 107
    .line 108
    .line 109
    move-result v5

    .line 110
    if-eqz v5, :cond_2

    .line 111
    .line 112
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    check-cast v5, LR6/Y;

    .line 117
    .line 118
    invoke-interface {v5, v2}, LR6/Y;->c(LI7/q0;)LR6/Y;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_2
    invoke-virtual {v0}, LU6/J;->l1()LR6/f0;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-interface {v1}, LR6/i;->t()Ljava/util/List;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    invoke-virtual {v0}, LU6/p;->i()Ljava/util/List;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    invoke-virtual {v0}, LU6/J;->getReturnType()LI7/G;

    .line 139
    .line 140
    .line 141
    move-result-object v7

    .line 142
    sget-object v8, LR6/E;->FINAL:LR6/E;

    .line 143
    .line 144
    invoke-virtual {v0}, LU6/J;->l1()LR6/f0;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-interface {v0}, LR6/D;->getVisibility()LR6/u;

    .line 149
    .line 150
    .line 151
    move-result-object v10

    .line 152
    const/4 v1, 0x0

    .line 153
    move-object v0, v9

    .line 154
    move-object v2, v3

    .line 155
    move-object v3, v4

    .line 156
    move-object v4, v5

    .line 157
    move-object v5, v6

    .line 158
    move-object v6, v7

    .line 159
    move-object v7, v8

    .line 160
    move-object v8, v10

    .line 161
    invoke-virtual/range {v0 .. v8}, LU6/p;->O0(LR6/Y;LR6/Y;Ljava/util/List;Ljava/util/List;Ljava/util/List;LI7/G;LR6/E;LR6/u;)LU6/p;

    .line 162
    .line 163
    .line 164
    return-object v9
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/J$b;->a()LU6/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
