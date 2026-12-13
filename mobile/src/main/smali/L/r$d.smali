.class public final LL/r$d;
.super Lkotlin/jvm/internal/r;
.source "StorageImpExManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL/r;->c(Landroid/net/Uri;)Lj0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lj0/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lj0/a;",
        "a",
        "()Lj0/a;"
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
    iput-object p1, p0, LL/r$d;->e:Landroid/net/Uri;

    .line 2
    .line 3
    iput-object p2, p0, LL/r$d;->i:LL/r;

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
.method public final a()Lj0/a;
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    new-instance v2, Lj0/a$b;

    .line 4
    .line 5
    const-string v0, "Exception is caught"

    .line 6
    .line 7
    invoke-direct {v2, v0}, Lj0/a$b;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, LL/r;->x()LC3/n;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    iget-object v0, v1, LL/r$d;->e:Landroid/net/Uri;

    .line 15
    .line 16
    iget-object v4, v1, LL/r$d;->i:LL/r;

    .line 17
    .line 18
    :try_start_0
    invoke-static {}, LL/r;->x()LC3/n;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    const-string v6, "Request \'collect the data to export\' received"

    .line 23
    .line 24
    invoke-interface {v5, v6}, LC3/n;->info(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    sget-object v0, Lj0/a$d;->b:Lj0/a$d;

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
    invoke-static {v4}, LL/r;->o(LL/r;)LL/f;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-interface {v5, v0}, LL/f;->a(Landroid/net/Uri;)LL/f$a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, LL/f$a;->b()LQ/d;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    if-eqz v5, :cond_3

    .line 50
    .line 51
    sget-object v6, LQ/d;->Zip:LQ/d;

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
    invoke-static {v4}, LL/r;->A(LL/r;)LL/k;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-interface {v0}, LL/k;->a()LL/j;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {v4}, LL/r;->l(LL/r;)LM/c;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-static {v4}, LL/r;->G(LL/r;)La1/a;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    invoke-static {v4}, LL/r;->C(LL/r;)LK0/a;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    invoke-static {v4}, LL/r;->h(LL/r;)Lm/b;

    .line 82
    .line 83
    .line 84
    move-result-object v8

    .line 85
    invoke-static {v4}, LL/r;->j(LL/r;)Ls/b;

    .line 86
    .line 87
    .line 88
    move-result-object v9

    .line 89
    invoke-static {v4}, LL/r;->s(LL/r;)LH/x;

    .line 90
    .line 91
    .line 92
    move-result-object v10

    .line 93
    invoke-static {v4}, LL/r;->t(LL/r;)LJ/i;

    .line 94
    .line 95
    .line 96
    move-result-object v11

    .line 97
    invoke-static {v4}, LL/r;->w(LL/r;)Ln0/b;

    .line 98
    .line 99
    .line 100
    move-result-object v12

    .line 101
    invoke-static {v4}, LL/r;->y(LL/r;)Lp0/a;

    .line 102
    .line 103
    .line 104
    move-result-object v13

    .line 105
    invoke-static {v4}, LL/r;->B(LL/r;)LI0/d;

    .line 106
    .line 107
    .line 108
    move-result-object v14

    .line 109
    invoke-static {v4}, LL/r;->E(LL/r;)LY0/c;

    .line 110
    .line 111
    .line 112
    move-result-object v15

    .line 113
    invoke-static {v4}, LL/r;->F(LL/r;)LZ0/a;

    .line 114
    .line 115
    .line 116
    move-result-object v16

    .line 117
    invoke-static {v4}, LL/r;->n(LL/r;)LC/d;

    .line 118
    .line 119
    .line 120
    move-result-object v17

    .line 121
    invoke-static {v4}, LL/r;->r(LL/r;)Lcom/adguard/android/management/filtering/a;

    .line 122
    .line 123
    .line 124
    move-result-object v18

    .line 125
    invoke-static {v4}, LL/r;->k(LL/r;)Ly/c;

    .line 126
    .line 127
    .line 128
    move-result-object v19

    .line 129
    invoke-static {v4}, LL/r;->J(LL/r;)Lj1/c;

    .line 130
    .line 131
    .line 132
    move-result-object v20

    .line 133
    invoke-static {v4}, LL/r;->K(LL/r;)Ll1/a;

    .line 134
    .line 135
    .line 136
    move-result-object v21

    .line 137
    invoke-static {v4}, LL/r;->D(LL/r;)LO0/a;

    .line 138
    .line 139
    .line 140
    move-result-object v22

    .line 141
    invoke-static {v4}, LL/r;->q(LL/r;)LW/c;

    .line 142
    .line 143
    .line 144
    move-result-object v23

    .line 145
    invoke-interface/range {v5 .. v23}, LM/c;->b(Lg0/c;Lc0/c;LR/c;LS/b;LX/c;LY/c;LZ/c;La0/c;Lb0/c;Le0/c;Lf0/c;LU/e;LV/e;LT/e;Lh0/c;Li0/c;Ld0/b;LW/c;)LL/d;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    invoke-static {v4}, LL/r;->i(LL/r;)LM/a;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    invoke-interface {v4, v5}, LM/a;->b(LL/d;)Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    new-instance v6, LL/r$d$a;

    .line 158
    .line 159
    invoke-direct {v6}, LL/r$d$a;-><init>()V

    .line 160
    .line 161
    .line 162
    invoke-static {v4, v6}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    new-instance v6, Lj0/a$a;

    .line 167
    .line 168
    new-instance v7, Lj0/d;

    .line 169
    .line 170
    invoke-static {v4}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    invoke-direct {v7, v0, v5, v4}, Lj0/d;-><init>(LL/j;LL/d;Ljava/util/List;)V

    .line 175
    .line 176
    .line 177
    invoke-direct {v6, v7}, Lj0/a$a;-><init>(Lj0/d;)V

    .line 178
    .line 179
    .line 180
    move-object v2, v6

    .line 181
    goto :goto_3

    .line 182
    :cond_3
    :goto_1
    new-instance v4, Lj0/a$c;

    .line 183
    .line 184
    invoke-virtual {v0}, LL/f$a;->a()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-direct {v4, v0}, Lj0/a$c;-><init>(Ljava/lang/String;)V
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
    invoke-interface {v3, v4, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 196
    .line 197
    .line 198
    :goto_3
    return-object v2
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LL/r$d;->a()Lj0/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
