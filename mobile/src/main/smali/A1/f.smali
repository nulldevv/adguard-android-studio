.class public final LA1/f;
.super Ljava/lang/Object;
.source "StatisticsStorageImpl.kt"

# interfaces
.implements LA1/e;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001d\u0010\u000c\u001a\u00020\u00062\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "LA1/f;",
        "LA1/e;",
        "Lh4/a;",
        "dbAdapter",
        "<init>",
        "(Lh4/a;)V",
        "Le7/E;",
        "L1",
        "()V",
        "",
        "LB1/h;",
        "list",
        "a",
        "(Ljava/util/Collection;)V",
        "Lh4/a;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lh4/a;


# direct methods
.method public constructor <init>(Lh4/a;)V
    .locals 1

    .line 1
    const-string v0, "dbAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LA1/f;->a:Lh4/a;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public L1()V
    .locals 3

    .line 1
    iget-object v0, p0, LA1/f;->a:Lh4/a;

    .line 2
    .line 3
    sget-object v1, LC1/c;->c:LC1/c;

    .line 4
    .line 5
    const-string v2, "DELETE FROM statistics"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lh4/a;->u0(Lh4/d;Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public a(Ljava/util/Collection;)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "LB1/h;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "list"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    move-object/from16 v1, p0

    .line 16
    .line 17
    iget-object v2, v1, LA1/f;->a:Lh4/a;

    .line 18
    .line 19
    sget-object v3, LC1/c;->c:LC1/c;

    .line 20
    .line 21
    new-instance v4, Ljava/util/ArrayList;

    .line 22
    .line 23
    const/16 v5, 0xa

    .line 24
    .line 25
    invoke-static {v0, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 30
    .line 31
    .line 32
    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    check-cast v5, LB1/h;

    .line 47
    .line 48
    new-instance v6, Li4/d$e;

    .line 49
    .line 50
    invoke-virtual {v5}, LB1/h;->i()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    invoke-direct {v6, v7}, Li4/d$e;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const-string v7, "package_name"

    .line 58
    .line 59
    invoke-static {v7, v6}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    new-instance v6, Li4/d$b;

    .line 64
    .line 65
    invoke-virtual {v5}, LB1/h;->h()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    invoke-virtual {v7}, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->getCode()I

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    invoke-direct {v6, v7}, Li4/d$b;-><init>(I)V

    .line 74
    .line 75
    .line 76
    const-string v7, "network_type"

    .line 77
    .line 78
    invoke-static {v7, v6}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 79
    .line 80
    .line 81
    move-result-object v9

    .line 82
    new-instance v6, Li4/d$c;

    .line 83
    .line 84
    invoke-virtual {v5}, LB1/h;->g()J

    .line 85
    .line 86
    .line 87
    move-result-wide v10

    .line 88
    invoke-direct {v6, v10, v11}, Li4/d$c;-><init>(J)V

    .line 89
    .line 90
    .line 91
    const-string v7, "bytes_sent"

    .line 92
    .line 93
    invoke-static {v7, v6}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 94
    .line 95
    .line 96
    move-result-object v10

    .line 97
    new-instance v6, Li4/d$c;

    .line 98
    .line 99
    invoke-virtual {v5}, LB1/h;->e()J

    .line 100
    .line 101
    .line 102
    move-result-wide v11

    .line 103
    invoke-direct {v6, v11, v12}, Li4/d$c;-><init>(J)V

    .line 104
    .line 105
    .line 106
    const-string v7, "bytes_received"

    .line 107
    .line 108
    invoke-static {v7, v6}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 109
    .line 110
    .line 111
    move-result-object v11

    .line 112
    new-instance v6, Li4/d$c;

    .line 113
    .line 114
    invoke-virtual {v5}, LB1/h;->f()J

    .line 115
    .line 116
    .line 117
    move-result-wide v12

    .line 118
    invoke-direct {v6, v12, v13}, Li4/d$c;-><init>(J)V

    .line 119
    .line 120
    .line 121
    const-string v7, "bytes_saved"

    .line 122
    .line 123
    invoke-static {v7, v6}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 124
    .line 125
    .line 126
    move-result-object v12

    .line 127
    new-instance v6, Li4/d$c;

    .line 128
    .line 129
    invoke-virtual {v5}, LB1/h;->b()J

    .line 130
    .line 131
    .line 132
    move-result-wide v13

    .line 133
    invoke-direct {v6, v13, v14}, Li4/d$c;-><init>(J)V

    .line 134
    .line 135
    .line 136
    const-string v7, "blocked_ads"

    .line 137
    .line 138
    invoke-static {v7, v6}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 139
    .line 140
    .line 141
    move-result-object v13

    .line 142
    new-instance v6, Li4/d$c;

    .line 143
    .line 144
    invoke-virtual {v5}, LB1/h;->c()J

    .line 145
    .line 146
    .line 147
    move-result-wide v14

    .line 148
    invoke-direct {v6, v14, v15}, Li4/d$c;-><init>(J)V

    .line 149
    .line 150
    .line 151
    const-string v7, "blocked_threats"

    .line 152
    .line 153
    invoke-static {v7, v6}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 154
    .line 155
    .line 156
    move-result-object v14

    .line 157
    new-instance v6, Li4/d$c;

    .line 158
    .line 159
    move-object/from16 p1, v0

    .line 160
    .line 161
    invoke-virtual {v5}, LB1/h;->d()J

    .line 162
    .line 163
    .line 164
    move-result-wide v0

    .line 165
    invoke-direct {v6, v0, v1}, Li4/d$c;-><init>(J)V

    .line 166
    .line 167
    .line 168
    const-string v0, "blocked_trackers"

    .line 169
    .line 170
    invoke-static {v0, v6}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 171
    .line 172
    .line 173
    move-result-object v15

    .line 174
    new-instance v0, Li4/d$c;

    .line 175
    .line 176
    invoke-virtual {v5}, LB1/h;->k()J

    .line 177
    .line 178
    .line 179
    move-result-wide v6

    .line 180
    invoke-direct {v0, v6, v7}, Li4/d$c;-><init>(J)V

    .line 181
    .line 182
    .line 183
    const-string/jumbo v1, "total_requests"

    .line 184
    .line 185
    .line 186
    invoke-static {v1, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 187
    .line 188
    .line 189
    move-result-object v16

    .line 190
    new-instance v0, Li4/d$c;

    .line 191
    .line 192
    invoke-virtual {v5}, LB1/h;->a()J

    .line 193
    .line 194
    .line 195
    move-result-wide v6

    .line 196
    invoke-direct {v0, v6, v7}, Li4/d$c;-><init>(J)V

    .line 197
    .line 198
    .line 199
    const-string v1, "average_time"

    .line 200
    .line 201
    invoke-static {v1, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 202
    .line 203
    .line 204
    move-result-object v17

    .line 205
    new-instance v0, Li4/d$e;

    .line 206
    .line 207
    invoke-virtual {v5}, LB1/h;->j()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    if-nez v1, :cond_1

    .line 212
    .line 213
    const-string v1, ""

    .line 214
    .line 215
    :cond_1
    invoke-direct {v0, v1}, Li4/d$e;-><init>(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    const-string v1, "server_address"

    .line 219
    .line 220
    invoke-static {v1, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 221
    .line 222
    .line 223
    move-result-object v18

    .line 224
    filled-new-array/range {v8 .. v18}, [Le7/n;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-static {v0}, Lf7/L;->k([Le7/n;)Ljava/util/Map;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    invoke-interface {v4, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-object/from16 v1, p0

    .line 236
    .line 237
    move-object/from16 v0, p1

    .line 238
    .line 239
    goto/16 :goto_0

    .line 240
    .line 241
    :cond_2
    invoke-static {v4}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    new-instance v1, Lk4/a;

    .line 246
    .line 247
    invoke-direct {v1, v3, v0}, Lk4/a;-><init>(Lh4/d;Ljava/util/List;)V

    .line 248
    .line 249
    .line 250
    invoke-interface {v2, v1}, Lh4/a;->N0(Lk4/a;)Z

    .line 251
    .line 252
    .line 253
    return-void
.end method
