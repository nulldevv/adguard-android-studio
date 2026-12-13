.class Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$4;
.super Ljava/lang/Object;
.source "NativeTcpIpStackImpl.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->onUdpConnectRequest(JI[BI[BI)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;

.field final synthetic val$id:J

.field final synthetic val$tcpIpConnectionInfo:Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;


# direct methods
.method public constructor <init>(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;JLcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$4;->this$1:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$4;->val$id:J

    .line 4
    .line 5
    iput-object p4, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$4;->val$tcpIpConnectionInfo:Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$4;->this$1:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->this$0:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;

    .line 4
    .line 5
    iget-wide v2, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$4;->val$id:J

    .line 6
    .line 7
    invoke-static {v0}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->access$400(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;)Lcom/adguard/corelibs/tcpip/NativeTcpIpStackListener;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-wide v4, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$4;->val$id:J

    .line 12
    .line 13
    iget-object v6, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$4;->val$tcpIpConnectionInfo:Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;

    .line 14
    .line 15
    invoke-interface {v0, v4, v5, v6}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackListener;->onUdpConnectRequest(JLcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v1, v2, v3, v0}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->access$600(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;JLcom/adguard/corelibs/tcpip/ConnectionRequestResult;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
