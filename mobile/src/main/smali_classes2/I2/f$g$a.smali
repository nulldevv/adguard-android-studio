.class public final LI2/f$g$a;
.super Lkotlin/jvm/internal/r;
.source "AddFilterRuleViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/f$g;->invoke()V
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

.field public final synthetic i:LI2/f;

.field public final synthetic j:LT2/i;

.field public final synthetic k:Z


# direct methods
.method public constructor <init>(LT2/c;LI2/f;LT2/i;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/f$g$a;->e:LT2/c;

    .line 2
    .line 3
    iput-object p2, p0, LI2/f$g$a;->i:LI2/f;

    .line 4
    .line 5
    iput-object p3, p0, LI2/f$g$a;->j:LT2/i;

    .line 6
    .line 7
    iput-boolean p4, p0, LI2/f$g$a;->k:Z

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LI2/f$a;)LI2/f$a;
    .locals 10

    .line 1
    const-string v1, "config"

    .line 2
    .line 3
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LI2/f$a;->c()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-object v2, p0, LI2/f$g$a;->j:LT2/i;

    .line 11
    .line 12
    iget-boolean v3, p0, LI2/f$g$a;->k:Z

    .line 13
    .line 14
    new-instance v4, Ljava/util/ArrayList;

    .line 15
    .line 16
    const/16 v5, 0xa

    .line 17
    .line 18
    invoke-static {v1, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 19
    .line 20
    .line 21
    move-result v6

    .line 22
    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-eqz v6, :cond_1

    .line 34
    .line 35
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    check-cast v6, LT2/i;

    .line 40
    .line 41
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    move-result-object v8

    .line 49
    invoke-static {v7, v8}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    if-eqz v7, :cond_0

    .line 54
    .line 55
    invoke-virtual {v6, v3}, LT2/i;->b(Z)V

    .line 56
    .line 57
    .line 58
    :cond_0
    invoke-interface {v4, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-static {v4}, Lf7/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-virtual {p1}, LI2/f$a;->h()LT2/j;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    if-nez v1, :cond_2

    .line 71
    .line 72
    iget-object v1, p0, LI2/f$g$a;->e:LT2/c;

    .line 73
    .line 74
    invoke-interface {v1}, LT2/c;->getTemplates()Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-static {v1}, Lf7/q;->n0(Ljava/util/List;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    check-cast v1, LT2/j;

    .line 83
    .line 84
    if-nez v1, :cond_2

    .line 85
    .line 86
    return-object p1

    .line 87
    :cond_2
    iget-object v2, p0, LI2/f$g$a;->e:LT2/c;

    .line 88
    .line 89
    invoke-interface {v2}, LT2/c;->U()Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-static {v4, v2}, Lf7/V;->l(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-interface {v1, v2}, LT2/j;->b(Ljava/util/Collection;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    iget-object v2, p0, LI2/f$g$a;->i:LI2/f;

    .line 102
    .line 103
    invoke-static {v2, v1}, LI2/f;->n(LI2/f;Ljava/lang/String;)LI2/f$b;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    iget-object v2, p0, LI2/f$g$a;->i:LI2/f;

    .line 108
    .line 109
    invoke-static {v2, v1}, LI2/f;->u(LI2/f;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1}, LI2/f$a;->e()Ljava/util/List;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    iget-object v2, p0, LI2/f$g$a;->j:LT2/i;

    .line 117
    .line 118
    iget-boolean v3, p0, LI2/f$g$a;->k:Z

    .line 119
    .line 120
    new-instance v6, Ljava/util/ArrayList;

    .line 121
    .line 122
    invoke-static {v1, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 123
    .line 124
    .line 125
    move-result v5

    .line 126
    invoke-direct {v6, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 127
    .line 128
    .line 129
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    if-eqz v5, :cond_4

    .line 138
    .line 139
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v5

    .line 143
    check-cast v5, LI2/f$c;

    .line 144
    .line 145
    invoke-virtual {v5}, LI2/f$c;->d()LT2/i;

    .line 146
    .line 147
    .line 148
    move-result-object v8

    .line 149
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    .line 151
    .line 152
    move-result-object v8

    .line 153
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    .line 156
    move-result-object v9

    .line 157
    invoke-static {v8, v9}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v8

    .line 161
    if-eqz v8, :cond_3

    .line 162
    .line 163
    const/4 v8, 0x1

    .line 164
    const/4 v9, 0x0

    .line 165
    invoke-static {v5, v9, v3, v8, v9}, LI2/f$c;->b(LI2/f$c;LT2/i;ZILjava/lang/Object;)LI2/f$c;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    :cond_3
    invoke-interface {v6, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_4
    const/16 v8, 0x17

    .line 174
    .line 175
    const/4 v9, 0x0

    .line 176
    const/4 v1, 0x0

    .line 177
    const/4 v2, 0x0

    .line 178
    const/4 v3, 0x0

    .line 179
    const/4 v5, 0x0

    .line 180
    move-object v0, p1

    .line 181
    invoke-static/range {v0 .. v9}, LI2/f$a;->b(LI2/f$a;LT2/k;LC5/a;LT2/j;Ljava/util/Set;Ljava/util/List;Ljava/util/List;LI2/f$b;ILjava/lang/Object;)LI2/f$a;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/f$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI2/f$g$a;->a(LI2/f$a;)LI2/f$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
