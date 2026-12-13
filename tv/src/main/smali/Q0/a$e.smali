.class public final LQ0/a$e;
.super Lkotlin/jvm/internal/r;
.source "ProxyServerEventsListener.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ0/a;->onConnectionClosed(Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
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
.field public final synthetic e:LQ0/f;

.field public final synthetic i:Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;


# direct methods
.method public constructor <init>(LQ0/f;Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ0/a$e;->e:LQ0/f;

    .line 2
    .line 3
    iput-object p2, p0, LQ0/a$e;->i:Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LQ0/a$e;->invoke()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/lang/String;
    .locals 15

    .line 2
    iget-object v0, p0, LQ0/a$e;->e:LQ0/f;

    invoke-virtual {v0}, LQ0/f;->f()Lcom/adguard/corelibs/network/Protocol;

    move-result-object v0

    iget-object v1, p0, LQ0/a$e;->i:Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;

    iget-wide v1, v1, Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;->id:J

    iget-object v3, p0, LQ0/a$e;->e:LQ0/f;

    invoke-virtual {v3}, LQ0/f;->c()J

    move-result-wide v3

    .line 3
    iget-object v5, p0, LQ0/a$e;->e:LQ0/f;

    invoke-virtual {v5}, LQ0/f;->e()Lcom/adguard/corelibs/proxy/FilterAction;

    move-result-object v5

    iget-object v6, p0, LQ0/a$e;->e:LQ0/f;

    invoke-virtual {v6}, LQ0/f;->d()Lcom/adguard/corelibs/proxy/ConnectionInfo;

    move-result-object v6

    invoke-static {v6}, Lg/b;->a(Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ljava/lang/String;

    move-result-object v6

    .line 4
    iget-object v7, p0, LQ0/a$e;->i:Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;

    iget-wide v8, v7, Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;->bytesSent:J

    iget-wide v10, v7, Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;->bytesReceived:J

    .line 5
    iget-object v7, p0, LQ0/a$e;->e:LQ0/f;

    invoke-virtual {v7}, LQ0/f;->h()I

    move-result v7

    iget-object v12, p0, LQ0/a$e;->e:LQ0/f;

    invoke-virtual {v12}, LQ0/f;->g()I

    move-result v12

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    const-string v14, "\'Connection closed\': protocol="

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " sessionId="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " connectionId="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " action="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " packageName="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " sent="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " received="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " requestsStarted="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " requestsProcessed="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
