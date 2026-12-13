.class public final LU0/b;
.super Ljava/lang/Object;
.source "OutboundProxyConfigProvider.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J%\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "LU0/b;",
        "",
        "LX3/c;",
        "jsonSerializer",
        "<init>",
        "(LX3/c;)V",
        "",
        "proxyPort",
        "",
        "username",
        "password",
        "LI0/c;",
        "c",
        "(ILjava/lang/String;Ljava/lang/String;)LI0/c;",
        "LU3/e;",
        "tablePrinterPackager",
        "LI0/d$b$a;",
        "outboundProxyParams",
        "Le7/E;",
        "b",
        "(LU3/e;LI0/d$b$a;)V",
        "a",
        "LX3/c;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:LX3/c;


# direct methods
.method public constructor <init>(LX3/c;)V
    .locals 1

    .line 1
    const-string v0, "jsonSerializer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LU0/b;->a:LX3/c;

    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic a(LU0/b;)LX3/c;
    .locals 0

    .line 1
    iget-object p0, p0, LU0/b;->a:LX3/c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final b(LU3/e;LI0/d$b$a;)V
    .locals 1

    .line 1
    const-string v0, "tablePrinterPackager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LU0/b$a;

    .line 7
    .line 8
    invoke-direct {v0, p2}, LU0/b$a;-><init>(LI0/d$b$a;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 12
    .line 13
    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    new-instance v0, LU0/b$b;

    .line 17
    .line 18
    invoke-direct {v0, p2, p0}, LU0/b$b;-><init>(LI0/d$b$a;LU0/b;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final c(ILjava/lang/String;Ljava/lang/String;)LI0/c;
    .locals 15

    .line 1
    const-string/jumbo v0, "username"

    .line 2
    .line 3
    .line 4
    move-object/from16 v5, p2

    .line 5
    .line 6
    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v0, "password"

    .line 10
    .line 11
    move-object/from16 v6, p3

    .line 12
    .line 13
    invoke-static {v6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, LI0/c;

    .line 17
    .line 18
    const v1, 0xc74e

    .line 19
    .line 20
    .line 21
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v13

    .line 25
    new-instance v14, LI0/c$a;

    .line 26
    .line 27
    sget-object v4, Lcom/adguard/corelibs/network/OutboundProxyMode;->SOCKS5:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 28
    .line 29
    const/16 v11, 0x140

    .line 30
    .line 31
    const/4 v12, 0x0

    .line 32
    const-string v2, "127.0.0.1"

    .line 33
    .line 34
    const/4 v7, 0x1

    .line 35
    const/4 v8, 0x0

    .line 36
    const/4 v9, 0x1

    .line 37
    const/4 v10, 0x0

    .line 38
    move-object v1, v14

    .line 39
    move/from16 v3, p1

    .line 40
    .line 41
    invoke-direct/range {v1 .. v12}, LI0/c$a;-><init>(Ljava/lang/String;ILcom/adguard/corelibs/network/OutboundProxyMode;Ljava/lang/String;Ljava/lang/String;ZZZZILkotlin/jvm/internal/h;)V

    .line 42
    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    const-string v2, "AdGuard VPN Proxy"

    .line 46
    .line 47
    invoke-direct {v0, v13, v2, v14, v1}, LI0/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;LI0/c$a;Z)V

    .line 48
    .line 49
    .line 50
    return-object v0
.end method
