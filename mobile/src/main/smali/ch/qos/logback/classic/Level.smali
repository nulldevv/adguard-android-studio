.class public final Lch/qos/logback/classic/Level;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final ALL:Lch/qos/logback/classic/Level;

.field public static final ALL_INT:I = -0x80000000

.field public static final ALL_INTEGER:Ljava/lang/Integer;

.field public static final DEBUG:Lch/qos/logback/classic/Level;

.field public static final DEBUG_INT:I = 0x2710

.field public static final DEBUG_INTEGER:Ljava/lang/Integer;

.field public static final ERROR:Lch/qos/logback/classic/Level;

.field public static final ERROR_INT:I = 0x9c40

.field public static final ERROR_INTEGER:Ljava/lang/Integer;

.field public static final INFO:Lch/qos/logback/classic/Level;

.field public static final INFO_INT:I = 0x4e20

.field public static final INFO_INTEGER:Ljava/lang/Integer;

.field public static final OFF:Lch/qos/logback/classic/Level;

.field public static final OFF_INT:I = 0x7fffffff

.field public static final OFF_INTEGER:Ljava/lang/Integer;

.field public static final TRACE:Lch/qos/logback/classic/Level;

.field public static final TRACE_INT:I = 0x1388

.field public static final TRACE_INTEGER:Ljava/lang/Integer;

.field public static final WARN:Lch/qos/logback/classic/Level;

.field public static final WARN_INT:I = 0x7530

.field public static final WARN_INTEGER:Ljava/lang/Integer;

.field private static final serialVersionUID:J = -0xb4c3d0f032cb399L


# instance fields
.field public final levelInt:I

.field public final levelStr:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    const v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    sput-object v1, Lch/qos/logback/classic/Level;->OFF_INTEGER:Ljava/lang/Integer;

    .line 9
    .line 10
    const v1, 0x9c40

    .line 11
    .line 12
    .line 13
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    sput-object v2, Lch/qos/logback/classic/Level;->ERROR_INTEGER:Ljava/lang/Integer;

    .line 18
    .line 19
    const/16 v2, 0x7530

    .line 20
    .line 21
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    sput-object v3, Lch/qos/logback/classic/Level;->WARN_INTEGER:Ljava/lang/Integer;

    .line 26
    .line 27
    const/16 v3, 0x4e20

    .line 28
    .line 29
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    sput-object v4, Lch/qos/logback/classic/Level;->INFO_INTEGER:Ljava/lang/Integer;

    .line 34
    .line 35
    const/16 v4, 0x2710

    .line 36
    .line 37
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    sput-object v5, Lch/qos/logback/classic/Level;->DEBUG_INTEGER:Ljava/lang/Integer;

    .line 42
    .line 43
    const/16 v5, 0x1388

    .line 44
    .line 45
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    sput-object v6, Lch/qos/logback/classic/Level;->TRACE_INTEGER:Ljava/lang/Integer;

    .line 50
    .line 51
    const/high16 v6, -0x80000000

    .line 52
    .line 53
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    sput-object v7, Lch/qos/logback/classic/Level;->ALL_INTEGER:Ljava/lang/Integer;

    .line 58
    .line 59
    new-instance v7, Lch/qos/logback/classic/Level;

    .line 60
    .line 61
    const-string v8, "OFF"

    .line 62
    .line 63
    invoke-direct {v7, v0, v8}, Lch/qos/logback/classic/Level;-><init>(ILjava/lang/String;)V

    .line 64
    .line 65
    .line 66
    sput-object v7, Lch/qos/logback/classic/Level;->OFF:Lch/qos/logback/classic/Level;

    .line 67
    .line 68
    new-instance v0, Lch/qos/logback/classic/Level;

    .line 69
    .line 70
    const-string v7, "ERROR"

    .line 71
    .line 72
    invoke-direct {v0, v1, v7}, Lch/qos/logback/classic/Level;-><init>(ILjava/lang/String;)V

    .line 73
    .line 74
    .line 75
    sput-object v0, Lch/qos/logback/classic/Level;->ERROR:Lch/qos/logback/classic/Level;

    .line 76
    .line 77
    new-instance v0, Lch/qos/logback/classic/Level;

    .line 78
    .line 79
    const-string v1, "WARN"

    .line 80
    .line 81
    invoke-direct {v0, v2, v1}, Lch/qos/logback/classic/Level;-><init>(ILjava/lang/String;)V

    .line 82
    .line 83
    .line 84
    sput-object v0, Lch/qos/logback/classic/Level;->WARN:Lch/qos/logback/classic/Level;

    .line 85
    .line 86
    new-instance v0, Lch/qos/logback/classic/Level;

    .line 87
    .line 88
    const-string v1, "INFO"

    .line 89
    .line 90
    invoke-direct {v0, v3, v1}, Lch/qos/logback/classic/Level;-><init>(ILjava/lang/String;)V

    .line 91
    .line 92
    .line 93
    sput-object v0, Lch/qos/logback/classic/Level;->INFO:Lch/qos/logback/classic/Level;

    .line 94
    .line 95
    new-instance v0, Lch/qos/logback/classic/Level;

    .line 96
    .line 97
    const-string v1, "DEBUG"

    .line 98
    .line 99
    invoke-direct {v0, v4, v1}, Lch/qos/logback/classic/Level;-><init>(ILjava/lang/String;)V

    .line 100
    .line 101
    .line 102
    sput-object v0, Lch/qos/logback/classic/Level;->DEBUG:Lch/qos/logback/classic/Level;

    .line 103
    .line 104
    new-instance v0, Lch/qos/logback/classic/Level;

    .line 105
    .line 106
    const-string v1, "TRACE"

    .line 107
    .line 108
    invoke-direct {v0, v5, v1}, Lch/qos/logback/classic/Level;-><init>(ILjava/lang/String;)V

    .line 109
    .line 110
    .line 111
    sput-object v0, Lch/qos/logback/classic/Level;->TRACE:Lch/qos/logback/classic/Level;

    .line 112
    .line 113
    new-instance v0, Lch/qos/logback/classic/Level;

    .line 114
    .line 115
    const-string v1, "ALL"

    .line 116
    .line 117
    invoke-direct {v0, v6, v1}, Lch/qos/logback/classic/Level;-><init>(ILjava/lang/String;)V

    .line 118
    .line 119
    .line 120
    sput-object v0, Lch/qos/logback/classic/Level;->ALL:Lch/qos/logback/classic/Level;

    .line 121
    .line 122
    return-void
.end method

.method private constructor <init>(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lch/qos/logback/classic/Level;->levelInt:I

    .line 5
    .line 6
    iput-object p2, p0, Lch/qos/logback/classic/Level;->levelStr:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public static fromLocationAwareLoggerInteger(I)Lch/qos/logback/classic/Level;
    .locals 2

    .line 1
    if-eqz p0, :cond_4

    .line 2
    .line 3
    const/16 v0, 0xa

    .line 4
    .line 5
    if-eq p0, v0, :cond_3

    .line 6
    .line 7
    const/16 v0, 0x14

    .line 8
    .line 9
    if-eq p0, v0, :cond_2

    .line 10
    .line 11
    const/16 v0, 0x1e

    .line 12
    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    const/16 v0, 0x28

    .line 16
    .line 17
    if-ne p0, v0, :cond_0

    .line 18
    .line 19
    sget-object p0, Lch/qos/logback/classic/Level;->ERROR:Lch/qos/logback/classic/Level;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 23
    .line 24
    new-instance v1, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p0, " not a valid level value"

    .line 33
    .line 34
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v0

    .line 45
    :cond_1
    sget-object p0, Lch/qos/logback/classic/Level;->WARN:Lch/qos/logback/classic/Level;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    sget-object p0, Lch/qos/logback/classic/Level;->INFO:Lch/qos/logback/classic/Level;

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    sget-object p0, Lch/qos/logback/classic/Level;->DEBUG:Lch/qos/logback/classic/Level;

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_4
    sget-object p0, Lch/qos/logback/classic/Level;->TRACE:Lch/qos/logback/classic/Level;

    .line 55
    .line 56
    :goto_0
    return-object p0
.end method

.method private readResolve()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lch/qos/logback/classic/Level;->levelInt:I

    .line 2
    .line 3
    invoke-static {v0}, Lch/qos/logback/classic/Level;->toLevel(I)Lch/qos/logback/classic/Level;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static toLevel(I)Lch/qos/logback/classic/Level;
    .locals 1

    .line 1
    sget-object v0, Lch/qos/logback/classic/Level;->DEBUG:Lch/qos/logback/classic/Level;

    invoke-static {p0, v0}, Lch/qos/logback/classic/Level;->toLevel(ILch/qos/logback/classic/Level;)Lch/qos/logback/classic/Level;

    move-result-object p0

    return-object p0
.end method

.method public static toLevel(ILch/qos/logback/classic/Level;)Lch/qos/logback/classic/Level;
    .locals 1

    .line 2
    const/high16 v0, -0x80000000

    if-eq p0, v0, :cond_6

    const/16 v0, 0x1388

    if-eq p0, v0, :cond_5

    const/16 v0, 0x2710

    if-eq p0, v0, :cond_4

    const/16 v0, 0x4e20

    if-eq p0, v0, :cond_3

    const/16 v0, 0x7530

    if-eq p0, v0, :cond_2

    const v0, 0x9c40

    if-eq p0, v0, :cond_1

    const v0, 0x7fffffff

    if-eq p0, v0, :cond_0

    return-object p1

    :cond_0
    sget-object p0, Lch/qos/logback/classic/Level;->OFF:Lch/qos/logback/classic/Level;

    return-object p0

    :cond_1
    sget-object p0, Lch/qos/logback/classic/Level;->ERROR:Lch/qos/logback/classic/Level;

    return-object p0

    :cond_2
    sget-object p0, Lch/qos/logback/classic/Level;->WARN:Lch/qos/logback/classic/Level;

    return-object p0

    :cond_3
    sget-object p0, Lch/qos/logback/classic/Level;->INFO:Lch/qos/logback/classic/Level;

    return-object p0

    :cond_4
    sget-object p0, Lch/qos/logback/classic/Level;->DEBUG:Lch/qos/logback/classic/Level;

    return-object p0

    :cond_5
    sget-object p0, Lch/qos/logback/classic/Level;->TRACE:Lch/qos/logback/classic/Level;

    return-object p0

    :cond_6
    sget-object p0, Lch/qos/logback/classic/Level;->ALL:Lch/qos/logback/classic/Level;

    return-object p0
.end method

.method public static toLevel(Ljava/lang/String;)Lch/qos/logback/classic/Level;
    .locals 1

    .line 3
    sget-object v0, Lch/qos/logback/classic/Level;->DEBUG:Lch/qos/logback/classic/Level;

    invoke-static {p0, v0}, Lch/qos/logback/classic/Level;->toLevel(Ljava/lang/String;Lch/qos/logback/classic/Level;)Lch/qos/logback/classic/Level;

    move-result-object p0

    return-object p0
.end method

.method public static toLevel(Ljava/lang/String;Lch/qos/logback/classic/Level;)Lch/qos/logback/classic/Level;
    .locals 1

    .line 4
    if-nez p0, :cond_0

    return-object p1

    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    const-string v0, "ALL"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object p0, Lch/qos/logback/classic/Level;->ALL:Lch/qos/logback/classic/Level;

    return-object p0

    :cond_1
    const-string v0, "TRACE"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object p0, Lch/qos/logback/classic/Level;->TRACE:Lch/qos/logback/classic/Level;

    return-object p0

    :cond_2
    const-string v0, "DEBUG"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object p0, Lch/qos/logback/classic/Level;->DEBUG:Lch/qos/logback/classic/Level;

    return-object p0

    :cond_3
    const-string v0, "INFO"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_4

    sget-object p0, Lch/qos/logback/classic/Level;->INFO:Lch/qos/logback/classic/Level;

    return-object p0

    :cond_4
    const-string v0, "WARN"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_5

    sget-object p0, Lch/qos/logback/classic/Level;->WARN:Lch/qos/logback/classic/Level;

    return-object p0

    :cond_5
    const-string v0, "ERROR"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_6

    sget-object p0, Lch/qos/logback/classic/Level;->ERROR:Lch/qos/logback/classic/Level;

    return-object p0

    :cond_6
    const-string v0, "OFF"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_7

    sget-object p0, Lch/qos/logback/classic/Level;->OFF:Lch/qos/logback/classic/Level;

    return-object p0

    :cond_7
    return-object p1
.end method

.method public static toLocationAwareLoggerInteger(Lch/qos/logback/classic/Level;)I
    .locals 2

    .line 1
    if-eqz p0, :cond_5

    .line 2
    .line 3
    invoke-virtual {p0}, Lch/qos/logback/classic/Level;->toInt()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1388

    .line 8
    .line 9
    if-eq v0, v1, :cond_4

    .line 10
    .line 11
    const/16 v1, 0x2710

    .line 12
    .line 13
    if-eq v0, v1, :cond_3

    .line 14
    .line 15
    const/16 v1, 0x4e20

    .line 16
    .line 17
    if-eq v0, v1, :cond_2

    .line 18
    .line 19
    const/16 v1, 0x7530

    .line 20
    .line 21
    if-eq v0, v1, :cond_1

    .line 22
    .line 23
    const v1, 0x9c40

    .line 24
    .line 25
    .line 26
    if-ne v0, v1, :cond_0

    .line 27
    .line 28
    const/16 p0, 0x28

    .line 29
    .line 30
    return p0

    .line 31
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 32
    .line 33
    new-instance v1, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p0, " not a valid level value"

    .line 42
    .line 43
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw v0

    .line 54
    :cond_1
    const/16 p0, 0x1e

    .line 55
    .line 56
    return p0

    .line 57
    :cond_2
    const/16 p0, 0x14

    .line 58
    .line 59
    return p0

    .line 60
    :cond_3
    const/16 p0, 0xa

    .line 61
    .line 62
    return p0

    .line 63
    :cond_4
    const/4 p0, 0x0

    .line 64
    return p0

    .line 65
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 66
    .line 67
    const-string v0, "null level parameter is not admitted"

    .line 68
    .line 69
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Lch/qos/logback/classic/Level;
    .locals 1

    .line 1
    sget-object v0, Lch/qos/logback/classic/Level;->DEBUG:Lch/qos/logback/classic/Level;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lch/qos/logback/classic/Level;->toLevel(Ljava/lang/String;Lch/qos/logback/classic/Level;)Lch/qos/logback/classic/Level;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public isGreaterOrEqual(Lch/qos/logback/classic/Level;)Z
    .locals 1

    .line 1
    iget v0, p0, Lch/qos/logback/classic/Level;->levelInt:I

    .line 2
    .line 3
    iget p1, p1, Lch/qos/logback/classic/Level;->levelInt:I

    .line 4
    .line 5
    if-lt v0, p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    return p1
.end method

.method public toInt()I
    .locals 1

    .line 1
    iget v0, p0, Lch/qos/logback/classic/Level;->levelInt:I

    .line 2
    .line 3
    return v0
.end method

.method public toInteger()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget v0, p0, Lch/qos/logback/classic/Level;->levelInt:I

    .line 2
    .line 3
    const/high16 v1, -0x80000000

    .line 4
    .line 5
    if-eq v0, v1, :cond_6

    .line 6
    .line 7
    const/16 v1, 0x1388

    .line 8
    .line 9
    if-eq v0, v1, :cond_5

    .line 10
    .line 11
    const/16 v1, 0x2710

    .line 12
    .line 13
    if-eq v0, v1, :cond_4

    .line 14
    .line 15
    const/16 v1, 0x4e20

    .line 16
    .line 17
    if-eq v0, v1, :cond_3

    .line 18
    .line 19
    const/16 v1, 0x7530

    .line 20
    .line 21
    if-eq v0, v1, :cond_2

    .line 22
    .line 23
    const v1, 0x9c40

    .line 24
    .line 25
    .line 26
    if-eq v0, v1, :cond_1

    .line 27
    .line 28
    const v1, 0x7fffffff

    .line 29
    .line 30
    .line 31
    if-ne v0, v1, :cond_0

    .line 32
    .line 33
    sget-object v0, Lch/qos/logback/classic/Level;->OFF_INTEGER:Ljava/lang/Integer;

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    new-instance v1, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v2, "Level "

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v2, p0, Lch/qos/logback/classic/Level;->levelStr:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v2, ", "

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget v2, p0, Lch/qos/logback/classic/Level;->levelInt:I

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v2, " is unknown."

    .line 64
    .line 65
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw v0

    .line 76
    :cond_1
    sget-object v0, Lch/qos/logback/classic/Level;->ERROR_INTEGER:Ljava/lang/Integer;

    .line 77
    .line 78
    return-object v0

    .line 79
    :cond_2
    sget-object v0, Lch/qos/logback/classic/Level;->WARN_INTEGER:Ljava/lang/Integer;

    .line 80
    .line 81
    return-object v0

    .line 82
    :cond_3
    sget-object v0, Lch/qos/logback/classic/Level;->INFO_INTEGER:Ljava/lang/Integer;

    .line 83
    .line 84
    return-object v0

    .line 85
    :cond_4
    sget-object v0, Lch/qos/logback/classic/Level;->DEBUG_INTEGER:Ljava/lang/Integer;

    .line 86
    .line 87
    return-object v0

    .line 88
    :cond_5
    sget-object v0, Lch/qos/logback/classic/Level;->TRACE_INTEGER:Ljava/lang/Integer;

    .line 89
    .line 90
    return-object v0

    .line 91
    :cond_6
    sget-object v0, Lch/qos/logback/classic/Level;->ALL_INTEGER:Ljava/lang/Integer;

    .line 92
    .line 93
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/Level;->levelStr:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
