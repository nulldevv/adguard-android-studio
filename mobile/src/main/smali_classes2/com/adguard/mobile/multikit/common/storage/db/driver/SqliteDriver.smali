.class public final Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;
.super Ljava/lang/Object;
.source "SqliteDriver.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver$a;,
        Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000 72\u00020\u0001:\u00015B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 \u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0082 \u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004H\u0082 \u00a2\u0006\u0004\u0008\u000f\u0010\u0010J \u0010\u0011\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004H\u0082 \u00a2\u0006\u0004\u0008\u0011\u0010\u0012JH\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00042\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0082 \u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ&\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00062\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0014H\u0082 \u00a2\u0006\u0004\u0008\u001b\u0010\u001eJH\u0010\'\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0082 \u00a2\u0006\u0004\u0008\'\u0010(J\u0015\u0010)\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008)\u0010*J\r\u0010+\u001a\u00020\n\u00a2\u0006\u0004\u0008+\u0010\u0003J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004\u00a2\u0006\u0004\u0008,\u0010*J\u0017\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010\r\u001a\u00020\u0004\u00a2\u0006\u0004\u0008.\u0010/J=\u00105\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00042\u0018\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020201002\u000c\u00104\u001a\u0008\u0012\u0004\u0012\u00020\u000400\u00a2\u0006\u0004\u00085\u00106J\u001b\u00107\u001a\u00020\u000e2\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u000400\u00a2\u0006\u0004\u00087\u00108J;\u0010;\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00042\u000c\u0010:\u001a\u0008\u0012\u0004\u0012\u000209002\u0006\u0010!\u001a\u0002092\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#\u00a2\u0006\u0004\u0008;\u0010<R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00085\u0010=R\u0015\u0010@\u001a\u00020\u0018*\u0002098F\u00a2\u0006\u0006\u001a\u0004\u0008>\u0010?\u00a8\u0006A"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;",
        "",
        "<init>",
        "()V",
        "",
        "path",
        "",
        "nativeOpen",
        "(Ljava/lang/String;)J",
        "nativePtr",
        "Le7/E;",
        "nativeClose",
        "(J)V",
        "sql",
        "",
        "nativeExec",
        "(JLjava/lang/String;)Z",
        "nativeQuery",
        "(JLjava/lang/String;)J",
        "sqlPart",
        "",
        "values",
        "",
        "types",
        "",
        "columnsCount",
        "rowsCount",
        "nativeBatchExec",
        "(JLjava/lang/String;[Ljava/lang/Object;[III)Z",
        "statements",
        "(J[Ljava/lang/String;)Z",
        "name",
        "argTypes",
        "returnType",
        "deterministic",
        "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;",
        "function",
        "Ljava/lang/reflect/Method;",
        "method",
        "nativeRegisterFunctionWithMethod",
        "(JLjava/lang/String;[IIZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;Ljava/lang/reflect/Method;)Z",
        "f",
        "(Ljava/lang/String;)Z",
        "c",
        "d",
        "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;",
        "g",
        "(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;",
        "",
        "",
        "Li4/d;",
        "data",
        "columns",
        "a",
        "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z",
        "b",
        "(Ljava/util/List;)Z",
        "Lj4/a;",
        "parameterTypes",
        "h",
        "(Ljava/lang/String;Ljava/util/List;Lj4/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z",
        "J",
        "e",
        "(Lj4/a;)I",
        "nativeTypeValue",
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
.field public static final b:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver$a;

.field public static final c:LC3/n;


# instance fields
.field public a:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->b:Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->c:LC3/n;

    .line 22
    .line 23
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

.method private final native nativeBatchExec(JLjava/lang/String;[Ljava/lang/Object;[III)Z
.end method

.method private final native nativeBatchExec(J[Ljava/lang/String;)Z
.end method

.method private final native nativeClose(J)V
.end method

.method private final native nativeExec(JLjava/lang/String;)Z
.end method

.method private final native nativeOpen(Ljava/lang/String;)J
.end method

.method private final native nativeQuery(JLjava/lang/String;)J
.end method

.method private final native nativeRegisterFunctionWithMethod(JLjava/lang/String;[IIZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;Ljava/lang/reflect/Method;)Z
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Li4/d;",
            ">;>;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "sqlPart"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "data"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "columns"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->a:J

    .line 17
    .line 18
    const-wide/16 v2, 0x0

    .line 19
    .line 20
    cmp-long v0, v0, v2

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    return v1

    .line 26
    :cond_0
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_a

    .line 31
    .line 32
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    goto/16 :goto_3

    .line 39
    .line 40
    :cond_1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v9

    .line 44
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    mul-int v0, v9, v8

    .line 49
    .line 50
    new-array v6, v0, [Ljava/lang/Object;

    .line 51
    .line 52
    new-array v7, v0, [I

    .line 53
    .line 54
    move v0, v1

    .line 55
    :goto_0
    if-ge v0, v9, :cond_9

    .line 56
    .line 57
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Ljava/util/Map;

    .line 62
    .line 63
    move v3, v1

    .line 64
    :goto_1
    if-ge v3, v8, :cond_8

    .line 65
    .line 66
    invoke-interface {p3, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    check-cast v4, Ljava/lang/String;

    .line 71
    .line 72
    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    check-cast v5, Li4/d;

    .line 77
    .line 78
    if-nez v5, :cond_2

    .line 79
    .line 80
    sget-object p2, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->c:LC3/n;

    .line 81
    .line 82
    new-instance p3, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver$c;

    .line 83
    .line 84
    invoke-direct {p3, v4, v2, p1}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver$c;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-interface {p2, p3}, LC3/n;->e(Lt7/a;)V

    .line 88
    .line 89
    .line 90
    return v1

    .line 91
    :cond_2
    mul-int v4, v0, v8

    .line 92
    .line 93
    add-int/2addr v4, v3

    .line 94
    instance-of v10, v5, Li4/d$b;

    .line 95
    .line 96
    if-eqz v10, :cond_3

    .line 97
    .line 98
    check-cast v5, Li4/d$b;

    .line 99
    .line 100
    invoke-virtual {v5}, Li4/d$b;->a()I

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    aput-object v5, v6, v4

    .line 109
    .line 110
    const/4 v5, 0x1

    .line 111
    aput v5, v7, v4

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_3
    instance-of v10, v5, Li4/d$c;

    .line 115
    .line 116
    if-eqz v10, :cond_4

    .line 117
    .line 118
    check-cast v5, Li4/d$c;

    .line 119
    .line 120
    invoke-virtual {v5}, Li4/d$c;->a()J

    .line 121
    .line 122
    .line 123
    move-result-wide v10

    .line 124
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    aput-object v5, v6, v4

    .line 129
    .line 130
    const/4 v5, 0x2

    .line 131
    aput v5, v7, v4

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_4
    instance-of v10, v5, Li4/d$a;

    .line 135
    .line 136
    if-eqz v10, :cond_5

    .line 137
    .line 138
    check-cast v5, Li4/d$a;

    .line 139
    .line 140
    invoke-virtual {v5}, Li4/d$a;->a()D

    .line 141
    .line 142
    .line 143
    move-result-wide v10

    .line 144
    invoke-static {v10, v11}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    aput-object v5, v6, v4

    .line 149
    .line 150
    const/4 v5, 0x5

    .line 151
    aput v5, v7, v4

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_5
    instance-of v10, v5, Li4/d$e;

    .line 155
    .line 156
    if-eqz v10, :cond_6

    .line 157
    .line 158
    check-cast v5, Li4/d$e;

    .line 159
    .line 160
    invoke-virtual {v5}, Li4/d$e;->a()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v5

    .line 164
    aput-object v5, v6, v4

    .line 165
    .line 166
    const/4 v5, 0x3

    .line 167
    aput v5, v7, v4

    .line 168
    .line 169
    goto :goto_2

    .line 170
    :cond_6
    instance-of v10, v5, Li4/d$d;

    .line 171
    .line 172
    if-eqz v10, :cond_7

    .line 173
    .line 174
    check-cast v5, Li4/d$d;

    .line 175
    .line 176
    invoke-virtual {v5}, Li4/d$d;->a()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    aput-object v5, v6, v4

    .line 181
    .line 182
    const/4 v5, 0x4

    .line 183
    aput v5, v7, v4

    .line 184
    .line 185
    :cond_7
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 186
    .line 187
    goto :goto_1

    .line 188
    :cond_8
    add-int/lit8 v0, v0, 0x1

    .line 189
    .line 190
    goto/16 :goto_0

    .line 191
    .line 192
    :cond_9
    iget-wide v3, p0, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->a:J

    .line 193
    .line 194
    move-object v2, p0

    .line 195
    move-object v5, p1

    .line 196
    invoke-direct/range {v2 .. v9}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->nativeBatchExec(JLjava/lang/String;[Ljava/lang/Object;[III)Z

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    return p1

    .line 201
    :cond_a
    :goto_3
    return v1
.end method

.method public final b(Ljava/util/List;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "statements"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->a:J

    .line 7
    .line 8
    const-wide/16 v2, 0x0

    .line 9
    .line 10
    cmp-long v2, v0, v2

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    return v3

    .line 16
    :cond_0
    new-array v2, v3, [Ljava/lang/String;

    .line 17
    .line 18
    invoke-interface {p1, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, [Ljava/lang/String;

    .line 23
    .line 24
    invoke-direct {p0, v0, v1, p1}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->nativeBatchExec(J[Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    return p1
.end method

.method public final c()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->a:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-direct {p0, v0, v1}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->nativeClose(J)V

    .line 11
    .line 12
    .line 13
    iput-wide v2, p0, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->a:J

    .line 14
    .line 15
    return-void
.end method

.method public final d(Ljava/lang/String;)Z
    .locals 4

    .line 1
    const-string v0, "sql"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->a:J

    .line 7
    .line 8
    const-wide/16 v2, 0x0

    .line 9
    .line 10
    cmp-long v2, v0, v2

    .line 11
    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    invoke-direct {p0, v0, v1, p1}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->nativeExec(JLjava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1
.end method

.method public final e(Lj4/a;)I
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver$b;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    const/4 v1, 0x2

    .line 16
    if-eq p1, v0, :cond_2

    .line 17
    .line 18
    if-eq p1, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_2

    .line 22
    .line 23
    const/4 v1, 0x4

    .line 24
    if-ne p1, v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    const/4 v1, 0x5

    .line 34
    :cond_2
    :goto_0
    return v1
.end method

.method public final f(Ljava/lang/String;)Z
    .locals 4

    .line 1
    const-string v0, "path"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->nativeOpen(Ljava/lang/String;)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iput-wide v0, p0, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->a:J

    .line 11
    .line 12
    const-wide/16 v2, 0x0

    .line 13
    .line 14
    cmp-long p1, v0, v2

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    :goto_0
    return p1
.end method

.method public final g(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;
    .locals 6

    .line 1
    const-string v0, "sql"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->a:J

    .line 7
    .line 8
    const-wide/16 v2, 0x0

    .line 9
    .line 10
    cmp-long v4, v0, v2

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    if-nez v4, :cond_0

    .line 14
    .line 15
    return-object v5

    .line 16
    :cond_0
    invoke-direct {p0, v0, v1, p1}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->nativeQuery(JLjava/lang/String;)J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    cmp-long p1, v0, v2

    .line 21
    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    new-instance v5, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;

    .line 25
    .line 26
    invoke-direct {v5, v0, v1}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;-><init>(J)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-object v5
.end method

.method public final h(Ljava/lang/String;Ljava/util/List;Lj4/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "+",
            "Lj4/a;",
            ">;",
            "Lj4/a;",
            "Z",
            "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;",
            ")Z"
        }
    .end annotation

    .line 1
    move-object v9, p0

    .line 2
    move-object v0, p2

    .line 3
    move-object v1, p3

    .line 4
    move-object/from16 v7, p5

    .line 5
    .line 6
    const-string v2, "name"

    .line 7
    .line 8
    move-object v3, p1

    .line 9
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v2, "parameterTypes"

    .line 13
    .line 14
    invoke-static {p2, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v2, "returnType"

    .line 18
    .line 19
    invoke-static {p3, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v2, "function"

    .line 23
    .line 24
    invoke-static {v7, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-wide v4, v9, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->a:J

    .line 28
    .line 29
    const-wide/16 v10, 0x0

    .line 30
    .line 31
    cmp-long v2, v4, v10

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    return v4

    .line 37
    :cond_0
    new-instance v2, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver$d;

    .line 38
    .line 39
    invoke-direct {v2, v7}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver$d;-><init>(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-static {v2}, LC7/c;->f(LA7/f;)Ljava/lang/reflect/Method;

    .line 43
    .line 44
    .line 45
    move-result-object v8

    .line 46
    if-nez v8, :cond_1

    .line 47
    .line 48
    return v4

    .line 49
    :cond_1
    iget-wide v4, v9, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->a:J

    .line 50
    .line 51
    new-instance v2, Ljava/util/ArrayList;

    .line 52
    .line 53
    const/16 v6, 0xa

    .line 54
    .line 55
    invoke-static {p2, v6}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    invoke-direct {v2, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 60
    .line 61
    .line 62
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    if-eqz v6, :cond_2

    .line 71
    .line 72
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    check-cast v6, Lj4/a;

    .line 77
    .line 78
    invoke-virtual {p0, v6}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->e(Lj4/a;)I

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    invoke-interface {v2, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_2
    invoke-static {v2}, Lf7/q;->Y0(Ljava/util/Collection;)[I

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    invoke-virtual {p0, p3}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->e(Lj4/a;)I

    .line 95
    .line 96
    .line 97
    move-result v10

    .line 98
    move-object v0, p0

    .line 99
    move-wide v1, v4

    .line 100
    move-object v3, p1

    .line 101
    move-object v4, v6

    .line 102
    move v5, v10

    .line 103
    move/from16 v6, p4

    .line 104
    .line 105
    move-object/from16 v7, p5

    .line 106
    .line 107
    invoke-direct/range {v0 .. v8}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->nativeRegisterFunctionWithMethod(JLjava/lang/String;[IIZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;Ljava/lang/reflect/Method;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    return v0
.end method
