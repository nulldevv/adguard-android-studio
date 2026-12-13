.class public Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;
.super Ljava/lang/Object;
.source "TcpIpConnectionInfo.java"


# instance fields
.field private final localAddress:Ljava/net/InetSocketAddress;

.field private final protocol:Lcom/adguard/corelibs/network/Protocol;

.field private final remoteAddress:Ljava/net/InetSocketAddress;


# direct methods
.method public constructor <init>(Lcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->protocol:Lcom/adguard/corelibs/network/Protocol;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->localAddress:Ljava/net/InetSocketAddress;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->remoteAddress:Ljava/net/InetSocketAddress;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getLocalAddress()Ljava/net/InetSocketAddress;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->localAddress:Ljava/net/InetSocketAddress;

    .line 2
    .line 3
    return-object v0
.end method

.method public getProtocol()Lcom/adguard/corelibs/network/Protocol;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->protocol:Lcom/adguard/corelibs/network/Protocol;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRemoteAddress()Ljava/net/InetSocketAddress;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->remoteAddress:Ljava/net/InetSocketAddress;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "protocol="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->protocol:Lcom/adguard/corelibs/network/Protocol;

    .line 12
    .line 13
    const-string/jumbo v2, "unknown"

    .line 14
    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v1, v2

    .line 20
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", local="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->localAddress:Ljava/net/InetSocketAddress;

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object v1, v2

    .line 34
    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v1, ", remote="

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->remoteAddress:Ljava/net/InetSocketAddress;

    .line 43
    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    move-object v2, v1

    .line 47
    :cond_2
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    return-object v0
.end method
