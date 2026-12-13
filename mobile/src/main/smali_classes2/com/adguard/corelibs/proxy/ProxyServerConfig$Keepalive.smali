.class public Lcom/adguard/corelibs/proxy/ProxyServerConfig$Keepalive;
.super Ljava/lang/Object;
.source "ProxyServerConfig.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/corelibs/proxy/ProxyServerConfig;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Keepalive"
.end annotation


# instance fields
.field private idleTimeSeconds:I

.field private timeoutSeconds:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getIdleTimeSeconds()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$Keepalive;->idleTimeSeconds:I

    .line 2
    .line 3
    return v0
.end method

.method public getTimeoutSeconds()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$Keepalive;->timeoutSeconds:I

    .line 2
    .line 3
    return v0
.end method

.method public setIdleTimeSeconds(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$Keepalive;->idleTimeSeconds:I

    .line 2
    .line 3
    return-void
.end method

.method public setTimeoutSeconds(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$Keepalive;->timeoutSeconds:I

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Keepalive{idleTimeSeconds="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$Keepalive;->idleTimeSeconds:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", timeoutSeconds="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, Lcom/adguard/corelibs/proxy/ProxyServerConfig$Keepalive;->timeoutSeconds:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const/16 v1, 0x7d

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method
