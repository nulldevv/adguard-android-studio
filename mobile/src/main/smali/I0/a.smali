.class public final LI0/a;
.super Ljava/lang/Object;
.source "Extensions.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "LI0/c;",
        "Lcom/adguard/corelibs/network/OutboundProxyConfig;",
        "a",
        "(LI0/c;)Lcom/adguard/corelibs/network/OutboundProxyConfig;",
        "base_mobileRelease"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static final a(LI0/c;)Lcom/adguard/corelibs/network/OutboundProxyConfig;
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/corelibs/network/OutboundProxyConfig;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/adguard/corelibs/network/OutboundProxyConfig;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LI0/c;->h()LI0/c$a;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, LI0/c$a;->i()Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lcom/adguard/corelibs/network/OutboundProxyConfig;->setMode(Lcom/adguard/corelibs/network/OutboundProxyMode;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, LI0/c;->h()LI0/c$a;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, LI0/c$a;->h()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Lcom/adguard/corelibs/network/OutboundProxyConfig;->setHost(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, LI0/c;->h()LI0/c$a;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, LI0/c$a;->j()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-virtual {v0, v1}, Lcom/adguard/corelibs/network/OutboundProxyConfig;->setPort(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, LI0/c;->h()LI0/c$a;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v1}, LI0/c$a;->m()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Lcom/adguard/corelibs/network/OutboundProxyConfig;->setUser(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, LI0/c;->h()LI0/c$a;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v1}, LI0/c$a;->g()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v0, v1}, Lcom/adguard/corelibs/network/OutboundProxyConfig;->setPass(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, LI0/c;->h()LI0/c$a;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v1}, LI0/c$a;->k()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    invoke-virtual {v0, v1}, Lcom/adguard/corelibs/network/OutboundProxyConfig;->setTrustAnyCertificate(Z)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, LI0/c;->h()LI0/c$a;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-virtual {p0}, LI0/c$a;->l()Z

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    invoke-virtual {v0, p0}, Lcom/adguard/corelibs/network/OutboundProxyConfig;->setUdpThroughSocks5Enabled(Z)V

    .line 86
    .line 87
    .line 88
    return-object v0
.end method
