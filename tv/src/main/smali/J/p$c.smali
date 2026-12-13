.class public final LJ/p$c;
.super Lkotlin/jvm/internal/r;
.source "StorageImpExManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ/p;->a(Landroid/net/Uri;)Lf0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lf0/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lf0/a;",
        "a",
        "()Lf0/a;"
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

.field public final synthetic i:LJ/p;


# direct methods
.method public constructor <init>(Landroid/net/Uri;LJ/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ/p$c;->e:Landroid/net/Uri;

    .line 2
    .line 3
    iput-object p2, p0, LJ/p$c;->i:LJ/p;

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
.method public final a()Lf0/a;
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    new-instance v2, Lf0/a$b;

    .line 4
    .line 5
    const-string v0, "Exception is caught"

    .line 6
    .line 7
    invoke-direct {v2, v0}, Lf0/a$b;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, LJ/p;->p()LF2/n;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    iget-object v0, v1, LJ/p$c;->e:Landroid/net/Uri;

    .line 15
    .line 16
    iget-object v4, v1, LJ/p$c;->i:LJ/p;

    .line 17
    .line 18
    :try_start_0
    invoke-static {}, LJ/p;->p()LF2/n;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    const-string v6, "Request \'collect the data to export\' received"

    .line 23
    .line 24
    invoke-interface {v5, v6}, LF2/n;->info(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    sget-object v0, Lf0/a$d;->b:Lf0/a$d;

    .line 30
    .line 31
    move-object v2, v0

    .line 32
    goto/16 :goto_3

    .line 33
    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto/16 :goto_2

    .line 36
    .line 37
    :cond_0
    invoke-static {v4}, LJ/p;->j(LJ/p;)LJ/e;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-interface {v5, v0}, LJ/e;->a(Landroid/net/Uri;)LJ/e$a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, LJ/e$a;->b()LM/d;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    if-eqz v5, :cond_3

    .line 50
    .line 51
    sget-object v6, LM/d;->Zip:LM/d;

    .line 52
    .line 53
    if-ne v5, v6, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    const/4 v5, 0x0

    .line 57
    :goto_0
    if-nez v5, :cond_2

    .line 58
    .line 59
    goto/16 :goto_1

    .line 60
    .line 61
    :cond_2
    invoke-static {v4}, LJ/p;->r(LJ/p;)LJ/j;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-interface {v0}, LJ/j;->a()LJ/i;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {v4}, LJ/p;->g(LJ/p;)LK/c;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-static {v4}, LJ/p;->x(LJ/p;)LU0/a;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    invoke-static {v4}, LJ/p;->t(LJ/p;)LE0/a;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    invoke-static {v4}, LJ/p;->c(LJ/p;)Lk/b;

    .line 82
    .line 83
    .line 84
    move-result-object v8

    .line 85
    invoke-static {v4}, LJ/p;->e(LJ/p;)Lq/b;

    .line 86
    .line 87
    .line 88
    move-result-object v9

    .line 89
    invoke-static {v4}, LJ/p;->m(LJ/p;)LF/x;

    .line 90
    .line 91
    .line 92
    move-result-object v10

    .line 93
    invoke-static {v4}, LJ/p;->n(LJ/p;)LH/g;

    .line 94
    .line 95
    .line 96
    move-result-object v11

    .line 97
    invoke-static {v4}, LJ/p;->o(LJ/p;)Li0/c;

    .line 98
    .line 99
    .line 100
    move-result-object v12

    .line 101
    invoke-static {v4}, LJ/p;->q(LJ/p;)Lk0/a;

    .line 102
    .line 103
    .line 104
    move-result-object v13

    .line 105
    invoke-static {v4}, LJ/p;->s(LJ/p;)LC0/d;

    .line 106
    .line 107
    .line 108
    move-result-object v14

    .line 109
    invoke-static {v4}, LJ/p;->v(LJ/p;)LS0/a;

    .line 110
    .line 111
    .line 112
    move-result-object v15

    .line 113
    invoke-static {v4}, LJ/p;->w(LJ/p;)LT0/a;

    .line 114
    .line 115
    .line 116
    move-result-object v16

    .line 117
    invoke-static {v4}, LJ/p;->i(LJ/p;)LA/f;

    .line 118
    .line 119
    .line 120
    move-result-object v17

    .line 121
    invoke-static {v4}, LJ/p;->l(LJ/p;)Lcom/adguard/android/management/filtering/a;

    .line 122
    .line 123
    .line 124
    move-result-object v18

    .line 125
    invoke-static {v4}, LJ/p;->f(LJ/p;)Lw/b;

    .line 126
    .line 127
    .line 128
    move-result-object v19

    .line 129
    invoke-static {v4}, LJ/p;->y(LJ/p;)Ld1/c;

    .line 130
    .line 131
    .line 132
    move-result-object v20

    .line 133
    invoke-static {v4}, LJ/p;->z(LJ/p;)Lf1/a;

    .line 134
    .line 135
    .line 136
    move-result-object v21

    .line 137
    invoke-static {v4}, LJ/p;->u(LJ/p;)LI0/a;

    .line 138
    .line 139
    .line 140
    move-result-object v22

    .line 141
    invoke-static {v4}, LJ/p;->k(LJ/p;)LS/c;

    .line 142
    .line 143
    .line 144
    move-result-object v23

    .line 145
    invoke-interface/range {v5 .. v23}, LK/c;->a(Lc0/b;LY/b;LN/b;LO/a;LT/b;LU/b;LV/b;LW/b;LX/b;La0/b;Lb0/b;LQ/d;LR/d;LP/d;Ld0/b;Le0/b;LZ/a;LS/c;)LJ/c;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    invoke-static {v4}, LJ/p;->d(LJ/p;)LK/a;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    invoke-interface {v4, v5}, LK/a;->b(LJ/c;)Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    new-instance v6, LJ/p$c$a;

    .line 158
    .line 159
    invoke-direct {v6}, LJ/p$c$a;-><init>()V

    .line 160
    .line 161
    .line 162
    invoke-static {v4, v6}, Ln6/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    new-instance v6, Lf0/a$a;

    .line 167
    .line 168
    new-instance v7, Lf0/c;

    .line 169
    .line 170
    invoke-static {v4}, Ln6/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    invoke-direct {v7, v0, v5, v4}, Lf0/c;-><init>(LJ/i;LJ/c;Ljava/util/List;)V

    .line 175
    .line 176
    .line 177
    invoke-direct {v6, v7}, Lf0/a$a;-><init>(Lf0/c;)V

    .line 178
    .line 179
    .line 180
    move-object v2, v6

    .line 181
    goto :goto_3

    .line 182
    :cond_3
    :goto_1
    new-instance v4, Lf0/a$c;

    .line 183
    .line 184
    invoke-virtual {v0}, LJ/e$a;->a()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-direct {v4, v0}, Lf0/a$c;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 189
    .line 190
    .line 191
    move-object v2, v4

    .line 192
    goto :goto_3

    .line 193
    :goto_2
    const-string v4, "Unknown error occurred while collecting the data to import"

    .line 194
    .line 195
    invoke-interface {v3, v4, v0}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 196
    .line 197
    .line 198
    :goto_3
    return-object v2
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ/p$c;->a()Lf0/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
