.class public Lcom/adguard/dnslibs/proxy/FilterParams;
.super Ljava/lang/Object;
.source "FilterParams.java"


# instance fields
.field private data:Ljava/lang/String;

.field private id:I

.field private inMemory:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lcom/adguard/dnslibs/proxy/FilterParams;->id:I

    .line 4
    iput-object p2, p0, Lcom/adguard/dnslibs/proxy/FilterParams;->data:Ljava/lang/String;

    .line 5
    iput-boolean p3, p0, Lcom/adguard/dnslibs/proxy/FilterParams;->inMemory:Z

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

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
    check-cast p1, Lcom/adguard/dnslibs/proxy/FilterParams;

    .line 20
    .line 21
    iget v2, p0, Lcom/adguard/dnslibs/proxy/FilterParams;->id:I

    .line 22
    .line 23
    iget v3, p1, Lcom/adguard/dnslibs/proxy/FilterParams;->id:I

    .line 24
    .line 25
    if-ne v2, v3, :cond_2

    .line 26
    .line 27
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/FilterParams;->inMemory:Z

    .line 28
    .line 29
    iget-boolean v3, p1, Lcom/adguard/dnslibs/proxy/FilterParams;->inMemory:Z

    .line 30
    .line 31
    if-ne v2, v3, :cond_2

    .line 32
    .line 33
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/FilterParams;->data:Ljava/lang/String;

    .line 34
    .line 35
    iget-object p1, p1, Lcom/adguard/dnslibs/proxy/FilterParams;->data:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {v2, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    move v0, v1

    .line 45
    :goto_0
    return v0

    .line 46
    :cond_3
    :goto_1
    return v1
.end method

.method public getData()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/FilterParams;->data:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/dnslibs/proxy/FilterParams;->id:I

    .line 2
    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/adguard/dnslibs/proxy/FilterParams;->id:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/adguard/dnslibs/proxy/FilterParams;->data:Ljava/lang/String;

    .line 8
    .line 9
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/FilterParams;->inMemory:Z

    .line 10
    .line 11
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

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

.method public isInMemory()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/FilterParams;->inMemory:Z

    .line 2
    .line 3
    return v0
.end method

.method public setData(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/FilterParams;->data:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/dnslibs/proxy/FilterParams;->id:I

    .line 2
    .line 3
    return-void
.end method

.method public setInMemory(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/FilterParams;->inMemory:Z

    .line 2
    .line 3
    return-void
.end method
