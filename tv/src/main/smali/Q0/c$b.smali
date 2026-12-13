.class public final LQ0/c$b;
.super Lcom/adguard/corelibs/proxy/ProxyServer;
.source "ProxyServerWrapper.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LQ0/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0012\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\t\u0008\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\u000f2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0004H\u0014\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u0004H\u0014\u00a2\u0006\u0004\u0008\u001e\u0010\u001cR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"\u00a8\u0006#"
    }
    d2 = {
        "LQ0/c$b;",
        "Lcom/adguard/corelibs/proxy/ProxyServer;",
        "Landroid/content/Context;",
        "context",
        "",
        "workersNum",
        "Lcom/adguard/corelibs/proxy/ProxyServerConfig;",
        "proxyServerConfig",
        "Lcom/adguard/corelibs/proxy/ProxyServerListener;",
        "listener",
        "Ljava/util/concurrent/ExecutorService;",
        "listenerExecutor",
        "LR0/a;",
        "socketProtector",
        "Lkotlin/Function1;",
        "Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;",
        "Lm6/E;",
        "processStartStatus",
        "<init>",
        "(Landroid/content/Context;ILcom/adguard/corelibs/proxy/ProxyServerConfig;Lcom/adguard/corelibs/proxy/ProxyServerListener;Ljava/util/concurrent/ExecutorService;LR0/a;Lkotlin/jvm/functions/Function1;)V",
        "",
        "listenAddr",
        "listenPort",
        "start",
        "([BI)Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;",
        "fd",
        "",
        "protectSocket",
        "(I)Z",
        "serverFd",
        "prepareServerFd",
        "e",
        "LR0/a;",
        "i",
        "Lkotlin/jvm/functions/Function1;",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final e:LR0/a;

.field public final i:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;",
            "Lm6/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;ILcom/adguard/corelibs/proxy/ProxyServerConfig;Lcom/adguard/corelibs/proxy/ProxyServerListener;Ljava/util/concurrent/ExecutorService;LR0/a;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "I",
            "Lcom/adguard/corelibs/proxy/ProxyServerConfig;",
            "Lcom/adguard/corelibs/proxy/ProxyServerListener;",
            "Ljava/util/concurrent/ExecutorService;",
            "LR0/a;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "proxyServerConfig"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "listener"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "listenerExecutor"

    .line 17
    .line 18
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string/jumbo v0, "socketProtector"

    .line 22
    .line 23
    .line 24
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v0, "processStartStatus"

    .line 28
    .line 29
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-direct/range {p0 .. p5}, Lcom/adguard/corelibs/proxy/ProxyServer;-><init>(Landroid/content/Context;ILcom/adguard/corelibs/proxy/ProxyServerConfig;Lcom/adguard/corelibs/proxy/ProxyServerListener;Ljava/util/concurrent/ExecutorService;)V

    .line 33
    .line 34
    .line 35
    iput-object p6, p0, LQ0/c$b;->e:LR0/a;

    .line 36
    .line 37
    iput-object p7, p0, LQ0/c$b;->i:Lkotlin/jvm/functions/Function1;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public prepareServerFd(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, LQ0/c$b;->e:LR0/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LR0/a;->b(I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public protectSocket(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, LQ0/c$b;->e:LR0/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LR0/a;->a(I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public start([BI)Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/adguard/corelibs/proxy/ProxyServer;->start([BI)Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, LQ0/c$b;->i:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-object p1
.end method
