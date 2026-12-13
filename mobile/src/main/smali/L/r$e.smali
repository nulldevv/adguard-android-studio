.class public final LL/r$e;
.super Lkotlin/jvm/internal/r;
.source "StorageImpExManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL/r;->d(Landroid/net/Uri;)Lj0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lj0/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lj0/b;",
        "a",
        "()Lj0/b;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/net/Uri;

.field public final synthetic i:LL/r;


# direct methods
.method public constructor <init>(Landroid/net/Uri;LL/r;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL/r$e;->e:Landroid/net/Uri;

    .line 2
    .line 3
    iput-object p2, p0, LL/r$e;->i:LL/r;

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
.method public final a()Lj0/b;
    .locals 8

    .line 1
    new-instance v0, Lj0/b$c;

    .line 2
    .line 3
    const-string v1, "Exception is caught"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lj0/b$c;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, LL/r;->x()LC3/n;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-object v2, p0, LL/r$e;->e:Landroid/net/Uri;

    .line 13
    .line 14
    iget-object v3, p0, LL/r$e;->i:LL/r;

    .line 15
    .line 16
    :try_start_0
    invoke-static {}, LL/r;->x()LC3/n;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    const-string v5, "Request \'collect the data to import\' received"

    .line 21
    .line 22
    invoke-interface {v4, v5}, LC3/n;->info(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    sget-object v0, Lj0/b$f;->b:Lj0/b$f;

    .line 28
    .line 29
    goto/16 :goto_2

    .line 30
    .line 31
    :catchall_0
    move-exception v2

    .line 32
    goto/16 :goto_1

    .line 33
    .line 34
    :cond_0
    invoke-static {v3}, LL/r;->o(LL/r;)LL/f;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-interface {v4, v2}, LL/f;->a(Landroid/net/Uri;)LL/f$a;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v4}, LL/f$a;->b()LQ/d;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    if-nez v5, :cond_1

    .line 47
    .line 48
    new-instance v2, Lj0/b$d;

    .line 49
    .line 50
    invoke-virtual {v4}, LL/f$a;->a()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-direct {v2, v3}, Lj0/b$d;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    move-object v0, v2

    .line 58
    goto/16 :goto_2

    .line 59
    .line 60
    :cond_1
    invoke-static {v3}, LL/r;->H(LL/r;)LM/g;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-static {v3}, LL/r;->I(LL/r;)Lq4/a;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    invoke-static {v3}, LL/r;->v(LL/r;)LL/o;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    invoke-interface {v7}, LL/o;->b()Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    invoke-interface {v4, v6, v2, v5, v7}, LM/g;->a(Ll4/c;Landroid/net/Uri;LQ/d;Ljava/util/List;)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    if-eqz v4, :cond_8

    .line 81
    .line 82
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    invoke-static {v3}, LL/r;->v(LL/r;)LL/o;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-interface {v5, v4}, LL/o;->a(I)Lk0/b;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    if-nez v5, :cond_2

    .line 95
    .line 96
    new-instance v2, Lj0/b$e;

    .line 97
    .line 98
    invoke-direct {v2, v4}, Lj0/b$e;-><init>(I)V

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_2
    invoke-interface {v5, v2}, Lk0/b;->a(Landroid/net/Uri;)LL/j;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    if-nez v2, :cond_3

    .line 107
    .line 108
    new-instance v2, Lj0/b$c;

    .line 109
    .line 110
    const-string v3, "The Cross-Dimensional ImpEx space is not loaded"

    .line 111
    .line 112
    invoke-direct {v2, v3}, Lj0/b$c;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_3
    invoke-static {v3}, LL/r;->z(LL/r;)LL/h;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    invoke-interface {v5, v2}, LL/h;->a(LL/j;)Ln4/h;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    invoke-interface {v5}, Ln4/h;->a()Ln4/k$a;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    instance-of v6, v5, Ln4/k$a$e;

    .line 129
    .line 130
    if-eqz v6, :cond_4

    .line 131
    .line 132
    new-instance v2, Lj0/b$e;

    .line 133
    .line 134
    invoke-direct {v2, v4}, Lj0/b$e;-><init>(I)V

    .line 135
    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_4
    instance-of v4, v5, Ln4/k$a$b;

    .line 139
    .line 140
    if-eqz v4, :cond_5

    .line 141
    .line 142
    new-instance v2, Lj0/b$c;

    .line 143
    .line 144
    const-string v3, "There is no Timeline in the Migration manager"

    .line 145
    .line 146
    invoke-direct {v2, v3}, Lj0/b$c;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_5
    instance-of v4, v5, Ln4/k$a$d;

    .line 151
    .line 152
    if-nez v4, :cond_7

    .line 153
    .line 154
    instance-of v4, v5, Ln4/k$a$a;

    .line 155
    .line 156
    if-eqz v4, :cond_6

    .line 157
    .line 158
    new-instance v2, Lj0/b$c;

    .line 159
    .line 160
    const-string v3, "The migration is failed"

    .line 161
    .line 162
    invoke-direct {v2, v3}, Lj0/b$c;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_6
    instance-of v4, v5, Ln4/k$a$c;

    .line 167
    .line 168
    :cond_7
    invoke-static {v3}, LL/r;->u(LL/r;)LM/e;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    invoke-interface {v4, v2}, LM/e;->a(LL/j;)LL/d;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    invoke-static {v3}, LL/r;->i(LL/r;)LM/a;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    invoke-interface {v3, v4}, LM/a;->b(LL/d;)Ljava/util/List;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    new-instance v5, LL/r$e$a;

    .line 185
    .line 186
    invoke-direct {v5}, LL/r$e$a;-><init>()V

    .line 187
    .line 188
    .line 189
    invoke-static {v3, v5}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    new-instance v5, Lj0/b$b;

    .line 194
    .line 195
    new-instance v6, Lj0/e;

    .line 196
    .line 197
    invoke-static {v3}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    invoke-direct {v6, v2, v4, v3}, Lj0/e;-><init>(LL/j;LL/d;Ljava/util/List;)V

    .line 202
    .line 203
    .line 204
    invoke-direct {v5, v6}, Lj0/b$b;-><init>(Lj0/e;)V

    .line 205
    .line 206
    .line 207
    move-object v0, v5

    .line 208
    goto :goto_2

    .line 209
    :cond_8
    sget-object v0, Lj0/b$a;->b:Lj0/b$a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 210
    .line 211
    goto :goto_2

    .line 212
    :goto_1
    const-string v3, "Unknown error occurred while collecting the data to import"

    .line 213
    .line 214
    invoke-interface {v1, v3, v2}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 215
    .line 216
    .line 217
    :goto_2
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LL/r$e;->a()Lj0/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
