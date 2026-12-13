.class public final Lv1/e$a$g;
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
        "LI2/U;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LI2/U;",
        "a",
        "()LI2/U;"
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
    iput-object p1, p0, Lv1/e$a$g;->e:Lv3/e;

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
.method public final a()LI2/U;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v16, LI2/U;

    .line 4
    .line 5
    iget-object v1, v0, Lv1/e$a$g;->e:Lv3/e;

    .line 6
    .line 7
    const-class v2, LK0/a;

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
    check-cast v2, LK0/a;

    .line 20
    .line 21
    iget-object v1, v0, Lv1/e$a$g;->e:Lv3/e;

    .line 22
    .line 23
    const-class v4, Lcom/adguard/android/management/filtering/a;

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
    check-cast v4, Lcom/adguard/android/management/filtering/a;

    .line 35
    .line 36
    iget-object v1, v0, Lv1/e$a$g;->e:Lv3/e;

    .line 37
    .line 38
    const-class v5, Ly/c;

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
    check-cast v5, Ly/c;

    .line 50
    .line 51
    iget-object v1, v0, Lv1/e$a$g;->e:Lv3/e;

    .line 52
    .line 53
    const-class v6, LH/x;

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
    check-cast v6, LH/x;

    .line 65
    .line 66
    iget-object v1, v0, Lv1/e$a$g;->e:Lv3/e;

    .line 67
    .line 68
    const-class v7, LQ0/a;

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
    check-cast v7, LQ0/a;

    .line 80
    .line 81
    iget-object v1, v0, Lv1/e$a$g;->e:Lv3/e;

    .line 82
    .line 83
    const-class v8, Ln0/b;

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
    check-cast v8, Ln0/b;

    .line 95
    .line 96
    iget-object v1, v0, Lv1/e$a$g;->e:Lv3/e;

    .line 97
    .line 98
    const-class v9, La1/a;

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
    check-cast v9, La1/a;

    .line 110
    .line 111
    iget-object v1, v0, Lv1/e$a$g;->e:Lv3/e;

    .line 112
    .line 113
    const-class v10, Lx/a;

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
    check-cast v10, Lx/a;

    .line 125
    .line 126
    iget-object v1, v0, Lv1/e$a$g;->e:Lv3/e;

    .line 127
    .line 128
    const-class v11, LK3/b;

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
    check-cast v11, LK3/b;

    .line 140
    .line 141
    iget-object v1, v0, Lv1/e$a$g;->e:Lv3/e;

    .line 142
    .line 143
    const-class v12, LB/b;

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
    check-cast v12, LB/b;

    .line 155
    .line 156
    iget-object v1, v0, Lv1/e$a$g;->e:Lv3/e;

    .line 157
    .line 158
    const-class v13, LD1/h;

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
    check-cast v13, LD1/h;

    .line 170
    .line 171
    iget-object v1, v0, Lv1/e$a$g;->e:Lv3/e;

    .line 172
    .line 173
    const-class v14, LY2/c;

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
    check-cast v14, LY2/c;

    .line 185
    .line 186
    iget-object v1, v0, Lv1/e$a$g;->e:Lv3/e;

    .line 187
    .line 188
    const-class v15, Lm3/N;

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
    check-cast v1, Lm3/N;

    .line 199
    .line 200
    const-string v15, "protection-view-model"

    .line 201
    .line 202
    invoke-interface {v1, v15}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 203
    .line 204
    .line 205
    move-result-object v15

    .line 206
    iget-object v1, v0, Lv1/e$a$g;->e:Lv3/e;

    .line 207
    .line 208
    const-class v17, LJ3/t;

    .line 209
    .line 210
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-virtual {v1, v0, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    check-cast v0, LJ3/t;

    .line 219
    .line 220
    move-object/from16 v1, v16

    .line 221
    .line 222
    move-object v3, v4

    .line 223
    move-object v4, v5

    .line 224
    move-object v5, v6

    .line 225
    move-object v6, v7

    .line 226
    move-object v7, v8

    .line 227
    move-object v8, v9

    .line 228
    move-object v9, v10

    .line 229
    move-object v10, v11

    .line 230
    move-object v11, v12

    .line 231
    move-object v12, v13

    .line 232
    move-object v13, v14

    .line 233
    move-object v14, v15

    .line 234
    move-object v15, v0

    .line 235
    invoke-direct/range {v1 .. v15}, LI2/U;-><init>(LK0/a;Lcom/adguard/android/management/filtering/a;Ly/c;LH/x;LQ0/a;Ln0/b;La1/a;Lx/a;LK3/b;LB/b;LD1/h;LY2/c;Lm3/L;LJ3/t;)V

    .line 236
    .line 237
    .line 238
    return-object v16
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv1/e$a$g;->a()LI2/U;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
