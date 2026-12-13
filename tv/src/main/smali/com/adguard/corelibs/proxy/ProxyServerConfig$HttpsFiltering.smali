.class public Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;
.super Ljava/lang/Object;
.source "ProxyServerConfig.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/corelibs/proxy/ProxyServerConfig;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "HttpsFiltering"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$Mode;,
        Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$FilterSecureDns;,
        Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$EchClient;
    }
.end annotation


# instance fields
.field private alwaysFilterEvDomainList:Ljava/lang/String;

.field private blacklist:Ljava/lang/String;

.field private certificatesCache:Ljava/lang/String;

.field private echClient:Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$EchClient;

.field private enableTLS13:Z

.field private enforceCertificateTransparency:Z

.field private filterEvCertificates:Z

.field private filterSecureDns:Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$FilterSecureDns;

.field private http3FilteringEnabled:Z

.field private mode:Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$Mode;

.field private ocspCheckEnabled:Z

.field private perAppTrustConfigs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adguard/corelibs/proxy/ProxyServerConfig$PerAppTrustConfig;",
            ">;"
        }
    .end annotation
.end field

.field private rootCertificate:[B

.field private rootCertificateKey:[B

.field private secondaryCertificate:[B

.field private secondaryCertificateKey:[B

.field private whitelist:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/adguard/corelibs/proxy/ProxyUtils;->getDefaultFilteringSettings()Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->isEnableTLS13()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iput-boolean v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->enableTLS13:Z

    .line 13
    .line 14
    invoke-static {}, Lcom/adguard/corelibs/proxy/ProxyUtils;->getDefaultFilteringSettings()Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->isOcspCheckEnabled()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput-boolean v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->ocspCheckEnabled:Z

    .line 23
    .line 24
    invoke-static {}, Lcom/adguard/corelibs/proxy/ProxyUtils;->getDefaultFilteringSettings()Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->isEnforceCertificateTransparency()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iput-boolean v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->enforceCertificateTransparency:Z

    .line 33
    .line 34
    new-instance v0, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->perAppTrustConfigs:Ljava/util/List;

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public getAlwaysFilterEvDomainList()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->alwaysFilterEvDomainList:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBlacklist()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->blacklist:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCertificatesCache()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->certificatesCache:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getEchClient()Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$EchClient;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->echClient:Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$EchClient;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFilterSecureDns()Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$FilterSecureDns;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->filterSecureDns:Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$FilterSecureDns;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMode()Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$Mode;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->mode:Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$Mode;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPerAppTrustConfigs()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/corelibs/proxy/ProxyServerConfig$PerAppTrustConfig;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->perAppTrustConfigs:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRootCertificate()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->rootCertificate:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getRootCertificateKey()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->rootCertificateKey:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getSecondaryCertificate()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->secondaryCertificate:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getSecondaryCertificateKey()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->secondaryCertificateKey:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getWhitelist()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->whitelist:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isEnableTLS13()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->enableTLS13:Z

    .line 2
    .line 3
    return v0
.end method

.method public isEnforceCertificateTransparency()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->enforceCertificateTransparency:Z

    .line 2
    .line 3
    return v0
.end method

.method public isFilterEvCertificates()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->filterEvCertificates:Z

    .line 2
    .line 3
    return v0
.end method

.method public isHttp3FilteringEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->http3FilteringEnabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public isOcspCheckEnable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->ocspCheckEnabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public setAlwaysFilterEvDomainList(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->alwaysFilterEvDomainList:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBlacklist(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->blacklist:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCertificatesCache(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->certificatesCache:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setEchClient(Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$EchClient;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->echClient:Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$EchClient;

    .line 2
    .line 3
    return-void
.end method

.method public setEnableTLS13(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->enableTLS13:Z

    .line 2
    .line 3
    return-void
.end method

.method public setEnforceCertificateTransparency(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->enforceCertificateTransparency:Z

    .line 2
    .line 3
    return-void
.end method

.method public setFilterEvCertificates(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->filterEvCertificates:Z

    .line 2
    .line 3
    return-void
.end method

.method public setFilterSecureDns(Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$FilterSecureDns;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->filterSecureDns:Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$FilterSecureDns;

    .line 2
    .line 3
    return-void
.end method

.method public setHttp3FilteringEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->http3FilteringEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public setMode(Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$Mode;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->mode:Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$Mode;

    .line 2
    .line 3
    return-void
.end method

.method public setOcspCheckEnable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->ocspCheckEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPerAppTrustConfigs(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adguard/corelibs/proxy/ProxyServerConfig$PerAppTrustConfig;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->perAppTrustConfigs:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setRootCertificate([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->rootCertificate:[B

    .line 2
    .line 3
    return-void
.end method

.method public setRootCertificateKey([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->rootCertificateKey:[B

    .line 2
    .line 3
    return-void
.end method

.method public setSecondaryCertificate([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->secondaryCertificate:[B

    .line 2
    .line 3
    return-void
.end method

.method public setSecondaryCertificateKey([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->secondaryCertificateKey:[B

    .line 2
    .line 3
    return-void
.end method

.method public setWhitelist(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->whitelist:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 6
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
    const-string v1, "HttpsFilteringConfig{rootCertificate="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->rootCertificate:[B

    .line 12
    .line 13
    const-string v2, "]"

    .line 14
    .line 15
    const-string v3, "byte["

    .line 16
    .line 17
    const-string v4, "null"

    .line 18
    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    move-object v1, v4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v5, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->rootCertificate:[B

    .line 32
    .line 33
    array-length v5, v5

    .line 34
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v1, ", rootCertificateKey="

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->rootCertificateKey:[B

    .line 53
    .line 54
    if-nez v1, :cond_1

    .line 55
    .line 56
    move-object v1, v4

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    iget-object v5, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->rootCertificateKey:[B

    .line 67
    .line 68
    array-length v5, v5

    .line 69
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string v1, ", secondaryCertificate="

    .line 83
    .line 84
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->secondaryCertificate:[B

    .line 88
    .line 89
    if-nez v1, :cond_2

    .line 90
    .line 91
    move-object v1, v4

    .line 92
    goto :goto_2

    .line 93
    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    iget-object v5, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->secondaryCertificate:[B

    .line 102
    .line 103
    array-length v5, v5

    .line 104
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    :goto_2
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const-string v1, ", secondaryCertificateKey="

    .line 118
    .line 119
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->secondaryCertificateKey:[B

    .line 123
    .line 124
    if-nez v1, :cond_3

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    iget-object v3, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->secondaryCertificateKey:[B

    .line 136
    .line 137
    array-length v3, v3

    .line 138
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    :goto_3
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    const-string v1, ", certificatesCache=\'"

    .line 152
    .line 153
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->certificatesCache:Ljava/lang/String;

    .line 157
    .line 158
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    const/16 v1, 0x27

    .line 162
    .line 163
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    const-string v2, ", filterEvCertificates="

    .line 167
    .line 168
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    iget-boolean v2, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->filterEvCertificates:Z

    .line 172
    .line 173
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    const-string v2, ", alwaysFilterEvDomainList=\'"

    .line 177
    .line 178
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    iget-object v2, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->alwaysFilterEvDomainList:Ljava/lang/String;

    .line 182
    .line 183
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    const-string v2, ", mode="

    .line 190
    .line 191
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    iget-object v2, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->mode:Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$Mode;

    .line 195
    .line 196
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    const-string v2, ", whitelist=\'"

    .line 200
    .line 201
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    iget-object v2, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->whitelist:Ljava/lang/String;

    .line 205
    .line 206
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    const-string v2, ", blacklist=\'"

    .line 213
    .line 214
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    iget-object v2, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->blacklist:Ljava/lang/String;

    .line 218
    .line 219
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    const-string v1, ", enableTLS13="

    .line 226
    .line 227
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    iget-boolean v1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->enableTLS13:Z

    .line 231
    .line 232
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    const-string v1, ", ocspCheckEnabled="

    .line 236
    .line 237
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    iget-boolean v1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->ocspCheckEnabled:Z

    .line 241
    .line 242
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    const-string v1, ", enforceCertificateTransparency="

    .line 246
    .line 247
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    iget-boolean v1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->enforceCertificateTransparency:Z

    .line 251
    .line 252
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    const-string v1, ", filterSecureDns="

    .line 256
    .line 257
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->filterSecureDns:Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$FilterSecureDns;

    .line 261
    .line 262
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    const-string v1, ", echClient="

    .line 266
    .line 267
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->echClient:Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$EchClient;

    .line 271
    .line 272
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    const-string v1, ", http3FilteringEnabled="

    .line 276
    .line 277
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    iget-boolean v1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->http3FilteringEnabled:Z

    .line 281
    .line 282
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    const-string v1, ", perAppTrustConfigs="

    .line 286
    .line 287
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;->perAppTrustConfigs:Ljava/util/List;

    .line 291
    .line 292
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 293
    .line 294
    .line 295
    const/16 v1, 0x7d

    .line 296
    .line 297
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 298
    .line 299
    .line 300
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    return-object v0
.end method
