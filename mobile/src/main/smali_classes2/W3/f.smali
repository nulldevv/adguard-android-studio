.class public final LW3/f;
.super Ljava/lang/Object;
.source "Respawner.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LW3/f$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0003\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001!B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000c\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u001cR\"\u0010 \u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00070\u00060\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u001f\u00a8\u0006\""
    }
    d2 = {
        "LW3/f;",
        "",
        "<init>",
        "()V",
        "LW3/e;",
        "configurator",
        "Lm3/s;",
        "Le7/E;",
        "g",
        "(LW3/e;)Lm3/s;",
        "",
        "failure",
        "e",
        "(Ljava/lang/Throwable;)V",
        "LC3/a;",
        "b",
        "LC3/a;",
        "LOG",
        "Lm3/L;",
        "c",
        "Le7/g;",
        "f",
        "()Lm3/L;",
        "serial",
        "d",
        "Ljava/lang/Object;",
        "sync",
        "LW3/f$a;",
        "LW3/f$a;",
        "state",
        "Lm3/B;",
        "Lm3/B;",
        "spawnFuture",
        "a",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final a:LW3/f;

.field public static final b:LC3/a;

.field public static final c:Le7/g;

.field public static final d:Ljava/lang/Object;

.field public static e:LW3/f$a;

.field public static f:Lm3/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm3/B<",
            "Lm3/s<",
            "Le7/E;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LW3/f;

    .line 2
    .line 3
    invoke-direct {v0}, LW3/f;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LW3/f;->a:LW3/f;

    .line 7
    .line 8
    new-instance v0, LC3/a;

    .line 9
    .line 10
    sget-object v1, LC3/q;->a:LC3/q;

    .line 11
    .line 12
    const-class v2, LW3/f;

    .line 13
    .line 14
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v1, v2}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-direct {v0, v1}, LC3/a;-><init>(LC3/n;)V

    .line 23
    .line 24
    .line 25
    sput-object v0, LW3/f;->b:LC3/a;

    .line 26
    .line 27
    sget-object v0, LW3/f$c;->e:LW3/f$c;

    .line 28
    .line 29
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sput-object v0, LW3/f;->c:Le7/g;

    .line 34
    .line 35
    new-instance v0, Ljava/lang/Object;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 38
    .line 39
    .line 40
    sput-object v0, LW3/f;->d:Ljava/lang/Object;

    .line 41
    .line 42
    sget-object v0, LW3/f$a;->Initial:LW3/f$a;

    .line 43
    .line 44
    sput-object v0, LW3/f;->e:LW3/f$a;

    .line 45
    .line 46
    new-instance v0, Lm3/B;

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    invoke-direct {v0, v1}, Lm3/B;-><init>(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    sput-object v0, LW3/f;->f:Lm3/B;

    .line 53
    .line 54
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

.method public static final synthetic a()LC3/a;
    .locals 1

    .line 1
    sget-object v0, LW3/f;->b:LC3/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic b()Lm3/B;
    .locals 1

    .line 1
    sget-object v0, LW3/f;->f:Lm3/B;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, LW3/f;->d:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic d(LW3/f$a;)V
    .locals 0

    .line 1
    sput-object p0, LW3/f;->e:LW3/f$a;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final e(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    sget-object v0, LW3/f$a;->Failed:LW3/f$a;

    .line 2
    .line 3
    sput-object v0, LW3/f;->e:LW3/f$a;

    .line 4
    .line 5
    sget-object v0, LW3/f;->f:Lm3/B;

    .line 6
    .line 7
    new-instance v1, Lm3/s;

    .line 8
    .line 9
    new-instance v2, LW3/f$b;

    .line 10
    .line 11
    invoke-direct {v2, p1}, LW3/f$b;-><init>(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v1, v2}, Lm3/s;-><init>(Lt7/a;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lm3/B;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final f()Lm3/L;
    .locals 1

    .line 1
    sget-object v0, LW3/f;->c:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/L;

    .line 8
    .line 9
    return-object v0
.end method

.method public final g(LW3/e;)Lm3/s;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LW3/e;",
            ")",
            "Lm3/s<",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "configurator"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LW3/f;->d:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    sget-object v1, LW3/f;->b:LC3/a;

    .line 10
    .line 11
    invoke-interface {p1}, LW3/e;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    new-instance v3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v4, "Request \'spawn\' received, configurator\'s name: "

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, LC3/a;->info(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sget-object v2, LW3/f;->e:LW3/f$a;

    .line 36
    .line 37
    sget-object v3, LW3/f$a;->Initial:LW3/f$a;

    .line 38
    .line 39
    if-eq v2, v3, :cond_0

    .line 40
    .line 41
    sget-object p1, LW3/f;->e:LW3/f$a;

    .line 42
    .line 43
    new-instance v2, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    const-string v3, "Spawning cannot be performed because the respawner is not in the initial state, current state: "

    .line 49
    .line 50
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {v1, p1}, LC3/a;->info(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    sget-object p1, LW3/f;->f:Lm3/B;

    .line 64
    .line 65
    invoke-virtual {p1}, Lm3/B;->a()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p1, Lm3/s;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    monitor-exit v0

    .line 72
    return-object p1

    .line 73
    :catchall_0
    move-exception p1

    .line 74
    goto/16 :goto_3

    .line 75
    .line 76
    :cond_0
    :try_start_1
    sget-object v2, LW3/f$a;->Spawning:LW3/f$a;

    .line 77
    .line 78
    sput-object v2, LW3/f;->e:LW3/f$a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    .line 80
    :try_start_2
    const-string v2, "Spawning is starting..."

    .line 81
    .line 82
    invoke-virtual {v1, v2}, LC3/a;->info(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    const-string v2, "Configuring Boot DI..."

    .line 86
    .line 87
    invoke-virtual {v1, v2}, LC3/a;->info(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    const-string v2, "Boot DI"
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 91
    .line 92
    :try_start_3
    invoke-interface {p1}, LW3/e;->b()V

    .line 93
    .line 94
    .line 95
    sget-object v2, Le7/E;->a:Le7/E;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_5

    .line 96
    .line 97
    :try_start_4
    const-string v2, "Boot DI configured"

    .line 98
    .line 99
    invoke-virtual {v1, v2}, LC3/a;->info(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    const-string v2, "Scheduling the Boot modules"
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 103
    .line 104
    :try_start_5
    sget-object v3, LW3/f;->a:LW3/f;

    .line 105
    .line 106
    invoke-virtual {v3}, LW3/f;->f()Lm3/L;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    new-instance v5, LW3/f$d;

    .line 111
    .line 112
    invoke-direct {v5, p1}, LW3/f$d;-><init>(LW3/e;)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v4, v5}, Lm3/P;->d(Lt7/a;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 116
    .line 117
    .line 118
    :try_start_6
    const-string v2, "Configuring User Space DI..."

    .line 119
    .line 120
    invoke-virtual {v1, v2}, LC3/a;->info(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    const-string v2, "User Space DI"
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 124
    .line 125
    :try_start_7
    invoke-interface {p1}, LW3/e;->d()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 126
    .line 127
    .line 128
    :try_start_8
    const-string v2, "User Space DI configured"

    .line 129
    .line 130
    invoke-virtual {v1, v2}, LC3/a;->info(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    const-string v1, "Scheduling the User Space modules"
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 134
    .line 135
    :try_start_9
    invoke-virtual {v3}, LW3/f;->f()Lm3/L;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    new-instance v3, LW3/f$e;

    .line 140
    .line 141
    invoke-direct {v3, p1}, LW3/f$e;-><init>(LW3/e;)V

    .line 142
    .line 143
    .line 144
    invoke-static {v2, v3}, Lm3/F;->b(Lm3/P;Lt7/a;)Lm3/s;

    .line 145
    .line 146
    .line 147
    move-result-object p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 148
    :try_start_a
    sget-object v1, LW3/f;->f:Lm3/B;

    .line 149
    .line 150
    sget-object v2, LW3/f;->e:LW3/f$a;

    .line 151
    .line 152
    sget-object v3, LW3/f$a;->Active:LW3/f$a;

    .line 153
    .line 154
    if-eq v2, v3, :cond_1

    .line 155
    .line 156
    const/4 v2, 0x1

    .line 157
    goto :goto_0

    .line 158
    :cond_1
    const/4 v2, 0x0

    .line 159
    :goto_0
    if-eqz v2, :cond_2

    .line 160
    .line 161
    move-object v2, p1

    .line 162
    goto :goto_1

    .line 163
    :cond_2
    const/4 v2, 0x0

    .line 164
    :goto_1
    invoke-virtual {v1, v2}, Lm3/B;->b(Ljava/lang/Object;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 165
    .line 166
    .line 167
    monitor-exit v0

    .line 168
    return-object p1

    .line 169
    :catchall_1
    move-exception p1

    .line 170
    goto :goto_2

    .line 171
    :catchall_2
    move-exception p1

    .line 172
    :try_start_b
    sget-object v2, LW3/f;->b:LC3/a;

    .line 173
    .line 174
    new-instance v3, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    const-string v1, " has failed; spawning cannot be retried"

    .line 183
    .line 184
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-virtual {v2, v1, p1}, LC3/a;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 192
    .line 193
    .line 194
    throw p1

    .line 195
    :catchall_3
    move-exception p1

    .line 196
    sget-object v1, LW3/f;->b:LC3/a;

    .line 197
    .line 198
    new-instance v3, Ljava/lang/StringBuilder;

    .line 199
    .line 200
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    const-string v2, " has failed; spawning cannot be retried"

    .line 207
    .line 208
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    invoke-virtual {v1, v2, p1}, LC3/a;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 216
    .line 217
    .line 218
    throw p1

    .line 219
    :catchall_4
    move-exception p1

    .line 220
    sget-object v1, LW3/f;->b:LC3/a;

    .line 221
    .line 222
    new-instance v3, Ljava/lang/StringBuilder;

    .line 223
    .line 224
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    const-string v2, " has failed; spawning cannot be retried"

    .line 231
    .line 232
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    invoke-virtual {v1, v2, p1}, LC3/a;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 240
    .line 241
    .line 242
    throw p1

    .line 243
    :catchall_5
    move-exception p1

    .line 244
    sget-object v1, LW3/f;->b:LC3/a;

    .line 245
    .line 246
    new-instance v3, Ljava/lang/StringBuilder;

    .line 247
    .line 248
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    const-string v2, " has failed; spawning cannot be retried"

    .line 255
    .line 256
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    invoke-virtual {v1, v2, p1}, LC3/a;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 264
    .line 265
    .line 266
    throw p1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 267
    :goto_2
    :try_start_c
    sget-object v1, LW3/f;->a:LW3/f;

    .line 268
    .line 269
    invoke-virtual {v1, p1}, LW3/f;->e(Ljava/lang/Throwable;)V

    .line 270
    .line 271
    .line 272
    throw p1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 273
    :goto_3
    monitor-exit v0

    .line 274
    throw p1
.end method
