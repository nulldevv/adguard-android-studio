.class public Lcom/adguard/dnslibs/proxy/ListenerSettings;
.super Ljava/lang/Object;
.source "ListenerSettings.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;
    }
.end annotation


# instance fields
.field private address:Ljava/lang/String;

.field private idleTimeoutMs:J

.field private persistent:Z

.field private port:I

.field private protocol:Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;

.field private settingsOverrides:Lcom/adguard/dnslibs/proxy/ProxySettingsOverrides;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "::"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->address:Ljava/lang/String;

    .line 7
    .line 8
    const/16 v0, 0x35

    .line 9
    .line 10
    iput v0, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->port:I

    .line 11
    .line 12
    sget-object v0, Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;->UDP:Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->protocol:Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->persistent:Z

    .line 18
    .line 19
    const-wide/16 v0, 0xbb8

    .line 20
    .line 21
    iput-wide v0, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->idleTimeoutMs:J

    .line 22
    .line 23
    new-instance v0, Lcom/adguard/dnslibs/proxy/ProxySettingsOverrides;

    .line 24
    .line 25
    invoke-direct {v0}, Lcom/adguard/dnslibs/proxy/ProxySettingsOverrides;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->settingsOverrides:Lcom/adguard/dnslibs/proxy/ProxySettingsOverrides;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eq v2, v3, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    check-cast p1, Lcom/adguard/dnslibs/proxy/ListenerSettings;

    .line 20
    .line 21
    iget v2, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->port:I

    .line 22
    .line 23
    iget v3, p1, Lcom/adguard/dnslibs/proxy/ListenerSettings;->port:I

    .line 24
    .line 25
    if-ne v2, v3, :cond_2

    .line 26
    .line 27
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->persistent:Z

    .line 28
    .line 29
    iget-boolean v3, p1, Lcom/adguard/dnslibs/proxy/ListenerSettings;->persistent:Z

    .line 30
    .line 31
    if-ne v2, v3, :cond_2

    .line 32
    .line 33
    iget-wide v2, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->idleTimeoutMs:J

    .line 34
    .line 35
    iget-wide v4, p1, Lcom/adguard/dnslibs/proxy/ListenerSettings;->idleTimeoutMs:J

    .line 36
    .line 37
    cmp-long v2, v2, v4

    .line 38
    .line 39
    if-nez v2, :cond_2

    .line 40
    .line 41
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->address:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/ListenerSettings;->address:Ljava/lang/String;

    .line 44
    .line 45
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->protocol:Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;

    .line 52
    .line 53
    iget-object v3, p1, Lcom/adguard/dnslibs/proxy/ListenerSettings;->protocol:Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;

    .line 54
    .line 55
    if-ne v2, v3, :cond_2

    .line 56
    .line 57
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->settingsOverrides:Lcom/adguard/dnslibs/proxy/ProxySettingsOverrides;

    .line 58
    .line 59
    iget-object p1, p1, Lcom/adguard/dnslibs/proxy/ListenerSettings;->settingsOverrides:Lcom/adguard/dnslibs/proxy/ProxySettingsOverrides;

    .line 60
    .line 61
    invoke-static {v2, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    move v0, v1

    .line 69
    :goto_0
    return v0

    .line 70
    :cond_3
    :goto_1
    return v1
.end method

.method public getAddress()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->address:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIdleTimeoutMs()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->idleTimeoutMs:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPort()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->port:I

    .line 2
    .line 3
    return v0
.end method

.method public getProtocol()Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->protocol:Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSettingsOverrides()Lcom/adguard/dnslibs/proxy/ProxySettingsOverrides;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->settingsOverrides:Lcom/adguard/dnslibs/proxy/ProxySettingsOverrides;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->address:Ljava/lang/String;

    .line 2
    .line 3
    iget v1, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->port:I

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->protocol:Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;

    .line 10
    .line 11
    iget-boolean v3, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->persistent:Z

    .line 12
    .line 13
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    iget-wide v4, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->idleTimeoutMs:J

    .line 18
    .line 19
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    iget-object v5, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->settingsOverrides:Lcom/adguard/dnslibs/proxy/ProxySettingsOverrides;

    .line 24
    .line 25
    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    return v0
.end method

.method public isPersistent()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->persistent:Z

    .line 2
    .line 3
    return v0
.end method

.method public setAddress(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->address:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setIdleTimeoutMs(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->idleTimeoutMs:J

    .line 2
    .line 3
    return-void
.end method

.method public setPersistent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->persistent:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPort(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->port:I

    .line 2
    .line 3
    return-void
.end method

.method public setProtocol(Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;)V
    .locals 1

    .line 1
    const-string v0, "protocol"

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->protocol:Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;

    .line 7
    .line 8
    return-void
.end method

.method public setSettingsOverrides(Lcom/adguard/dnslibs/proxy/ProxySettingsOverrides;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Lcom/adguard/dnslibs/proxy/ProxySettingsOverrides;

    .line 4
    .line 5
    invoke-direct {p1}, Lcom/adguard/dnslibs/proxy/ProxySettingsOverrides;-><init>()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/ListenerSettings;->settingsOverrides:Lcom/adguard/dnslibs/proxy/ProxySettingsOverrides;

    .line 9
    .line 10
    return-void
.end method
