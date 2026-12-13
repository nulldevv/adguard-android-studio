.class public final Lo2/H0;
.super Ljava/lang/Object;
.source "SettingsCatalog.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lo2/y0;",
        "Lo2/l;",
        "store",
        "Lo2/s0;",
        "a",
        "(Lo2/y0;Lo2/l;)Lo2/s0;",
        "base_mobileRelease"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static final a(Lo2/y0;Lo2/l;)Lo2/s0;
    .locals 13

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "store"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lo2/l;->a()Lo2/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0}, Lo2/y0;->e()Lo2/A0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lo2/h;->c(Lo2/A0;)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0}, Lo2/y0;->a()Lo2/t0;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    instance-of v2, v1, Lo2/t0$b;

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    check-cast v1, Lo2/t0$b;

    .line 33
    .line 34
    invoke-virtual {v1}, Lo2/t0$b;->b()Lo2/t0$f;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    instance-of v2, v1, Lo2/t0$e;

    .line 40
    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    check-cast v1, Lo2/t0$e;

    .line 44
    .line 45
    invoke-virtual {v1}, Lo2/t0$e;->b()Lo2/t0$f;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    instance-of v2, v1, Lo2/t0$g;

    .line 51
    .line 52
    if-eqz v2, :cond_2

    .line 53
    .line 54
    check-cast v1, Lo2/t0$g;

    .line 55
    .line 56
    invoke-virtual {v1}, Lo2/t0$g;->a()Lo2/t0$f;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    instance-of v2, v1, Lo2/t0$a;

    .line 62
    .line 63
    if-eqz v2, :cond_3

    .line 64
    .line 65
    :goto_0
    move-object v1, v3

    .line 66
    goto :goto_1

    .line 67
    :cond_3
    instance-of v1, v1, Lo2/t0$d;

    .line 68
    .line 69
    if-eqz v1, :cond_b

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :goto_1
    if-eqz v1, :cond_4

    .line 73
    .line 74
    invoke-virtual {v1}, Lo2/t0$f;->b()Lt7/a;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    if-eqz v1, :cond_4

    .line 79
    .line 80
    invoke-interface {v1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Ljava/lang/Boolean;

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_4
    move-object v1, v3

    .line 88
    :goto_2
    if-nez v0, :cond_5

    .line 89
    .line 90
    move-object v5, v1

    .line 91
    goto :goto_3

    .line 92
    :cond_5
    move-object v5, v0

    .line 93
    :goto_3
    new-instance v0, Lo2/s0;

    .line 94
    .line 95
    invoke-virtual {p0}, Lo2/y0;->c()Lo2/p0;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    if-eqz v1, :cond_6

    .line 100
    .line 101
    invoke-virtual {v1}, Lo2/p0;->h()Lt7/a;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    if-eqz v1, :cond_6

    .line 106
    .line 107
    invoke-interface {v1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    check-cast v1, Lo2/F0;

    .line 112
    .line 113
    move-object v6, v1

    .line 114
    goto :goto_4

    .line 115
    :cond_6
    move-object v6, v3

    .line 116
    :goto_4
    invoke-virtual {p0}, Lo2/y0;->c()Lo2/p0;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    if-eqz v1, :cond_7

    .line 121
    .line 122
    invoke-virtual {v1}, Lo2/p0;->e()Lt7/a;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    if-eqz v1, :cond_7

    .line 127
    .line 128
    invoke-interface {v1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    check-cast v1, Lo2/F0;

    .line 133
    .line 134
    move-object v7, v1

    .line 135
    goto :goto_5

    .line 136
    :cond_7
    move-object v7, v3

    .line 137
    :goto_5
    invoke-virtual {p0}, Lo2/y0;->c()Lo2/p0;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    if-eqz v1, :cond_8

    .line 142
    .line 143
    invoke-virtual {v1}, Lo2/p0;->a()Lkotlin/jvm/functions/Function1;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    if-eqz v1, :cond_8

    .line 148
    .line 149
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 150
    .line 151
    invoke-static {v5, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    check-cast v1, LX4/a;

    .line 164
    .line 165
    move-object v8, v1

    .line 166
    goto :goto_6

    .line 167
    :cond_8
    move-object v8, v3

    .line 168
    :goto_6
    invoke-virtual {p0}, Lo2/y0;->c()Lo2/p0;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    if-eqz v1, :cond_9

    .line 173
    .line 174
    invoke-virtual {v1}, Lo2/p0;->f()Lt7/a;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    if-eqz v1, :cond_9

    .line 179
    .line 180
    invoke-interface {v1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    check-cast v1, Lo2/r0;

    .line 185
    .line 186
    move-object v9, v1

    .line 187
    goto :goto_7

    .line 188
    :cond_9
    move-object v9, v3

    .line 189
    :goto_7
    invoke-virtual {p0}, Lo2/y0;->c()Lo2/p0;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    if-eqz v1, :cond_a

    .line 194
    .line 195
    invoke-virtual {v1}, Lo2/p0;->b()Lt7/a;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    if-eqz v1, :cond_a

    .line 200
    .line 201
    invoke-interface {v1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    move-object v3, v1

    .line 206
    check-cast v3, Lo2/n0;

    .line 207
    .line 208
    :cond_a
    move-object v10, v3

    .line 209
    invoke-virtual {p1}, Lo2/l;->b()Lo2/j;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    invoke-virtual {p0}, Lo2/y0;->e()Lo2/A0;

    .line 214
    .line 215
    .line 216
    move-result-object p0

    .line 217
    invoke-virtual {p1, p0}, Lo2/j;->d(Lo2/A0;)J

    .line 218
    .line 219
    .line 220
    move-result-wide v11

    .line 221
    move-object v4, v0

    .line 222
    invoke-direct/range {v4 .. v12}, Lo2/s0;-><init>(Ljava/lang/Boolean;Lo2/F0;Lo2/F0;LX4/a;Lo2/r0;Lo2/n0;J)V

    .line 223
    .line 224
    .line 225
    return-object v0

    .line 226
    :cond_b
    new-instance p0, Le7/l;

    .line 227
    .line 228
    invoke-direct {p0}, Le7/l;-><init>()V

    .line 229
    .line 230
    .line 231
    throw p0
.end method
