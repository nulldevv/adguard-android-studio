.class public Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;
.super Ljava/lang/Object;
.source "BrowserApiRequestEvent.java"


# instance fields
.field private isWebSocket:Z

.field private params:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private remoteBytesReceived:I

.field private remoteBytesSent:I

.field private result:I

.field private ruleText:Ljava/lang/String;

.field private type:Ljava/lang/String;


# direct methods
.method public constructor <init>(ZLjava/lang/String;[Ljava/lang/String;ILjava/lang/String;II)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->isWebSocket:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->type:Ljava/lang/String;

    .line 7
    .line 8
    new-instance p1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->params:Ljava/util/List;

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    :goto_0
    array-length p2, p3

    .line 17
    if-ge p1, p2, :cond_0

    .line 18
    .line 19
    iget-object p2, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->params:Ljava/util/List;

    .line 20
    .line 21
    new-instance v0, Ljava/util/AbstractMap$SimpleEntry;

    .line 22
    .line 23
    aget-object v1, p3, p1

    .line 24
    .line 25
    add-int/lit8 v2, p1, 0x1

    .line 26
    .line 27
    aget-object v2, p3, v2

    .line 28
    .line 29
    invoke-direct {v0, v1, v2}, Ljava/util/AbstractMap$SimpleEntry;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    add-int/lit8 p1, p1, 0x2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iput p4, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->result:I

    .line 39
    .line 40
    iput-object p5, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->ruleText:Ljava/lang/String;

    .line 41
    .line 42
    iput p6, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->remoteBytesSent:I

    .line 43
    .line 44
    iput p7, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->remoteBytesReceived:I

    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public getParams()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->params:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRemoteBytesReceived()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->remoteBytesReceived:I

    .line 2
    .line 3
    return v0
.end method

.method public getRemoteBytesSent()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->remoteBytesSent:I

    .line 2
    .line 3
    return v0
.end method

.method public getResult()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->result:I

    .line 2
    .line 3
    return v0
.end method

.method public getRuleText()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->ruleText:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isWebSocket()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->isWebSocket:Z

    .line 2
    .line 3
    return v0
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
    const-string v1, "BrowserApiRequestEvent{result="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->result:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", ruleText=\'"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->ruleText:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const/16 v1, 0x27

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v2, ", remoteBytesSent="

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget v2, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->remoteBytesSent:I

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v2, ", remoteBytesReceived="

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget v2, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->remoteBytesReceived:I

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v2, ", params="

    .line 52
    .line 53
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget-object v2, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->params:Ljava/util/List;

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string v2, ", type=\'"

    .line 62
    .line 63
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    iget-object v2, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->type:Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v1, ", isWebSocket="

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    iget-boolean v1, p0, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->isWebSocket:Z

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const/16 v1, 0x7d

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    return-object v0
.end method
