.class public Lcom/adguard/corelibs/proxy/FilteringConfig;
.super Ljava/lang/Object;
.source "FilteringConfig.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/corelibs/proxy/FilteringConfig$ClickedLinksInterceptionConfig;,
        Lcom/adguard/corelibs/proxy/FilteringConfig$HarWriter;,
        Lcom/adguard/corelibs/proxy/FilteringConfig$Safebrowsing;,
        Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode;,
        Lcom/adguard/corelibs/proxy/FilteringConfig$ParentalControl;,
        Lcom/adguard/corelibs/proxy/FilteringConfig$UserscriptConfig;,
        Lcom/adguard/corelibs/proxy/FilteringConfig$FilterConfig;
    }
.end annotation


# instance fields
.field private adBlockingEnabled:Z

.field private adguardHeadersEnabled:Z

.field private clickedLinksInterception:Lcom/adguard/corelibs/proxy/FilteringConfig$ClickedLinksInterceptionConfig;

.field private compressHttpBody:Z

.field private filters:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adguard/corelibs/proxy/FilteringConfig$FilterConfig;",
            ">;"
        }
    .end annotation
.end field

.field private har:Lcom/adguard/corelibs/proxy/FilteringConfig$HarWriter;

.field private locale:Ljava/lang/String;

.field private parentalControl:Lcom/adguard/corelibs/proxy/FilteringConfig$ParentalControl;

.field private safebrowsing:Lcom/adguard/corelibs/proxy/FilteringConfig$Safebrowsing;

.field private stealthmode:Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode;

.field private userFilterListId:I

.field private userscripts:[Lcom/adguard/corelibs/proxy/FilteringConfig$UserscriptConfig;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getClickedLinksInterceptionConfiguration()Lcom/adguard/corelibs/proxy/FilteringConfig$ClickedLinksInterceptionConfig;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->clickedLinksInterception:Lcom/adguard/corelibs/proxy/FilteringConfig$ClickedLinksInterceptionConfig;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFilters()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/corelibs/proxy/FilteringConfig$FilterConfig;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->filters:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFiltersJNI()[Ljava/lang/Object;
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/adguard/corelibs/proxy/FilteringConfig;->getFilters()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/corelibs/proxy/FilteringConfig;->getFilters()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    new-array v1, v1, [I

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    new-array v2, v2, [Ljava/lang/String;

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    new-array v3, v3, [Ljava/lang/String;

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    new-array v4, v4, [Z

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    new-array v5, v5, [Z

    .line 42
    .line 43
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const/4 v6, 0x0

    .line 48
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    if-eqz v7, :cond_1

    .line 53
    .line 54
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    check-cast v7, Lcom/adguard/corelibs/proxy/FilteringConfig$FilterConfig;

    .line 59
    .line 60
    invoke-virtual {v7}, Lcom/adguard/corelibs/proxy/FilteringConfig$FilterConfig;->getListId()I

    .line 61
    .line 62
    .line 63
    move-result v8

    .line 64
    aput v8, v1, v6

    .line 65
    .line 66
    invoke-virtual {v7}, Lcom/adguard/corelibs/proxy/FilteringConfig$FilterConfig;->getName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v8

    .line 70
    aput-object v8, v2, v6

    .line 71
    .line 72
    invoke-virtual {v7}, Lcom/adguard/corelibs/proxy/FilteringConfig$FilterConfig;->getContent()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    aput-object v8, v3, v6

    .line 77
    .line 78
    invoke-virtual {v7}, Lcom/adguard/corelibs/proxy/FilteringConfig$FilterConfig;->getTrusted()Z

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    aput-boolean v8, v4, v6

    .line 83
    .line 84
    invoke-virtual {v7}, Lcom/adguard/corelibs/proxy/FilteringConfig$FilterConfig;->getStrictBlocked()Z

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    aput-boolean v7, v5, v6

    .line 89
    .line 90
    add-int/lit8 v6, v6, 0x1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_1
    filled-new-array {v1, v2, v3, v4, v5}, [Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    return-object v0
.end method

.method public getHarWriteConfig()Lcom/adguard/corelibs/proxy/FilteringConfig$HarWriter;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->har:Lcom/adguard/corelibs/proxy/FilteringConfig$HarWriter;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLocale()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->locale:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getParentalControlConfig()Lcom/adguard/corelibs/proxy/FilteringConfig$ParentalControl;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->parentalControl:Lcom/adguard/corelibs/proxy/FilteringConfig$ParentalControl;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSafebrowsingConfig()Lcom/adguard/corelibs/proxy/FilteringConfig$Safebrowsing;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->safebrowsing:Lcom/adguard/corelibs/proxy/FilteringConfig$Safebrowsing;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStealthmodeConfig()Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->stealthmode:Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUserFilterListId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->userFilterListId:I

    .line 2
    .line 3
    return v0
.end method

.method public getUserscripts()[Lcom/adguard/corelibs/proxy/FilteringConfig$UserscriptConfig;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->userscripts:[Lcom/adguard/corelibs/proxy/FilteringConfig$UserscriptConfig;

    .line 2
    .line 3
    return-object v0
.end method

.method public isAdBlockingEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->adBlockingEnabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public isAdguardHeadersEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->adguardHeadersEnabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public isCompressHttpBody()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->compressHttpBody:Z

    .line 2
    .line 3
    return v0
.end method

.method public setAdBlockingEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->adBlockingEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public setAdguardHeadersEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->adguardHeadersEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public setClickedLinksInterceptionConfig(Lcom/adguard/corelibs/proxy/FilteringConfig$ClickedLinksInterceptionConfig;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->clickedLinksInterception:Lcom/adguard/corelibs/proxy/FilteringConfig$ClickedLinksInterceptionConfig;

    .line 2
    .line 3
    return-void
.end method

.method public setCompressHttpBody(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->compressHttpBody:Z

    .line 2
    .line 3
    return-void
.end method

.method public setFilters(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adguard/corelibs/proxy/FilteringConfig$FilterConfig;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->filters:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setHarWriterConfig(Lcom/adguard/corelibs/proxy/FilteringConfig$HarWriter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->har:Lcom/adguard/corelibs/proxy/FilteringConfig$HarWriter;

    .line 2
    .line 3
    return-void
.end method

.method public setLocale(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->locale:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setParentalControlConfig(Lcom/adguard/corelibs/proxy/FilteringConfig$ParentalControl;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->parentalControl:Lcom/adguard/corelibs/proxy/FilteringConfig$ParentalControl;

    .line 2
    .line 3
    return-void
.end method

.method public setSafebrowsingConfig(Lcom/adguard/corelibs/proxy/FilteringConfig$Safebrowsing;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->safebrowsing:Lcom/adguard/corelibs/proxy/FilteringConfig$Safebrowsing;

    .line 2
    .line 3
    return-void
.end method

.method public setStealthmodeConfig(Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->stealthmode:Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode;

    .line 2
    .line 3
    return-void
.end method

.method public setUserFilterListId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->userFilterListId:I

    .line 2
    .line 3
    return-void
.end method

.method public setUserscripts([Lcom/adguard/corelibs/proxy/FilteringConfig$UserscriptConfig;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig;->userscripts:[Lcom/adguard/corelibs/proxy/FilteringConfig$UserscriptConfig;

    .line 2
    .line 3
    return-void
.end method
