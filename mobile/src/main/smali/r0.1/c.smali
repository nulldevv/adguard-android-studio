.class public final Lr0/c;
.super Ljava/lang/Object;
.source "AppTimelineProviderImpl.kt"

# interfaces
.implements Lr0/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr0/c$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Lr0/c;",
        "Lr0/b;",
        "Landroid/content/Context;",
        "context",
        "LX3/c;",
        "jsonSerializer",
        "<init>",
        "(Landroid/content/Context;LX3/c;)V",
        "Lr0/a;",
        "storageFactory",
        "Ln4/m;",
        "a",
        "(Lr0/a;)Ln4/m;",
        "Ln4/g;",
        "Ln4/f;",
        "b",
        "(Ln4/g;)Ln4/f;",
        "Landroid/content/Context;",
        "LX3/c;",
        "c",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final c:Lr0/c$a;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LX3/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lr0/c$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lr0/c$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lr0/c;->c:Lr0/c$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LX3/c;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jsonSerializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lr0/c;->a:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lr0/c;->b:LX3/c;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic c(Lr0/c;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lr0/c;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a(Lr0/a;)Ln4/m;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "storageFactory"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Ln4/m;

    .line 11
    .line 12
    new-instance v3, LF1/b;

    .line 13
    .line 14
    invoke-direct {v3}, LF1/b;-><init>()V

    .line 15
    .line 16
    .line 17
    new-instance v4, Lt0/a;

    .line 18
    .line 19
    iget-object v5, v0, Lr0/c;->a:Landroid/content/Context;

    .line 20
    .line 21
    new-instance v6, Lr0/c$b;

    .line 22
    .line 23
    invoke-direct {v6, v0}, Lr0/c$b;-><init>(Lr0/c;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v4, v1, v5, v6}, Lt0/a;-><init>(Ln4/g;Landroid/content/Context;Lt7/a;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v3, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    new-instance v3, LF1/a;

    .line 34
    .line 35
    invoke-direct {v3}, LF1/a;-><init>()V

    .line 36
    .line 37
    .line 38
    new-instance v4, Ls0/a;

    .line 39
    .line 40
    iget-object v5, v0, Lr0/c;->a:Landroid/content/Context;

    .line 41
    .line 42
    iget-object v6, v0, Lr0/c;->b:LX3/c;

    .line 43
    .line 44
    invoke-direct {v4, v1, v5, v6}, Ls0/a;-><init>(Ln4/g;Landroid/content/Context;LX3/c;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v3, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    new-instance v3, LF1/q;

    .line 52
    .line 53
    invoke-direct {v3}, LF1/q;-><init>()V

    .line 54
    .line 55
    .line 56
    new-instance v4, LF0/a;

    .line 57
    .line 58
    iget-object v5, v0, Lr0/c;->b:LX3/c;

    .line 59
    .line 60
    invoke-direct {v4, v1, v5}, LF0/a;-><init>(Lr0/a;LX3/c;)V

    .line 61
    .line 62
    .line 63
    invoke-static {v3, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 64
    .line 65
    .line 66
    move-result-object v9

    .line 67
    new-instance v3, LF1/p;

    .line 68
    .line 69
    invoke-direct {v3}, LF1/p;-><init>()V

    .line 70
    .line 71
    .line 72
    const/4 v4, 0x0

    .line 73
    invoke-static {v3, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 74
    .line 75
    .line 76
    move-result-object v10

    .line 77
    new-instance v3, LF1/o;

    .line 78
    .line 79
    invoke-direct {v3}, LF1/o;-><init>()V

    .line 80
    .line 81
    .line 82
    new-instance v5, LE0/a;

    .line 83
    .line 84
    invoke-direct {v5, v1}, LE0/a;-><init>(Lr0/a;)V

    .line 85
    .line 86
    .line 87
    invoke-static {v3, v5}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 88
    .line 89
    .line 90
    move-result-object v11

    .line 91
    new-instance v3, LF1/n;

    .line 92
    .line 93
    invoke-direct {v3}, LF1/n;-><init>()V

    .line 94
    .line 95
    .line 96
    new-instance v5, LD0/a;

    .line 97
    .line 98
    invoke-direct {v5, v1}, LD0/a;-><init>(Lr0/a;)V

    .line 99
    .line 100
    .line 101
    invoke-static {v3, v5}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 102
    .line 103
    .line 104
    move-result-object v12

    .line 105
    new-instance v3, LF1/m;

    .line 106
    .line 107
    invoke-direct {v3}, LF1/m;-><init>()V

    .line 108
    .line 109
    .line 110
    new-instance v5, LC0/a;

    .line 111
    .line 112
    iget-object v6, v0, Lr0/c;->a:Landroid/content/Context;

    .line 113
    .line 114
    invoke-direct {v5, v1, v6}, LC0/a;-><init>(Ln4/g;Landroid/content/Context;)V

    .line 115
    .line 116
    .line 117
    invoke-static {v3, v5}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 118
    .line 119
    .line 120
    move-result-object v13

    .line 121
    new-instance v3, LF1/l;

    .line 122
    .line 123
    invoke-direct {v3}, LF1/l;-><init>()V

    .line 124
    .line 125
    .line 126
    new-instance v5, LB0/a;

    .line 127
    .line 128
    invoke-direct {v5, v1}, LB0/a;-><init>(Ln4/g;)V

    .line 129
    .line 130
    .line 131
    invoke-static {v3, v5}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 132
    .line 133
    .line 134
    move-result-object v14

    .line 135
    new-instance v3, LF1/k;

    .line 136
    .line 137
    invoke-direct {v3}, LF1/k;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-static {v3, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 141
    .line 142
    .line 143
    move-result-object v15

    .line 144
    new-instance v3, LF1/j;

    .line 145
    .line 146
    invoke-direct {v3}, LF1/j;-><init>()V

    .line 147
    .line 148
    .line 149
    new-instance v5, LA0/a;

    .line 150
    .line 151
    iget-object v6, v0, Lr0/c;->b:LX3/c;

    .line 152
    .line 153
    invoke-direct {v5, v1, v6}, LA0/a;-><init>(Ln4/g;LX3/c;)V

    .line 154
    .line 155
    .line 156
    invoke-static {v3, v5}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 157
    .line 158
    .line 159
    move-result-object v16

    .line 160
    new-instance v3, LF1/i;

    .line 161
    .line 162
    invoke-direct {v3}, LF1/i;-><init>()V

    .line 163
    .line 164
    .line 165
    new-instance v5, Lz0/a;

    .line 166
    .line 167
    iget-object v6, v0, Lr0/c;->a:Landroid/content/Context;

    .line 168
    .line 169
    iget-object v4, v0, Lr0/c;->b:LX3/c;

    .line 170
    .line 171
    invoke-direct {v5, v1, v6, v4}, Lz0/a;-><init>(Ln4/g;Landroid/content/Context;LX3/c;)V

    .line 172
    .line 173
    .line 174
    invoke-static {v3, v5}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 175
    .line 176
    .line 177
    move-result-object v17

    .line 178
    new-instance v3, LF1/h;

    .line 179
    .line 180
    invoke-direct {v3}, LF1/h;-><init>()V

    .line 181
    .line 182
    .line 183
    new-instance v4, Ly0/a;

    .line 184
    .line 185
    iget-object v5, v0, Lr0/c;->a:Landroid/content/Context;

    .line 186
    .line 187
    invoke-direct {v4, v1, v5}, Ly0/a;-><init>(Ln4/g;Landroid/content/Context;)V

    .line 188
    .line 189
    .line 190
    invoke-static {v3, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 191
    .line 192
    .line 193
    move-result-object v18

    .line 194
    new-instance v3, LF1/g;

    .line 195
    .line 196
    invoke-direct {v3}, LF1/g;-><init>()V

    .line 197
    .line 198
    .line 199
    new-instance v4, Lx0/a;

    .line 200
    .line 201
    iget-object v5, v0, Lr0/c;->a:Landroid/content/Context;

    .line 202
    .line 203
    invoke-direct {v4, v1, v5}, Lx0/a;-><init>(Ln4/g;Landroid/content/Context;)V

    .line 204
    .line 205
    .line 206
    invoke-static {v3, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 207
    .line 208
    .line 209
    move-result-object v19

    .line 210
    new-instance v3, LF1/f;

    .line 211
    .line 212
    invoke-direct {v3}, LF1/f;-><init>()V

    .line 213
    .line 214
    .line 215
    new-instance v4, Lw0/a;

    .line 216
    .line 217
    iget-object v5, v0, Lr0/c;->a:Landroid/content/Context;

    .line 218
    .line 219
    invoke-direct {v4, v1, v5}, Lw0/a;-><init>(Ln4/g;Landroid/content/Context;)V

    .line 220
    .line 221
    .line 222
    invoke-static {v3, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 223
    .line 224
    .line 225
    move-result-object v20

    .line 226
    new-instance v3, LF1/e;

    .line 227
    .line 228
    invoke-direct {v3}, LF1/e;-><init>()V

    .line 229
    .line 230
    .line 231
    new-instance v4, Lv0/a;

    .line 232
    .line 233
    iget-object v5, v0, Lr0/c;->a:Landroid/content/Context;

    .line 234
    .line 235
    invoke-direct {v4, v1, v5}, Lv0/a;-><init>(Ln4/g;Landroid/content/Context;)V

    .line 236
    .line 237
    .line 238
    invoke-static {v3, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 239
    .line 240
    .line 241
    move-result-object v21

    .line 242
    new-instance v3, LF1/d;

    .line 243
    .line 244
    invoke-direct {v3}, LF1/d;-><init>()V

    .line 245
    .line 246
    .line 247
    new-instance v4, Lu0/a;

    .line 248
    .line 249
    iget-object v5, v0, Lr0/c;->a:Landroid/content/Context;

    .line 250
    .line 251
    invoke-direct {v4, v1, v5}, Lu0/a;-><init>(Ln4/g;Landroid/content/Context;)V

    .line 252
    .line 253
    .line 254
    invoke-static {v3, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 255
    .line 256
    .line 257
    move-result-object v22

    .line 258
    new-instance v1, LF1/c;

    .line 259
    .line 260
    invoke-direct {v1}, LF1/c;-><init>()V

    .line 261
    .line 262
    .line 263
    const/4 v3, 0x0

    .line 264
    invoke-static {v1, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 265
    .line 266
    .line 267
    move-result-object v23

    .line 268
    filled-new-array/range {v7 .. v23}, [Le7/n;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    invoke-direct {v2, v1}, Ln4/m;-><init>([Le7/n;)V

    .line 273
    .line 274
    .line 275
    return-object v2
.end method

.method public b(Ln4/g;)Ln4/f;
    .locals 7

    .line 1
    const-string v0, "storageFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ln4/l;

    .line 7
    .line 8
    new-instance v3, Lo4/c$a;

    .line 9
    .line 10
    const-string v1, "base"

    .line 11
    .line 12
    iget-object v2, p0, Lr0/c;->a:Landroid/content/Context;

    .line 13
    .line 14
    invoke-direct {v3, v1, v2}, Lo4/c$a;-><init>(Ljava/lang/String;Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    const/4 v5, 0x4

    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    move-object v1, v0

    .line 21
    move-object v2, p1

    .line 22
    invoke-direct/range {v1 .. v6}, Ln4/l;-><init>(Ln4/g;Lo4/c;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method
