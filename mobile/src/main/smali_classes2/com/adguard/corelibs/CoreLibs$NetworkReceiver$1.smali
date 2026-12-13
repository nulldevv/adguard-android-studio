.class Lcom/adguard/corelibs/CoreLibs$NetworkReceiver$1;
.super Ljava/lang/Object;
.source "CoreLibs.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/corelibs/CoreLibs$NetworkReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/adguard/corelibs/CoreLibs$NetworkReceiver;

.field final synthetic val$context:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lcom/adguard/corelibs/CoreLibs$NetworkReceiver;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/CoreLibs$NetworkReceiver$1;->this$0:Lcom/adguard/corelibs/CoreLibs$NetworkReceiver;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/corelibs/CoreLibs$NetworkReceiver$1;->val$context:Landroid/content/Context;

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
    invoke-static {}, Lcom/adguard/corelibs/CoreLibs;->access$000()Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    new-array v1, v1, [Ljava/lang/Object;

    .line 7
    .line 8
    const-string v2, "Handling connectivity change event"

    .line 9
    .line 10
    invoke-interface {v0, v2, v1}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->debug(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/adguard/corelibs/CoreLibs$NetworkReceiver$1;->val$context:Landroid/content/Context;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/adguard/corelibs/network/CoreNetworkUtils;->getCurrentConnection(Landroid/content/Context;)Landroid/net/NetworkInfo;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget-object v0, p0, Lcom/adguard/corelibs/CoreLibs$NetworkReceiver$1;->val$context:Landroid/content/Context;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/adguard/corelibs/CoreLibs;->refreshNetworkParams(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method
