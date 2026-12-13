.class public Lcom/adguard/dnslibs/proxy/DnsProxySettings;
.super Ljava/lang/Object;
.source "DnsProxySettings.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    }
.end annotation


# instance fields
.field private adblockRulesBlockingMode:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

.field private blockEch:Z

.field private blockH3Alpn:Z

.field private blockIpv6:Z

.field private blockedResponseTtlSecs:J

.field private customBlockingIpv4:Ljava/lang/String;

.field private customBlockingIpv6:Ljava/lang/String;

.field private detectSearchDomains:Z

.field private dns64:Lcom/adguard/dnslibs/proxy/Dns64Settings;

.field private dnsCacheSize:J

.field private enableDNSSECOK:Z

.field private enableFallbackOnUpstreamsFailure:Z

.field private enableHttp3:Z

.field private enableParallelUpstreamQueries:Z

.field private enablePostQuantumCryptography:Z

.field private enableRetransmissionHandling:Z

.field private enableServfailOnUpstreamsFailure:Z

.field private fallbackDomains:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private fallbacks:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/UpstreamSettings;",
            ">;"
        }
    .end annotation
.end field

.field private filterParams:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/FilterParams;",
            ">;"
        }
    .end annotation
.end field

.field private hostsRulesBlockingMode:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

.field private ipv6Available:Z

.field private listeners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/ListenerSettings;",
            ">;"
        }
    .end annotation
.end field

.field private optimisticCache:Z

.field private outboundProxy:Lcom/adguard/dnslibs/proxy/OutboundProxySettings;

.field private upstreamTimeoutMs:J

.field private upstreams:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/UpstreamSettings;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->upstreams:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->fallbacks:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->fallbackDomains:Ljava/util/List;

    .line 24
    .line 25
    new-instance v0, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->filterParams:Ljava/util/List;

    .line 31
    .line 32
    new-instance v0, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->listeners:Ljava/util/List;

    .line 38
    .line 39
    return-void
.end method

.method public static getDefault()Lcom/adguard/dnslibs/proxy/DnsProxySettings;
    .locals 1

    .line 1
    invoke-static {}, Lcom/adguard/dnslibs/proxy/DnsProxy;->getDefaultSettings()Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public enableDNSSECOK(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableDNSSECOK:Z

    .line 2
    .line 3
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 6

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
    goto/16 :goto_1

    .line 19
    .line 20
    :cond_1
    check-cast p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 21
    .line 22
    iget-wide v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockedResponseTtlSecs:J

    .line 23
    .line 24
    iget-wide v4, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockedResponseTtlSecs:J

    .line 25
    .line 26
    cmp-long v2, v2, v4

    .line 27
    .line 28
    if-nez v2, :cond_2

    .line 29
    .line 30
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->ipv6Available:Z

    .line 31
    .line 32
    iget-boolean v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->ipv6Available:Z

    .line 33
    .line 34
    if-ne v2, v3, :cond_2

    .line 35
    .line 36
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockIpv6:Z

    .line 37
    .line 38
    iget-boolean v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockIpv6:Z

    .line 39
    .line 40
    if-ne v2, v3, :cond_2

    .line 41
    .line 42
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->upstreams:Ljava/util/List;

    .line 43
    .line 44
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->upstreams:Ljava/util/List;

    .line 45
    .line 46
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_2

    .line 51
    .line 52
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->fallbacks:Ljava/util/List;

    .line 53
    .line 54
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->fallbacks:Ljava/util/List;

    .line 55
    .line 56
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_2

    .line 61
    .line 62
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->fallbackDomains:Ljava/util/List;

    .line 63
    .line 64
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->fallbackDomains:Ljava/util/List;

    .line 65
    .line 66
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_2

    .line 71
    .line 72
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->detectSearchDomains:Z

    .line 73
    .line 74
    iget-boolean v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->detectSearchDomains:Z

    .line 75
    .line 76
    if-ne v2, v3, :cond_2

    .line 77
    .line 78
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->dns64:Lcom/adguard/dnslibs/proxy/Dns64Settings;

    .line 79
    .line 80
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->dns64:Lcom/adguard/dnslibs/proxy/Dns64Settings;

    .line 81
    .line 82
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    if-eqz v2, :cond_2

    .line 87
    .line 88
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->filterParams:Ljava/util/List;

    .line 89
    .line 90
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->filterParams:Ljava/util/List;

    .line 91
    .line 92
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-eqz v2, :cond_2

    .line 97
    .line 98
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->listeners:Ljava/util/List;

    .line 99
    .line 100
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->listeners:Ljava/util/List;

    .line 101
    .line 102
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-eqz v2, :cond_2

    .line 107
    .line 108
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->outboundProxy:Lcom/adguard/dnslibs/proxy/OutboundProxySettings;

    .line 109
    .line 110
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->outboundProxy:Lcom/adguard/dnslibs/proxy/OutboundProxySettings;

    .line 111
    .line 112
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    if-eqz v2, :cond_2

    .line 117
    .line 118
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->adblockRulesBlockingMode:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 119
    .line 120
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->adblockRulesBlockingMode:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 121
    .line 122
    if-ne v2, v3, :cond_2

    .line 123
    .line 124
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->hostsRulesBlockingMode:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 125
    .line 126
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->hostsRulesBlockingMode:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 127
    .line 128
    if-ne v2, v3, :cond_2

    .line 129
    .line 130
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->customBlockingIpv4:Ljava/lang/String;

    .line 131
    .line 132
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->customBlockingIpv4:Ljava/lang/String;

    .line 133
    .line 134
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    if-eqz v2, :cond_2

    .line 139
    .line 140
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->customBlockingIpv6:Ljava/lang/String;

    .line 141
    .line 142
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->customBlockingIpv6:Ljava/lang/String;

    .line 143
    .line 144
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    if-eqz v2, :cond_2

    .line 149
    .line 150
    iget-wide v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->dnsCacheSize:J

    .line 151
    .line 152
    iget-wide v4, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->dnsCacheSize:J

    .line 153
    .line 154
    cmp-long v2, v2, v4

    .line 155
    .line 156
    if-nez v2, :cond_2

    .line 157
    .line 158
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->optimisticCache:Z

    .line 159
    .line 160
    iget-boolean v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->optimisticCache:Z

    .line 161
    .line 162
    if-ne v2, v3, :cond_2

    .line 163
    .line 164
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableDNSSECOK:Z

    .line 165
    .line 166
    iget-boolean v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableDNSSECOK:Z

    .line 167
    .line 168
    if-ne v2, v3, :cond_2

    .line 169
    .line 170
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableRetransmissionHandling:Z

    .line 171
    .line 172
    iget-boolean v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableRetransmissionHandling:Z

    .line 173
    .line 174
    if-ne v2, v3, :cond_2

    .line 175
    .line 176
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockEch:Z

    .line 177
    .line 178
    iget-boolean v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockEch:Z

    .line 179
    .line 180
    if-ne v2, v3, :cond_2

    .line 181
    .line 182
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockH3Alpn:Z

    .line 183
    .line 184
    iget-boolean v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockH3Alpn:Z

    .line 185
    .line 186
    if-ne v2, v3, :cond_2

    .line 187
    .line 188
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableParallelUpstreamQueries:Z

    .line 189
    .line 190
    iget-boolean v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableParallelUpstreamQueries:Z

    .line 191
    .line 192
    if-ne v2, v3, :cond_2

    .line 193
    .line 194
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableFallbackOnUpstreamsFailure:Z

    .line 195
    .line 196
    iget-boolean v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableFallbackOnUpstreamsFailure:Z

    .line 197
    .line 198
    if-ne v2, v3, :cond_2

    .line 199
    .line 200
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableServfailOnUpstreamsFailure:Z

    .line 201
    .line 202
    iget-boolean v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableServfailOnUpstreamsFailure:Z

    .line 203
    .line 204
    if-ne v2, v3, :cond_2

    .line 205
    .line 206
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableHttp3:Z

    .line 207
    .line 208
    iget-boolean v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableHttp3:Z

    .line 209
    .line 210
    if-ne v2, v3, :cond_2

    .line 211
    .line 212
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enablePostQuantumCryptography:Z

    .line 213
    .line 214
    iget-boolean v3, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enablePostQuantumCryptography:Z

    .line 215
    .line 216
    if-ne v2, v3, :cond_2

    .line 217
    .line 218
    iget-wide v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->upstreamTimeoutMs:J

    .line 219
    .line 220
    iget-wide v4, p1, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->upstreamTimeoutMs:J

    .line 221
    .line 222
    cmp-long p1, v2, v4

    .line 223
    .line 224
    if-nez p1, :cond_2

    .line 225
    .line 226
    goto :goto_0

    .line 227
    :cond_2
    move v0, v1

    .line 228
    :goto_0
    return v0

    .line 229
    :cond_3
    :goto_1
    return v1
.end method

.method public getAdblockRulesBlockingMode()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->adblockRulesBlockingMode:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBlockedResponseTtlSecs()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockedResponseTtlSecs:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getCustomBlockingIpv4()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->customBlockingIpv4:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCustomBlockingIpv6()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->customBlockingIpv6:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDns64()Lcom/adguard/dnslibs/proxy/Dns64Settings;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->dns64:Lcom/adguard/dnslibs/proxy/Dns64Settings;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDnsCacheSize()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->dnsCacheSize:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getFallbackDomains()Ljava/util/List;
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
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->fallbackDomains:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFallbacks()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/UpstreamSettings;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->fallbacks:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFilterParams()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/FilterParams;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->filterParams:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHostsRulesBlockingMode()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->hostsRulesBlockingMode:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 2
    .line 3
    return-object v0
.end method

.method public getListeners()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/ListenerSettings;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->listeners:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOutboundProxy()Lcom/adguard/dnslibs/proxy/OutboundProxySettings;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->outboundProxy:Lcom/adguard/dnslibs/proxy/OutboundProxySettings;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUpstreamTimeoutMs()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->upstreamTimeoutMs:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getUpstreams()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/UpstreamSettings;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->upstreams:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->upstreams:Ljava/util/List;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->fallbacks:Ljava/util/List;

    .line 6
    .line 7
    iget-object v3, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->fallbackDomains:Ljava/util/List;

    .line 8
    .line 9
    iget-boolean v4, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->detectSearchDomains:Z

    .line 10
    .line 11
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    iget-object v5, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->dns64:Lcom/adguard/dnslibs/proxy/Dns64Settings;

    .line 16
    .line 17
    iget-wide v6, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockedResponseTtlSecs:J

    .line 18
    .line 19
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    iget-object v7, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->filterParams:Ljava/util/List;

    .line 24
    .line 25
    iget-object v8, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->listeners:Ljava/util/List;

    .line 26
    .line 27
    iget-object v9, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->outboundProxy:Lcom/adguard/dnslibs/proxy/OutboundProxySettings;

    .line 28
    .line 29
    iget-boolean v10, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->ipv6Available:Z

    .line 30
    .line 31
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 32
    .line 33
    .line 34
    move-result-object v10

    .line 35
    iget-boolean v11, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockIpv6:Z

    .line 36
    .line 37
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 38
    .line 39
    .line 40
    move-result-object v11

    .line 41
    iget-object v12, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->adblockRulesBlockingMode:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 42
    .line 43
    iget-object v13, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->hostsRulesBlockingMode:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 44
    .line 45
    iget-object v14, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->customBlockingIpv4:Ljava/lang/String;

    .line 46
    .line 47
    iget-object v15, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->customBlockingIpv6:Ljava/lang/String;

    .line 48
    .line 49
    move-object/from16 v28, v1

    .line 50
    .line 51
    move-object/from16 v29, v2

    .line 52
    .line 53
    iget-wide v1, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->dnsCacheSize:J

    .line 54
    .line 55
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 56
    .line 57
    .line 58
    move-result-object v16

    .line 59
    iget-boolean v1, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->optimisticCache:Z

    .line 60
    .line 61
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 62
    .line 63
    .line 64
    move-result-object v17

    .line 65
    iget-boolean v1, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableDNSSECOK:Z

    .line 66
    .line 67
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 68
    .line 69
    .line 70
    move-result-object v18

    .line 71
    iget-boolean v1, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableRetransmissionHandling:Z

    .line 72
    .line 73
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 74
    .line 75
    .line 76
    move-result-object v19

    .line 77
    iget-boolean v1, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockEch:Z

    .line 78
    .line 79
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 80
    .line 81
    .line 82
    move-result-object v20

    .line 83
    iget-boolean v1, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockH3Alpn:Z

    .line 84
    .line 85
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 86
    .line 87
    .line 88
    move-result-object v21

    .line 89
    iget-boolean v1, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableParallelUpstreamQueries:Z

    .line 90
    .line 91
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 92
    .line 93
    .line 94
    move-result-object v22

    .line 95
    iget-boolean v1, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableFallbackOnUpstreamsFailure:Z

    .line 96
    .line 97
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 98
    .line 99
    .line 100
    move-result-object v23

    .line 101
    iget-boolean v1, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableServfailOnUpstreamsFailure:Z

    .line 102
    .line 103
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 104
    .line 105
    .line 106
    move-result-object v24

    .line 107
    iget-boolean v1, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableHttp3:Z

    .line 108
    .line 109
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 110
    .line 111
    .line 112
    move-result-object v25

    .line 113
    iget-boolean v1, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enablePostQuantumCryptography:Z

    .line 114
    .line 115
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 116
    .line 117
    .line 118
    move-result-object v26

    .line 119
    iget-wide v1, v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->upstreamTimeoutMs:J

    .line 120
    .line 121
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 122
    .line 123
    .line 124
    move-result-object v27

    .line 125
    move-object/from16 v1, v28

    .line 126
    .line 127
    move-object/from16 v2, v29

    .line 128
    .line 129
    filled-new-array/range {v1 .. v27}, [Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-static {v1}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    return v1
.end method

.method public isBlockEch()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockEch:Z

    .line 2
    .line 3
    return v0
.end method

.method public isBlockH3Alpn()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockH3Alpn:Z

    .line 2
    .line 3
    return v0
.end method

.method public isBlockIpv6()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockIpv6:Z

    .line 2
    .line 3
    return v0
.end method

.method public isDetectSearchDomains()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->detectSearchDomains:Z

    .line 2
    .line 3
    return v0
.end method

.method public isEnableFallbackOnUpstreamsFailure()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableFallbackOnUpstreamsFailure:Z

    .line 2
    .line 3
    return v0
.end method

.method public isEnableHttp3()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableHttp3:Z

    .line 2
    .line 3
    return v0
.end method

.method public isEnableParallelUpstreamQueries()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableParallelUpstreamQueries:Z

    .line 2
    .line 3
    return v0
.end method

.method public isEnablePostQuantumCryptography()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enablePostQuantumCryptography:Z

    .line 2
    .line 3
    return v0
.end method

.method public isEnableRetransmissionHandling()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableRetransmissionHandling:Z

    .line 2
    .line 3
    return v0
.end method

.method public isEnableServfailOnUpstreamsFailure()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableServfailOnUpstreamsFailure:Z

    .line 2
    .line 3
    return v0
.end method

.method public isEnabledDNSSECOK()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableDNSSECOK:Z

    .line 2
    .line 3
    return v0
.end method

.method public isIpv6Available()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->ipv6Available:Z

    .line 2
    .line 3
    return v0
.end method

.method public isOptimisticCache()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->optimisticCache:Z

    .line 2
    .line 3
    return v0
.end method

.method public setAdblockRulesBlockingMode(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->adblockRulesBlockingMode:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 2
    .line 3
    return-void
.end method

.method public setBlockEch(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockEch:Z

    .line 2
    .line 3
    return-void
.end method

.method public setBlockH3Alpn(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockH3Alpn:Z

    .line 2
    .line 3
    return-void
.end method

.method public setBlockIpv6(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockIpv6:Z

    .line 2
    .line 3
    return-void
.end method

.method public setBlockedResponseTtlSecs(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->blockedResponseTtlSecs:J

    .line 2
    .line 3
    return-void
.end method

.method public setCustomBlockingIpv4(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->customBlockingIpv4:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCustomBlockingIpv6(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->customBlockingIpv6:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDetectSearchDomains(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->detectSearchDomains:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDns64(Lcom/adguard/dnslibs/proxy/Dns64Settings;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->dns64:Lcom/adguard/dnslibs/proxy/Dns64Settings;

    .line 2
    .line 3
    return-void
.end method

.method public setDnsCacheSize(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->dnsCacheSize:J

    .line 2
    .line 3
    return-void
.end method

.method public setEnableFallbackOnUpstreamsFailure(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableFallbackOnUpstreamsFailure:Z

    .line 2
    .line 3
    return-void
.end method

.method public setEnableHttp3(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableHttp3:Z

    .line 2
    .line 3
    return-void
.end method

.method public setEnableParallelUpstreamQueries(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableParallelUpstreamQueries:Z

    .line 2
    .line 3
    return-void
.end method

.method public setEnablePostQuantumCryptography(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enablePostQuantumCryptography:Z

    .line 2
    .line 3
    return-void
.end method

.method public setEnableRetransmissionHandling(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableRetransmissionHandling:Z

    .line 2
    .line 3
    return-void
.end method

.method public setEnableServfailOnUpstreamsFailure(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->enableServfailOnUpstreamsFailure:Z

    .line 2
    .line 3
    return-void
.end method

.method public setFallbackDomains(Ljava/util/List;)V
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
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->fallbackDomains:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public setFallbacks(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/UpstreamSettings;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->fallbacks:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public setFilterParams(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/FilterParams;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->filterParams:Ljava/util/List;

    return-void
.end method

.method public setFilterParams(Ljava/util/Map;Z)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;Z)V"
        }
    .end annotation

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p1}, Ljava/util/Map;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->filterParams:Ljava/util/List;

    .line 3
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    .line 4
    invoke-virtual {p0}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->getFilterParams()Ljava/util/List;

    move-result-object v1

    new-instance v2, Lcom/adguard/dnslibs/proxy/FilterParams;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-direct {v2, v3, v0, p2}, Lcom/adguard/dnslibs/proxy/FilterParams;-><init>(ILjava/lang/String;Z)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public setHostsRulesBlockingMode(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->hostsRulesBlockingMode:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 2
    .line 3
    return-void
.end method

.method public setIpv6Available(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->ipv6Available:Z

    .line 2
    .line 3
    return-void
.end method

.method public setListeners(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/ListenerSettings;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->listeners:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public setOptimisticCache(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->optimisticCache:Z

    .line 2
    .line 3
    return-void
.end method

.method public setOutboundProxy(Lcom/adguard/dnslibs/proxy/OutboundProxySettings;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->outboundProxy:Lcom/adguard/dnslibs/proxy/OutboundProxySettings;

    .line 2
    .line 3
    return-void
.end method

.method public setUpstreamTimeoutMs(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->upstreamTimeoutMs:J

    .line 2
    .line 3
    return-void
.end method

.method public setUpstreams(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/UpstreamSettings;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->upstreams:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method
