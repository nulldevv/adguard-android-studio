.class public final LW0/a$o;
.super Lkotlin/jvm/internal/r;
.source "ProxyServerEventsListener.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW0/a;->onNewConnection(Lcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;J)Lcom/adguard/corelibs/proxy/ConnectionInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
        "",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/corelibs/network/Protocol;

.field public final synthetic i:J

.field public final synthetic j:J

.field public final synthetic k:LW0/g;

.field public final synthetic l:Lcom/adguard/corelibs/proxy/ConnectionInfo;


# direct methods
.method public constructor <init>(Lcom/adguard/corelibs/network/Protocol;JJLW0/g;Lcom/adguard/corelibs/proxy/ConnectionInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW0/a$o;->e:Lcom/adguard/corelibs/network/Protocol;

    .line 2
    .line 3
    iput-wide p2, p0, LW0/a$o;->i:J

    .line 4
    .line 5
    iput-wide p4, p0, LW0/a$o;->j:J

    .line 6
    .line 7
    iput-object p6, p0, LW0/a$o;->k:LW0/g;

    .line 8
    .line 9
    iput-object p7, p0, LW0/a$o;->l:Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW0/a$o;->invoke()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/lang/String;
    .locals 12

    .line 2
    iget-object v0, p0, LW0/a$o;->e:Lcom/adguard/corelibs/network/Protocol;

    iget-wide v1, p0, LW0/a$o;->i:J

    iget-wide v3, p0, LW0/a$o;->j:J

    .line 3
    iget-object v5, p0, LW0/a$o;->k:LW0/g;

    invoke-virtual {v5}, LW0/g;->a()Lcom/adguard/corelibs/proxy/FilterAction;

    move-result-object v5

    iget-object v6, p0, LW0/a$o;->k:LW0/g;

    invoke-virtual {v6}, LW0/g;->c()Z

    move-result v6

    .line 4
    iget-object v7, p0, LW0/a$o;->k:LW0/g;

    invoke-virtual {v7}, LW0/g;->b()Ljava/lang/String;

    move-result-object v7

    iget-object v8, p0, LW0/a$o;->l:Lcom/adguard/corelibs/proxy/ConnectionInfo;

    invoke-virtual {v8}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getDstAddress()Ljava/net/InetSocketAddress;

    move-result-object v8

    iget-object v9, p0, LW0/a$o;->l:Lcom/adguard/corelibs/proxy/ConnectionInfo;

    invoke-static {v9}, Lg/d;->b(Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ljava/lang/String;

    move-result-object v9

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "\'New connection\': protocol="

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " sessionId="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " connectionId="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " strategy="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " throughOutboundProxy="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, " reason=["

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "] destination="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " connectionInfo="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
