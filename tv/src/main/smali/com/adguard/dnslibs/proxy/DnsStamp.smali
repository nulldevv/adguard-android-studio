.class public Lcom/adguard/dnslibs/proxy/DnsStamp;
.super Ljava/lang/Object;
.source "DnsStamp.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/dnslibs/proxy/DnsStamp$ProtoType;,
        Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;
    }
.end annotation


# instance fields
.field private hashes:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "[B>;"
        }
    .end annotation
.end field

.field private path:Ljava/lang/String;

.field private properties:Ljava/util/EnumSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/EnumSet<",
            "Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;",
            ">;"
        }
    .end annotation
.end field

.field private proto:Lcom/adguard/dnslibs/proxy/DnsStamp$ProtoType;

.field private providerName:Ljava/lang/String;

.field private serverAddr:Ljava/lang/String;

.field private serverPublicKey:[B


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/adguard/dnslibs/proxy/DnsStamp$ProtoType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[BLjava/util/EnumSet;Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/dnslibs/proxy/DnsStamp$ProtoType;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "[B",
            "Ljava/util/EnumSet<",
            "Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;",
            ">;",
            "Ljava/util/ArrayList<",
            "[B>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/dnslibs/proxy/DnsStamp;->setProto(Lcom/adguard/dnslibs/proxy/DnsStamp$ProtoType;)V

    .line 4
    invoke-virtual {p0, p2}, Lcom/adguard/dnslibs/proxy/DnsStamp;->setServerAddr(Ljava/lang/String;)V

    .line 5
    invoke-virtual {p0, p3}, Lcom/adguard/dnslibs/proxy/DnsStamp;->setProviderName(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0, p4}, Lcom/adguard/dnslibs/proxy/DnsStamp;->setPath(Ljava/lang/String;)V

    .line 7
    invoke-virtual {p0, p5}, Lcom/adguard/dnslibs/proxy/DnsStamp;->setServerPublicKey([B)V

    .line 8
    invoke-virtual {p0, p6}, Lcom/adguard/dnslibs/proxy/DnsStamp;->setProperties(Ljava/util/EnumSet;)V

    .line 9
    invoke-virtual {p0, p7}, Lcom/adguard/dnslibs/proxy/DnsStamp;->setHashes(Ljava/util/ArrayList;)V

    return-void
.end method

.method private hashesEqual(Lcom/adguard/dnslibs/proxy/DnsStamp;)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsStamp;->hashes:Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object p1, p1, Lcom/adguard/dnslibs/proxy/DnsStamp;->hashes:Ljava/util/ArrayList;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v1, v2

    .line 13
    :goto_0
    return v1

    .line 14
    :cond_1
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/DnsStamp;->hashes:Ljava/util/ArrayList;

    .line 15
    .line 16
    if-nez v3, :cond_2

    .line 17
    .line 18
    return v2

    .line 19
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/DnsStamp;->hashes:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eq v0, v3, :cond_3

    .line 30
    .line 31
    return v2

    .line 32
    :cond_3
    move v0, v2

    .line 33
    :goto_1
    iget-object v3, p0, Lcom/adguard/dnslibs/proxy/DnsStamp;->hashes:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eq v0, v3, :cond_5

    .line 40
    .line 41
    iget-object v3, p0, Lcom/adguard/dnslibs/proxy/DnsStamp;->hashes:Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    check-cast v3, [B

    .line 48
    .line 49
    iget-object v4, p1, Lcom/adguard/dnslibs/proxy/DnsStamp;->hashes:Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    check-cast v4, [B

    .line 56
    .line 57
    invoke-static {v3, v4}, Ljava/util/Arrays;->equals([B[B)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-nez v3, :cond_4

    .line 62
    .line 63
    return v2

    .line 64
    :cond_4
    add-int/lit8 v0, v0, 0x1

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_5
    return v1
.end method

.method public static parse(Ljava/lang/String;)Lcom/adguard/dnslibs/proxy/DnsStamp;
    .locals 1

    .line 1
    const-string/jumbo v0, "stampStr"

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    invoke-static {p0}, Lcom/adguard/dnslibs/proxy/DnsStamp;->parse0(Ljava/lang/String;)Lcom/adguard/dnslibs/proxy/DnsStamp;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static native parse0(Ljava/lang/String;)Lcom/adguard/dnslibs/proxy/DnsStamp;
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
    check-cast p1, Lcom/adguard/dnslibs/proxy/DnsStamp;

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getProto()Lcom/adguard/dnslibs/proxy/DnsStamp$ProtoType;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {p1}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getProto()Lcom/adguard/dnslibs/proxy/DnsStamp$ProtoType;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-ne v2, v3, :cond_2

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getServerAddr()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {p1}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getServerAddr()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getProviderName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {p1}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getProviderName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_2

    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getPath()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {p1}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getPath()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_2

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getServerPublicKey()[B

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {p1}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getServerPublicKey()[B

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-eqz v2, :cond_2

    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getProperties()Ljava/util/EnumSet;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {p1}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getProperties()Ljava/util/EnumSet;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    if-eqz v2, :cond_2

    .line 100
    .line 101
    invoke-direct {p0, p1}, Lcom/adguard/dnslibs/proxy/DnsStamp;->hashesEqual(Lcom/adguard/dnslibs/proxy/DnsStamp;)Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-eqz p1, :cond_2

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_2
    move v0, v1

    .line 109
    :goto_0
    return v0

    .line 110
    :cond_3
    :goto_1
    return v1
.end method

.method public getHashes()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "[B>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsStamp;->hashes:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsStamp;->path:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public native getPrettierUrl()Ljava/lang/String;
.end method

.method public native getPrettyUrl()Ljava/lang/String;
.end method

.method public getProperties()Ljava/util/EnumSet;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/EnumSet<",
            "Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsStamp;->properties:Ljava/util/EnumSet;

    .line 2
    .line 3
    return-object v0
.end method

.method public getProto()Lcom/adguard/dnslibs/proxy/DnsStamp$ProtoType;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsStamp;->proto:Lcom/adguard/dnslibs/proxy/DnsStamp$ProtoType;

    .line 2
    .line 3
    return-object v0
.end method

.method public getProviderName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsStamp;->providerName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServerAddr()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsStamp;->serverAddr:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServerPublicKey()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsStamp;->serverPublicKey:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public setHashes(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "[B>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsStamp;->hashes:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public setPath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsStamp;->path:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setProperties(Ljava/util/EnumSet;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/EnumSet<",
            "Lcom/adguard/dnslibs/proxy/DnsStamp$InformalProperties;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsStamp;->properties:Ljava/util/EnumSet;

    .line 2
    .line 3
    return-void
.end method

.method public setProto(Lcom/adguard/dnslibs/proxy/DnsStamp$ProtoType;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsStamp;->proto:Lcom/adguard/dnslibs/proxy/DnsStamp$ProtoType;

    .line 2
    .line 3
    return-void
.end method

.method public setProviderName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsStamp;->providerName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setServerAddr(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsStamp;->serverAddr:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setServerPublicKey([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsStamp;->serverPublicKey:[B

    .line 2
    .line 3
    return-void
.end method

.method public native toString()Ljava/lang/String;
.end method
