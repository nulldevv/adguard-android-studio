.class public Lcom/adguard/corelibs/proxy/ProxyServerProperties;
.super Ljava/lang/Object;
.source "ProxyServerProperties.java"


# instance fields
.field private final localApiServerPort:I

.field private final proxyListenPort:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerProperties;->proxyListenPort:I

    .line 5
    .line 6
    iput p2, p0, Lcom/adguard/corelibs/proxy/ProxyServerProperties;->localApiServerPort:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getLocalApiServerPort()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerProperties;->localApiServerPort:I

    .line 2
    .line 3
    return v0
.end method

.method public getProxyListenPort()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerProperties;->proxyListenPort:I

    .line 2
    .line 3
    return v0
.end method
