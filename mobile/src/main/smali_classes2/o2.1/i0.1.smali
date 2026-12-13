.class public final Lo2/i0;
.super Ljava/lang/Object;
.source "ProxySettingsCatalog.kt"

# interfaces
.implements Lo2/G0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0015\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R \u0010\u001e\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001b0\u001a0\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u001a\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010\u001dR\u001a\u0010$\u001a\u0008\u0012\u0004\u0012\u00020\"0\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010\u001d\u00a8\u0006%"
    }
    d2 = {
        "Lo2/i0;",
        "Lo2/G0;",
        "LI0/d;",
        "outboundProxyManager",
        "Ln0/b;",
        "integrationManager",
        "Lm3/N;",
        "threading",
        "<init>",
        "(LI0/d;Ln0/b;Lm3/N;)V",
        "",
        "Lo2/y0;",
        "a",
        "()Ljava/util/List;",
        "",
        "enabled",
        "LX4/a;",
        "g",
        "(Z)LX4/a;",
        "e",
        "LI0/d;",
        "i",
        "Ln0/b;",
        "j",
        "Lm3/N;",
        "",
        "Lkotlin/reflect/KClass;",
        "Ln0/b$a;",
        "k",
        "Ljava/util/Set;",
        "INTEGRATION_EVENTS",
        "Lo2/A0$d;",
        "l",
        "proxyDeps",
        "Lz1/p;",
        "m",
        "proxyStorageKeys",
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
.field public final e:LI0/d;

.field public final i:Ln0/b;

.field public final j:Lm3/N;

.field public final k:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lkotlin/reflect/KClass<",
            "Ln0/b$a;",
            ">;>;"
        }
    .end annotation
.end field

.field public final l:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lo2/A0$d;",
            ">;"
        }
    .end annotation
.end field

.field public final m:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lz1/p;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LI0/d;Ln0/b;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "outboundProxyManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "integrationManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "threading"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lo2/i0;->e:LI0/d;

    .line 20
    .line 21
    iput-object p2, p0, Lo2/i0;->i:Ln0/b;

    .line 22
    .line 23
    iput-object p3, p0, Lo2/i0;->j:Lm3/N;

    .line 24
    .line 25
    const-class p1, Ln0/b$a;

    .line 26
    .line 27
    invoke-static {p1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lo2/i0;->k:Ljava/util/Set;

    .line 36
    .line 37
    new-instance p1, Lo2/A0$d;

    .line 38
    .line 39
    sget-object p2, Lo2/K0;->ProxyEnabled:Lo2/K0;

    .line 40
    .line 41
    invoke-direct {p1, p2}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 42
    .line 43
    .line 44
    new-instance p2, Lo2/A0$d;

    .line 45
    .line 46
    sget-object p3, Lo2/K0;->NetworkProxy:Lo2/K0;

    .line 47
    .line 48
    invoke-direct {p2, p3}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 49
    .line 50
    .line 51
    filled-new-array {p1, p2}, [Lo2/A0$d;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-static {p1}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lo2/i0;->l:Ljava/util/Set;

    .line 60
    .line 61
    sget-object p1, Lz1/p;->OutboundProxyEnabled:Lz1/p;

    .line 62
    .line 63
    sget-object p2, Lz1/p;->IntegrationEnabled:Lz1/p;

    .line 64
    .line 65
    filled-new-array {p1, p2}, [Lz1/p;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-static {p1}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iput-object p1, p0, Lo2/i0;->m:Ljava/util/Set;

    .line 74
    .line 75
    return-void
.end method

.method public static final synthetic c(Lo2/i0;)Ln0/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/i0;->i:Ln0/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Lo2/i0;)LI0/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/i0;->e:LI0/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(Lo2/i0;)Lm3/N;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/i0;->j:Lm3/N;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(Lo2/i0;Z)LX4/a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lo2/i0;->g(Z)LX4/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 54
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo2/y0;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v2, Lo2/A0$d;

    .line 4
    .line 5
    sget-object v1, Lo2/K0;->ProxyEnabled:Lo2/K0;

    .line 6
    .line 7
    invoke-direct {v2, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 8
    .line 9
    .line 10
    sget-object v14, Lo2/u0;->a:Lo2/u0;

    .line 11
    .line 12
    invoke-virtual {v14}, Lo2/u0;->r()Lo2/v0;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    new-instance v4, Lo2/F0$g;

    .line 17
    .line 18
    sget v1, Le/l;->kr:I

    .line 19
    .line 20
    const/4 v15, 0x0

    .line 21
    const/4 v13, 0x2

    .line 22
    invoke-direct {v4, v1, v15, v13, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 23
    .line 24
    .line 25
    sget v1, Le/e;->l2:I

    .line 26
    .line 27
    sget v5, Le/e;->m2:I

    .line 28
    .line 29
    iget-object v6, v0, Lo2/i0;->k:Ljava/util/Set;

    .line 30
    .line 31
    new-instance v7, Lo2/A0$d;

    .line 32
    .line 33
    sget-object v8, Lo2/K0;->NetworkProxy:Lo2/K0;

    .line 34
    .line 35
    invoke-direct {v7, v8}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 36
    .line 37
    .line 38
    invoke-static {v7}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 39
    .line 40
    .line 41
    move-result-object v22

    .line 42
    iget-object v7, v0, Lo2/i0;->m:Ljava/util/Set;

    .line 43
    .line 44
    new-instance v10, Lo2/p0;

    .line 45
    .line 46
    new-instance v8, Lo2/i0$a;

    .line 47
    .line 48
    invoke-direct {v8, v0}, Lo2/i0$a;-><init>(Lo2/i0;)V

    .line 49
    .line 50
    .line 51
    const/16 v25, 0x1b

    .line 52
    .line 53
    const/16 v26, 0x0

    .line 54
    .line 55
    const/16 v17, 0x0

    .line 56
    .line 57
    const/16 v18, 0x0

    .line 58
    .line 59
    const/16 v20, 0x0

    .line 60
    .line 61
    const/16 v21, 0x0

    .line 62
    .line 63
    move-object/from16 v16, v10

    .line 64
    .line 65
    move-object/from16 v19, v8

    .line 66
    .line 67
    move-object/from16 v23, v7

    .line 68
    .line 69
    move-object/from16 v24, v6

    .line 70
    .line 71
    invoke-direct/range {v16 .. v26}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 72
    .line 73
    .line 74
    new-instance v6, Lo2/i0$b;

    .line 75
    .line 76
    invoke-direct {v6, v0}, Lo2/i0$b;-><init>(Lo2/i0;)V

    .line 77
    .line 78
    .line 79
    new-instance v7, Lo2/i0$c;

    .line 80
    .line 81
    invoke-direct {v7, v0}, Lo2/i0$c;-><init>(Lo2/i0;)V

    .line 82
    .line 83
    .line 84
    invoke-static {v6, v7}, Lo2/M0;->b(Lt7/a;Lkotlin/jvm/functions/Function1;)Lo2/t0$g;

    .line 85
    .line 86
    .line 87
    move-result-object v9

    .line 88
    new-instance v12, Lo2/y0;

    .line 89
    .line 90
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    const/16 v16, 0x18

    .line 99
    .line 100
    const/4 v5, 0x0

    .line 101
    const/4 v6, 0x0

    .line 102
    const/4 v11, 0x0

    .line 103
    move-object v1, v12

    .line 104
    move-object/from16 v27, v12

    .line 105
    .line 106
    move/from16 v12, v16

    .line 107
    .line 108
    move v0, v13

    .line 109
    move-object/from16 v13, v17

    .line 110
    .line 111
    invoke-direct/range {v1 .. v13}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 112
    .line 113
    .line 114
    new-instance v1, Lo2/A0$d;

    .line 115
    .line 116
    sget-object v2, Lo2/K0;->ProxyServer:Lo2/K0;

    .line 117
    .line 118
    invoke-direct {v1, v2}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v14}, Lo2/u0;->r()Lo2/v0;

    .line 122
    .line 123
    .line 124
    move-result-object v30

    .line 125
    new-instance v2, Lo2/F0$g;

    .line 126
    .line 127
    sget v3, Le/l;->ar:I

    .line 128
    .line 129
    invoke-direct {v2, v3, v15, v0, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 130
    .line 131
    .line 132
    new-instance v3, Lo2/F0$g;

    .line 133
    .line 134
    sget v4, Le/l;->Zq:I

    .line 135
    .line 136
    invoke-direct {v3, v4, v15, v0, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 137
    .line 138
    .line 139
    move-object/from16 v4, p0

    .line 140
    .line 141
    iget-object v5, v4, Lo2/i0;->k:Ljava/util/Set;

    .line 142
    .line 143
    iget-object v6, v4, Lo2/i0;->l:Ljava/util/Set;

    .line 144
    .line 145
    iget-object v7, v4, Lo2/i0;->m:Ljava/util/Set;

    .line 146
    .line 147
    sget-object v8, Lz1/p;->SelectedProxyId:Lz1/p;

    .line 148
    .line 149
    sget-object v9, Lz1/p;->Proxies:Lz1/p;

    .line 150
    .line 151
    filled-new-array {v8, v9}, [Lz1/p;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    invoke-static {v8}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 156
    .line 157
    .line 158
    move-result-object v8

    .line 159
    invoke-static {v7, v8}, Lf7/V;->l(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 160
    .line 161
    .line 162
    move-result-object v23

    .line 163
    new-instance v37, Lo2/p0;

    .line 164
    .line 165
    new-instance v7, Lo2/i0$d;

    .line 166
    .line 167
    invoke-direct {v7, v4}, Lo2/i0$d;-><init>(Lo2/i0;)V

    .line 168
    .line 169
    .line 170
    new-instance v8, Lo2/i0$e;

    .line 171
    .line 172
    invoke-direct {v8, v4}, Lo2/i0$e;-><init>(Lo2/i0;)V

    .line 173
    .line 174
    .line 175
    const/16 v25, 0x1a

    .line 176
    .line 177
    move-object/from16 v16, v37

    .line 178
    .line 179
    move-object/from16 v17, v7

    .line 180
    .line 181
    move-object/from16 v19, v8

    .line 182
    .line 183
    move-object/from16 v22, v6

    .line 184
    .line 185
    move-object/from16 v24, v5

    .line 186
    .line 187
    invoke-direct/range {v16 .. v26}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 188
    .line 189
    .line 190
    sget v5, Le/e;->k2:I

    .line 191
    .line 192
    new-instance v6, Lo2/t0$d;

    .line 193
    .line 194
    new-instance v7, Lo2/B0;

    .line 195
    .line 196
    sget v8, Le/f;->m5:I

    .line 197
    .line 198
    invoke-direct {v7, v8, v15, v0, v15}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 199
    .line 200
    .line 201
    invoke-direct {v6, v7}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 202
    .line 203
    .line 204
    new-instance v7, Lo2/y0;

    .line 205
    .line 206
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 207
    .line 208
    .line 209
    move-result-object v34

    .line 210
    const/16 v39, 0x250

    .line 211
    .line 212
    const/16 v40, 0x0

    .line 213
    .line 214
    const/16 v33, 0x0

    .line 215
    .line 216
    const/16 v35, 0x0

    .line 217
    .line 218
    const/16 v38, 0x0

    .line 219
    .line 220
    move-object/from16 v28, v7

    .line 221
    .line 222
    move-object/from16 v29, v1

    .line 223
    .line 224
    move-object/from16 v31, v2

    .line 225
    .line 226
    move-object/from16 v32, v3

    .line 227
    .line 228
    move-object/from16 v36, v6

    .line 229
    .line 230
    invoke-direct/range {v28 .. v40}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 231
    .line 232
    .line 233
    new-instance v1, Lo2/A0$d;

    .line 234
    .line 235
    sget-object v2, Lo2/K0;->ProxyIntegrateWithTor:Lo2/K0;

    .line 236
    .line 237
    invoke-direct {v1, v2}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v14}, Lo2/u0;->r()Lo2/v0;

    .line 241
    .line 242
    .line 243
    move-result-object v43

    .line 244
    new-instance v2, Lo2/F0$g;

    .line 245
    .line 246
    sget v3, Le/l;->Rq:I

    .line 247
    .line 248
    invoke-direct {v2, v3, v15, v0, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 249
    .line 250
    .line 251
    iget-object v3, v4, Lo2/i0;->k:Ljava/util/Set;

    .line 252
    .line 253
    iget-object v5, v4, Lo2/i0;->l:Ljava/util/Set;

    .line 254
    .line 255
    iget-object v6, v4, Lo2/i0;->m:Ljava/util/Set;

    .line 256
    .line 257
    new-instance v50, Lo2/p0;

    .line 258
    .line 259
    new-instance v8, Lo2/i0$f;

    .line 260
    .line 261
    invoke-direct {v8, v4}, Lo2/i0$f;-><init>(Lo2/i0;)V

    .line 262
    .line 263
    .line 264
    const/16 v25, 0x1b

    .line 265
    .line 266
    const/16 v17, 0x0

    .line 267
    .line 268
    move-object/from16 v16, v50

    .line 269
    .line 270
    move-object/from16 v19, v8

    .line 271
    .line 272
    move-object/from16 v22, v5

    .line 273
    .line 274
    move-object/from16 v23, v6

    .line 275
    .line 276
    move-object/from16 v24, v3

    .line 277
    .line 278
    invoke-direct/range {v16 .. v26}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 279
    .line 280
    .line 281
    sget v3, Le/e;->V1:I

    .line 282
    .line 283
    new-instance v5, Lo2/t0$a;

    .line 284
    .line 285
    new-instance v6, Lo2/t0$c;

    .line 286
    .line 287
    new-instance v8, Lo2/i0$g;

    .line 288
    .line 289
    invoke-direct {v8, v4}, Lo2/i0$g;-><init>(Lo2/i0;)V

    .line 290
    .line 291
    .line 292
    invoke-direct {v6, v8}, Lo2/t0$c;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 293
    .line 294
    .line 295
    invoke-direct {v5, v6}, Lo2/t0$a;-><init>(Lo2/t0$c;)V

    .line 296
    .line 297
    .line 298
    new-instance v6, Lo2/y0;

    .line 299
    .line 300
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 301
    .line 302
    .line 303
    move-result-object v47

    .line 304
    const/16 v52, 0x258

    .line 305
    .line 306
    const/16 v53, 0x0

    .line 307
    .line 308
    const/16 v45, 0x0

    .line 309
    .line 310
    const/16 v46, 0x0

    .line 311
    .line 312
    const/16 v48, 0x0

    .line 313
    .line 314
    const/16 v51, 0x0

    .line 315
    .line 316
    move-object/from16 v41, v6

    .line 317
    .line 318
    move-object/from16 v42, v1

    .line 319
    .line 320
    move-object/from16 v44, v2

    .line 321
    .line 322
    move-object/from16 v49, v5

    .line 323
    .line 324
    invoke-direct/range {v41 .. v53}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 325
    .line 326
    .line 327
    new-instance v1, Lo2/A0$d;

    .line 328
    .line 329
    sget-object v2, Lo2/K0;->ProxyApps:Lo2/K0;

    .line 330
    .line 331
    invoke-direct {v1, v2}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v14}, Lo2/u0;->r()Lo2/v0;

    .line 335
    .line 336
    .line 337
    move-result-object v30

    .line 338
    new-instance v2, Lo2/F0$g;

    .line 339
    .line 340
    sget v3, Le/l;->Dq:I

    .line 341
    .line 342
    invoke-direct {v2, v3, v15, v0, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 343
    .line 344
    .line 345
    iget-object v3, v4, Lo2/i0;->k:Ljava/util/Set;

    .line 346
    .line 347
    iget-object v5, v4, Lo2/i0;->l:Ljava/util/Set;

    .line 348
    .line 349
    iget-object v8, v4, Lo2/i0;->m:Ljava/util/Set;

    .line 350
    .line 351
    new-instance v37, Lo2/p0;

    .line 352
    .line 353
    new-instance v9, Lo2/i0$h;

    .line 354
    .line 355
    invoke-direct {v9, v4}, Lo2/i0$h;-><init>(Lo2/i0;)V

    .line 356
    .line 357
    .line 358
    move-object/from16 v16, v37

    .line 359
    .line 360
    move-object/from16 v19, v9

    .line 361
    .line 362
    move-object/from16 v22, v5

    .line 363
    .line 364
    move-object/from16 v23, v8

    .line 365
    .line 366
    move-object/from16 v24, v3

    .line 367
    .line 368
    invoke-direct/range {v16 .. v26}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 369
    .line 370
    .line 371
    sget v3, Le/e;->j2:I

    .line 372
    .line 373
    new-instance v5, Lo2/t0$d;

    .line 374
    .line 375
    new-instance v8, Lo2/B0;

    .line 376
    .line 377
    sget v9, Le/f;->n4:I

    .line 378
    .line 379
    invoke-direct {v8, v9, v15, v0, v15}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 380
    .line 381
    .line 382
    invoke-direct {v5, v8}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 383
    .line 384
    .line 385
    new-instance v0, Lo2/y0;

    .line 386
    .line 387
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 388
    .line 389
    .line 390
    move-result-object v34

    .line 391
    const/16 v39, 0x258

    .line 392
    .line 393
    const/16 v32, 0x0

    .line 394
    .line 395
    move-object/from16 v28, v0

    .line 396
    .line 397
    move-object/from16 v29, v1

    .line 398
    .line 399
    move-object/from16 v31, v2

    .line 400
    .line 401
    move-object/from16 v36, v5

    .line 402
    .line 403
    invoke-direct/range {v28 .. v40}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 404
    .line 405
    .line 406
    move-object/from16 v1, v27

    .line 407
    .line 408
    filled-new-array {v1, v7, v6, v0}, [Lo2/y0;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    return-object v0
.end method

.method public b(Lo2/l;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo2/l;",
            ")",
            "Ljava/util/List<",
            "Lo2/k;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lo2/G0$a;->a(Lo2/G0;Lo2/l;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final g(Z)LX4/a;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lo2/i0;->i:Ln0/b;

    .line 4
    .line 5
    invoke-interface {p1}, Ln0/b;->A8()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    invoke-static {p1}, LX4/b;->j(Z)LX4/a;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
