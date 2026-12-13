.class Lch/qos/logback/core/net/server/ConcurrentServerRunner$ClientWrapper;
.super Ljava/lang/Object;

# interfaces
.implements Lch/qos/logback/core/net/server/Client;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lch/qos/logback/core/net/server/ConcurrentServerRunner;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ClientWrapper"
.end annotation


# instance fields
.field private final delegate:Lch/qos/logback/core/net/server/Client;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lch/qos/logback/core/net/server/ConcurrentServerRunner;


# direct methods
.method public constructor <init>(Lch/qos/logback/core/net/server/ConcurrentServerRunner;Lch/qos/logback/core/net/server/Client;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lch/qos/logback/core/net/server/ConcurrentServerRunner$ClientWrapper;->this$0:Lch/qos/logback/core/net/server/ConcurrentServerRunner;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lch/qos/logback/core/net/server/ConcurrentServerRunner$ClientWrapper;->delegate:Lch/qos/logback/core/net/server/Client;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/net/server/ConcurrentServerRunner$ClientWrapper;->delegate:Lch/qos/logback/core/net/server/Client;

    .line 2
    .line 3
    invoke-interface {v0}, Lch/qos/logback/core/net/server/Client;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/net/server/ConcurrentServerRunner$ClientWrapper;->this$0:Lch/qos/logback/core/net/server/ConcurrentServerRunner;

    .line 2
    .line 3
    iget-object v1, p0, Lch/qos/logback/core/net/server/ConcurrentServerRunner$ClientWrapper;->delegate:Lch/qos/logback/core/net/server/Client;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lch/qos/logback/core/net/server/ConcurrentServerRunner;->access$000(Lch/qos/logback/core/net/server/ConcurrentServerRunner;Lch/qos/logback/core/net/server/Client;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    iget-object v0, p0, Lch/qos/logback/core/net/server/ConcurrentServerRunner$ClientWrapper;->delegate:Lch/qos/logback/core/net/server/Client;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lch/qos/logback/core/net/server/ConcurrentServerRunner$ClientWrapper;->this$0:Lch/qos/logback/core/net/server/ConcurrentServerRunner;

    .line 14
    .line 15
    iget-object v1, p0, Lch/qos/logback/core/net/server/ConcurrentServerRunner$ClientWrapper;->delegate:Lch/qos/logback/core/net/server/Client;

    .line 16
    .line 17
    invoke-static {v0, v1}, Lch/qos/logback/core/net/server/ConcurrentServerRunner;->access$100(Lch/qos/logback/core/net/server/ConcurrentServerRunner;Lch/qos/logback/core/net/server/Client;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    iget-object v1, p0, Lch/qos/logback/core/net/server/ConcurrentServerRunner$ClientWrapper;->this$0:Lch/qos/logback/core/net/server/ConcurrentServerRunner;

    .line 23
    .line 24
    iget-object v2, p0, Lch/qos/logback/core/net/server/ConcurrentServerRunner$ClientWrapper;->delegate:Lch/qos/logback/core/net/server/Client;

    .line 25
    .line 26
    invoke-static {v1, v2}, Lch/qos/logback/core/net/server/ConcurrentServerRunner;->access$100(Lch/qos/logback/core/net/server/ConcurrentServerRunner;Lch/qos/logback/core/net/server/Client;)V

    .line 27
    .line 28
    .line 29
    throw v0
.end method
