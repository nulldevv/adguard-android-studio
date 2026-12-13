.class Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$6;
.super Ljava/lang/Object;
.source "NativeTcpIpStackImpl.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->onUdpStatistics(JJJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;

.field final synthetic val$bytesReceived:J

.field final synthetic val$bytesSent:J

.field final synthetic val$id:J


# direct methods
.method public constructor <init>(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;JJJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$6;->this$1:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$6;->val$id:J

    .line 4
    .line 5
    iput-wide p4, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$6;->val$bytesSent:J

    .line 6
    .line 7
    iput-wide p6, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$6;->val$bytesReceived:J

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$6;->this$1:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->access$400(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;)Lcom/adguard/corelibs/tcpip/NativeTcpIpStackListener;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-wide v2, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$6;->val$id:J

    .line 8
    .line 9
    iget-wide v4, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$6;->val$bytesSent:J

    .line 10
    .line 11
    iget-wide v6, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$6;->val$bytesReceived:J

    .line 12
    .line 13
    invoke-interface/range {v1 .. v7}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackListener;->onUdpStatistics(JJJ)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
