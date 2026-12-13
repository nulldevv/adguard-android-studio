.class public final LE/j;
.super Ljava/lang/Object;
.source "FilteringLogEventMapping.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LE/j$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\'\u0010\u000c\u001a\u00020\u000b*\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a\u0011\u0010\u0010\u001a\u00020\u000f*\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u000e*\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a#\u0010\u0016\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\u000e2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0000\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a#\u0010\u001b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\u00082\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001a\u001b\u0010 \u001a\u00020\u001f*\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0002\u00a2\u0006\u0004\u0008 \u0010!\u00a8\u0006\""
    }
    d2 = {
        "Lcom/adguard/corelibs/proxy/RequestProcessedEvent;",
        "Lcom/adguard/corelibs/proxy/TlsInfoEvent;",
        "tlsInfo",
        "LE/h$o;",
        "e",
        "(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Lcom/adguard/corelibs/proxy/TlsInfoEvent;)LE/h$o;",
        "Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;",
        "Lkotlin/Function1;",
        "",
        "",
        "upstreamById",
        "LE/h$k;",
        "d",
        "(Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;Lkotlin/jvm/functions/Function1;)LE/h$k;",
        "Lcom/adguard/corelibs/network/Protocol;",
        "LE/o;",
        "g",
        "(Lcom/adguard/corelibs/network/Protocol;)LE/o;",
        "f",
        "(LE/o;)Lcom/adguard/corelibs/network/Protocol;",
        "protocol",
        "domain",
        "c",
        "(Lcom/adguard/corelibs/network/Protocol;Ljava/lang/String;)Ljava/lang/String;",
        "responseCode",
        "Lcom/adguard/corelibs/proxy/HttpHeaders;",
        "responseHeaders",
        "b",
        "(ILcom/adguard/corelibs/proxy/HttpHeaders;)Ljava/lang/String;",
        "Ljava/util/EnumSet;",
        "Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;",
        "",
        "a",
        "(Ljava/util/EnumSet;)Z",
        "base_tvRelease"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static final a(Ljava/util/EnumSet;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/EnumSet<",
            "Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;",
            ">;)Z"
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->NONE:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 11
    .line 12
    filled-new-array {v0}, [Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Ln6/i;->u0([Ljava/lang/Object;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v0, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_1

    .line 39
    .line 40
    const/4 p0, 0x0

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 43
    :goto_1
    return p0
.end method

.method public static final b(ILcom/adguard/corelibs/proxy/HttpHeaders;)Ljava/lang/String;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    const/16 v1, 0x12c

    .line 6
    .line 7
    if-lt p0, v1, :cond_4

    .line 8
    .line 9
    const/16 v1, 0x190

    .line 10
    .line 11
    if-lt p0, v1, :cond_1

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_1
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getHeaders()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string p1, "getHeaders(...)"

    .line 19
    .line 20
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-interface {p0, p1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    :cond_2
    invoke-interface {p0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_3

    .line 36
    .line 37
    invoke-interface {p0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    move-object v1, p1

    .line 42
    check-cast v1, Lcom/adguard/corelibs/proxy/HttpHeader;

    .line 43
    .line 44
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/HttpHeader;->getName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-string v2, "location"

    .line 49
    .line 50
    const/4 v3, 0x1

    .line 51
    invoke-static {v1, v2, v3}, LV7/o;->x(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    move-object p1, v0

    .line 59
    :goto_0
    check-cast p1, Lcom/adguard/corelibs/proxy/HttpHeader;

    .line 60
    .line 61
    if-eqz p1, :cond_4

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/HttpHeader;->getValue()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    :cond_4
    :goto_1
    return-object v0
.end method

.method public static final c(Lcom/adguard/corelibs/network/Protocol;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "protocol"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0

    .line 10
    :cond_0
    sget-object v0, LE/j$a;->b:[I

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    aget p0, v0, p0

    .line 17
    .line 18
    packed-switch p0, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    new-instance p0, Lm6/l;

    .line 22
    .line 23
    invoke-direct {p0}, Lm6/l;-><init>()V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :pswitch_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string/jumbo v0, "stun://"

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    goto :goto_0

    .line 46
    :pswitch_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v0, "iquic://"

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    goto :goto_0

    .line 64
    :pswitch_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    const-string v0, "gquic://"

    .line 70
    .line 71
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    goto :goto_0

    .line 82
    :pswitch_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    const-string/jumbo v0, "udp://"

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    goto :goto_0

    .line 101
    :pswitch_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    .line 105
    .line 106
    const-string/jumbo v0, "tcp://"

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    goto :goto_0

    .line 120
    :pswitch_5
    new-instance p0, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 123
    .line 124
    .line 125
    const-string v0, "https://"

    .line 126
    .line 127
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    :goto_0
    return-object p0

    .line 138
    nop

    .line 139
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final d(Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;Lkotlin/jvm/functions/Function1;)LE/h$k;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;)",
            "LE/h$k;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const-string v3, "<this>"

    .line 6
    .line 7
    move-object/from16 v4, p0

    .line 8
    .line 9
    invoke-static {v4, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string/jumbo v3, "upstreamById"

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getDomain()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-static {v3}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v3}, LV7/o;->y(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    xor-int/2addr v5, v2

    .line 30
    const/4 v6, 0x0

    .line 31
    if-eqz v5, :cond_0

    .line 32
    .line 33
    move-object v9, v3

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v9, v6

    .line 36
    :goto_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v5, "dns://"

    .line 42
    .line 43
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v5, "/"

    .line 50
    .line 51
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v10

    .line 58
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getType()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v11

    .line 62
    const-string v3, "getType(...)"

    .line 63
    .line 64
    invoke-static {v11, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getAnswer()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    if-eqz v3, :cond_2

    .line 72
    .line 73
    invoke-static {v3}, LV7/o;->y(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-eqz v5, :cond_1

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_1
    move v5, v1

    .line 81
    goto :goto_2

    .line 82
    :cond_2
    :goto_1
    move v5, v2

    .line 83
    :goto_2
    xor-int/2addr v5, v2

    .line 84
    if-eqz v5, :cond_3

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_3
    move-object v3, v6

    .line 88
    :goto_3
    if-eqz v3, :cond_4

    .line 89
    .line 90
    new-array v5, v2, [C

    .line 91
    .line 92
    const/16 v7, 0xa

    .line 93
    .line 94
    aput-char v7, v5, v1

    .line 95
    .line 96
    invoke-static {v3, v5}, LV7/o;->e1(Ljava/lang/String;[C)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    if-eqz v3, :cond_4

    .line 101
    .line 102
    :goto_4
    move-object v12, v3

    .line 103
    goto :goto_5

    .line 104
    :cond_4
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getStatus()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    if-eqz v3, :cond_5

    .line 109
    .line 110
    invoke-static {v3}, LV7/o;->y(Ljava/lang/CharSequence;)Z

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    xor-int/2addr v5, v2

    .line 115
    if-eqz v5, :cond_5

    .line 116
    .line 117
    goto :goto_4

    .line 118
    :cond_5
    move-object v12, v6

    .line 119
    :goto_5
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getOriginalAnswer()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    if-eqz v3, :cond_6

    .line 124
    .line 125
    invoke-static {v3}, LV7/o;->y(Ljava/lang/CharSequence;)Z

    .line 126
    .line 127
    .line 128
    move-result v5

    .line 129
    xor-int/2addr v5, v2

    .line 130
    if-eqz v5, :cond_6

    .line 131
    .line 132
    move-object v13, v3

    .line 133
    goto :goto_6

    .line 134
    :cond_6
    move-object v13, v6

    .line 135
    :goto_6
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getUpstreamId()Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    if-eqz v3, :cond_7

    .line 140
    .line 141
    invoke-interface {v0, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, Ljava/lang/String;

    .line 146
    .line 147
    move-object v14, v0

    .line 148
    goto :goto_7

    .line 149
    :cond_7
    move-object v14, v6

    .line 150
    :goto_7
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getElapsed()I

    .line 151
    .line 152
    .line 153
    move-result v15

    .line 154
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getStartTime()J

    .line 155
    .line 156
    .line 157
    move-result-wide v16

    .line 158
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getBytesSent()I

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    int-to-long v7, v0

    .line 163
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getBytesReceived()I

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    int-to-long v1, v0

    .line 168
    new-instance v0, LE/a;

    .line 169
    .line 170
    const-string v18, "com.adguard.dns"

    .line 171
    .line 172
    move-wide/from16 v19, v7

    .line 173
    .line 174
    move-object v7, v0

    .line 175
    move-object/from16 v8, v18

    .line 176
    .line 177
    move-wide/from16 v18, v19

    .line 178
    .line 179
    move-wide/from16 v20, v1

    .line 180
    .line 181
    invoke-direct/range {v7 .. v21}, LE/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJJJ)V

    .line 182
    .line 183
    .line 184
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getRules()Ljava/util/List;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    if-eqz v1, :cond_a

    .line 189
    .line 190
    new-instance v6, Ljava/util/HashMap;

    .line 191
    .line 192
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 193
    .line 194
    .line 195
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    const/4 v3, 0x0

    .line 200
    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 201
    .line 202
    .line 203
    move-result v2

    .line 204
    if-eqz v2, :cond_a

    .line 205
    .line 206
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    const/4 v5, 0x1

    .line 211
    add-int/lit8 v7, v3, 0x1

    .line 212
    .line 213
    if-gez v3, :cond_8

    .line 214
    .line 215
    invoke-static {}, Ln6/q;->w()V

    .line 216
    .line 217
    .line 218
    :cond_8
    check-cast v2, Ljava/lang/String;

    .line 219
    .line 220
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getFilterListIds()[I

    .line 221
    .line 222
    .line 223
    move-result-object v8

    .line 224
    aget v3, v8, v3

    .line 225
    .line 226
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    invoke-interface {v6, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v8

    .line 234
    if-nez v8, :cond_9

    .line 235
    .line 236
    new-instance v8, Ljava/util/ArrayList;

    .line 237
    .line 238
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 239
    .line 240
    .line 241
    invoke-interface {v6, v3, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    :cond_9
    check-cast v8, Ljava/util/List;

    .line 245
    .line 246
    invoke-static {v2}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 247
    .line 248
    .line 249
    invoke-interface {v8, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move v3, v7

    .line 253
    goto :goto_8

    .line 254
    :cond_a
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getBlockingReason()Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    if-nez v1, :cond_b

    .line 259
    .line 260
    sget-object v1, Lcom/adguard/dnslibs/proxy/DnsBlockingReason;->NONE:Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 261
    .line 262
    :cond_b
    sget-object v2, Lcom/adguard/dnslibs/proxy/DnsBlockingReason;->NONE:Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 263
    .line 264
    if-eq v1, v2, :cond_c

    .line 265
    .line 266
    new-instance v2, LE/h$e;

    .line 267
    .line 268
    invoke-direct {v2, v0, v6, v1}, LE/h$e;-><init>(LE/a;Ljava/util/Map;Lcom/adguard/dnslibs/proxy/DnsBlockingReason;)V

    .line 269
    .line 270
    .line 271
    goto :goto_a

    .line 272
    :cond_c
    if-eqz v6, :cond_f

    .line 273
    .line 274
    invoke-interface {v6}, Ljava/util/Map;->isEmpty()Z

    .line 275
    .line 276
    .line 277
    move-result v2

    .line 278
    if-eqz v2, :cond_d

    .line 279
    .line 280
    goto :goto_9

    .line 281
    :cond_d
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->isWhitelist()Z

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    if-eqz v2, :cond_e

    .line 286
    .line 287
    new-instance v2, LE/h$a;

    .line 288
    .line 289
    invoke-direct {v2, v0, v6}, LE/h$a;-><init>(LE/a;Ljava/util/Map;)V

    .line 290
    .line 291
    .line 292
    goto :goto_a

    .line 293
    :cond_e
    new-instance v2, LE/h$e;

    .line 294
    .line 295
    invoke-direct {v2, v0, v6, v1}, LE/h$e;-><init>(LE/a;Ljava/util/Map;Lcom/adguard/dnslibs/proxy/DnsBlockingReason;)V

    .line 296
    .line 297
    .line 298
    goto :goto_a

    .line 299
    :cond_f
    :goto_9
    new-instance v2, LE/h$p;

    .line 300
    .line 301
    invoke-direct {v2, v0}, LE/h$p;-><init>(LE/a;)V

    .line 302
    .line 303
    .line 304
    :goto_a
    return-object v2
.end method

.method public static final e(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Lcom/adguard/corelibs/proxy/TlsInfoEvent;)LE/h$o;
    .locals 39

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "<this>"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->host:Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    iget-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->host:Ljava/lang/String;

    .line 22
    .line 23
    :goto_0
    move-object v12, v2

    .line 24
    goto :goto_2

    .line 25
    :cond_1
    :goto_1
    iget-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->remoteAddress:Ljava/net/InetSocketAddress;

    .line 26
    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    sget-object v4, LC4/e;->n:LC4/e;

    .line 30
    .line 31
    invoke-virtual {v4, v2}, LC4/e;->t(Ljava/net/InetSocketAddress;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 v12, 0x0

    .line 37
    :goto_2
    iget-object v5, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->appName:Ljava/lang/String;

    .line 38
    .line 39
    const-string v2, "appName"

    .line 40
    .line 41
    invoke-static {v5, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object v6, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->protocol:Lcom/adguard/corelibs/network/Protocol;

    .line 45
    .line 46
    const-string v2, "protocol"

    .line 47
    .line 48
    invoke-static {v6, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-wide v7, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->sessionId:J

    .line 52
    .line 53
    iget-object v9, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->httpMethod:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v4, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->requestUrl:Ljava/lang/String;

    .line 56
    .line 57
    if-eqz v4, :cond_4

    .line 58
    .line 59
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-nez v4, :cond_3

    .line 64
    .line 65
    goto :goto_4

    .line 66
    :cond_3
    iget-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->requestUrl:Ljava/lang/String;

    .line 67
    .line 68
    :goto_3
    move-object v10, v2

    .line 69
    goto :goto_5

    .line 70
    :cond_4
    :goto_4
    iget-object v4, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->protocol:Lcom/adguard/corelibs/network/Protocol;

    .line 71
    .line 72
    invoke-static {v4, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-static {v4, v12}, LE/j;->c(Lcom/adguard/corelibs/network/Protocol;Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    goto :goto_3

    .line 80
    :goto_5
    iget-object v11, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->remoteAddress:Ljava/net/InetSocketAddress;

    .line 81
    .line 82
    iget-object v13, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->referrerUrl:Ljava/lang/String;

    .line 83
    .line 84
    iget v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->responseStatusCode:I

    .line 85
    .line 86
    iget-object v4, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->responseHeaders:Lcom/adguard/corelibs/proxy/HttpHeaders;

    .line 87
    .line 88
    invoke-static {v2, v4}, LE/j;->b(ILcom/adguard/corelibs/proxy/HttpHeaders;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v14

    .line 92
    iget-boolean v15, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->thirdParty:Z

    .line 93
    .line 94
    iget-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->modifiedMetaReason:Ljava/util/EnumSet;

    .line 95
    .line 96
    iget-object v4, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->modifiedContentReason:Ljava/util/EnumSet;

    .line 97
    .line 98
    move-object/from16 v17, v4

    .line 99
    .line 100
    iget-wide v3, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->startTime:J

    .line 101
    .line 102
    move-object/from16 v18, v2

    .line 103
    .line 104
    move-wide/from16 v19, v3

    .line 105
    .line 106
    iget-wide v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->elapsed:J

    .line 107
    .line 108
    move-wide/from16 v21, v2

    .line 109
    .line 110
    iget-wide v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->bytesSent:J

    .line 111
    .line 112
    move-wide/from16 v23, v2

    .line 113
    .line 114
    iget-wide v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->bytesReceived:J

    .line 115
    .line 116
    iget-object v4, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->resourceType:Ljava/util/EnumSet;

    .line 117
    .line 118
    move-wide/from16 v25, v2

    .line 119
    .line 120
    iget-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->requestStatus:Ljava/util/EnumSet;

    .line 121
    .line 122
    iget-object v3, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->appliedRules:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 123
    .line 124
    move-object/from16 v27, v4

    .line 125
    .line 126
    iget-object v4, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->appliedStealthmodeOptions:Ljava/util/EnumSet;

    .line 127
    .line 128
    invoke-static {v4}, LE/j;->a(Ljava/util/EnumSet;)Z

    .line 129
    .line 130
    .line 131
    move-result v28

    .line 132
    if-nez v28, :cond_5

    .line 133
    .line 134
    move-object/from16 v29, v4

    .line 135
    .line 136
    goto :goto_6

    .line 137
    :cond_5
    const/16 v29, 0x0

    .line 138
    .line 139
    :goto_6
    iget-object v4, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->remoteAddress:Ljava/net/InetSocketAddress;

    .line 140
    .line 141
    move-object/from16 v28, v3

    .line 142
    .line 143
    iget-object v3, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->language:Ljava/lang/String;

    .line 144
    .line 145
    if-eqz v1, :cond_6

    .line 146
    .line 147
    new-instance v16, LE/p;

    .line 148
    .line 149
    move-object/from16 v36, v4

    .line 150
    .line 151
    iget-object v4, v1, Lcom/adguard/corelibs/proxy/TlsInfoEvent;->cert:[B

    .line 152
    .line 153
    const-string v0, "cert"

    .line 154
    .line 155
    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    iget v0, v1, Lcom/adguard/corelibs/proxy/TlsInfoEvent;->tlsVersion:I

    .line 159
    .line 160
    move-object/from16 v37, v3

    .line 161
    .line 162
    iget-object v3, v1, Lcom/adguard/corelibs/proxy/TlsInfoEvent;->cipher:Ljava/lang/String;

    .line 163
    .line 164
    move-object/from16 v38, v2

    .line 165
    .line 166
    const-string v2, "cipher"

    .line 167
    .line 168
    invoke-static {v3, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    iget-boolean v2, v1, Lcom/adguard/corelibs/proxy/TlsInfoEvent;->ech:Z

    .line 172
    .line 173
    iget-boolean v1, v1, Lcom/adguard/corelibs/proxy/TlsInfoEvent;->quic:Z

    .line 174
    .line 175
    move-object/from16 v30, v16

    .line 176
    .line 177
    move-object/from16 v31, v4

    .line 178
    .line 179
    move/from16 v32, v0

    .line 180
    .line 181
    move-object/from16 v33, v3

    .line 182
    .line 183
    move/from16 v34, v2

    .line 184
    .line 185
    move/from16 v35, v1

    .line 186
    .line 187
    invoke-direct/range {v30 .. v35}, LE/p;-><init>([BILjava/lang/String;ZZ)V

    .line 188
    .line 189
    .line 190
    move-object/from16 v32, v16

    .line 191
    .line 192
    goto :goto_7

    .line 193
    :cond_6
    move-object/from16 v38, v2

    .line 194
    .line 195
    move-object/from16 v37, v3

    .line 196
    .line 197
    move-object/from16 v36, v4

    .line 198
    .line 199
    const/16 v32, 0x0

    .line 200
    .line 201
    :goto_7
    new-instance v0, LE/n;

    .line 202
    .line 203
    move-object/from16 v1, v17

    .line 204
    .line 205
    move-wide/from16 v2, v19

    .line 206
    .line 207
    move-object/from16 v30, v36

    .line 208
    .line 209
    move-object v4, v0

    .line 210
    move-object/from16 v16, v18

    .line 211
    .line 212
    move-wide/from16 v18, v2

    .line 213
    .line 214
    move-wide/from16 v20, v21

    .line 215
    .line 216
    move-wide/from16 v22, v23

    .line 217
    .line 218
    move-wide/from16 v24, v25

    .line 219
    .line 220
    move-object/from16 v26, v27

    .line 221
    .line 222
    move-object/from16 v27, v38

    .line 223
    .line 224
    move-object/from16 v31, v37

    .line 225
    .line 226
    invoke-direct/range {v4 .. v32}, LE/n;-><init>(Ljava/lang/String;Lcom/adguard/corelibs/network/Protocol;JLjava/lang/String;Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/EnumSet;Ljava/util/EnumSet;JJJJLjava/util/EnumSet;Ljava/util/EnumSet;Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;Ljava/util/EnumSet;Ljava/net/InetSocketAddress;Ljava/lang/String;LE/p;)V

    .line 227
    .line 228
    .line 229
    move-object/from16 v1, p0

    .line 230
    .line 231
    iget-object v2, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->mainRequestStatus:Lcom/adguard/corelibs/proxy/RequestStatus;

    .line 232
    .line 233
    if-nez v2, :cond_7

    .line 234
    .line 235
    const/4 v2, -0x1

    .line 236
    goto :goto_8

    .line 237
    :cond_7
    sget-object v3, LE/j$a;->a:[I

    .line 238
    .line 239
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    aget v2, v3, v2

    .line 244
    .line 245
    :goto_8
    packed-switch v2, :pswitch_data_0

    .line 246
    .line 247
    .line 248
    new-instance v0, Lm6/l;

    .line 249
    .line 250
    invoke-direct {v0}, Lm6/l;-><init>()V

    .line 251
    .line 252
    .line 253
    throw v0

    .line 254
    :pswitch_0
    new-instance v1, LE/h$q;

    .line 255
    .line 256
    invoke-direct {v1, v0}, LE/h$q;-><init>(LE/n;)V

    .line 257
    .line 258
    .line 259
    goto :goto_a

    .line 260
    :pswitch_1
    new-instance v2, LE/h$l;

    .line 261
    .line 262
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->requestFailedReason:Ljava/util/EnumSet;

    .line 263
    .line 264
    invoke-direct {v2, v0, v1}, LE/h$l;-><init>(LE/n;Ljava/util/EnumSet;)V

    .line 265
    .line 266
    .line 267
    :goto_9
    move-object v1, v2

    .line 268
    goto :goto_a

    .line 269
    :pswitch_2
    new-instance v1, LE/h$j;

    .line 270
    .line 271
    invoke-direct {v1, v0}, LE/h$j;-><init>(LE/n;)V

    .line 272
    .line 273
    .line 274
    goto :goto_a

    .line 275
    :pswitch_3
    new-instance v1, LE/h$m;

    .line 276
    .line 277
    invoke-direct {v1, v0}, LE/h$m;-><init>(LE/n;)V

    .line 278
    .line 279
    .line 280
    goto :goto_a

    .line 281
    :pswitch_4
    new-instance v1, LE/h$b;

    .line 282
    .line 283
    invoke-direct {v1, v0}, LE/h$b;-><init>(LE/n;)V

    .line 284
    .line 285
    .line 286
    goto :goto_a

    .line 287
    :pswitch_5
    new-instance v2, LE/h$g;

    .line 288
    .line 289
    iget-object v3, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->requestBlockedReason:Ljava/util/EnumSet;

    .line 290
    .line 291
    iget-boolean v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->safebrowsingHit:Z

    .line 292
    .line 293
    invoke-direct {v2, v0, v3, v1}, LE/h$g;-><init>(LE/n;Ljava/util/EnumSet;Z)V

    .line 294
    .line 295
    .line 296
    goto :goto_9

    .line 297
    :goto_a
    return-object v1

    .line 298
    nop

    .line 299
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final f(LE/o;)Lcom/adguard/corelibs/network/Protocol;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LE/j$a;->c:[I

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    aget p0, v0, p0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p0, v0, :cond_2

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p0, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-ne p0, v0, :cond_0

    .line 22
    .line 23
    sget-object p0, Lcom/adguard/corelibs/network/Protocol;->UDP:Lcom/adguard/corelibs/network/Protocol;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance p0, Lm6/l;

    .line 27
    .line 28
    invoke-direct {p0}, Lm6/l;-><init>()V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    sget-object p0, Lcom/adguard/corelibs/network/Protocol;->TCP:Lcom/adguard/corelibs/network/Protocol;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    sget-object p0, Lcom/adguard/corelibs/network/Protocol;->HTTP2:Lcom/adguard/corelibs/network/Protocol;

    .line 36
    .line 37
    :goto_0
    return-object p0
.end method

.method public static final g(Lcom/adguard/corelibs/network/Protocol;)LE/o;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LE/j$a;->b:[I

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    aget p0, v0, p0

    .line 13
    .line 14
    packed-switch p0, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    new-instance p0, Lm6/l;

    .line 18
    .line 19
    invoke-direct {p0}, Lm6/l;-><init>()V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :pswitch_0
    sget-object p0, LE/o;->Connection:LE/o;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :pswitch_1
    sget-object p0, LE/o;->TunnelRequest:LE/o;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :pswitch_2
    sget-object p0, LE/o;->WebRequest:LE/o;

    .line 30
    .line 31
    :goto_0
    return-object p0

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
