.class public final Lo2/g;
.super Ljava/lang/Object;
.source "AutomationSettingsCatalog.kt"

# interfaces
.implements Lo2/G0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0015\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001d\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Lo2/g;",
        "Lo2/G0;",
        "Lm/b;",
        "automationManager",
        "LD1/h;",
        "links",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Lm/b;LD1/h;Lm3/N;)V",
        "",
        "Lo2/y0;",
        "a",
        "()Ljava/util/List;",
        "",
        "taskerLink",
        "e",
        "(Ljava/lang/String;)Ljava/util/List;",
        "Lm/b;",
        "i",
        "LD1/h;",
        "j",
        "Lm3/N;",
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
.field public final e:Lm/b;

.field public final i:LD1/h;

.field public final j:Lm3/N;


# direct methods
.method public constructor <init>(Lm/b;LD1/h;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "automationManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "links"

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
    iput-object p1, p0, Lo2/g;->e:Lm/b;

    .line 20
    .line 21
    iput-object p2, p0, Lo2/g;->i:LD1/h;

    .line 22
    .line 23
    iput-object p3, p0, Lo2/g;->j:Lm3/N;

    .line 24
    .line 25
    return-void
.end method

.method public static final synthetic c(Lo2/g;)Lm/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/g;->e:Lm/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Lo2/g;)Lm3/N;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/g;->j:Lm3/N;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo2/y0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lo2/g;->i:LD1/h;

    .line 2
    .line 3
    invoke-interface {v0}, LD1/h;->D()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lo2/g;->e(Ljava/lang/String;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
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

.method public final e(Ljava/lang/String;)Ljava/util/List;
    .locals 54
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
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
    sget-object v1, Lo2/K0;->AutomationEnabled:Lo2/K0;

    .line 6
    .line 7
    invoke-direct {v2, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 8
    .line 9
    .line 10
    sget-object v14, Lo2/u0;->a:Lo2/u0;

    .line 11
    .line 12
    invoke-virtual {v14}, Lo2/u0;->c()Lo2/v0;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    new-instance v4, Lo2/F0$g;

    .line 17
    .line 18
    sget v1, Le/l;->uj:I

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
    new-instance v10, Lo2/p0;

    .line 26
    .line 27
    new-instance v1, Lo2/A0$d;

    .line 28
    .line 29
    sget-object v5, Lo2/K0;->AdvancedAutomation:Lo2/K0;

    .line 30
    .line 31
    invoke-direct {v1, v5}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v1}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 35
    .line 36
    .line 37
    move-result-object v22

    .line 38
    sget-object v1, Lz1/p;->AutomationEnabled:Lz1/p;

    .line 39
    .line 40
    invoke-static {v1}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 41
    .line 42
    .line 43
    move-result-object v23

    .line 44
    const/16 v25, 0x9f

    .line 45
    .line 46
    const/16 v26, 0x0

    .line 47
    .line 48
    const/16 v17, 0x0

    .line 49
    .line 50
    const/16 v18, 0x0

    .line 51
    .line 52
    const/16 v19, 0x0

    .line 53
    .line 54
    const/16 v20, 0x0

    .line 55
    .line 56
    const/16 v21, 0x0

    .line 57
    .line 58
    const/16 v24, 0x0

    .line 59
    .line 60
    move-object/from16 v16, v10

    .line 61
    .line 62
    invoke-direct/range {v16 .. v26}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 63
    .line 64
    .line 65
    new-instance v1, Lo2/g$a;

    .line 66
    .line 67
    invoke-direct {v1, v0}, Lo2/g$a;-><init>(Lo2/g;)V

    .line 68
    .line 69
    .line 70
    new-instance v5, Lo2/g$b;

    .line 71
    .line 72
    invoke-direct {v5, v0}, Lo2/g$b;-><init>(Lo2/g;)V

    .line 73
    .line 74
    .line 75
    invoke-static {v1, v5}, Lo2/M0;->b(Lt7/a;Lkotlin/jvm/functions/Function1;)Lo2/t0$g;

    .line 76
    .line 77
    .line 78
    move-result-object v9

    .line 79
    new-instance v12, Lo2/y0;

    .line 80
    .line 81
    const/16 v16, 0x78

    .line 82
    .line 83
    const/4 v5, 0x0

    .line 84
    const/4 v6, 0x0

    .line 85
    const/4 v7, 0x0

    .line 86
    const/4 v8, 0x0

    .line 87
    const/4 v11, 0x0

    .line 88
    move-object v1, v12

    .line 89
    move-object/from16 v27, v12

    .line 90
    .line 91
    move/from16 v12, v16

    .line 92
    .line 93
    move v0, v13

    .line 94
    move-object/from16 v13, v17

    .line 95
    .line 96
    invoke-direct/range {v1 .. v13}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 97
    .line 98
    .line 99
    new-instance v1, Lo2/A0$d;

    .line 100
    .line 101
    sget-object v2, Lo2/K0;->AutomationPinCode:Lo2/K0;

    .line 102
    .line 103
    invoke-direct {v1, v2}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v14}, Lo2/u0;->c()Lo2/v0;

    .line 107
    .line 108
    .line 109
    move-result-object v30

    .line 110
    new-instance v2, Lo2/F0$g;

    .line 111
    .line 112
    sget v3, Le/l;->tj:I

    .line 113
    .line 114
    invoke-direct {v2, v3, v15, v0, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 115
    .line 116
    .line 117
    new-instance v37, Lo2/p0;

    .line 118
    .line 119
    new-instance v3, Lo2/g$c;

    .line 120
    .line 121
    move v4, v0

    .line 122
    move-object/from16 v0, p0

    .line 123
    .line 124
    invoke-direct {v3, v0}, Lo2/g$c;-><init>(Lo2/g;)V

    .line 125
    .line 126
    .line 127
    sget-object v5, Lz1/p;->AutomationPinCode:Lz1/p;

    .line 128
    .line 129
    invoke-static {v5}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 130
    .line 131
    .line 132
    move-result-object v23

    .line 133
    const/16 v25, 0xbe

    .line 134
    .line 135
    const/16 v22, 0x0

    .line 136
    .line 137
    move-object/from16 v16, v37

    .line 138
    .line 139
    move-object/from16 v17, v3

    .line 140
    .line 141
    invoke-direct/range {v16 .. v26}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 142
    .line 143
    .line 144
    new-instance v3, Lo2/t0$a;

    .line 145
    .line 146
    new-instance v5, Lo2/t0$c;

    .line 147
    .line 148
    new-instance v6, Lo2/g$d;

    .line 149
    .line 150
    invoke-direct {v6, v0}, Lo2/g$d;-><init>(Lo2/g;)V

    .line 151
    .line 152
    .line 153
    invoke-direct {v5, v6}, Lo2/t0$c;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 154
    .line 155
    .line 156
    invoke-direct {v3, v5}, Lo2/t0$a;-><init>(Lo2/t0$c;)V

    .line 157
    .line 158
    .line 159
    new-instance v5, Lo2/y0;

    .line 160
    .line 161
    const/16 v39, 0x278

    .line 162
    .line 163
    const/16 v40, 0x0

    .line 164
    .line 165
    const/16 v32, 0x0

    .line 166
    .line 167
    const/16 v33, 0x0

    .line 168
    .line 169
    const/16 v34, 0x0

    .line 170
    .line 171
    const/16 v35, 0x0

    .line 172
    .line 173
    const/16 v38, 0x0

    .line 174
    .line 175
    move-object/from16 v28, v5

    .line 176
    .line 177
    move-object/from16 v29, v1

    .line 178
    .line 179
    move-object/from16 v31, v2

    .line 180
    .line 181
    move-object/from16 v36, v3

    .line 182
    .line 183
    invoke-direct/range {v28 .. v40}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 184
    .line 185
    .line 186
    new-instance v1, Lo2/y0;

    .line 187
    .line 188
    new-instance v2, Lo2/A0$d;

    .line 189
    .line 190
    sget-object v3, Lo2/K0;->AutomationAvailableOptions:Lo2/K0;

    .line 191
    .line 192
    invoke-direct {v2, v3}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v14}, Lo2/u0;->c()Lo2/v0;

    .line 196
    .line 197
    .line 198
    move-result-object v43

    .line 199
    new-instance v3, Lo2/F0$g;

    .line 200
    .line 201
    sget v6, Le/l;->nj:I

    .line 202
    .line 203
    invoke-direct {v3, v6, v15, v4, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 204
    .line 205
    .line 206
    new-instance v6, Lo2/F0$g;

    .line 207
    .line 208
    sget v7, Le/l;->mj:I

    .line 209
    .line 210
    invoke-direct {v6, v7, v15, v4, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 211
    .line 212
    .line 213
    new-instance v4, Lo2/t0$a;

    .line 214
    .line 215
    new-instance v7, Lo2/t0$c;

    .line 216
    .line 217
    new-instance v8, Lo2/g$e;

    .line 218
    .line 219
    move-object/from16 v9, p1

    .line 220
    .line 221
    invoke-direct {v8, v9}, Lo2/g$e;-><init>(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    invoke-direct {v7, v8}, Lo2/t0$c;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 225
    .line 226
    .line 227
    invoke-direct {v4, v7}, Lo2/t0$a;-><init>(Lo2/t0$c;)V

    .line 228
    .line 229
    .line 230
    const/16 v52, 0x370

    .line 231
    .line 232
    const/16 v53, 0x0

    .line 233
    .line 234
    const/16 v46, 0x0

    .line 235
    .line 236
    const/16 v47, 0x0

    .line 237
    .line 238
    const/16 v48, 0x0

    .line 239
    .line 240
    const/16 v50, 0x0

    .line 241
    .line 242
    const/16 v51, 0x0

    .line 243
    .line 244
    move-object/from16 v41, v1

    .line 245
    .line 246
    move-object/from16 v42, v2

    .line 247
    .line 248
    move-object/from16 v44, v3

    .line 249
    .line 250
    move-object/from16 v45, v6

    .line 251
    .line 252
    move-object/from16 v49, v4

    .line 253
    .line 254
    invoke-direct/range {v41 .. v53}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 255
    .line 256
    .line 257
    move-object/from16 v2, v27

    .line 258
    .line 259
    filled-new-array {v2, v5, v1}, [Lo2/y0;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    return-object v1
.end method
