.class public final Lu9/J0;
.super Ljava/lang/Object;
.source "Serial.java"


# direct methods
.method public static a(JJ)I
    .locals 6

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p0, v0

    .line 4
    .line 5
    const-string v3, " out of range"

    .line 6
    .line 7
    if-ltz v2, :cond_3

    .line 8
    .line 9
    const-wide v4, 0xffffffffL

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    cmp-long v2, p0, v4

    .line 15
    .line 16
    if-gtz v2, :cond_3

    .line 17
    .line 18
    cmp-long v0, p2, v0

    .line 19
    .line 20
    if-ltz v0, :cond_2

    .line 21
    .line 22
    cmp-long v0, p2, v4

    .line 23
    .line 24
    if-gtz v0, :cond_2

    .line 25
    .line 26
    sub-long/2addr p0, p2

    .line 27
    cmp-long p2, p0, v4

    .line 28
    .line 29
    const-wide v0, 0x100000000L

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    if-ltz p2, :cond_0

    .line 35
    .line 36
    sub-long/2addr p0, v0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const-wide p2, -0xffffffffL

    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    cmp-long p2, p0, p2

    .line 44
    .line 45
    if-gez p2, :cond_1

    .line 46
    .line 47
    add-long/2addr p0, v0

    .line 48
    :cond_1
    :goto_0
    long-to-int p0, p0

    .line 49
    return p0

    .line 50
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 51
    .line 52
    new-instance p1, Ljava/lang/StringBuffer;

    .line 53
    .line 54
    invoke-direct {p1}, Ljava/lang/StringBuffer;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p0

    .line 71
    :cond_3
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 72
    .line 73
    new-instance p3, Ljava/lang/StringBuffer;

    .line 74
    .line 75
    invoke-direct {p3}, Ljava/lang/StringBuffer;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p3, p0, p1}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p3, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-direct {p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw p2
.end method
