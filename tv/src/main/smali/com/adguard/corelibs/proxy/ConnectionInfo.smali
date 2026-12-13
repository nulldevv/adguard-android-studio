.class public Lcom/adguard/corelibs/proxy/ConnectionInfo;
.super Ljava/lang/Object;
.source "ConnectionInfo.java"


# instance fields
.field private final appName:Ljava/lang/String;

.field private final creationTime:J

.field private final dstAddress:Ljava/net/InetSocketAddress;

.field private filterAction:Lcom/adguard/corelibs/proxy/FilterAction;

.field private forceDirectConnection:Z

.field private final srcAddress:Ljava/net/InetSocketAddress;

.field private final uid:I


# direct methods
.method public constructor <init>(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->srcAddress:Ljava/net/InetSocketAddress;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->dstAddress:Ljava/net/InetSocketAddress;

    .line 7
    .line 8
    iput p3, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->uid:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->appName:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide p1

    .line 16
    iput-wide p1, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->creationTime:J

    .line 17
    .line 18
    sget-object p1, Lcom/adguard/corelibs/proxy/FilterAction;->DEFAULT:Lcom/adguard/corelibs/proxy/FilterAction;

    .line 19
    .line 20
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->filterAction:Lcom/adguard/corelibs/proxy/FilterAction;

    .line 21
    .line 22
    return-void
.end method

.method public static getAppName(Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ljava/lang/String;
    .locals 0

    if-nez p0, :cond_0

    const/4 p0, 0x0

    goto :goto_0

    .line 1
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getAppName()Ljava/lang/String;

    move-result-object p0

    :goto_0
    return-object p0
.end method


# virtual methods
.method public getAppName()Ljava/lang/String;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->appName:Ljava/lang/String;

    return-object v0
.end method

.method public getCreationTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->creationTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getDstAddress()Ljava/net/InetSocketAddress;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->dstAddress:Ljava/net/InetSocketAddress;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFilterAction()Lcom/adguard/corelibs/proxy/FilterAction;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->filterAction:Lcom/adguard/corelibs/proxy/FilterAction;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSrcAddress()Ljava/net/InetSocketAddress;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->srcAddress:Ljava/net/InetSocketAddress;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUid()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->uid:I

    .line 2
    .line 3
    return v0
.end method

.method public isForceDirectConnection()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->forceDirectConnection:Z

    .line 2
    .line 3
    return v0
.end method

.method public setFilterAction(Lcom/adguard/corelibs/proxy/FilterAction;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->filterAction:Lcom/adguard/corelibs/proxy/FilterAction;

    .line 2
    .line 3
    return-void
.end method

.method public setForceDirectConnection(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->forceDirectConnection:Z

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->appName:Ljava/lang/String;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string/jumbo v1, "unknown. uid="

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget v1, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->uid:I

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    :goto_0
    const-string v1, " "

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget-object v2, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->srcAddress:Ljava/net/InetSocketAddress;

    .line 31
    .line 32
    const-string/jumbo v3, "unknown"

    .line 33
    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    iget-object v2, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->dstAddress:Ljava/net/InetSocketAddress;

    .line 48
    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    :goto_2
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    iget v2, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->uid:I

    .line 62
    .line 63
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    iget-object v2, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->filterAction:Lcom/adguard/corelibs/proxy/FilterAction;

    .line 67
    .line 68
    if-eqz v2, :cond_3

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/ConnectionInfo;->filterAction:Lcom/adguard/corelibs/proxy/FilterAction;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    return-object v0
.end method
