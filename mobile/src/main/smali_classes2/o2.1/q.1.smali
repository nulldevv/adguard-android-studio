.class public final Lo2/q;
.super Ljava/lang/Object;
.source "EntityAdapter.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u001a\'\u0010\u0006\u001a\u0006\u0012\u0002\u0008\u00030\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a#\u0010\n\u001a\u00020\t*\u0006\u0012\u0002\u0008\u00030\u00052\n\u0010\u0008\u001a\u0006\u0012\u0002\u0008\u00030\u0005H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lo2/y0;",
        "Lo2/z0;",
        "host",
        "Lo2/s0;",
        "snapshot",
        "LN4/S;",
        "a",
        "(Lo2/y0;Lo2/z0;Lo2/s0;)LN4/S;",
        "fresh",
        "",
        "b",
        "(LN4/S;LN4/S;)Z",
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
.method public static final a(Lo2/y0;Lo2/z0;Lo2/s0;)LN4/S;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo2/y0;",
            "Lo2/z0;",
            "Lo2/s0;",
            ")",
            "LN4/S<",
            "*>;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "host"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "snapshot"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lo2/y0;->a()Lo2/t0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    instance-of v1, v0, Lo2/t0$d;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    new-instance v1, Lo2/F;

    .line 25
    .line 26
    check-cast v0, Lo2/t0$d;

    .line 27
    .line 28
    invoke-virtual {v0}, Lo2/t0$d;->a()Lo2/B0;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-direct {v1, p0, p1, v0, p2}, Lo2/F;-><init>(Lo2/y0;Lo2/z0;Lo2/B0;Lo2/s0;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    instance-of v1, v0, Lo2/t0$g;

    .line 37
    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    new-instance v1, Lo2/J;

    .line 41
    .line 42
    check-cast v0, Lo2/t0$g;

    .line 43
    .line 44
    invoke-virtual {v0}, Lo2/t0$g;->a()Lo2/t0$f;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    const/16 v8, 0x10

    .line 49
    .line 50
    const/4 v9, 0x0

    .line 51
    const/4 v7, 0x0

    .line 52
    move-object v2, v1

    .line 53
    move-object v3, p0

    .line 54
    move-object v4, p1

    .line 55
    move-object v6, p2

    .line 56
    invoke-direct/range {v2 .. v9}, Lo2/J;-><init>(Lo2/y0;Lo2/z0;Lo2/t0$f;Lo2/s0;LC5/a;ILkotlin/jvm/internal/h;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    instance-of v1, v0, Lo2/t0$e;

    .line 61
    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    new-instance v1, Lo2/H;

    .line 65
    .line 66
    move-object v5, v0

    .line 67
    check-cast v5, Lo2/t0$e;

    .line 68
    .line 69
    const/16 v8, 0x10

    .line 70
    .line 71
    const/4 v9, 0x0

    .line 72
    const/4 v7, 0x0

    .line 73
    move-object v2, v1

    .line 74
    move-object v3, p0

    .line 75
    move-object v4, p1

    .line 76
    move-object v6, p2

    .line 77
    invoke-direct/range {v2 .. v9}, Lo2/H;-><init>(Lo2/y0;Lo2/z0;Lo2/t0$e;Lo2/s0;LC5/a;ILkotlin/jvm/internal/h;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    instance-of v1, v0, Lo2/t0$a;

    .line 82
    .line 83
    if-eqz v1, :cond_3

    .line 84
    .line 85
    new-instance v1, Lo2/B;

    .line 86
    .line 87
    check-cast v0, Lo2/t0$a;

    .line 88
    .line 89
    invoke-virtual {v0}, Lo2/t0$a;->a()Lo2/t0$c;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-direct {v1, p0, p1, v0, p2}, Lo2/B;-><init>(Lo2/y0;Lo2/z0;Lo2/t0$c;Lo2/s0;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_3
    instance-of v1, v0, Lo2/t0$b;

    .line 98
    .line 99
    if-eqz v1, :cond_5

    .line 100
    .line 101
    new-instance v1, Lo2/D;

    .line 102
    .line 103
    move-object v5, v0

    .line 104
    check-cast v5, Lo2/t0$b;

    .line 105
    .line 106
    const/16 v8, 0x10

    .line 107
    .line 108
    const/4 v9, 0x0

    .line 109
    const/4 v7, 0x0

    .line 110
    move-object v2, v1

    .line 111
    move-object v3, p0

    .line 112
    move-object v4, p1

    .line 113
    move-object v6, p2

    .line 114
    invoke-direct/range {v2 .. v9}, Lo2/D;-><init>(Lo2/y0;Lo2/z0;Lo2/t0$b;Lo2/s0;LC5/a;ILkotlin/jvm/internal/h;)V

    .line 115
    .line 116
    .line 117
    :goto_0
    invoke-interface {p1}, Lo2/z0;->h()Ljava/util/Map;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p0}, Lo2/y0;->e()Lo2/A0;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    check-cast p2, LN4/S;

    .line 130
    .line 131
    if-eqz p2, :cond_4

    .line 132
    .line 133
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    if-ne v0, v2, :cond_4

    .line 142
    .line 143
    invoke-static {p2, v1}, Lo2/q;->b(LN4/S;LN4/S;)Z

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-eqz v0, :cond_4

    .line 148
    .line 149
    return-object p2

    .line 150
    :cond_4
    invoke-virtual {p0}, Lo2/y0;->e()Lo2/A0;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    invoke-interface {p1, p0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    return-object v1

    .line 158
    :cond_5
    new-instance p0, Le7/l;

    .line 159
    .line 160
    invoke-direct {p0}, Le7/l;-><init>()V

    .line 161
    .line 162
    .line 163
    throw p0
.end method

.method public static final b(LN4/S;LN4/S;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN4/S<",
            "*>;",
            "LN4/S<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Lo2/D0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p0, Lo2/D0;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p0, v1

    .line 10
    :goto_0
    const/4 v0, 0x0

    .line 11
    if-nez p0, :cond_1

    .line 12
    .line 13
    return v0

    .line 14
    :cond_1
    instance-of v2, p1, Lo2/D0;

    .line 15
    .line 16
    if-eqz v2, :cond_2

    .line 17
    .line 18
    move-object v1, p1

    .line 19
    check-cast v1, Lo2/D0;

    .line 20
    .line 21
    :cond_2
    if-nez v1, :cond_3

    .line 22
    .line 23
    return v0

    .line 24
    :cond_3
    invoke-interface {p0}, Lo2/D0;->b()Lo2/y0;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-interface {v1}, Lo2/D0;->b()Lo2/y0;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {p1}, Lo2/y0;->e()Lo2/A0;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v2}, Lo2/y0;->e()Lo2/A0;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_4

    .line 45
    .line 46
    invoke-virtual {p1}, Lo2/y0;->b()Lo2/v0;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v2}, Lo2/y0;->b()Lo2/v0;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_4

    .line 59
    .line 60
    invoke-virtual {p1}, Lo2/y0;->j()Lo2/F0;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v2}, Lo2/y0;->j()Lo2/F0;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_4

    .line 73
    .line 74
    invoke-virtual {p1}, Lo2/y0;->i()Lo2/F0;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v2}, Lo2/y0;->i()Lo2/F0;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-eqz v3, :cond_4

    .line 87
    .line 88
    invoke-virtual {p1}, Lo2/y0;->g()Lo2/F0;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-virtual {v2}, Lo2/y0;->g()Lo2/F0;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    if-eqz v3, :cond_4

    .line 101
    .line 102
    invoke-virtual {p1}, Lo2/y0;->d()Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-virtual {v2}, Lo2/y0;->d()Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    if-eqz v3, :cond_4

    .line 115
    .line 116
    invoke-virtual {p1}, Lo2/y0;->f()Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-virtual {v2}, Lo2/y0;->f()Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    if-eqz v3, :cond_4

    .line 129
    .line 130
    invoke-virtual {p1}, Lo2/y0;->h()Z

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    invoke-virtual {v2}, Lo2/y0;->h()Z

    .line 135
    .line 136
    .line 137
    move-result v4

    .line 138
    if-ne v3, v4, :cond_4

    .line 139
    .line 140
    invoke-virtual {p1}, Lo2/y0;->a()Lo2/t0;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-virtual {v2}, Lo2/y0;->a()Lo2/t0;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    if-eqz p1, :cond_4

    .line 153
    .line 154
    invoke-interface {p0}, Lo2/D0;->a()Lo2/s0;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-interface {v1}, Lo2/D0;->a()Lo2/s0;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result p0

    .line 166
    if-eqz p0, :cond_4

    .line 167
    .line 168
    const/4 v0, 0x1

    .line 169
    :cond_4
    return v0
.end method
