.class public Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;
.super Ljava/lang/Object;
.source "CoreWebClient.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/corelibs/proxy/webview/CoreWebClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Settings"
.end annotation


# instance fields
.field public localDnsProxyTcpPort:I

.field public mainFrameTimeoutMs:I

.field public outboundProxyConfig:Lcom/adguard/corelibs/network/OutboundProxyConfig;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public resourcesTimeoutMs:I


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
