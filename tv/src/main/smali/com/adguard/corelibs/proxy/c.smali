.class public final synthetic Lcom/adguard/corelibs/proxy/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;

.field public final synthetic i:Lcom/adguard/corelibs/proxy/DnsMessageEvent;


# direct methods
.method public synthetic constructor <init>(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/c;->e:Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/adguard/corelibs/proxy/c;->i:Lcom/adguard/corelibs/proxy/DnsMessageEvent;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/c;->e:Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/c;->i:Lcom/adguard/corelibs/proxy/DnsMessageEvent;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->c(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
