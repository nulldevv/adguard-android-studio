.class public final Lx8/B0;
.super Ljava/lang/Object;
.source "ReverseMap.java"


# static fields
.field public static a:Lx8/j0;

.field public static b:Lx8/j0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "in-addr.arpa."

    .line 2
    .line 3
    invoke-static {v0}, Lx8/j0;->l(Ljava/lang/String;)Lx8/j0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lx8/B0;->a:Lx8/j0;

    .line 8
    .line 9
    const-string v0, "ip6.arpa."

    .line 10
    .line 11
    invoke-static {v0}, Lx8/j0;->l(Ljava/lang/String;)Lx8/j0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lx8/B0;->b:Lx8/j0;

    .line 16
    .line 17
    return-void
.end method

.method public static a(Ljava/net/InetAddress;)Lx8/j0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/net/InetAddress;->getAddress()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lx8/B0;->b([B)Lx8/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static b([B)Lx8/j0;
    .locals 8

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x4

    .line 3
    if-eq v0, v1, :cond_1

    .line 4
    .line 5
    array-length v0, p0

    .line 6
    const/16 v2, 0x10

    .line 7
    .line 8
    if-ne v0, v2, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 12
    .line 13
    const-string v0, "array must contain 4 or 16 elements"

    .line 14
    .line 15
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p0

    .line 19
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/StringBuffer;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 22
    .line 23
    .line 24
    array-length v2, p0

    .line 25
    const-string v3, "."

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    if-ne v2, v1, :cond_3

    .line 29
    .line 30
    array-length v2, p0

    .line 31
    sub-int/2addr v2, v4

    .line 32
    :goto_1
    if-ltz v2, :cond_7

    .line 33
    .line 34
    aget-byte v4, p0, v2

    .line 35
    .line 36
    and-int/lit16 v4, v4, 0xff

    .line 37
    .line 38
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 39
    .line 40
    .line 41
    if-lez v2, :cond_2

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 44
    .line 45
    .line 46
    :cond_2
    add-int/lit8 v2, v2, -0x1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    array-length v2, p0

    .line 50
    sub-int/2addr v2, v4

    .line 51
    :goto_2
    if-ltz v2, :cond_7

    .line 52
    .line 53
    aget-byte v5, p0, v2

    .line 54
    .line 55
    and-int/lit16 v6, v5, 0xff

    .line 56
    .line 57
    shr-int/2addr v6, v1

    .line 58
    and-int/lit8 v5, v5, 0xf

    .line 59
    .line 60
    filled-new-array {v6, v5}, [I

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    move v6, v4

    .line 65
    :goto_3
    if-ltz v6, :cond_6

    .line 66
    .line 67
    aget v7, v5, v6

    .line 68
    .line 69
    invoke-static {v7}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    invoke-virtual {v0, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 74
    .line 75
    .line 76
    if-gtz v2, :cond_4

    .line 77
    .line 78
    if-lez v6, :cond_5

    .line 79
    .line 80
    :cond_4
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 81
    .line 82
    .line 83
    :cond_5
    add-int/lit8 v6, v6, -0x1

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_6
    add-int/lit8 v2, v2, -0x1

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_7
    :try_start_0
    array-length p0, p0

    .line 90
    if-ne p0, v1, :cond_8

    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    sget-object v0, Lx8/B0;->a:Lx8/j0;

    .line 97
    .line 98
    invoke-static {p0, v0}, Lx8/j0;->o(Ljava/lang/String;Lx8/j0;)Lx8/j0;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    return-object p0

    .line 103
    :cond_8
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    sget-object v0, Lx8/B0;->b:Lx8/j0;

    .line 108
    .line 109
    invoke-static {p0, v0}, Lx8/j0;->o(Ljava/lang/String;Lx8/j0;)Lx8/j0;

    .line 110
    .line 111
    .line 112
    move-result-object p0
    :try_end_0
    .catch Lx8/W0; {:try_start_0 .. :try_end_0} :catch_0

    .line 113
    return-object p0

    .line 114
    :catch_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 115
    .line 116
    const-string v0, "name cannot be invalid"

    .line 117
    .line 118
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw p0
.end method
