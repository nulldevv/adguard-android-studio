.class public final enum Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;
.super Ljava/lang/Enum;
.source "OutboundProxySettings.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/dnslibs/proxy/OutboundProxySettings;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Protocol"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

.field public static final enum HTTPS_CONNECT:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

.field public static final enum HTTP_CONNECT:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

.field public static final enum SOCKS4:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

.field public static final enum SOCKS5:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

.field public static final enum SOCKS5_UDP:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;


# direct methods
.method private static synthetic $values()[Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;
    .locals 5

    .line 1
    sget-object v0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->HTTP_CONNECT:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->HTTPS_CONNECT:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->SOCKS4:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->SOCKS5:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 8
    .line 9
    sget-object v4, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->SOCKS5_UDP:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 2
    .line 3
    const-string v1, "HTTP_CONNECT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->HTTP_CONNECT:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 12
    .line 13
    const-string v1, "HTTPS_CONNECT"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->HTTPS_CONNECT:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 20
    .line 21
    new-instance v0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 22
    .line 23
    const-string v1, "SOCKS4"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->SOCKS4:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 30
    .line 31
    new-instance v0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 32
    .line 33
    const-string v1, "SOCKS5"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->SOCKS5:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 40
    .line 41
    new-instance v0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 42
    .line 43
    const-string v1, "SOCKS5_UDP"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->SOCKS5_UDP:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 50
    .line 51
    invoke-static {}, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->$values()[Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->$VALUES:[Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 56
    .line 57
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->$VALUES:[Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 8
    .line 9
    return-object v0
.end method
