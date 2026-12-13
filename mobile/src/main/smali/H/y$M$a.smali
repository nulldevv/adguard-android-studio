.class public final LH/y$M$a;
.super Lkotlin/jvm/internal/r;
.source "FirewallManagerImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH/y$M;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "LJ4/a;",
        "Landroid/content/Context;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LJ4/a;",
        "Landroid/content/Context;",
        "context",
        "Le7/E;",
        "a",
        "(LJ4/a;Landroid/content/Context;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LH/y;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:LH/w;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:I


# direct methods
.method public constructor <init>(LH/y;Ljava/lang/String;LH/w;Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LH/y$M$a;->e:LH/y;

    .line 2
    .line 3
    iput-object p2, p0, LH/y$M$a;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LH/y$M$a;->j:LH/w;

    .line 6
    .line 7
    iput-object p4, p0, LH/y$M$a;->k:Ljava/lang/String;

    .line 8
    .line 9
    iput p5, p0, LH/y$M$a;->l:I

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LJ4/a;Landroid/content/Context;)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const-string v3, "$this$null"

    .line 8
    .line 9
    invoke-static {v0, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v3, "context"

    .line 13
    .line 14
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v3, v1, LH/y$M$a;->e:LH/y;

    .line 18
    .line 19
    invoke-static {v3}, LH/y;->fa(LH/y;)Ljava/util/HashMap;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    iget-object v4, v1, LH/y$M$a;->i:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v5, v1, LH/y$M$a;->e:LH/y;

    .line 26
    .line 27
    iget-object v6, v1, LH/y$M$a;->j:LH/w;

    .line 28
    .line 29
    iget-object v7, v1, LH/y$M$a;->k:Ljava/lang/String;

    .line 30
    .line 31
    iget v8, v1, LH/y$M$a;->l:I

    .line 32
    .line 33
    monitor-enter v3

    .line 34
    :try_start_0
    invoke-virtual/range {p1 .. p1}, LJ4/a;->p()Li5/c;

    .line 35
    .line 36
    .line 37
    move-result-object v9

    .line 38
    sget v10, Le/l;->Z9:I

    .line 39
    .line 40
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v11

    .line 44
    invoke-virtual {v2, v10, v11}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v10

    .line 48
    const-string v11, "getString(...)"

    .line 49
    .line 50
    invoke-static {v10, v11}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v9, v10}, Li5/c;->h(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    new-instance v9, Landroidx/core/app/NotificationCompat$BigTextStyle;

    .line 57
    .line 58
    invoke-direct {v9}, Landroidx/core/app/NotificationCompat$BigTextStyle;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-static {v5, v6, v2, v4}, LH/y;->Gb(LH/y;LH/w;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v10

    .line 65
    invoke-virtual {v9, v10}, Landroidx/core/app/NotificationCompat$BigTextStyle;->bigText(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$BigTextStyle;

    .line 66
    .line 67
    .line 68
    move-result-object v9

    .line 69
    invoke-virtual {v0, v9}, LJ4/a;->x(Landroidx/core/app/NotificationCompat$Style;)V

    .line 70
    .line 71
    .line 72
    invoke-static {v5}, LH/y;->fa(LH/y;)Ljava/util/HashMap;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    invoke-virtual {v9}, Ljava/util/HashMap;->size()I

    .line 77
    .line 78
    .line 79
    move-result v9

    .line 80
    const/4 v10, 0x1

    .line 81
    if-le v9, v10, :cond_1

    .line 82
    .line 83
    sget-object v9, Lk3/a;->a:Lk3/a;

    .line 84
    .line 85
    invoke-virtual {v9}, Lk3/a;->h()Z

    .line 86
    .line 87
    .line 88
    move-result v9

    .line 89
    if-eqz v9, :cond_1

    .line 90
    .line 91
    invoke-static {v5}, LH/y;->N6(LH/y;)Lx5/n;

    .line 92
    .line 93
    .line 94
    move-result-object v9

    .line 95
    invoke-virtual {v9, v7}, Lx5/n;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v9

    .line 99
    check-cast v9, LE5/b;

    .line 100
    .line 101
    if-eqz v9, :cond_0

    .line 102
    .line 103
    invoke-virtual {v9}, LE5/b;->a()Landroid/graphics/drawable/Drawable;

    .line 104
    .line 105
    .line 106
    move-result-object v11

    .line 107
    if-eqz v11, :cond_0

    .line 108
    .line 109
    const/4 v15, 0x7

    .line 110
    const/16 v16, 0x0

    .line 111
    .line 112
    const/4 v12, 0x0

    .line 113
    const/4 v13, 0x0

    .line 114
    const/4 v14, 0x0

    .line 115
    invoke-static/range {v11 .. v16}, Landroidx/core/graphics/drawable/DrawableKt;->toBitmap$default(Landroid/graphics/drawable/Drawable;IILandroid/graphics/Bitmap$Config;ILjava/lang/Object;)Landroid/graphics/Bitmap;

    .line 116
    .line 117
    .line 118
    move-result-object v9

    .line 119
    goto :goto_0

    .line 120
    :catchall_0
    move-exception v0

    .line 121
    goto/16 :goto_3

    .line 122
    .line 123
    :cond_0
    const/4 v9, 0x0

    .line 124
    :goto_0
    invoke-virtual {v0, v9}, LJ4/a;->u(Landroid/graphics/Bitmap;)V

    .line 125
    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_1
    sget v9, Le/e;->B:I

    .line 129
    .line 130
    invoke-virtual {v0, v9}, LJ4/a;->w(I)V

    .line 131
    .line 132
    .line 133
    :goto_1
    sget-object v9, Lk3/a;->a:Lk3/a;

    .line 134
    .line 135
    invoke-virtual {v9}, Lk3/a;->h()Z

    .line 136
    .line 137
    .line 138
    move-result v9

    .line 139
    if-eqz v9, :cond_2

    .line 140
    .line 141
    invoke-virtual/range {p1 .. p1}, LJ4/a;->h()Li5/a;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    invoke-virtual {v9}, LC5/b;->d()V

    .line 146
    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_2
    invoke-virtual/range {p1 .. p1}, LJ4/a;->h()Li5/a;

    .line 150
    .line 151
    .line 152
    move-result-object v9

    .line 153
    invoke-virtual/range {p2 .. p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 154
    .line 155
    .line 156
    move-result-object v11

    .line 157
    const-string v12, "getApplicationContext(...)"

    .line 158
    .line 159
    invoke-static {v11, v12}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    sget v12, Le/b;->A:I

    .line 163
    .line 164
    invoke-static {v11, v12}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 165
    .line 166
    .line 167
    move-result v11

    .line 168
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 169
    .line 170
    .line 171
    move-result-object v11

    .line 172
    invoke-virtual {v9, v11}, LC5/b;->e(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :goto_2
    invoke-virtual {v0, v10}, LJ4/a;->t(Z)V

    .line 176
    .line 177
    .line 178
    invoke-static {v5}, LH/y;->C7(LH/y;)Ly2/j;

    .line 179
    .line 180
    .line 181
    move-result-object v9

    .line 182
    sget-object v10, Ly2/k;->FirewallQuickActions:Ly2/k;

    .line 183
    .line 184
    invoke-interface {v9, v2, v10}, Ly2/j;->b(Landroid/content/Context;Ly2/k;)Landroid/content/Intent;

    .line 185
    .line 186
    .line 187
    move-result-object v9

    .line 188
    if-eqz v9, :cond_3

    .line 189
    .line 190
    const-string v10, "Manage firewall settings"

    .line 191
    .line 192
    invoke-virtual {v9, v10}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 193
    .line 194
    .line 195
    move-result-object v10

    .line 196
    const-string v11, "global rule"

    .line 197
    .line 198
    invoke-static {v5, v6}, LH/y;->Ab(LH/y;LH/w;)Z

    .line 199
    .line 200
    .line 201
    move-result v5

    .line 202
    invoke-virtual {v10, v11, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 203
    .line 204
    .line 205
    move-result-object v5

    .line 206
    const-string v6, "package name"

    .line 207
    .line 208
    invoke-virtual {v5, v6, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 209
    .line 210
    .line 211
    move-result-object v5

    .line 212
    const-string v6, "firewall quick actions search query"

    .line 213
    .line 214
    invoke-virtual {v5, v6, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 215
    .line 216
    .line 217
    sget-object v4, LK4/c;->Activity:LK4/c;

    .line 218
    .line 219
    new-instance v5, LH/y$M$a$a;

    .line 220
    .line 221
    invoke-direct {v5, v9}, LH/y$M$a$a;-><init>(Landroid/content/Intent;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v0, v4, v5}, LJ4/a;->q(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 225
    .line 226
    .line 227
    :cond_3
    sget-object v4, LK4/c;->BroadcastReceiver:LK4/c;

    .line 228
    .line 229
    new-instance v5, LH/y$M$a$b;

    .line 230
    .line 231
    invoke-direct {v5, v8, v7, v2}, LH/y$M$a$b;-><init>(ILjava/lang/String;Landroid/content/Context;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0, v4, v5}, LJ4/a;->e(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 235
    .line 236
    .line 237
    new-instance v5, LH/y$M$a$c;

    .line 238
    .line 239
    invoke-direct {v5, v8, v7, v2}, LH/y$M$a$c;-><init>(ILjava/lang/String;Landroid/content/Context;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v0, v4, v5}, LJ4/a;->e(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 243
    .line 244
    .line 245
    sget-object v0, Le7/E;->a:Le7/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 246
    .line 247
    monitor-exit v3

    .line 248
    return-void

    .line 249
    :goto_3
    monitor-exit v3

    .line 250
    throw v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ4/a;

    .line 2
    .line 3
    check-cast p2, Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LH/y$M$a;->a(LJ4/a;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Le7/E;->a:Le7/E;

    .line 9
    .line 10
    return-object p1
.end method
