.class public final Lm0/c;
.super Ljava/lang/Object;
.source "AppTimelineProviderImpl.kt"

# interfaces
.implements Lm0/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm0/c$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Lm0/c;",
        "Lm0/b;",
        "Landroid/content/Context;",
        "context",
        "La3/c;",
        "jsonSerializer",
        "<init>",
        "(Landroid/content/Context;La3/c;)V",
        "Lm0/a;",
        "storageFactory",
        "Lq3/m;",
        "a",
        "(Lm0/a;)Lq3/m;",
        "Lq3/g;",
        "Lq3/f;",
        "b",
        "(Lq3/g;)Lq3/f;",
        "Landroid/content/Context;",
        "La3/c;",
        "c",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final c:Lm0/c$a;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:La3/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lm0/c$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lm0/c$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lm0/c;->c:Lm0/c$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;La3/c;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jsonSerializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lm0/c;->a:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lm0/c;->b:La3/c;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic c(Lm0/c;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lm0/c;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a(Lm0/a;)Lq3/m;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string/jumbo v2, "storageFactory"

    .line 6
    .line 7
    .line 8
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v2, Lq3/m;

    .line 12
    .line 13
    new-instance v3, Lu1/b;

    .line 14
    .line 15
    invoke-direct {v3}, Lu1/b;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v4, Lo0/a;

    .line 19
    .line 20
    iget-object v5, v0, Lm0/c;->a:Landroid/content/Context;

    .line 21
    .line 22
    new-instance v6, Lm0/c$b;

    .line 23
    .line 24
    invoke-direct {v6, v0}, Lm0/c$b;-><init>(Lm0/c;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {v4, v1, v5, v6}, Lo0/a;-><init>(Lq3/g;Landroid/content/Context;LB6/a;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v3, v4}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    new-instance v3, Lu1/a;

    .line 35
    .line 36
    invoke-direct {v3}, Lu1/a;-><init>()V

    .line 37
    .line 38
    .line 39
    new-instance v4, Ln0/a;

    .line 40
    .line 41
    iget-object v5, v0, Lm0/c;->a:Landroid/content/Context;

    .line 42
    .line 43
    iget-object v6, v0, Lm0/c;->b:La3/c;

    .line 44
    .line 45
    invoke-direct {v4, v1, v5, v6}, Ln0/a;-><init>(Lq3/g;Landroid/content/Context;La3/c;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v3, v4}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    new-instance v3, Lu1/q;

    .line 53
    .line 54
    invoke-direct {v3}, Lu1/q;-><init>()V

    .line 55
    .line 56
    .line 57
    new-instance v4, LA0/a;

    .line 58
    .line 59
    iget-object v5, v0, Lm0/c;->b:La3/c;

    .line 60
    .line 61
    invoke-direct {v4, v1, v5}, LA0/a;-><init>(Lm0/a;La3/c;)V

    .line 62
    .line 63
    .line 64
    invoke-static {v3, v4}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    new-instance v3, Lu1/p;

    .line 69
    .line 70
    invoke-direct {v3}, Lu1/p;-><init>()V

    .line 71
    .line 72
    .line 73
    const/4 v4, 0x0

    .line 74
    invoke-static {v3, v4}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 75
    .line 76
    .line 77
    move-result-object v10

    .line 78
    new-instance v3, Lu1/o;

    .line 79
    .line 80
    invoke-direct {v3}, Lu1/o;-><init>()V

    .line 81
    .line 82
    .line 83
    new-instance v5, Lz0/a;

    .line 84
    .line 85
    invoke-direct {v5, v1}, Lz0/a;-><init>(Lm0/a;)V

    .line 86
    .line 87
    .line 88
    invoke-static {v3, v5}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 89
    .line 90
    .line 91
    move-result-object v11

    .line 92
    new-instance v3, Lu1/n;

    .line 93
    .line 94
    invoke-direct {v3}, Lu1/n;-><init>()V

    .line 95
    .line 96
    .line 97
    new-instance v5, Ly0/a;

    .line 98
    .line 99
    invoke-direct {v5, v1}, Ly0/a;-><init>(Lm0/a;)V

    .line 100
    .line 101
    .line 102
    invoke-static {v3, v5}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 103
    .line 104
    .line 105
    move-result-object v12

    .line 106
    new-instance v3, Lu1/m;

    .line 107
    .line 108
    invoke-direct {v3}, Lu1/m;-><init>()V

    .line 109
    .line 110
    .line 111
    new-instance v5, Lx0/a;

    .line 112
    .line 113
    iget-object v6, v0, Lm0/c;->a:Landroid/content/Context;

    .line 114
    .line 115
    invoke-direct {v5, v1, v6}, Lx0/a;-><init>(Lq3/g;Landroid/content/Context;)V

    .line 116
    .line 117
    .line 118
    invoke-static {v3, v5}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 119
    .line 120
    .line 121
    move-result-object v13

    .line 122
    new-instance v3, Lu1/l;

    .line 123
    .line 124
    invoke-direct {v3}, Lu1/l;-><init>()V

    .line 125
    .line 126
    .line 127
    new-instance v5, Lw0/a;

    .line 128
    .line 129
    invoke-direct {v5, v1}, Lw0/a;-><init>(Lq3/g;)V

    .line 130
    .line 131
    .line 132
    invoke-static {v3, v5}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 133
    .line 134
    .line 135
    move-result-object v14

    .line 136
    new-instance v3, Lu1/k;

    .line 137
    .line 138
    invoke-direct {v3}, Lu1/k;-><init>()V

    .line 139
    .line 140
    .line 141
    invoke-static {v3, v4}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 142
    .line 143
    .line 144
    move-result-object v15

    .line 145
    new-instance v3, Lu1/j;

    .line 146
    .line 147
    invoke-direct {v3}, Lu1/j;-><init>()V

    .line 148
    .line 149
    .line 150
    new-instance v5, Lv0/a;

    .line 151
    .line 152
    iget-object v6, v0, Lm0/c;->b:La3/c;

    .line 153
    .line 154
    invoke-direct {v5, v1, v6}, Lv0/a;-><init>(Lq3/g;La3/c;)V

    .line 155
    .line 156
    .line 157
    invoke-static {v3, v5}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 158
    .line 159
    .line 160
    move-result-object v16

    .line 161
    new-instance v3, Lu1/i;

    .line 162
    .line 163
    invoke-direct {v3}, Lu1/i;-><init>()V

    .line 164
    .line 165
    .line 166
    new-instance v5, Lu0/a;

    .line 167
    .line 168
    iget-object v6, v0, Lm0/c;->a:Landroid/content/Context;

    .line 169
    .line 170
    iget-object v4, v0, Lm0/c;->b:La3/c;

    .line 171
    .line 172
    invoke-direct {v5, v1, v6, v4}, Lu0/a;-><init>(Lq3/g;Landroid/content/Context;La3/c;)V

    .line 173
    .line 174
    .line 175
    invoke-static {v3, v5}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 176
    .line 177
    .line 178
    move-result-object v17

    .line 179
    new-instance v3, Lu1/h;

    .line 180
    .line 181
    invoke-direct {v3}, Lu1/h;-><init>()V

    .line 182
    .line 183
    .line 184
    new-instance v4, Lt0/a;

    .line 185
    .line 186
    iget-object v5, v0, Lm0/c;->a:Landroid/content/Context;

    .line 187
    .line 188
    invoke-direct {v4, v1, v5}, Lt0/a;-><init>(Lq3/g;Landroid/content/Context;)V

    .line 189
    .line 190
    .line 191
    invoke-static {v3, v4}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 192
    .line 193
    .line 194
    move-result-object v18

    .line 195
    new-instance v3, Lu1/g;

    .line 196
    .line 197
    invoke-direct {v3}, Lu1/g;-><init>()V

    .line 198
    .line 199
    .line 200
    new-instance v4, Ls0/a;

    .line 201
    .line 202
    iget-object v5, v0, Lm0/c;->a:Landroid/content/Context;

    .line 203
    .line 204
    invoke-direct {v4, v1, v5}, Ls0/a;-><init>(Lq3/g;Landroid/content/Context;)V

    .line 205
    .line 206
    .line 207
    invoke-static {v3, v4}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 208
    .line 209
    .line 210
    move-result-object v19

    .line 211
    new-instance v3, Lu1/f;

    .line 212
    .line 213
    invoke-direct {v3}, Lu1/f;-><init>()V

    .line 214
    .line 215
    .line 216
    new-instance v4, Lr0/a;

    .line 217
    .line 218
    iget-object v5, v0, Lm0/c;->a:Landroid/content/Context;

    .line 219
    .line 220
    invoke-direct {v4, v1, v5}, Lr0/a;-><init>(Lq3/g;Landroid/content/Context;)V

    .line 221
    .line 222
    .line 223
    invoke-static {v3, v4}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 224
    .line 225
    .line 226
    move-result-object v20

    .line 227
    new-instance v3, Lu1/e;

    .line 228
    .line 229
    invoke-direct {v3}, Lu1/e;-><init>()V

    .line 230
    .line 231
    .line 232
    new-instance v4, Lq0/a;

    .line 233
    .line 234
    iget-object v5, v0, Lm0/c;->a:Landroid/content/Context;

    .line 235
    .line 236
    invoke-direct {v4, v1, v5}, Lq0/a;-><init>(Lq3/g;Landroid/content/Context;)V

    .line 237
    .line 238
    .line 239
    invoke-static {v3, v4}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 240
    .line 241
    .line 242
    move-result-object v21

    .line 243
    new-instance v3, Lu1/d;

    .line 244
    .line 245
    invoke-direct {v3}, Lu1/d;-><init>()V

    .line 246
    .line 247
    .line 248
    new-instance v4, Lp0/a;

    .line 249
    .line 250
    iget-object v5, v0, Lm0/c;->a:Landroid/content/Context;

    .line 251
    .line 252
    invoke-direct {v4, v1, v5}, Lp0/a;-><init>(Lq3/g;Landroid/content/Context;)V

    .line 253
    .line 254
    .line 255
    invoke-static {v3, v4}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 256
    .line 257
    .line 258
    move-result-object v22

    .line 259
    new-instance v1, Lu1/c;

    .line 260
    .line 261
    invoke-direct {v1}, Lu1/c;-><init>()V

    .line 262
    .line 263
    .line 264
    const/4 v3, 0x0

    .line 265
    invoke-static {v1, v3}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 266
    .line 267
    .line 268
    move-result-object v23

    .line 269
    filled-new-array/range {v7 .. v23}, [Lm6/n;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    invoke-direct {v2, v1}, Lq3/m;-><init>([Lm6/n;)V

    .line 274
    .line 275
    .line 276
    return-object v2
.end method

.method public b(Lq3/g;)Lq3/f;
    .locals 7

    .line 1
    const-string/jumbo v0, "storageFactory"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lq3/l;

    .line 8
    .line 9
    new-instance v3, Lr3/c$a;

    .line 10
    .line 11
    const-string v1, "base"

    .line 12
    .line 13
    iget-object v2, p0, Lm0/c;->a:Landroid/content/Context;

    .line 14
    .line 15
    invoke-direct {v3, v1, v2}, Lr3/c$a;-><init>(Ljava/lang/String;Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    const/4 v5, 0x4

    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    move-object v1, v0

    .line 22
    move-object v2, p1

    .line 23
    invoke-direct/range {v1 .. v6}, Lq3/l;-><init>(Lq3/g;Lr3/c;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method
