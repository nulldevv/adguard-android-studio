.class public final Lcom/adguard/android/service/vpn/LocalVpnService$t;
.super Lkotlin/jvm/internal/r;
.source "LocalVpnService.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/service/vpn/LocalVpnService;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/net/InetSocketAddress;",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Ljava/net/InetSocketAddress;",
        "address",
        "",
        "a",
        "(Ljava/net/InetSocketAddress;)Ljava/lang/Long;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/service/vpn/LocalVpnService;


# direct methods
.method public constructor <init>(Lcom/adguard/android/service/vpn/LocalVpnService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/service/vpn/LocalVpnService$t;->e:Lcom/adguard/android/service/vpn/LocalVpnService;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Ljava/net/InetSocketAddress;)Ljava/lang/Long;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService$t;->e:Lcom/adguard/android/service/vpn/LocalVpnService;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/service/vpn/LocalVpnService;->f(Lcom/adguard/android/service/vpn/LocalVpnService;)Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;->getUdpConnectionIdBySocketAddress(Ljava/net/InetSocketAddress;)Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    if-nez p1, :cond_1

    .line 16
    .line 17
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    :goto_1
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/net/InetSocketAddress;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/vpn/LocalVpnService$t;->a(Ljava/net/InetSocketAddress;)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
