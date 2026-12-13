.class public Lcom/adguard/corelibs/network/OutboundProxyConfig;
.super Ljava/lang/Object;
.source "OutboundProxyConfig.java"


# instance fields
.field private host:Ljava/lang/String;

.field private mode:Lcom/adguard/corelibs/network/OutboundProxyMode;

.field private pass:Ljava/lang/String;

.field private port:I

.field private trustAnyCertificate:Z

.field private udpThroughSocks5Enabled:Z

.field private user:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/adguard/corelibs/network/OutboundProxyMode;->DIRECT:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->mode:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getHost()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->host:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMode()Lcom/adguard/corelibs/network/OutboundProxyMode;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->mode:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPass()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->pass:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPort()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->port:I

    .line 2
    .line 3
    return v0
.end method

.method public getUser()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->user:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isTrustAnyCertificate()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->trustAnyCertificate:Z

    .line 2
    .line 3
    return v0
.end method

.method public isUdpThroughSocks5Enabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->udpThroughSocks5Enabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public setHost(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->host:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMode(Lcom/adguard/corelibs/network/OutboundProxyMode;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->mode:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 2
    .line 3
    return-void
.end method

.method public setPass(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->pass:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPort(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->port:I

    .line 2
    .line 3
    return-void
.end method

.method public setTrustAnyCertificate(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->trustAnyCertificate:Z

    .line 2
    .line 3
    return-void
.end method

.method public setUdpThroughSocks5Enabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->udpThroughSocks5Enabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public setUser(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->user:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "OutboundProxyConfig{mode="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->mode:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", host="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->host:Ljava/lang/String;

    .line 22
    .line 23
    const-string/jumbo v2, "unknown"

    .line 24
    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object v1, v2

    .line 30
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", port="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget v1, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->port:I

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", user="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->user:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    move-object v1, v2

    .line 54
    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v1, ", password="

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v1, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->pass:Ljava/lang/String;

    .line 63
    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    move-object v2, v1

    .line 67
    :cond_2
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v1, ", trustAnyCertificate="

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    iget-boolean v1, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->trustAnyCertificate:Z

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v1, ", udpThroughSocks5Enabled="

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    iget-boolean v1, p0, Lcom/adguard/corelibs/network/OutboundProxyConfig;->udpThroughSocks5Enabled:Z

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const/16 v1, 0x7d

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    return-object v0
.end method
