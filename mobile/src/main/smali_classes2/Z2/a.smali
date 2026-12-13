.class public final LZ2/a;
.super Ljava/lang/Object;
.source "DataConverters.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ2/a$a;,
        LZ2/a$b;,
        LZ2/a$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0008\u0006\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\n\u000eB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J%\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u001a\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u000f\u00a8\u0006\u0013"
    }
    d2 = {
        "LZ2/a;",
        "",
        "<init>",
        "()V",
        "LF5/f;",
        "localization",
        "LZ2/a$a;",
        "strategy",
        "Ly5/b;",
        "LA5/e;",
        "a",
        "(LF5/f;LZ2/a$a;)Ly5/b;",
        "",
        "",
        "b",
        "Ljava/util/Set;",
        "asianLocales",
        "c",
        "hindiLocales",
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
.field public static final a:LZ2/a;

.field public static final b:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, LZ2/a;

    .line 2
    .line 3
    invoke-direct {v0}, LZ2/a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LZ2/a;->a:LZ2/a;

    .line 7
    .line 8
    const-string v6, "zh"

    .line 9
    .line 10
    const-string v7, "ja"

    .line 11
    .line 12
    const-string v1, "ko-KO"

    .line 13
    .line 14
    const-string v2, "ko"

    .line 15
    .line 16
    const-string v3, "zh-rCN"

    .line 17
    .line 18
    const-string v4, "zh-rTW"

    .line 19
    .line 20
    const-string v5, "zh-rHK"

    .line 21
    .line 22
    filled-new-array/range {v1 .. v7}, [Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, LZ2/a;->b:Ljava/util/Set;

    .line 31
    .line 32
    const-string v0, "hi"

    .line 33
    .line 34
    invoke-static {v0}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, LZ2/a;->c:Ljava/util/Set;

    .line 39
    .line 40
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LZ2/a;LF5/f;LZ2/a$a;ILjava/lang/Object;)Ly5/b;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p2, LZ2/a$a;->SinceZeroOrLess:LZ2/a$a;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2}, LZ2/a;->a(LF5/f;LZ2/a$a;)Ly5/b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final a(LF5/f;LZ2/a$a;)Ly5/b;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF5/f;",
            "LZ2/a$a;",
            ")",
            "Ly5/b<",
            "LA5/e;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x3

    .line 4
    const/4 v3, 0x1

    .line 5
    const/4 v4, 0x2

    .line 6
    const-string v5, "localization"

    .line 7
    .line 8
    invoke-static {p1, v5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v5, "strategy"

    .line 12
    .line 13
    invoke-static {p2, v5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, LF5/f;->a()LF5/e;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    invoke-virtual {v5}, LF5/e;->a()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    invoke-virtual {p1}, LF5/f;->a()LF5/e;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, LF5/e;->c()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    filled-new-array {v5, p1}, [Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {p1}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    sget-object v5, LZ2/a;->b:Ljava/util/Set;

    .line 41
    .line 42
    invoke-static {v5}, Lf7/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    :cond_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    if-eqz v7, :cond_1

    .line 55
    .line 56
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    invoke-interface {v5, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    if-eqz v7, :cond_0

    .line 65
    .line 66
    sget-object p1, LZ2/a$b;->Asian:LZ2/a$b;

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    sget-object v5, LZ2/a;->c:Ljava/util/Set;

    .line 70
    .line 71
    invoke-static {v5}, Lf7/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    if-eqz v6, :cond_3

    .line 84
    .line 85
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    invoke-interface {v5, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    if-eqz v6, :cond_2

    .line 94
    .line 95
    sget-object p1, LZ2/a$b;->Hindi:LZ2/a$b;

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_3
    sget-object p1, LZ2/a$b;->General:LZ2/a$b;

    .line 99
    .line 100
    :goto_0
    sget-object v5, LZ2/a$c;->b:[I

    .line 101
    .line 102
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    aget p1, v5, p1

    .line 107
    .line 108
    if-eq p1, v3, :cond_a

    .line 109
    .line 110
    if-eq p1, v4, :cond_7

    .line 111
    .line 112
    if-ne p1, v2, :cond_6

    .line 113
    .line 114
    sget-object p1, LZ2/a$c;->a:[I

    .line 115
    .line 116
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    aget p1, p1, p2

    .line 121
    .line 122
    if-eq p1, v3, :cond_5

    .line 123
    .line 124
    if-ne p1, v4, :cond_4

    .line 125
    .line 126
    new-instance p1, LA5/c;

    .line 127
    .line 128
    new-array p2, v2, [LA5/d;

    .line 129
    .line 130
    sget-object v0, LA5/d$l;->b:LA5/d$l;

    .line 131
    .line 132
    aput-object v0, p2, v1

    .line 133
    .line 134
    sget-object v0, LA5/d$g;->b:LA5/d$g;

    .line 135
    .line 136
    aput-object v0, p2, v3

    .line 137
    .line 138
    sget-object v0, LA5/d$c;->b:LA5/d$c;

    .line 139
    .line 140
    aput-object v0, p2, v4

    .line 141
    .line 142
    invoke-static {p2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    sget-object v0, LA5/e;->Units:LA5/e;

    .line 147
    .line 148
    invoke-direct {p1, p2, v0}, LA5/c;-><init>(Ljava/util/List;LA5/e;)V

    .line 149
    .line 150
    .line 151
    goto/16 :goto_1

    .line 152
    .line 153
    :cond_4
    new-instance p1, Le7/l;

    .line 154
    .line 155
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 156
    .line 157
    .line 158
    throw p1

    .line 159
    :cond_5
    new-instance p1, LA5/c;

    .line 160
    .line 161
    invoke-direct {p1}, LA5/c;-><init>()V

    .line 162
    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_6
    new-instance p1, Le7/l;

    .line 166
    .line 167
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 168
    .line 169
    .line 170
    throw p1

    .line 171
    :cond_7
    sget-object p1, LZ2/a$c;->a:[I

    .line 172
    .line 173
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 174
    .line 175
    .line 176
    move-result p2

    .line 177
    aget p1, p1, p2

    .line 178
    .line 179
    if-eq p1, v3, :cond_9

    .line 180
    .line 181
    if-ne p1, v4, :cond_8

    .line 182
    .line 183
    new-instance p1, LA5/b;

    .line 184
    .line 185
    new-array p2, v0, [LA5/d;

    .line 186
    .line 187
    sget-object v0, LA5/d$l;->b:LA5/d$l;

    .line 188
    .line 189
    aput-object v0, p2, v1

    .line 190
    .line 191
    sget-object v0, LA5/d$g;->b:LA5/d$g;

    .line 192
    .line 193
    aput-object v0, p2, v3

    .line 194
    .line 195
    sget-object v0, LA5/d$i;->b:LA5/d$i;

    .line 196
    .line 197
    aput-object v0, p2, v4

    .line 198
    .line 199
    sget-object v0, LA5/d$h;->b:LA5/d$h;

    .line 200
    .line 201
    aput-object v0, p2, v2

    .line 202
    .line 203
    invoke-static {p2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    sget-object v0, LA5/e;->Units:LA5/e;

    .line 208
    .line 209
    invoke-direct {p1, p2, v0}, LA5/b;-><init>(Ljava/util/List;LA5/e;)V

    .line 210
    .line 211
    .line 212
    goto :goto_1

    .line 213
    :cond_8
    new-instance p1, Le7/l;

    .line 214
    .line 215
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 216
    .line 217
    .line 218
    throw p1

    .line 219
    :cond_9
    new-instance p1, LA5/b;

    .line 220
    .line 221
    invoke-direct {p1}, LA5/b;-><init>()V

    .line 222
    .line 223
    .line 224
    goto :goto_1

    .line 225
    :cond_a
    sget-object p1, LZ2/a$c;->a:[I

    .line 226
    .line 227
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 228
    .line 229
    .line 230
    move-result p2

    .line 231
    aget p1, p1, p2

    .line 232
    .line 233
    if-eq p1, v3, :cond_c

    .line 234
    .line 235
    if-ne p1, v4, :cond_b

    .line 236
    .line 237
    new-instance p1, LA5/a;

    .line 238
    .line 239
    new-array p2, v0, [LA5/d;

    .line 240
    .line 241
    sget-object v0, LA5/d$l;->b:LA5/d$l;

    .line 242
    .line 243
    aput-object v0, p2, v1

    .line 244
    .line 245
    sget-object v0, LA5/d$g;->b:LA5/d$g;

    .line 246
    .line 247
    aput-object v0, p2, v3

    .line 248
    .line 249
    sget-object v0, LA5/d$d;->b:LA5/d$d;

    .line 250
    .line 251
    aput-object v0, p2, v4

    .line 252
    .line 253
    sget-object v0, LA5/d$b;->b:LA5/d$b;

    .line 254
    .line 255
    aput-object v0, p2, v2

    .line 256
    .line 257
    invoke-static {p2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 258
    .line 259
    .line 260
    move-result-object p2

    .line 261
    sget-object v0, LA5/e;->Units:LA5/e;

    .line 262
    .line 263
    invoke-direct {p1, p2, v0}, LA5/a;-><init>(Ljava/util/List;LA5/e;)V

    .line 264
    .line 265
    .line 266
    goto :goto_1

    .line 267
    :cond_b
    new-instance p1, Le7/l;

    .line 268
    .line 269
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 270
    .line 271
    .line 272
    throw p1

    .line 273
    :cond_c
    new-instance p1, LA5/a;

    .line 274
    .line 275
    invoke-direct {p1}, LA5/a;-><init>()V

    .line 276
    .line 277
    .line 278
    :goto_1
    return-object p1
.end method
