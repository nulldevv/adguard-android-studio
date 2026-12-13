.class public Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode$AntiDpiConfig;
.super Ljava/lang/Object;
.source "FilteringConfig.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "AntiDpiConfig"
.end annotation


# instance fields
.field private clientHelloSplitFragmentSize:I

.field private clientHelloSplitStrategy:Lcom/adguard/corelibs/proxy/SplitStrategy;

.field private httpSpaceJuggling:Z

.field private httpSplitFragmentSize:I

.field private increaseFirstPacketSize:Z

.field private splitDelayMs:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/adguard/corelibs/proxy/SplitStrategy;->TCP_FIXED:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode$AntiDpiConfig;->clientHelloSplitStrategy:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getClientHelloSplitFragmentSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode$AntiDpiConfig;->clientHelloSplitFragmentSize:I

    .line 2
    .line 3
    return v0
.end method

.method public getClientHelloSplitStrategy()Lcom/adguard/corelibs/proxy/SplitStrategy;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode$AntiDpiConfig;->clientHelloSplitStrategy:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHttpSplitFragmentSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode$AntiDpiConfig;->httpSplitFragmentSize:I

    .line 2
    .line 3
    return v0
.end method

.method public getSplitDelayMs()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode$AntiDpiConfig;->splitDelayMs:I

    .line 2
    .line 3
    return v0
.end method

.method public isHttpSpaceJuggling()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode$AntiDpiConfig;->httpSpaceJuggling:Z

    .line 2
    .line 3
    return v0
.end method

.method public isIncreaseFirstPacketSize()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode$AntiDpiConfig;->increaseFirstPacketSize:Z

    .line 2
    .line 3
    return v0
.end method

.method public setClientHelloSplitFragmentSize(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode$AntiDpiConfig;->clientHelloSplitFragmentSize:I

    .line 2
    .line 3
    return-void
.end method

.method public setClientHelloSplitStrategy(Lcom/adguard/corelibs/proxy/SplitStrategy;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode$AntiDpiConfig;->clientHelloSplitStrategy:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 2
    .line 3
    return-void
.end method

.method public setHttpSpaceJuggling(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode$AntiDpiConfig;->httpSpaceJuggling:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHttpSplitFragmentSize(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode$AntiDpiConfig;->httpSplitFragmentSize:I

    .line 2
    .line 3
    return-void
.end method

.method public setIncreaseFirstPacketSize(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode$AntiDpiConfig;->increaseFirstPacketSize:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSplitDelayMs(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode$AntiDpiConfig;->splitDelayMs:I

    .line 2
    .line 3
    return-void
.end method
