.class public final synthetic Lcom/adguard/corelibs/proxy/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic e:Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;

.field public final synthetic i:Ljava/util/concurrent/Callable;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Ljava/util/concurrent/Callable;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/b;->e:Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/adguard/corelibs/proxy/b;->i:Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/adguard/corelibs/proxy/b;->j:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/b;->e:Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/b;->i:Ljava/util/concurrent/Callable;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/adguard/corelibs/proxy/b;->j:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->b(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Ljava/util/concurrent/Callable;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
