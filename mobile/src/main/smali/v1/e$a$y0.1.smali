.class public final Lv1/e$a$y0;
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
        "Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;",
        "a",
        "()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lv3/g;

.field public final synthetic i:Lv3/e;


# direct methods
.method public constructor <init>(Lv3/g;Lv3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv1/e$a$y0;->e:Lv3/g;

    .line 2
    .line 3
    iput-object p2, p0, Lv1/e$a$y0;->i:Lv3/e;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v17, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 4
    .line 5
    iget-object v1, v0, Lv1/e$a$y0;->e:Lv3/g;

    .line 6
    .line 7
    invoke-virtual {v1}, Lv3/g;->a()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v1, v0, Lv1/e$a$y0;->i:Lv3/e;

    .line 12
    .line 13
    const-class v3, LF5/f;

    .line 14
    .line 15
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    const/4 v4, 0x0

    .line 20
    invoke-virtual {v1, v3, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    move-object v3, v1

    .line 25
    check-cast v3, LF5/f;

    .line 26
    .line 27
    iget-object v1, v0, Lv1/e$a$y0;->i:Lv3/e;

    .line 28
    .line 29
    const-class v5, La1/a;

    .line 30
    .line 31
    invoke-static {v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    invoke-virtual {v1, v5, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    move-object v5, v1

    .line 40
    check-cast v5, La1/a;

    .line 41
    .line 42
    iget-object v1, v0, Lv1/e$a$y0;->i:Lv3/e;

    .line 43
    .line 44
    const-class v6, LO0/a;

    .line 45
    .line 46
    invoke-static {v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    invoke-virtual {v1, v6, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    move-object v6, v1

    .line 55
    check-cast v6, LO0/a;

    .line 56
    .line 57
    iget-object v1, v0, Lv1/e$a$y0;->i:Lv3/e;

    .line 58
    .line 59
    const-class v7, Lcom/adguard/android/management/filtering/a;

    .line 60
    .line 61
    invoke-static {v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    invoke-virtual {v1, v7, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    move-object v7, v1

    .line 70
    check-cast v7, Lcom/adguard/android/management/filtering/a;

    .line 71
    .line 72
    iget-object v1, v0, Lv1/e$a$y0;->i:Lv3/e;

    .line 73
    .line 74
    const-class v8, LC/d;

    .line 75
    .line 76
    invoke-static {v8}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    invoke-virtual {v1, v8, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    move-object v8, v1

    .line 85
    check-cast v8, LC/d;

    .line 86
    .line 87
    iget-object v1, v0, Lv1/e$a$y0;->i:Lv3/e;

    .line 88
    .line 89
    const-class v9, LK0/a;

    .line 90
    .line 91
    invoke-static {v9}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 92
    .line 93
    .line 94
    move-result-object v9

    .line 95
    invoke-virtual {v1, v9, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    move-object v9, v1

    .line 100
    check-cast v9, LK0/a;

    .line 101
    .line 102
    iget-object v1, v0, Lv1/e$a$y0;->i:Lv3/e;

    .line 103
    .line 104
    const-class v10, LI0/d;

    .line 105
    .line 106
    invoke-static {v10}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 107
    .line 108
    .line 109
    move-result-object v10

    .line 110
    invoke-virtual {v1, v10, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    move-object v10, v1

    .line 115
    check-cast v10, LI0/d;

    .line 116
    .line 117
    iget-object v1, v0, Lv1/e$a$y0;->i:Lv3/e;

    .line 118
    .line 119
    const-class v11, LT0/g;

    .line 120
    .line 121
    invoke-static {v11}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 122
    .line 123
    .line 124
    move-result-object v11

    .line 125
    invoke-virtual {v1, v11, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    move-object v11, v1

    .line 130
    check-cast v11, LT0/g;

    .line 131
    .line 132
    iget-object v1, v0, Lv1/e$a$y0;->i:Lv3/e;

    .line 133
    .line 134
    const-class v12, Lm3/e;

    .line 135
    .line 136
    invoke-static {v12}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 137
    .line 138
    .line 139
    move-result-object v12

    .line 140
    invoke-virtual {v1, v12, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    move-object v12, v1

    .line 145
    check-cast v12, Lm3/e;

    .line 146
    .line 147
    iget-object v1, v0, Lv1/e$a$y0;->i:Lv3/e;

    .line 148
    .line 149
    const-class v13, Lv2/A;

    .line 150
    .line 151
    invoke-static {v13}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 152
    .line 153
    .line 154
    move-result-object v13

    .line 155
    invoke-virtual {v1, v13, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    move-object v13, v1

    .line 160
    check-cast v13, Lv2/A;

    .line 161
    .line 162
    iget-object v1, v0, Lv1/e$a$y0;->i:Lv3/e;

    .line 163
    .line 164
    const-class v14, Lm3/N;

    .line 165
    .line 166
    invoke-static {v14}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 167
    .line 168
    .line 169
    move-result-object v14

    .line 170
    invoke-virtual {v1, v14, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    move-object v14, v1

    .line 175
    check-cast v14, Lm3/N;

    .line 176
    .line 177
    iget-object v1, v0, Lv1/e$a$y0;->i:Lv3/e;

    .line 178
    .line 179
    const-class v15, Lq4/a;

    .line 180
    .line 181
    invoke-static {v15}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 182
    .line 183
    .line 184
    move-result-object v15

    .line 185
    invoke-virtual {v1, v15, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    move-object v15, v1

    .line 190
    check-cast v15, Lq4/a;

    .line 191
    .line 192
    iget-object v1, v0, Lv1/e$a$y0;->i:Lv3/e;

    .line 193
    .line 194
    const-class v16, LJ3/t;

    .line 195
    .line 196
    move-object/from16 v18, v15

    .line 197
    .line 198
    invoke-static/range {v16 .. v16}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 199
    .line 200
    .line 201
    move-result-object v15

    .line 202
    invoke-virtual {v1, v15, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    move-object v15, v1

    .line 207
    check-cast v15, LJ3/t;

    .line 208
    .line 209
    iget-object v1, v0, Lv1/e$a$y0;->i:Lv3/e;

    .line 210
    .line 211
    const-class v16, LX3/c;

    .line 212
    .line 213
    invoke-static/range {v16 .. v16}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    invoke-virtual {v1, v0, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    move-object/from16 v16, v0

    .line 222
    .line 223
    check-cast v16, LX3/c;

    .line 224
    .line 225
    move-object/from16 v1, v17

    .line 226
    .line 227
    move-object v4, v5

    .line 228
    move-object v5, v6

    .line 229
    move-object v6, v7

    .line 230
    move-object v7, v8

    .line 231
    move-object v8, v9

    .line 232
    move-object v9, v10

    .line 233
    move-object v10, v11

    .line 234
    move-object v11, v12

    .line 235
    move-object v12, v13

    .line 236
    move-object v13, v14

    .line 237
    move-object/from16 v14, v18

    .line 238
    .line 239
    invoke-direct/range {v1 .. v16}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;-><init>(Landroid/content/Context;LF5/f;La1/a;LO0/a;Lcom/adguard/android/management/filtering/a;LC/d;LK0/a;LI0/d;LT0/g;Lm3/e;Lv2/A;Lm3/N;Lq4/a;LJ3/t;LX3/c;)V

    .line 240
    .line 241
    .line 242
    return-object v17
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv1/e$a$y0;->a()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
