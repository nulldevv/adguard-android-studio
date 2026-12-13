.class public Lcom/adguard/dnslibs/proxy/UpstreamSettings;
.super Ljava/lang/Object;
.source "UpstreamSettings.java"


# instance fields
.field private address:Ljava/lang/String;

.field private bootstrap:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private fingerprints:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private id:I

.field private outboundInterfaceName:Ljava/lang/String;

.field private serverIp:[B


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->bootstrap:Ljava/util/List;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->fingerprints:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;[BI)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;[BI)V"
        }
    .end annotation

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->bootstrap:Ljava/util/List;

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->fingerprints:Ljava/util/List;

    .line 7
    invoke-virtual {p0, p1}, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->setAddress(Ljava/lang/String;)V

    .line 8
    invoke-virtual {p0, p2}, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->setBootstrap(Ljava/util/List;)V

    .line 9
    invoke-virtual {p0, p3}, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->setServerIp([B)V

    .line 10
    invoke-virtual {p0, p4}, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->setId(I)V

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eq v2, v3, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    check-cast p1, Lcom/adguard/dnslibs/proxy/UpstreamSettings;

    .line 20
    .line 21
    iget v2, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->id:I

    .line 22
    .line 23
    iget v3, p1, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->id:I

    .line 24
    .line 25
    if-ne v2, v3, :cond_2

    .line 26
    .line 27
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->address:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->address:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->bootstrap:Ljava/util/List;

    .line 38
    .line 39
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->bootstrap:Ljava/util/List;

    .line 40
    .line 41
    invoke-interface {v2, v3}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->serverIp:[B

    .line 48
    .line 49
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->serverIp:[B

    .line 50
    .line 51
    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_2

    .line 56
    .line 57
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->outboundInterfaceName:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->outboundInterfaceName:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_2

    .line 66
    .line 67
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->fingerprints:Ljava/util/List;

    .line 68
    .line 69
    iget-object p1, p1, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->fingerprints:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {v2, p1}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_2

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    move v0, v1

    .line 79
    :goto_0
    return v0

    .line 80
    :cond_3
    :goto_1
    return v1
.end method

.method public getAddress()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->address:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBootstrap()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->bootstrap:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFingerprints()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->fingerprints:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->id:I

    .line 2
    .line 3
    return v0
.end method

.method public getOutboundInterfaceName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->outboundInterfaceName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServerIp()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->serverIp:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 7

    .line 1
    iget v0, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->id:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->address:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v3, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->bootstrap:Ljava/util/List;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->serverIp:[B

    .line 12
    .line 13
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([B)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    iget-object v5, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->outboundInterfaceName:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v6, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->fingerprints:Ljava/util/List;

    .line 24
    .line 25
    filled-new-array/range {v1 .. v6}, [Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    return v0
.end method

.method public setAddress(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->address:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBootstrap(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->bootstrap:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->bootstrap:Ljava/util/List;

    .line 15
    .line 16
    return-void
.end method

.method public setFingerprints(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->fingerprints:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->id:I

    .line 2
    .line 3
    return-void
.end method

.method public setOutboundInterfaceName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->outboundInterfaceName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setServerIp([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->serverIp:[B

    .line 2
    .line 3
    return-void
.end method
