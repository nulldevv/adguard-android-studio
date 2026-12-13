.class public final Lo2/r;
.super Ljava/lang/Object;
.source "ExtensionsCatalog.kt"

# interfaces
.implements Lo2/G0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0015\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lo2/r;",
        "Lo2/G0;",
        "LC/d;",
        "extensionsManager",
        "LK0/a;",
        "plusManager",
        "LF5/f;",
        "localization",
        "<init>",
        "(LC/d;LK0/a;LF5/f;)V",
        "",
        "Lo2/y0;",
        "a",
        "()Ljava/util/List;",
        "e",
        "LC/d;",
        "i",
        "LK0/a;",
        "j",
        "LF5/f;",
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
.field public final e:LC/d;

.field public final i:LK0/a;

.field public final j:LF5/f;


# direct methods
.method public constructor <init>(LC/d;LK0/a;LF5/f;)V
    .locals 1

    .line 1
    const-string v0, "extensionsManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "plusManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "localization"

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
    iput-object p1, p0, Lo2/r;->e:LC/d;

    .line 20
    .line 21
    iput-object p2, p0, Lo2/r;->i:LK0/a;

    .line 22
    .line 23
    iput-object p3, p0, Lo2/r;->j:LF5/f;

    .line 24
    .line 25
    return-void
.end method

.method public static final synthetic c(Lo2/r;)LC/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/r;->e:LC/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Lo2/r;)LF5/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/r;->j:LF5/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(Lo2/r;)LK0/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/r;->i:LK0/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 24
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
    iget-object v1, v0, Lo2/r;->e:LC/d;

    .line 4
    .line 5
    invoke-interface {v1}, LC/d;->U8()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_5

    .line 23
    .line 24
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    check-cast v3, LC/a;

    .line 29
    .line 30
    invoke-virtual {v3}, LC/a;->d()LC/c;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {v4}, LC/c;->j()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    const/4 v5, 0x0

    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    goto/16 :goto_3

    .line 42
    .line 43
    :cond_1
    invoke-virtual {v3}, LC/a;->d()LC/c;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    invoke-virtual {v6}, LC/c;->o()Ljava/lang/Boolean;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 52
    .line 53
    invoke-static {v6, v7}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    if-eqz v6, :cond_2

    .line 58
    .line 59
    sget v6, Le/l;->k6:I

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    sget v6, Le/l;->j6:I

    .line 63
    .line 64
    :goto_1
    new-instance v9, Lo2/A0$a;

    .line 65
    .line 66
    invoke-direct {v9, v4}, Lo2/A0$a;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    sget-object v8, Lo2/u0;->a:Lo2/u0;

    .line 70
    .line 71
    invoke-virtual {v8}, Lo2/u0;->d()Lo2/v0;

    .line 72
    .line 73
    .line 74
    move-result-object v10

    .line 75
    new-instance v11, Lo2/F0$f;

    .line 76
    .line 77
    invoke-virtual {v3}, LC/a;->d()LC/c;

    .line 78
    .line 79
    .line 80
    move-result-object v8

    .line 81
    iget-object v12, v0, Lo2/r;->j:LF5/f;

    .line 82
    .line 83
    invoke-virtual {v8, v12}, LC/c;->g(LF5/f;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    if-nez v8, :cond_3

    .line 88
    .line 89
    move-object v8, v4

    .line 90
    :cond_3
    invoke-direct {v11, v8, v4}, Lo2/F0$f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    new-instance v23, Lo2/p0;

    .line 94
    .line 95
    new-instance v13, Lo2/r$a;

    .line 96
    .line 97
    invoke-direct {v13, v6, v3, v0}, Lo2/r$a;-><init>(ILC/a;Lo2/r;)V

    .line 98
    .line 99
    .line 100
    new-instance v15, Lo2/r$b;

    .line 101
    .line 102
    invoke-direct {v15, v0}, Lo2/r$b;-><init>(Lo2/r;)V

    .line 103
    .line 104
    .line 105
    sget-object v6, Lz1/p;->ExtensionsEnabled:Lz1/p;

    .line 106
    .line 107
    invoke-static {v6}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 108
    .line 109
    .line 110
    move-result-object v19

    .line 111
    const/16 v21, 0xba

    .line 112
    .line 113
    const/16 v22, 0x0

    .line 114
    .line 115
    const/4 v14, 0x0

    .line 116
    const/16 v16, 0x0

    .line 117
    .line 118
    const/16 v17, 0x0

    .line 119
    .line 120
    const/16 v18, 0x0

    .line 121
    .line 122
    const/16 v20, 0x0

    .line 123
    .line 124
    move-object/from16 v12, v23

    .line 125
    .line 126
    invoke-direct/range {v12 .. v22}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v3}, LC/a;->d()LC/c;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    invoke-virtual {v3}, LC/c;->k()Ljava/lang/Boolean;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    invoke-static {v3, v7}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    if-eqz v3, :cond_4

    .line 142
    .line 143
    new-instance v3, Lo2/F0$g;

    .line 144
    .line 145
    sget v6, Le/l;->Bi:I

    .line 146
    .line 147
    const/4 v7, 0x2

    .line 148
    invoke-direct {v3, v6, v5, v7, v5}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 149
    .line 150
    .line 151
    move-object v13, v3

    .line 152
    goto :goto_2

    .line 153
    :cond_4
    move-object v13, v5

    .line 154
    :goto_2
    new-instance v3, Lo2/t0$e;

    .line 155
    .line 156
    new-instance v5, Lo2/B0;

    .line 157
    .line 158
    sget v6, Le/f;->E4:I

    .line 159
    .line 160
    new-instance v7, Lo2/r$c;

    .line 161
    .line 162
    invoke-direct {v7, v4}, Lo2/r$c;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    invoke-direct {v5, v6, v7}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;)V

    .line 166
    .line 167
    .line 168
    new-instance v6, Lo2/t0$f;

    .line 169
    .line 170
    new-instance v7, Lo2/r$d;

    .line 171
    .line 172
    invoke-direct {v7, v0, v4}, Lo2/r$d;-><init>(Lo2/r;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    new-instance v8, Lo2/r$e;

    .line 176
    .line 177
    invoke-direct {v8, v0, v4}, Lo2/r$e;-><init>(Lo2/r;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-direct {v6, v7, v8}, Lo2/t0$f;-><init>(Lt7/a;Lkotlin/jvm/functions/Function2;)V

    .line 181
    .line 182
    .line 183
    invoke-direct {v3, v5, v6}, Lo2/t0$e;-><init>(Lo2/B0;Lo2/t0$f;)V

    .line 184
    .line 185
    .line 186
    new-instance v5, Lo2/y0;

    .line 187
    .line 188
    const/16 v19, 0x268

    .line 189
    .line 190
    const/16 v20, 0x0

    .line 191
    .line 192
    const/4 v12, 0x0

    .line 193
    const/4 v14, 0x0

    .line 194
    const/4 v15, 0x0

    .line 195
    const/16 v18, 0x0

    .line 196
    .line 197
    move-object v8, v5

    .line 198
    move-object/from16 v16, v3

    .line 199
    .line 200
    move-object/from16 v17, v23

    .line 201
    .line 202
    invoke-direct/range {v8 .. v20}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 203
    .line 204
    .line 205
    :goto_3
    if-eqz v5, :cond_0

    .line 206
    .line 207
    invoke-interface {v2, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    goto/16 :goto_0

    .line 211
    .line 212
    :cond_5
    return-object v2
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
