.class public Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;
.super Ljava/lang/Object;
.source "DefaultFilteringSettings.java"


# instance fields
.field private final altInjectionsHost:Ljava/lang/String;

.field private final compressHttpBodyEnabled:Z

.field private final crliteAttachmentsUrl:Ljava/lang/String;

.field private final crliteChannel:Ljava/lang/String;

.field private final crliteRecordsUrl:Ljava/lang/String;

.field private final defaultChSplitFragmentSize:I

.field private final defaultChSplitStrategy:Lcom/adguard/corelibs/proxy/SplitStrategy;

.field private final defaultHttpSplitFragmentSize:I

.field private final defaultSplitDelayMs:I

.field private final enableCrlite:Z

.field private final enableEch:Z

.field private final enableSafeBrowsingV2:Z

.field private final enableTLS13:Z

.field private final enforceCertificateTransparency:Z

.field private final filterDnsTransparently:Z

.field private final filterPreprocessingDefines:[Ljava/lang/String;

.field private final filterSecureDns:Z

.field private final filterSecureDnsTransparently:Z

.field private final firstPartyCookiesTtlMin:I

.field private final hiddenIp:Ljava/lang/String;

.field private final http3FilteringEnabled:Z

.field private final httpSpaceJugglingEnabled:Z

.field private final increaseFirstPacketSizeEnabled:Z

.field private final injectionsHost:Ljava/lang/String;

.field private final keepAliveEnabled:Z

.field private final keepAliveIntervalSecs:I

.field private final keepAliveTimeoutSecs:I

.field private final ocspCheckEnabled:Z

.field private final safebrowsingBackoffTimeoutSeconds:I

.field private final safebrowsingCacheEntryTimeoutSeconds:I

.field private final safebrowsingDnsApiHost:Ljava/lang/String;

.field private final safebrowsingV2ApiHost:Ljava/lang/String;

.field private final thirdPartyCookiesTtlMin:I


# direct methods
.method public constructor <init>(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;ZIIIIZZZZZZZZZII[Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V
    .locals 2

    .line 1
    move-object v0, p0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    .line 4
    .line 5
    move-object v1, p1

    .line 6
    iput-object v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->hiddenIp:Ljava/lang/String;

    .line 7
    .line 8
    move v1, p2

    .line 9
    iput v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->firstPartyCookiesTtlMin:I

    .line 10
    .line 11
    move v1, p3

    .line 12
    iput v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->thirdPartyCookiesTtlMin:I

    .line 13
    .line 14
    move-object v1, p4

    .line 15
    iput-object v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->injectionsHost:Ljava/lang/String;

    .line 16
    .line 17
    move-object v1, p5

    .line 18
    iput-object v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->altInjectionsHost:Ljava/lang/String;

    .line 19
    .line 20
    move v1, p6

    .line 21
    iput v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->safebrowsingCacheEntryTimeoutSeconds:I

    .line 22
    .line 23
    move v1, p7

    .line 24
    iput v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->safebrowsingBackoffTimeoutSeconds:I

    .line 25
    .line 26
    move-object v1, p8

    .line 27
    iput-object v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->safebrowsingDnsApiHost:Ljava/lang/String;

    .line 28
    .line 29
    move-object v1, p9

    .line 30
    iput-object v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->safebrowsingV2ApiHost:Ljava/lang/String;

    .line 31
    .line 32
    move v1, p10

    .line 33
    iput-boolean v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->compressHttpBodyEnabled:Z

    .line 34
    .line 35
    move v1, p11

    .line 36
    iput v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->defaultChSplitFragmentSize:I

    .line 37
    .line 38
    invoke-static {p12}, Lcom/adguard/corelibs/proxy/SplitStrategy;->fromCode(I)Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iput-object v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->defaultChSplitStrategy:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 43
    .line 44
    move v1, p13

    .line 45
    iput v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->defaultHttpSplitFragmentSize:I

    .line 46
    .line 47
    move/from16 v1, p14

    .line 48
    .line 49
    iput v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->defaultSplitDelayMs:I

    .line 50
    .line 51
    move/from16 v1, p15

    .line 52
    .line 53
    iput-boolean v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->httpSpaceJugglingEnabled:Z

    .line 54
    .line 55
    move/from16 v1, p16

    .line 56
    .line 57
    iput-boolean v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->increaseFirstPacketSizeEnabled:Z

    .line 58
    .line 59
    move/from16 v1, p17

    .line 60
    .line 61
    iput-boolean v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->enableTLS13:Z

    .line 62
    .line 63
    move/from16 v1, p18

    .line 64
    .line 65
    iput-boolean v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->ocspCheckEnabled:Z

    .line 66
    .line 67
    move/from16 v1, p19

    .line 68
    .line 69
    iput-boolean v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->filterSecureDns:Z

    .line 70
    .line 71
    move/from16 v1, p20

    .line 72
    .line 73
    iput-boolean v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->filterSecureDnsTransparently:Z

    .line 74
    .line 75
    move/from16 v1, p21

    .line 76
    .line 77
    iput-boolean v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->enforceCertificateTransparency:Z

    .line 78
    .line 79
    move/from16 v1, p22

    .line 80
    .line 81
    iput-boolean v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->enableEch:Z

    .line 82
    .line 83
    move/from16 v1, p23

    .line 84
    .line 85
    iput-boolean v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->keepAliveEnabled:Z

    .line 86
    .line 87
    move/from16 v1, p24

    .line 88
    .line 89
    iput v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->keepAliveIntervalSecs:I

    .line 90
    .line 91
    move/from16 v1, p25

    .line 92
    .line 93
    iput v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->keepAliveTimeoutSecs:I

    .line 94
    .line 95
    move-object/from16 v1, p26

    .line 96
    .line 97
    iput-object v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->filterPreprocessingDefines:[Ljava/lang/String;

    .line 98
    .line 99
    move/from16 v1, p27

    .line 100
    .line 101
    iput-boolean v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->http3FilteringEnabled:Z

    .line 102
    .line 103
    move/from16 v1, p28

    .line 104
    .line 105
    iput-boolean v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->filterDnsTransparently:Z

    .line 106
    .line 107
    move-object/from16 v1, p29

    .line 108
    .line 109
    iput-object v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->crliteRecordsUrl:Ljava/lang/String;

    .line 110
    .line 111
    move-object/from16 v1, p30

    .line 112
    .line 113
    iput-object v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->crliteAttachmentsUrl:Ljava/lang/String;

    .line 114
    .line 115
    move-object/from16 v1, p31

    .line 116
    .line 117
    iput-object v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->crliteChannel:Ljava/lang/String;

    .line 118
    .line 119
    move/from16 v1, p32

    .line 120
    .line 121
    iput-boolean v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->enableCrlite:Z

    .line 122
    .line 123
    move/from16 v1, p33

    .line 124
    .line 125
    iput-boolean v1, v0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->enableSafeBrowsingV2:Z

    .line 126
    .line 127
    return-void
.end method


# virtual methods
.method public getAltInjectionsHost()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->altInjectionsHost:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCrliteAttachmentsUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->crliteAttachmentsUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCrliteChannel()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->crliteChannel:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCrliteRecordsUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->crliteRecordsUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDefaultChSplitFragmentSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->defaultChSplitFragmentSize:I

    .line 2
    .line 3
    return v0
.end method

.method public getDefaultChSplitStrategy()Lcom/adguard/corelibs/proxy/SplitStrategy;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->defaultChSplitStrategy:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDefaultHttpSplitFragmentSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->defaultHttpSplitFragmentSize:I

    .line 2
    .line 3
    return v0
.end method

.method public getDefaultSplitDelayMs()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->defaultSplitDelayMs:I

    .line 2
    .line 3
    return v0
.end method

.method public getFilterPreprocessingDefines()[Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->filterPreprocessingDefines:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFirstPartyCookiesTtlMin()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->firstPartyCookiesTtlMin:I

    .line 2
    .line 3
    return v0
.end method

.method public getHiddenIp()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->hiddenIp:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getInjectionsHost()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->injectionsHost:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getKeepAliveIntervalSecs()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->keepAliveIntervalSecs:I

    .line 2
    .line 3
    return v0
.end method

.method public getKeepAliveTimeoutSecs()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->keepAliveTimeoutSecs:I

    .line 2
    .line 3
    return v0
.end method

.method public getSafebrowsingBackoffTimeoutSeconds()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->safebrowsingBackoffTimeoutSeconds:I

    .line 2
    .line 3
    return v0
.end method

.method public getSafebrowsingCacheEntryTimeoutSeconds()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->safebrowsingCacheEntryTimeoutSeconds:I

    .line 2
    .line 3
    return v0
.end method

.method public getSafebrowsingDnsApiHost()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->safebrowsingDnsApiHost:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSafebrowsingV2ApiHost()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->safebrowsingV2ApiHost:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getThirdPartyCookiesTtlMin()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->thirdPartyCookiesTtlMin:I

    .line 2
    .line 3
    return v0
.end method

.method public isCompressHttpBodyEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->compressHttpBodyEnabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public isEnableCrlite()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->enableCrlite:Z

    .line 2
    .line 3
    return v0
.end method

.method public isEnableEch()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->enableEch:Z

    .line 2
    .line 3
    return v0
.end method

.method public isEnableSafeBrowsingV2()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->enableSafeBrowsingV2:Z

    .line 2
    .line 3
    return v0
.end method

.method public isEnableTLS13()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->enableTLS13:Z

    .line 2
    .line 3
    return v0
.end method

.method public isEnforceCertificateTransparency()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->enforceCertificateTransparency:Z

    .line 2
    .line 3
    return v0
.end method

.method public isFilterDnsTransparently()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->filterDnsTransparently:Z

    .line 2
    .line 3
    return v0
.end method

.method public isFilterSecureDns()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->filterSecureDns:Z

    .line 2
    .line 3
    return v0
.end method

.method public isFilterSecureDnsTransparently()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->filterSecureDnsTransparently:Z

    .line 2
    .line 3
    return v0
.end method

.method public isHttp3FilteringEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->http3FilteringEnabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public isHttpSpaceJugglingEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->httpSpaceJugglingEnabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public isIncreaseFirstPacketSizeEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->increaseFirstPacketSizeEnabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public isKeepAliveEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->keepAliveEnabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public isOcspCheckEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->ocspCheckEnabled:Z

    .line 2
    .line 3
    return v0
.end method
