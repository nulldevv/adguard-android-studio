.class public Lcom/adguard/dnslibs/proxy/Dns64Settings;
.super Ljava/lang/Object;
.source "Dns64Settings.java"


# instance fields
.field private maxTries:J

.field private upstreams:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/UpstreamSettings;",
            ">;"
        }
    .end annotation
.end field

.field private waitTimeMs:J


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/Dns64Settings;->upstreams:Ljava/util/List;

    .line 10
    .line 11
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
    check-cast p1, Lcom/adguard/dnslibs/proxy/Dns64Settings;

    .line 20
    .line 21
    iget-wide v2, p0, Lcom/adguard/dnslibs/proxy/Dns64Settings;->maxTries:J

    .line 22
    .line 23
    iget-wide v4, p1, Lcom/adguard/dnslibs/proxy/Dns64Settings;->maxTries:J

    .line 24
    .line 25
    cmp-long v2, v2, v4

    .line 26
    .line 27
    if-nez v2, :cond_2

    .line 28
    .line 29
    iget-wide v2, p0, Lcom/adguard/dnslibs/proxy/Dns64Settings;->waitTimeMs:J

    .line 30
    .line 31
    iget-wide v4, p1, Lcom/adguard/dnslibs/proxy/Dns64Settings;->waitTimeMs:J

    .line 32
    .line 33
    cmp-long v2, v2, v4

    .line 34
    .line 35
    if-nez v2, :cond_2

    .line 36
    .line 37
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/Dns64Settings;->upstreams:Ljava/util/List;

    .line 38
    .line 39
    iget-object p1, p1, Lcom/adguard/dnslibs/proxy/Dns64Settings;->upstreams:Ljava/util/List;

    .line 40
    .line 41
    invoke-static {v2, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    move v0, v1

    .line 49
    :goto_0
    return v0

    .line 50
    :cond_3
    :goto_1
    return v1
.end method

.method public getMaxTries()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/dnslibs/proxy/Dns64Settings;->maxTries:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getUpstreams()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/UpstreamSettings;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/Dns64Settings;->upstreams:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWaitTimeMs()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/dnslibs/proxy/Dns64Settings;->waitTimeMs:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/Dns64Settings;->upstreams:Ljava/util/List;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/adguard/dnslibs/proxy/Dns64Settings;->maxTries:J

    .line 4
    .line 5
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-wide v2, p0, Lcom/adguard/dnslibs/proxy/Dns64Settings;->waitTimeMs:J

    .line 10
    .line 11
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    filled-new-array {v0, v1, v2}, [Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    return v0
.end method

.method public setMaxTries(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/adguard/dnslibs/proxy/Dns64Settings;->maxTries:J

    .line 2
    .line 3
    return-void
.end method

.method public setUpstreams(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/UpstreamSettings;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/Dns64Settings;->upstreams:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public setWaitTimeMs(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/adguard/dnslibs/proxy/Dns64Settings;->waitTimeMs:J

    .line 2
    .line 3
    return-void
.end method
