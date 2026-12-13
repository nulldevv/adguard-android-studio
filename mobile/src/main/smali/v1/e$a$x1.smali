.class public final Lv1/e$a$x1;
.super Lkotlin/jvm/internal/r;
.source "PlatformRespawnConfigurator.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv1/e$a;->a(Lv3/e;Lv3/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LP2/e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LP2/e;",
        "a",
        "()LP2/e;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lv3/e;


# direct methods
.method public constructor <init>(Lv3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv1/e$a$x1;->e:Lv3/e;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()LP2/e;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v16, LP2/e;

    .line 4
    .line 5
    iget-object v1, v0, Lv1/e$a$x1;->e:Lv3/e;

    .line 6
    .line 7
    const-class v2, Lcom/adguard/android/management/filtering/a;

    .line 8
    .line 9
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-virtual {v1, v2, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    move-object v2, v1

    .line 19
    check-cast v2, Lcom/adguard/android/management/filtering/a;

    .line 20
    .line 21
    iget-object v1, v0, Lv1/e$a$x1;->e:Lv3/e;

    .line 22
    .line 23
    const-class v4, Ly/c;

    .line 24
    .line 25
    invoke-static {v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v1, v4, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    move-object v4, v1

    .line 34
    check-cast v4, Ly/c;

    .line 35
    .line 36
    iget-object v1, v0, Lv1/e$a$x1;->e:Lv3/e;

    .line 37
    .line 38
    const-class v5, LI0/d;

    .line 39
    .line 40
    invoke-static {v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    invoke-virtual {v1, v5, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    move-object v5, v1

    .line 49
    check-cast v5, LI0/d;

    .line 50
    .line 51
    iget-object v1, v0, Lv1/e$a$x1;->e:Lv3/e;

    .line 52
    .line 53
    const-class v6, LY0/c;

    .line 54
    .line 55
    invoke-static {v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    invoke-virtual {v1, v6, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    move-object v6, v1

    .line 64
    check-cast v6, LY0/c;

    .line 65
    .line 66
    iget-object v1, v0, Lv1/e$a$x1;->e:Lv3/e;

    .line 67
    .line 68
    const-class v7, Ll1/a;

    .line 69
    .line 70
    invoke-static {v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    invoke-virtual {v1, v7, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    move-object v7, v1

    .line 79
    check-cast v7, Ll1/a;

    .line 80
    .line 81
    iget-object v1, v0, Lv1/e$a$x1;->e:Lv3/e;

    .line 82
    .line 83
    const-class v8, LZ0/a;

    .line 84
    .line 85
    invoke-static {v8}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 86
    .line 87
    .line 88
    move-result-object v8

    .line 89
    invoke-virtual {v1, v8, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    move-object v8, v1

    .line 94
    check-cast v8, LZ0/a;

    .line 95
    .line 96
    iget-object v1, v0, Lv1/e$a$x1;->e:Lv3/e;

    .line 97
    .line 98
    const-class v9, LJ/i;

    .line 99
    .line 100
    invoke-static {v9}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 101
    .line 102
    .line 103
    move-result-object v9

    .line 104
    invoke-virtual {v1, v9, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    move-object v9, v1

    .line 109
    check-cast v9, LJ/i;

    .line 110
    .line 111
    iget-object v1, v0, Lv1/e$a$x1;->e:Lv3/e;

    .line 112
    .line 113
    const-class v10, Lj1/c;

    .line 114
    .line 115
    invoke-static {v10}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 116
    .line 117
    .line 118
    move-result-object v10

    .line 119
    invoke-virtual {v1, v10, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    move-object v10, v1

    .line 124
    check-cast v10, Lj1/c;

    .line 125
    .line 126
    iget-object v1, v0, Lv1/e$a$x1;->e:Lv3/e;

    .line 127
    .line 128
    const-class v11, Lx/a;

    .line 129
    .line 130
    invoke-static {v11}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 131
    .line 132
    .line 133
    move-result-object v11

    .line 134
    invoke-virtual {v1, v11, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    move-object v11, v1

    .line 139
    check-cast v11, Lx/a;

    .line 140
    .line 141
    iget-object v1, v0, Lv1/e$a$x1;->e:Lv3/e;

    .line 142
    .line 143
    const-class v12, Lm3/e;

    .line 144
    .line 145
    invoke-static {v12}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 146
    .line 147
    .line 148
    move-result-object v12

    .line 149
    invoke-virtual {v1, v12, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    move-object v12, v1

    .line 154
    check-cast v12, Lm3/e;

    .line 155
    .line 156
    iget-object v1, v0, Lv1/e$a$x1;->e:Lv3/e;

    .line 157
    .line 158
    const-class v13, Lo2/a0;

    .line 159
    .line 160
    invoke-static {v13}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 161
    .line 162
    .line 163
    move-result-object v13

    .line 164
    invoke-virtual {v1, v13, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    move-object v13, v1

    .line 169
    check-cast v13, Lo2/a0;

    .line 170
    .line 171
    iget-object v1, v0, Lv1/e$a$x1;->e:Lv3/e;

    .line 172
    .line 173
    const-class v14, LJ3/t;

    .line 174
    .line 175
    invoke-static {v14}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 176
    .line 177
    .line 178
    move-result-object v14

    .line 179
    invoke-virtual {v1, v14, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    move-object v14, v1

    .line 184
    check-cast v14, LJ3/t;

    .line 185
    .line 186
    iget-object v1, v0, Lv1/e$a$x1;->e:Lv3/e;

    .line 187
    .line 188
    const-class v15, Lo2/l;

    .line 189
    .line 190
    invoke-static {v15}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 191
    .line 192
    .line 193
    move-result-object v15

    .line 194
    invoke-virtual {v1, v15, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    move-object v15, v1

    .line 199
    check-cast v15, Lo2/l;

    .line 200
    .line 201
    iget-object v1, v0, Lv1/e$a$x1;->e:Lv3/e;

    .line 202
    .line 203
    const-class v17, Lm3/N;

    .line 204
    .line 205
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual {v1, v0, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    check-cast v0, Lm3/N;

    .line 214
    .line 215
    move-object/from16 v1, v16

    .line 216
    .line 217
    move-object v3, v4

    .line 218
    move-object v4, v5

    .line 219
    move-object v5, v6

    .line 220
    move-object v6, v7

    .line 221
    move-object v7, v8

    .line 222
    move-object v8, v9

    .line 223
    move-object v9, v10

    .line 224
    move-object v10, v11

    .line 225
    move-object v11, v12

    .line 226
    move-object v12, v13

    .line 227
    move-object v13, v14

    .line 228
    move-object v14, v15

    .line 229
    move-object v15, v0

    .line 230
    invoke-direct/range {v1 .. v15}, LP2/e;-><init>(Lcom/adguard/android/management/filtering/a;Ly/c;LI0/d;LY0/c;Ll1/a;LZ0/a;LJ/i;Lj1/c;Lx/a;Lm3/e;Lo2/a0;LJ3/t;Lo2/l;Lm3/N;)V

    .line 231
    .line 232
    .line 233
    return-object v16
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv1/e$a$x1;->a()LP2/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
