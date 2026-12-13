.class public final Ly/b;
.super Ljava/lang/Object;
.source "DnsFilterInfo.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0016\n\u0002\u0010\u0008\n\u0002\u0008\n\u0018\u0000 \"2\u00020\u0001:\u0001\u000bB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\u000b\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000c\u001a\u0004\u0008\u000f\u0010\rR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u000c\u001a\u0004\u0008\u0010\u0010\r\"\u0004\u0008\u0011\u0010\u0012R\"\u0010\u0008\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010\u000c\u001a\u0004\u0008\u0013\u0010\r\"\u0004\u0008\u0014\u0010\u0012R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010\u000c\u001a\u0004\u0008\u0016\u0010\r\"\u0004\u0008\u0017\u0010\u0012R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010\u000c\u001a\u0004\u0008\u000e\u0010\r\"\u0004\u0008\u0018\u0010\u0012R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001d\"\u0004\u0008\u001e\u0010\u001fR\u0013\u0010!\u001a\u0004\u0018\u00010\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008\u0015\u0010\r\u00a8\u0006#"
    }
    d2 = {
        "Ly/b;",
        "",
        "",
        "content",
        "url",
        "title",
        "description",
        "version",
        "homepage",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
        "a",
        "Ljava/lang/String;",
        "()Ljava/lang/String;",
        "b",
        "d",
        "c",
        "f",
        "(Ljava/lang/String;)V",
        "getHomepage",
        "setHomepage",
        "e",
        "getVersion",
        "setVersion",
        "setDescription",
        "",
        "g",
        "I",
        "getCount",
        "()I",
        "setCount",
        "(I)V",
        "count",
        "validSubscriptionUrlOrNull",
        "h",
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
.field public static final h:Ly/b$a;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ly/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ly/b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ly/b;->h:Ly/b$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v7, 0x0

    .line 8
    const/4 v8, 0x1

    .line 9
    const-string v3, "content"

    .line 10
    .line 11
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string/jumbo v3, "url"

    .line 15
    .line 16
    .line 17
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v1, v0, Ly/b;->a:Ljava/lang/String;

    .line 24
    .line 25
    iput-object v2, v0, Ly/b;->b:Ljava/lang/String;

    .line 26
    .line 27
    const-string v9, ""

    .line 28
    .line 29
    iput-object v9, v0, Ly/b;->c:Ljava/lang/String;

    .line 30
    .line 31
    iput-object v9, v0, Ly/b;->d:Ljava/lang/String;

    .line 32
    .line 33
    iput-object v9, v0, Ly/b;->e:Ljava/lang/String;

    .line 34
    .line 35
    iput-object v9, v0, Ly/b;->f:Ljava/lang/String;

    .line 36
    .line 37
    const-string v2, "\r\n"

    .line 38
    .line 39
    const-string v3, "\r"

    .line 40
    .line 41
    const-string v4, "\n"

    .line 42
    .line 43
    filled-new-array {v4, v2, v3}, [Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    const/4 v5, 0x2

    .line 48
    const/4 v6, 0x0

    .line 49
    const/4 v3, 0x0

    .line 50
    const/16 v4, 0x14

    .line 51
    .line 52
    invoke-static/range {v1 .. v6}, LN8/o;->D0(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    new-instance v2, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-eqz v3, :cond_2

    .line 70
    .line 71
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    move-object v10, v3

    .line 76
    check-cast v10, Ljava/lang/String;

    .line 77
    .line 78
    new-array v11, v8, [C

    .line 79
    .line 80
    const/16 v3, 0x3a

    .line 81
    .line 82
    aput-char v3, v11, v7

    .line 83
    .line 84
    const/4 v14, 0x2

    .line 85
    const/4 v15, 0x0

    .line 86
    const/4 v12, 0x0

    .line 87
    const/4 v13, 0x2

    .line 88
    invoke-static/range {v10 .. v15}, LN8/o;->C0(Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    const/4 v5, 0x2

    .line 97
    if-eq v4, v5, :cond_1

    .line 98
    .line 99
    const/4 v3, 0x0

    .line 100
    goto :goto_1

    .line 101
    :cond_1
    new-instance v4, Le7/n;

    .line 102
    .line 103
    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    check-cast v5, Ljava/lang/String;

    .line 108
    .line 109
    invoke-static {v5}, LN8/o;->c1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    invoke-interface {v3, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    check-cast v3, Ljava/lang/String;

    .line 122
    .line 123
    invoke-static {v3}, LN8/o;->c1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    invoke-direct {v4, v5, v3}, Le7/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    move-object v3, v4

    .line 135
    :goto_1
    if-eqz v3, :cond_0

    .line 136
    .line 137
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_2
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    move-object v2, v9

    .line 146
    move-object v3, v2

    .line 147
    move-object v4, v3

    .line 148
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 149
    .line 150
    .line 151
    move-result v5

    .line 152
    if-eqz v5, :cond_7

    .line 153
    .line 154
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    check-cast v5, Le7/n;

    .line 159
    .line 160
    invoke-virtual {v5}, Le7/n;->a()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    check-cast v6, Ljava/lang/String;

    .line 165
    .line 166
    invoke-virtual {v5}, Le7/n;->b()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    check-cast v5, Ljava/lang/String;

    .line 171
    .line 172
    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    .line 173
    .line 174
    .line 175
    move-result v10

    .line 176
    sparse-switch v10, :sswitch_data_0

    .line 177
    .line 178
    .line 179
    goto :goto_2

    .line 180
    :sswitch_0
    const-string v10, "! Title"

    .line 181
    .line 182
    invoke-virtual {v6, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v6

    .line 186
    if-nez v6, :cond_3

    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_3
    move-object v9, v5

    .line 190
    goto :goto_2

    .line 191
    :sswitch_1
    const-string v10, "! Homepage"

    .line 192
    .line 193
    invoke-virtual {v6, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v6

    .line 197
    if-nez v6, :cond_4

    .line 198
    .line 199
    goto :goto_2

    .line 200
    :cond_4
    move-object v3, v5

    .line 201
    goto :goto_2

    .line 202
    :sswitch_2
    const-string v10, "! Description"

    .line 203
    .line 204
    invoke-virtual {v6, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v6

    .line 208
    if-nez v6, :cond_5

    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_5
    move-object v4, v5

    .line 212
    goto :goto_2

    .line 213
    :sswitch_3
    const-string v10, "! Version"

    .line 214
    .line 215
    invoke-virtual {v6, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v6

    .line 219
    if-nez v6, :cond_6

    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_6
    move-object v2, v5

    .line 223
    goto :goto_2

    .line 224
    :cond_7
    sget-object v1, Le7/E;->a:Le7/E;

    .line 225
    .line 226
    iget-object v1, v0, Ly/b;->a:Ljava/lang/String;

    .line 227
    .line 228
    move v5, v7

    .line 229
    :goto_3
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 230
    .line 231
    .line 232
    move-result v6

    .line 233
    if-ge v7, v6, :cond_9

    .line 234
    .line 235
    invoke-interface {v1, v7}, Ljava/lang/CharSequence;->charAt(I)C

    .line 236
    .line 237
    .line 238
    move-result v6

    .line 239
    const/16 v10, 0xa

    .line 240
    .line 241
    if-ne v6, v10, :cond_8

    .line 242
    .line 243
    add-int/2addr v5, v8

    .line 244
    :cond_8
    add-int/2addr v7, v8

    .line 245
    goto :goto_3

    .line 246
    :cond_9
    iput v5, v0, Ly/b;->g:I

    .line 247
    .line 248
    if-nez p3, :cond_a

    .line 249
    .line 250
    goto :goto_4

    .line 251
    :cond_a
    move-object/from16 v9, p3

    .line 252
    .line 253
    :goto_4
    iput-object v9, v0, Ly/b;->c:Ljava/lang/String;

    .line 254
    .line 255
    if-nez p5, :cond_b

    .line 256
    .line 257
    goto :goto_5

    .line 258
    :cond_b
    move-object/from16 v2, p5

    .line 259
    .line 260
    :goto_5
    iput-object v2, v0, Ly/b;->e:Ljava/lang/String;

    .line 261
    .line 262
    if-nez p6, :cond_c

    .line 263
    .line 264
    goto :goto_6

    .line 265
    :cond_c
    move-object/from16 v3, p6

    .line 266
    .line 267
    :goto_6
    iput-object v3, v0, Ly/b;->d:Ljava/lang/String;

    .line 268
    .line 269
    if-nez p4, :cond_d

    .line 270
    .line 271
    goto :goto_7

    .line 272
    :cond_d
    move-object/from16 v4, p4

    .line 273
    .line 274
    :goto_7
    iput-object v4, v0, Ly/b;->f:Ljava/lang/String;

    .line 275
    .line 276
    return-void

    .line 277
    :sswitch_data_0
    .sparse-switch
        -0x6eda6047 -> :sswitch_3
        -0x4e4851a3 -> :sswitch_2
        -0x130e56d3 -> :sswitch_1
        0xd19e979 -> :sswitch_0
    .end sparse-switch
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly/b;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly/b;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly/b;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly/b;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lx5/y;->a:Lx5/y;

    .line 2
    .line 3
    iget-object v1, p0, Ly/b;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lx5/y;->h(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Ly/b;->b:Ljava/lang/String;

    .line 14
    .line 15
    :goto_0
    return-object v0
.end method

.method public final f(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ly/b;->c:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method
