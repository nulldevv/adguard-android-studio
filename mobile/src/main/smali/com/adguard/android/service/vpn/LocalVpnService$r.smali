.class public final Lcom/adguard/android/service/vpn/LocalVpnService$r;
.super Lkotlin/jvm/internal/r;
.source "LocalVpnService.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/service/vpn/LocalVpnService;->H(Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;

.field public final synthetic i:Lcom/adguard/android/service/vpn/LocalVpnService;


# direct methods
.method public constructor <init>(Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;Lcom/adguard/android/service/vpn/LocalVpnService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/service/vpn/LocalVpnService$r;->e:Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/service/vpn/LocalVpnService$r;->i:Lcom/adguard/android/service/vpn/LocalVpnService;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService$r;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    sget-object v0, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    invoke-static {v0}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LC3/a;

    move-result-object v1

    const-string v2, "The native stack is starting..."

    invoke-virtual {v1, v2}, LC3/a;->info(Ljava/lang/String;)V

    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/adguard/android/service/vpn/LocalVpnService$r;->e:Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;

    invoke-interface {v1}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;->run()V

    .line 4
    invoke-static {v0}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LC3/a;

    move-result-object v0

    const-string v1, "The native stack has finished its work"

    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_1

    .line 5
    :goto_0
    sget-object v1, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LC3/a;

    move-result-object v1

    const-string v2, "The native stack has finished its work unexpectedly"

    invoke-virtual {v1, v2, v0}, LC3/a;->info(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService$r;->i:Lcom/adguard/android/service/vpn/LocalVpnService;

    sget-object v1, Lcom/adguard/android/service/vpn/b$a;->NativeStackFinishedUnexpectedly:Lcom/adguard/android/service/vpn/b$a;

    invoke-static {v0, v1}, Lcom/adguard/android/service/vpn/LocalVpnService;->d(Lcom/adguard/android/service/vpn/LocalVpnService;Lcom/adguard/android/service/vpn/b$a;)V

    goto :goto_2

    .line 7
    :goto_1
    sget-object v1, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LC3/a;

    move-result-object v1

    const-string v2, "The TCP/IP stack failed to start"

    invoke-virtual {v1, v2, v0}, LC3/a;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    return-void
.end method
