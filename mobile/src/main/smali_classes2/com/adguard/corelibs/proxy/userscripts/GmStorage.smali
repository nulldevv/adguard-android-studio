.class public Lcom/adguard/corelibs/proxy/userscripts/GmStorage;
.super Ljava/lang/Object;
.source "GmStorage.java"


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

.method public static native deleteValue(Ljava/lang/String;Ljava/lang/String;)Z
.end method

.method public static native deleteValues(Ljava/lang/String;)Z
.end method

.method public static getUserscripts()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/adguard/corelibs/proxy/userscripts/GmStorage;->getUserscripts0()[Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    :goto_0
    return-object v1
.end method

.method private static native getUserscripts0()[Ljava/lang/String;
.end method

.method public static native getValue(Ljava/lang/String;Ljava/lang/String;)[B
.end method

.method public static getValues(Ljava/lang/String;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[B>;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/adguard/corelibs/proxy/userscripts/GmStorage;->getValues0(Ljava/lang/String;)[Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    aget-object v1, p0, v0

    .line 11
    .line 12
    check-cast v1, [Ljava/lang/String;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    aget-object p0, p0, v2

    .line 16
    .line 17
    check-cast p0, [[B

    .line 18
    .line 19
    new-instance v2, Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 22
    .line 23
    .line 24
    :goto_0
    array-length v3, v1

    .line 25
    if-ge v0, v3, :cond_1

    .line 26
    .line 27
    aget-object v3, v1, v0

    .line 28
    .line 29
    aget-object v4, p0, v0

    .line 30
    .line 31
    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    add-int/lit8 v0, v0, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    return-object v2
.end method

.method private static native getValues0(Ljava/lang/String;)[Ljava/lang/Object;
.end method

.method public static native setValue(Ljava/lang/String;Ljava/lang/String;[B)Z
.end method
