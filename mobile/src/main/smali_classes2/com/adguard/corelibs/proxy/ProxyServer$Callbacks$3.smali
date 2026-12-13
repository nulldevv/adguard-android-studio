.class Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$3;
.super Ljava/lang/Object;
.source "ProxyServer.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->onBeforeRequest(Lcom/adguard/corelibs/proxy/BeforeRequestEvent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;

.field final synthetic val$event:Lcom/adguard/corelibs/proxy/BeforeRequestEvent;


# direct methods
.method public constructor <init>(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$3;->this$0:Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$3;->val$event:Lcom/adguard/corelibs/proxy/BeforeRequestEvent;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$3;->this$0:Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->access$100(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;)Lcom/adguard/corelibs/proxy/ProxyServerListener;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$3;->this$0:Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->access$100(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;)Lcom/adguard/corelibs/proxy/ProxyServerListener;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$3;->val$event:Lcom/adguard/corelibs/proxy/BeforeRequestEvent;

    .line 16
    .line 17
    invoke-interface {v0, v1}, Lcom/adguard/corelibs/proxy/ProxyServerListener;->onBeforeRequest(Lcom/adguard/corelibs/proxy/BeforeRequestEvent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    invoke-static {}, Lcom/adguard/corelibs/proxy/ProxyServer;->access$200()Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "Uncaught exception in onRequestProcessed handler"

    .line 27
    .line 28
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v1, v2, v0}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->warn(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    :goto_0
    return-void
.end method
