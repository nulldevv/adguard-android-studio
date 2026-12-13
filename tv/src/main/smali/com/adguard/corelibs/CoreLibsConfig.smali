.class public Lcom/adguard/corelibs/CoreLibsConfig;
.super Ljava/lang/Object;
.source "CoreLibsConfig.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/corelibs/CoreLibsConfig$DefaultOverrides;,
        Lcom/adguard/corelibs/CoreLibsConfig$AppUpdateChannel;
    }
.end annotation


# instance fields
.field private final appName:Ljava/lang/String;

.field private final appUpdateChannel:I

.field private final appVersion:Ljava/lang/String;

.field private final corelibsDirectoryPath:Ljava/lang/String;

.field private final crliteEnabled:Z

.field private final overrides:Lcom/adguard/corelibs/CoreLibsConfig$DefaultOverrides;

.field private final safebrowsingV2Enabled:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/corelibs/CoreLibsConfig$AppUpdateChannel;ZZ)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/corelibs/CoreLibsConfig$DefaultOverrides;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/adguard/corelibs/CoreLibsConfig$DefaultOverrides;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/adguard/corelibs/CoreLibsConfig;->overrides:Lcom/adguard/corelibs/CoreLibsConfig$DefaultOverrides;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/adguard/corelibs/CoreLibsConfig;->corelibsDirectoryPath:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/adguard/corelibs/CoreLibsConfig;->appName:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p3, p0, Lcom/adguard/corelibs/CoreLibsConfig;->appVersion:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iput p1, p0, Lcom/adguard/corelibs/CoreLibsConfig;->appUpdateChannel:I

    .line 22
    .line 23
    iput-boolean p5, p0, Lcom/adguard/corelibs/CoreLibsConfig;->safebrowsingV2Enabled:Z

    .line 24
    .line 25
    iput-boolean p6, p0, Lcom/adguard/corelibs/CoreLibsConfig;->crliteEnabled:Z

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public getAppName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/CoreLibsConfig;->appName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAppUpdateChannel()Lcom/adguard/corelibs/CoreLibsConfig$AppUpdateChannel;
    .locals 2

    .line 1
    invoke-static {}, Lcom/adguard/corelibs/CoreLibsConfig$AppUpdateChannel;->values()[Lcom/adguard/corelibs/CoreLibsConfig$AppUpdateChannel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/adguard/corelibs/CoreLibsConfig;->appUpdateChannel:I

    .line 6
    .line 7
    aget-object v0, v0, v1

    .line 8
    .line 9
    return-object v0
.end method

.method public getAppVersion()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/CoreLibsConfig;->appVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCorelibsDirectoryPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/CoreLibsConfig;->corelibsDirectoryPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isCrliteEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/CoreLibsConfig;->crliteEnabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public isSafebrowsingV2Enabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/CoreLibsConfig;->safebrowsingV2Enabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public overrides()Lcom/adguard/corelibs/CoreLibsConfig$DefaultOverrides;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/CoreLibsConfig;->overrides:Lcom/adguard/corelibs/CoreLibsConfig$DefaultOverrides;

    .line 2
    .line 3
    return-object v0
.end method
