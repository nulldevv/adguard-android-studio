.class public final Lx6/g;
.super Ljava/lang/Object;
.source "VideoIdParser.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx6/g$a;,
        Lx6/g$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u000c\u000fB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J#\u0010\t\u001a\u00020\u00082\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ!\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lx6/g;",
        "",
        "<init>",
        "()V",
        "",
        "url",
        "Landroid/webkit/WebView$HitTestResult;",
        "hitResult",
        "Lx6/g$b;",
        "c",
        "(Ljava/lang/String;Landroid/webkit/WebView$HitTestResult;)Lx6/g$b;",
        "Lx6/g$a;",
        "a",
        "(Ljava/lang/String;)Lx6/g$a;",
        "type",
        "b",
        "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;",
        "core_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final a:Lx6/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lx6/g;

    .line 2
    .line 3
    invoke-direct {v0}, Lx6/g;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lx6/g;->a:Lx6/g;

    .line 7
    .line 8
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

.method public static synthetic d(Lx6/g;Ljava/lang/String;Landroid/webkit/WebView$HitTestResult;ILjava/lang/Object;)Lx6/g$b;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lx6/g;->c(Ljava/lang/String;Landroid/webkit/WebView$HitTestResult;)Lx6/g$b;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Lx6/g$a;
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const-string v2, "?si="

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-static {p1, v2, v3, v0, v1}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    sget-object p1, Lx6/g$a;->ChooserIntent:Lx6/g$a;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object p1, Lx6/g$a;->CopyToClipboard:Lx6/g$a;

    .line 16
    .line 17
    :goto_0
    return-object p1
.end method

.method public final b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {p2}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "(?<="

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string p2, "/)[^?&/]+"

    .line 19
    .line 20
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-static {p2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    const-string v0, "compile(...)"

    .line 32
    .line 33
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const-string p2, "matcher(...)"

    .line 41
    .line 42
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->find()Z

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    if-eqz p2, :cond_0

    .line 50
    .line 51
    const/4 p2, 0x0

    .line 52
    invoke-virtual {p1, p2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    const/4 p1, 0x0

    .line 58
    :goto_0
    return-object p1
.end method

.method public final c(Ljava/lang/String;Landroid/webkit/WebView$HitTestResult;)Lx6/g$b;
    .locals 7

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lx6/g$b$a;->a:Lx6/g$b$a;

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroid/net/Uri;->isHierarchical()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_17

    .line 15
    .line 16
    const-string v1, "mailto:"

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x2

    .line 20
    const/4 v4, 0x0

    .line 21
    invoke-static {p1, v1, v2, v3, v4}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    goto/16 :goto_5

    .line 28
    .line 29
    :cond_1
    const-string v1, "source_ve_path"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    const-string v6, "NzY3NTg"

    .line 36
    .line 37
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_2

    .line 42
    .line 43
    new-instance p2, Lx6/g$b$b;

    .line 44
    .line 45
    sget-object v0, Lx6/g$a;->OpenInBrowser:Lx6/g$a;

    .line 46
    .line 47
    invoke-direct {p2, p1, v0}, Lx6/g$b$b;-><init>(Ljava/lang/String;Lx6/g$a;)V

    .line 48
    .line 49
    .line 50
    return-object p2

    .line 51
    :cond_2
    invoke-virtual {v0, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    const-string v5, "MjM4NTE"

    .line 56
    .line 57
    invoke-static {v1, v5}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_3

    .line 62
    .line 63
    new-instance p2, Lx6/g$b$b;

    .line 64
    .line 65
    sget-object v0, Lx6/g$a;->OpenInBrowser:Lx6/g$a;

    .line 66
    .line 67
    invoke-direct {p2, p1, v0}, Lx6/g$b$b;-><init>(Ljava/lang/String;Lx6/g$a;)V

    .line 68
    .line 69
    .line 70
    return-object p2

    .line 71
    :cond_3
    if-eqz p2, :cond_6

    .line 72
    .line 73
    invoke-virtual {p2}, Landroid/webkit/WebView$HitTestResult;->getExtra()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    if-eqz v1, :cond_6

    .line 78
    .line 79
    invoke-virtual {p2}, Landroid/webkit/WebView$HitTestResult;->getType()I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    const/4 v6, 0x7

    .line 84
    if-eq v5, v6, :cond_5

    .line 85
    .line 86
    invoke-virtual {p2}, Landroid/webkit/WebView$HitTestResult;->getType()I

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    const/16 v5, 0x8

    .line 91
    .line 92
    if-ne p2, v5, :cond_4

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_4
    move-object v1, v4

    .line 96
    :cond_5
    :goto_0
    if-eqz v1, :cond_6

    .line 97
    .line 98
    invoke-static {v1}, Landroid/webkit/URLUtil;->isValidUrl(Ljava/lang/String;)Z

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    if-eqz p2, :cond_6

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_6
    move-object v1, v4

    .line 106
    :goto_1
    const-string p2, "shorts"

    .line 107
    .line 108
    if-eqz v1, :cond_8

    .line 109
    .line 110
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    const-string v6, "feature"

    .line 115
    .line 116
    invoke-virtual {v5, v6}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    const-string v6, "endscreen"

    .line 121
    .line 122
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v5

    .line 126
    if-nez v5, :cond_8

    .line 127
    .line 128
    invoke-static {p1, v1, v2, v3, v4}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    if-nez v5, :cond_7

    .line 133
    .line 134
    const-string v5, "/watch?v="

    .line 135
    .line 136
    invoke-static {v1, v5, v2, v3, v4}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-eqz v1, :cond_8

    .line 141
    .line 142
    invoke-static {p1, p2, v2, v3, v4}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    if-eqz v1, :cond_8

    .line 147
    .line 148
    sget-object v1, Lx6/g;->a:Lx6/g;

    .line 149
    .line 150
    invoke-virtual {v1, p1, p2}, Lx6/g;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    const-string v5, "v"

    .line 155
    .line 156
    invoke-virtual {v0, v5}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    invoke-static {v1, v5}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    if-eqz v1, :cond_8

    .line 165
    .line 166
    :cond_7
    new-instance p2, Lx6/g$b$b;

    .line 167
    .line 168
    sget-object v0, Lx6/g$a;->OpenInBrowser:Lx6/g$a;

    .line 169
    .line 170
    invoke-direct {p2, p1, v0}, Lx6/g$b$b;-><init>(Ljava/lang/String;Lx6/g$a;)V

    .line 171
    .line 172
    .line 173
    return-object p2

    .line 174
    :cond_8
    const-string v1, "twitter.com"

    .line 175
    .line 176
    invoke-static {p1, v1, v2, v3, v4}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    if-nez v1, :cond_16

    .line 181
    .line 182
    const-string v1, "facebook.com"

    .line 183
    .line 184
    invoke-static {p1, v1, v2, v3, v4}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    if-nez v1, :cond_16

    .line 189
    .line 190
    const-string v1, "report_playback"

    .line 191
    .line 192
    invoke-static {p1, v1, v2, v3, v4}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v1

    .line 196
    if-nez v1, :cond_16

    .line 197
    .line 198
    const-string v1, "channel"

    .line 199
    .line 200
    invoke-static {p1, v1, v2, v3, v4}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    if-nez v1, :cond_16

    .line 205
    .line 206
    const-string v1, "wa.me"

    .line 207
    .line 208
    invoke-static {p1, v1, v2, v3, v4}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    if-nez v1, :cond_16

    .line 213
    .line 214
    const-string v1, "sharer.kakao.com"

    .line 215
    .line 216
    invoke-static {p1, v1, v2, v3, v4}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v1

    .line 220
    if-nez v1, :cond_16

    .line 221
    .line 222
    const-string v1, "feature=emb_logo"

    .line 223
    .line 224
    invoke-static {p1, v1, v2, v3, v4}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v1

    .line 228
    if-eqz v1, :cond_9

    .line 229
    .line 230
    goto/16 :goto_4

    .line 231
    .line 232
    :cond_9
    const-string v1, "feature=emb_share"

    .line 233
    .line 234
    invoke-static {p1, v1, v2, v3, v4}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    if-eqz v1, :cond_a

    .line 239
    .line 240
    new-instance p2, Lx6/g$b$b;

    .line 241
    .line 242
    sget-object v0, Lx6/g;->a:Lx6/g;

    .line 243
    .line 244
    invoke-virtual {v0, p1}, Lx6/g;->a(Ljava/lang/String;)Lx6/g$a;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-direct {p2, p1, v0}, Lx6/g$b$b;-><init>(Ljava/lang/String;Lx6/g$a;)V

    .line 249
    .line 250
    .line 251
    return-object p2

    .line 252
    :cond_a
    const-string v1, "https://youtube.com/watch?v="

    .line 253
    .line 254
    invoke-static {p1, v1, v2, v3, v4}, LN8/o;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    const-string v5, "?"

    .line 259
    .line 260
    const-string v6, "substring(...)"

    .line 261
    .line 262
    if-eqz v1, :cond_b

    .line 263
    .line 264
    const/16 p2, 0x1c

    .line 265
    .line 266
    invoke-virtual {p1, p2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    invoke-static {p1, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    goto/16 :goto_2

    .line 274
    .line 275
    :cond_b
    const-string v1, "https://www.youtube.com/watch?v="

    .line 276
    .line 277
    invoke-static {p1, v1, v2, v3, v4}, LN8/o;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v1

    .line 281
    if-eqz v1, :cond_c

    .line 282
    .line 283
    const/16 p2, 0x20

    .line 284
    .line 285
    invoke-virtual {p1, p2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    invoke-static {p1, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    goto/16 :goto_2

    .line 293
    .line 294
    :cond_c
    const-string v1, "https://m.youtube.com/watch?v="

    .line 295
    .line 296
    invoke-static {p1, v1, v2, v3, v4}, LN8/o;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result v1

    .line 300
    if-eqz v1, :cond_d

    .line 301
    .line 302
    const/16 p2, 0x1e

    .line 303
    .line 304
    invoke-virtual {p1, p2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    invoke-static {p1, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    goto/16 :goto_2

    .line 312
    .line 313
    :cond_d
    const-string v1, "https://youtu.be/"

    .line 314
    .line 315
    invoke-static {p1, v1, v2, v3, v4}, LN8/o;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v6

    .line 319
    if-eqz v6, :cond_e

    .line 320
    .line 321
    invoke-static {p1, v1}, LN8/o;->s0(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object p1

    .line 325
    invoke-static {p1, v5, v4, v3, v4}, LN8/o;->Y0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object p1

    .line 329
    goto :goto_2

    .line 330
    :cond_e
    const-string v1, "https://youtube.com/shorts/"

    .line 331
    .line 332
    invoke-static {p1, v1, v2, v3, v4}, LN8/o;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v1

    .line 336
    if-eqz v1, :cond_f

    .line 337
    .line 338
    sget-object v1, Lx6/g;->a:Lx6/g;

    .line 339
    .line 340
    invoke-virtual {v1, p1, p2}, Lx6/g;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object p1

    .line 344
    goto :goto_2

    .line 345
    :cond_f
    const-string v1, "https://www.youtube.com/shorts/"

    .line 346
    .line 347
    invoke-static {p1, v1, v2, v3, v4}, LN8/o;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v1

    .line 351
    if-eqz v1, :cond_10

    .line 352
    .line 353
    sget-object v1, Lx6/g;->a:Lx6/g;

    .line 354
    .line 355
    invoke-virtual {v1, p1, p2}, Lx6/g;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object p1

    .line 359
    goto :goto_2

    .line 360
    :cond_10
    const-string v1, "https://m.youtube.com/shorts/"

    .line 361
    .line 362
    invoke-static {p1, v1, v2, v3, v4}, LN8/o;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    move-result v1

    .line 366
    if-eqz v1, :cond_11

    .line 367
    .line 368
    sget-object v1, Lx6/g;->a:Lx6/g;

    .line 369
    .line 370
    invoke-virtual {v1, p1, p2}, Lx6/g;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object p1

    .line 374
    goto :goto_2

    .line 375
    :cond_11
    const-string p2, "https://youtube.com/live/"

    .line 376
    .line 377
    invoke-static {p1, p2, v2, v3, v4}, LN8/o;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 378
    .line 379
    .line 380
    move-result p2

    .line 381
    const-string v1, "live"

    .line 382
    .line 383
    if-eqz p2, :cond_12

    .line 384
    .line 385
    sget-object p2, Lx6/g;->a:Lx6/g;

    .line 386
    .line 387
    invoke-virtual {p2, p1, v1}, Lx6/g;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object p1

    .line 391
    goto :goto_2

    .line 392
    :cond_12
    const-string p2, "https://www.youtube.com/live/"

    .line 393
    .line 394
    invoke-static {p1, p2, v2, v3, v4}, LN8/o;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 395
    .line 396
    .line 397
    move-result p2

    .line 398
    if-eqz p2, :cond_13

    .line 399
    .line 400
    sget-object p2, Lx6/g;->a:Lx6/g;

    .line 401
    .line 402
    invoke-virtual {p2, p1, v1}, Lx6/g;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object p1

    .line 406
    goto :goto_2

    .line 407
    :cond_13
    const-string p2, "https://m.youtube.com/live/"

    .line 408
    .line 409
    invoke-static {p1, p2, v2, v3, v4}, LN8/o;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    move-result p2

    .line 413
    if-eqz p2, :cond_14

    .line 414
    .line 415
    sget-object p2, Lx6/g;->a:Lx6/g;

    .line 416
    .line 417
    invoke-virtual {p2, p1, v1}, Lx6/g;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object p1

    .line 421
    goto :goto_2

    .line 422
    :cond_14
    move-object p1, v4

    .line 423
    :goto_2
    if-eqz p1, :cond_15

    .line 424
    .line 425
    const-string p2, "&"

    .line 426
    .line 427
    invoke-static {p1, p2, v4, v3, v4}, LN8/o;->Y0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object p1

    .line 431
    if-eqz p1, :cond_15

    .line 432
    .line 433
    invoke-static {p1, v5, v4, v3, v4}, LN8/o;->Y0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object p1

    .line 437
    if-eqz p1, :cond_15

    .line 438
    .line 439
    new-instance p2, Lx6/g$b$c;

    .line 440
    .line 441
    sget-object v1, Lx6/f;->a:Lx6/f;

    .line 442
    .line 443
    const-string v2, "t"

    .line 444
    .line 445
    invoke-virtual {v0, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v0

    .line 449
    invoke-virtual {v1, v0}, Lx6/f;->a(Ljava/lang/String;)F

    .line 450
    .line 451
    .line 452
    move-result v0

    .line 453
    invoke-direct {p2, p1, v0}, Lx6/g$b$c;-><init>(Ljava/lang/String;F)V

    .line 454
    .line 455
    .line 456
    goto :goto_3

    .line 457
    :cond_15
    sget-object p2, Lx6/g$b$a;->a:Lx6/g$b$a;

    .line 458
    .line 459
    :goto_3
    return-object p2

    .line 460
    :cond_16
    :goto_4
    new-instance p2, Lx6/g$b$b;

    .line 461
    .line 462
    sget-object v0, Lx6/g$a;->OpenInBrowser:Lx6/g$a;

    .line 463
    .line 464
    invoke-direct {p2, p1, v0}, Lx6/g$b$b;-><init>(Ljava/lang/String;Lx6/g$a;)V

    .line 465
    .line 466
    .line 467
    return-object p2

    .line 468
    :cond_17
    :goto_5
    new-instance p2, Lx6/g$b$b;

    .line 469
    .line 470
    sget-object v0, Lx6/g$a;->OpenInBrowser:Lx6/g$a;

    .line 471
    .line 472
    invoke-direct {p2, p1, v0}, Lx6/g$b$b;-><init>(Ljava/lang/String;Lx6/g$a;)V

    .line 473
    .line 474
    .line 475
    return-object p2
.end method
