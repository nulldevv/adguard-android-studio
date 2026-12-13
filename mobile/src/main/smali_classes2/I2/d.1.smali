.class public final LI2/d;
.super LM5/a;
.source "AdBlockingViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/d$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001:\u0001\'B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R#\u0010!\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R\u001a\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010%\u00a8\u0006("
    }
    d2 = {
        "LI2/d;",
        "LM5/a;",
        "Lcom/adguard/android/management/filtering/a;",
        "filteringManager",
        "LK0/a;",
        "plusManager",
        "LJ3/t;",
        "eventsManager",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Lcom/adguard/android/management/filtering/a;LK0/a;LJ3/t;Lm3/N;)V",
        "Le7/E;",
        "f",
        "()V",
        "",
        "enabled",
        "i",
        "(Z)V",
        "h",
        "j",
        "g",
        "b",
        "Lcom/adguard/android/management/filtering/a;",
        "c",
        "LK0/a;",
        "Lg5/l;",
        "LC5/b;",
        "LI2/d$a;",
        "d",
        "Lg5/l;",
        "e",
        "()Lg5/l;",
        "configurationLiveData",
        "LC5/b;",
        "configurationHolder",
        "Lm3/L;",
        "Lm3/L;",
        "singleThread",
        "a",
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
.field public final b:Lcom/adguard/android/management/filtering/a;

.field public final c:LK0/a;

.field public final d:Lg5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg5/l<",
            "LC5/b<",
            "LI2/d$a;",
            ">;>;"
        }
    .end annotation
.end field

.field public final e:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LI2/d$a;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Lm3/L;


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/filtering/a;LK0/a;LJ3/t;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "filteringManager"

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
    const-string v0, "eventsManager"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "threading"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0, p3}, LM5/a;-><init>(LJ3/t;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LI2/d;->b:Lcom/adguard/android/management/filtering/a;

    .line 25
    .line 26
    iput-object p2, p0, LI2/d;->c:LK0/a;

    .line 27
    .line 28
    new-instance p1, Lg5/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lg5/l;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, LI2/d;->d:Lg5/l;

    .line 34
    .line 35
    new-instance p1, LC5/b;

    .line 36
    .line 37
    const/4 p2, 0x0

    .line 38
    const/4 p3, 0x1

    .line 39
    invoke-direct {p1, p2, p3, p2}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, LI2/d;->e:LC5/b;

    .line 43
    .line 44
    const-string p1, "ad-blocking-view-model"

    .line 45
    .line 46
    invoke-interface {p4, p1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iput-object p1, p0, LI2/d;->f:Lm3/L;

    .line 51
    .line 52
    return-void
.end method

.method public static final synthetic c(LI2/d;)Lcom/adguard/android/management/filtering/a;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/d;->b:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(LI2/d;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LI2/d;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final e()Lg5/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg5/l<",
            "LC5/b<",
            "LI2/d$a;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/d;->d:Lg5/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()V
    .locals 2

    .line 1
    iget-object v0, p0, LI2/d;->f:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LI2/d$b;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LI2/d$b;-><init>(LI2/d;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final g()V
    .locals 11

    .line 1
    iget-object v0, p0, LI2/d;->b:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->L3(I)Lp1/d;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lp1/d;->c()Lp1/b;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lp1/b;->a()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-ne v0, v2, :cond_0

    .line 23
    .line 24
    move v0, v2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v0, v1

    .line 27
    :goto_0
    iget-object v3, p0, LI2/d;->b:Lcom/adguard/android/management/filtering/a;

    .line 28
    .line 29
    const/16 v4, 0xb

    .line 30
    .line 31
    invoke-interface {v3, v4}, Lcom/adguard/android/management/filtering/a;->L3(I)Lp1/d;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    if-eqz v3, :cond_1

    .line 36
    .line 37
    invoke-virtual {v3}, Lp1/d;->c()Lp1/b;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    invoke-virtual {v3}, Lp1/b;->a()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-ne v3, v2, :cond_1

    .line 48
    .line 49
    move v3, v2

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    move v3, v1

    .line 52
    :goto_1
    iget-object v4, p0, LI2/d;->b:Lcom/adguard/android/management/filtering/a;

    .line 53
    .line 54
    invoke-interface {v4}, Lcom/adguard/android/management/filtering/a;->p0()Z

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    iget-object v4, p0, LI2/d;->c:LK0/a;

    .line 59
    .line 60
    const/4 v5, 0x3

    .line 61
    const/4 v7, 0x0

    .line 62
    invoke-static {v4, v7, v7, v5, v7}, LK0/a$b;->a(LK0/a;LK0/a$a;LK0/a$e;ILjava/lang/Object;)LN0/k;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-static {v4}, LM0/a;->a(LN0/k;)Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    iget-object v5, p0, LI2/d;->b:Lcom/adguard/android/management/filtering/a;

    .line 71
    .line 72
    sget-object v7, Lcom/adguard/android/model/filter/FilterGroup;->Custom:Lcom/adguard/android/model/filter/FilterGroup;

    .line 73
    .line 74
    invoke-interface {v5, v7}, Lcom/adguard/android/management/filtering/a;->X5(Lcom/adguard/android/model/filter/FilterGroup;)Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    new-instance v7, Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 81
    .line 82
    .line 83
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    :cond_2
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 88
    .line 89
    .line 90
    move-result v8

    .line 91
    if-eqz v8, :cond_3

    .line 92
    .line 93
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v8

    .line 97
    move-object v9, v8

    .line 98
    check-cast v9, Lp1/d;

    .line 99
    .line 100
    if-eqz v4, :cond_2

    .line 101
    .line 102
    invoke-interface {v7, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_3
    iget-object v4, p0, LI2/d;->e:LC5/b;

    .line 107
    .line 108
    if-nez v0, :cond_4

    .line 109
    .line 110
    if-eqz v3, :cond_5

    .line 111
    .line 112
    :cond_4
    move v1, v2

    .line 113
    :cond_5
    iget-object v0, p0, LI2/d;->b:Lcom/adguard/android/management/filtering/a;

    .line 114
    .line 115
    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->T0()Z

    .line 116
    .line 117
    .line 118
    move-result v8

    .line 119
    iget-object v0, p0, LI2/d;->b:Lcom/adguard/android/management/filtering/a;

    .line 120
    .line 121
    sget-object v3, Lcom/adguard/android/model/filter/FilterGroup;->Ads:Lcom/adguard/android/model/filter/FilterGroup;

    .line 122
    .line 123
    invoke-interface {v0, v3}, Lcom/adguard/android/management/filtering/a;->X5(Lcom/adguard/android/model/filter/FilterGroup;)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    iget-object v3, p0, LI2/d;->b:Lcom/adguard/android/management/filtering/a;

    .line 128
    .line 129
    sget-object v5, Lcom/adguard/android/model/filter/FilterGroup;->Other:Lcom/adguard/android/model/filter/FilterGroup;

    .line 130
    .line 131
    invoke-interface {v3, v5}, Lcom/adguard/android/management/filtering/a;->X5(Lcom/adguard/android/model/filter/FilterGroup;)Ljava/util/List;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    invoke-static {v0, v3}, Lf7/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-static {v0, v7}, Lf7/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    iget-object v3, p0, LI2/d;->b:Lcom/adguard/android/management/filtering/a;

    .line 144
    .line 145
    sget-object v5, Lcom/adguard/android/model/filter/FilterGroup;->Language:Lcom/adguard/android/model/filter/FilterGroup;

    .line 146
    .line 147
    invoke-interface {v3, v5}, Lcom/adguard/android/management/filtering/a;->X5(Lcom/adguard/android/model/filter/FilterGroup;)Ljava/util/List;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    new-instance v5, Ljava/util/ArrayList;

    .line 152
    .line 153
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 154
    .line 155
    .line 156
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    :cond_6
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 161
    .line 162
    .line 163
    move-result v7

    .line 164
    if-eqz v7, :cond_7

    .line 165
    .line 166
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v7

    .line 170
    move-object v9, v7

    .line 171
    check-cast v9, Lp1/d;

    .line 172
    .line 173
    invoke-virtual {v9}, Lp1/d;->a()Lp1/a;

    .line 174
    .line 175
    .line 176
    move-result-object v9

    .line 177
    invoke-virtual {v9}, Lp1/a;->j()Z

    .line 178
    .line 179
    .line 180
    move-result v9

    .line 181
    xor-int/2addr v9, v2

    .line 182
    if-eqz v9, :cond_6

    .line 183
    .line 184
    invoke-interface {v5, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    goto :goto_3

    .line 188
    :cond_7
    invoke-static {v0, v5}, Lf7/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    new-instance v2, Ljava/util/ArrayList;

    .line 193
    .line 194
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 195
    .line 196
    .line 197
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    :cond_8
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 202
    .line 203
    .line 204
    move-result v3

    .line 205
    if-eqz v3, :cond_9

    .line 206
    .line 207
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    move-object v5, v3

    .line 212
    check-cast v5, Lp1/d;

    .line 213
    .line 214
    sget-object v7, Lcom/adguard/android/management/filtering/a;->b:Lcom/adguard/android/management/filtering/a$b;

    .line 215
    .line 216
    invoke-virtual {v7}, Lcom/adguard/android/management/filtering/a$b;->b()Ljava/util/List;

    .line 217
    .line 218
    .line 219
    move-result-object v7

    .line 220
    invoke-virtual {v5}, Lp1/d;->b()I

    .line 221
    .line 222
    .line 223
    move-result v9

    .line 224
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 225
    .line 226
    .line 227
    move-result-object v9

    .line 228
    invoke-interface {v7, v9}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v7

    .line 232
    if-nez v7, :cond_8

    .line 233
    .line 234
    invoke-virtual {v5}, Lp1/d;->c()Lp1/b;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    invoke-virtual {v5}, Lp1/b;->a()Z

    .line 239
    .line 240
    .line 241
    move-result v5

    .line 242
    if-eqz v5, :cond_8

    .line 243
    .line 244
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    goto :goto_4

    .line 248
    :cond_9
    invoke-static {v2}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    move-object v9, v0

    .line 253
    check-cast v9, Ljava/util/List;

    .line 254
    .line 255
    invoke-static {v6}, LX4/b;->j(Z)LX4/a;

    .line 256
    .line 257
    .line 258
    move-result-object v10

    .line 259
    new-instance v0, LI2/d$a;

    .line 260
    .line 261
    move-object v5, v0

    .line 262
    move v7, v1

    .line 263
    invoke-direct/range {v5 .. v10}, LI2/d$a;-><init>(ZZZLjava/util/List;LX4/a;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v4, v0}, LC5/b;->e(Ljava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    iget-object v0, p0, LI2/d;->d:Lg5/l;

    .line 270
    .line 271
    iget-object v1, p0, LI2/d;->e:LC5/b;

    .line 272
    .line 273
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 274
    .line 275
    .line 276
    return-void
.end method

.method public final h(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, LI2/d;->f:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LI2/d$c;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LI2/d$c;-><init>(LI2/d;Z)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final i(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, LI2/d;->f:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LI2/d$d;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LI2/d$d;-><init>(LI2/d;Z)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final j(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, LI2/d;->f:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LI2/d$e;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LI2/d$e;-><init>(LI2/d;Z)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
