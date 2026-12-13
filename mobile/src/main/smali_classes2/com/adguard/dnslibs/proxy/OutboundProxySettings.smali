.class public Lcom/adguard/dnslibs/proxy/OutboundProxySettings;
.super Ljava/lang/Object;
.source "OutboundProxySettings.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;,
        Lcom/adguard/dnslibs/proxy/OutboundProxySettings$AuthInfo;
    }
.end annotation


# instance fields
.field private final address:Ljava/lang/String;

.field private final authInfo:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$AuthInfo;

.field private final bootstrap:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final port:I

.field private final protocol:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

.field private final trustAnyCertificate:Z


# direct methods
.method public constructor <init>(Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;Ljava/lang/String;ILjava/util/List;Lcom/adguard/dnslibs/proxy/OutboundProxySettings$AuthInfo;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;",
            "Ljava/lang/String;",
            "I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/adguard/dnslibs/proxy/OutboundProxySettings$AuthInfo;",
            "Z)V"
        }
    .end annotation

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    const-string v0, "protocol"

    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->protocol:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 10
    const-string p1, "address"

    invoke-static {p2, p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    iput-object p2, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->address:Ljava/lang/String;

    .line 11
    iput p3, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->port:I

    if-nez p4, :cond_0

    .line 12
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->bootstrap:Ljava/util/List;

    goto :goto_0

    .line 13
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1, p4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->bootstrap:Ljava/util/List;

    .line 14
    :goto_0
    iput-object p5, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->authInfo:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$AuthInfo;

    .line 15
    iput-boolean p6, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->trustAnyCertificate:Z

    return-void
.end method

.method public constructor <init>(Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;Ljava/net/InetSocketAddress;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, "protocol"

    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->protocol:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 3
    const-string p1, "address"

    invoke-static {p2, p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    move-result-object p1

    invoke-virtual {p1}, Ljava/net/InetAddress;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->address:Ljava/lang/String;

    .line 4
    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getPort()I

    move-result p1

    iput p1, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->port:I

    .line 5
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->bootstrap:Ljava/util/List;

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->authInfo:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$AuthInfo;

    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->trustAnyCertificate:Z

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
    check-cast p1, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->protocol:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 22
    .line 23
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->protocol:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 24
    .line 25
    if-ne v2, v3, :cond_2

    .line 26
    .line 27
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->address:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->address:Ljava/lang/String;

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
    iget v2, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->port:I

    .line 38
    .line 39
    iget v3, p1, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->port:I

    .line 40
    .line 41
    if-ne v2, v3, :cond_2

    .line 42
    .line 43
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->bootstrap:Ljava/util/List;

    .line 44
    .line 45
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->bootstrap:Ljava/util/List;

    .line 46
    .line 47
    invoke-interface {v2, v3}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->authInfo:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$AuthInfo;

    .line 54
    .line 55
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->authInfo:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$AuthInfo;

    .line 56
    .line 57
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_2

    .line 62
    .line 63
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->trustAnyCertificate:Z

    .line 64
    .line 65
    iget-boolean p1, p1, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->trustAnyCertificate:Z

    .line 66
    .line 67
    if-ne v2, p1, :cond_2

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    move v0, v1

    .line 71
    :goto_0
    return v0

    .line 72
    :cond_3
    :goto_1
    return v1
.end method

.method public getAddress()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->address:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAuthInfo()Lcom/adguard/dnslibs/proxy/OutboundProxySettings$AuthInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->authInfo:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$AuthInfo;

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
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->bootstrap:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPort()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->port:I

    .line 2
    .line 3
    return v0
.end method

.method public getProtocol()Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->protocol:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->protocol:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->address:Ljava/lang/String;

    .line 4
    .line 5
    iget v2, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->port:I

    .line 6
    .line 7
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->bootstrap:Ljava/util/List;

    .line 12
    .line 13
    iget-object v4, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->authInfo:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$AuthInfo;

    .line 14
    .line 15
    iget-boolean v5, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->trustAnyCertificate:Z

    .line 16
    .line 17
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    return v0
.end method

.method public isTrustAnyCertificate()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;->trustAnyCertificate:Z

    .line 2
    .line 3
    return v0
.end method
