.class public Lch/qos/logback/classic/turbo/DynamicThresholdFilter;
.super Lch/qos/logback/classic/turbo/TurboFilter;


# instance fields
.field private defaultThreshold:Lch/qos/logback/classic/Level;

.field private key:Ljava/lang/String;

.field private onHigherOrEqual:Lch/qos/logback/core/spi/FilterReply;

.field private onLower:Lch/qos/logback/core/spi/FilterReply;

.field private valueLevelMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lch/qos/logback/classic/Level;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lch/qos/logback/classic/turbo/TurboFilter;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->valueLevelMap:Ljava/util/Map;

    .line 10
    .line 11
    sget-object v0, Lch/qos/logback/classic/Level;->ERROR:Lch/qos/logback/classic/Level;

    .line 12
    .line 13
    iput-object v0, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->defaultThreshold:Lch/qos/logback/classic/Level;

    .line 14
    .line 15
    sget-object v0, Lch/qos/logback/core/spi/FilterReply;->NEUTRAL:Lch/qos/logback/core/spi/FilterReply;

    .line 16
    .line 17
    iput-object v0, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->onHigherOrEqual:Lch/qos/logback/core/spi/FilterReply;

    .line 18
    .line 19
    sget-object v0, Lch/qos/logback/core/spi/FilterReply;->DENY:Lch/qos/logback/core/spi/FilterReply;

    .line 20
    .line 21
    iput-object v0, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->onLower:Lch/qos/logback/core/spi/FilterReply;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public addMDCValueLevelPair(Lch/qos/logback/classic/turbo/MDCValueLevelPair;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->valueLevelMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-virtual {p1}, Lch/qos/logback/classic/turbo/MDCValueLevelPair;->getValue()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Lch/qos/logback/classic/turbo/MDCValueLevelPair;->getValue()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string p1, " has been already set"

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p0, p1}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object v0, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->valueLevelMap:Ljava/util/Map;

    .line 39
    .line 40
    invoke-virtual {p1}, Lch/qos/logback/classic/turbo/MDCValueLevelPair;->getValue()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {p1}, Lch/qos/logback/classic/turbo/MDCValueLevelPair;->getLevel()Lch/qos/logback/classic/Level;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    :goto_0
    return-void
.end method

.method public decide(Lo9/f;Lch/qos/logback/classic/Logger;Lch/qos/logback/classic/Level;Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)Lch/qos/logback/core/spi/FilterReply;
    .locals 0

    .line 1
    iget-object p1, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->key:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p1}, Lo9/e;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0}, Lch/qos/logback/classic/turbo/TurboFilter;->isStarted()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    sget-object p1, Lch/qos/logback/core/spi/FilterReply;->NEUTRAL:Lch/qos/logback/core/spi/FilterReply;

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iget-object p2, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->valueLevelMap:Ljava/util/Map;

    .line 19
    .line 20
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lch/qos/logback/classic/Level;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    :goto_0
    if-nez p1, :cond_2

    .line 29
    .line 30
    iget-object p1, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->defaultThreshold:Lch/qos/logback/classic/Level;

    .line 31
    .line 32
    :cond_2
    invoke-virtual {p3, p1}, Lch/qos/logback/classic/Level;->isGreaterOrEqual(Lch/qos/logback/classic/Level;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_3

    .line 37
    .line 38
    iget-object p1, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->onHigherOrEqual:Lch/qos/logback/core/spi/FilterReply;

    .line 39
    .line 40
    return-object p1

    .line 41
    :cond_3
    iget-object p1, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->onLower:Lch/qos/logback/core/spi/FilterReply;

    .line 42
    .line 43
    return-object p1
.end method

.method public getDefaultThreshold()Lch/qos/logback/classic/Level;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->defaultThreshold:Lch/qos/logback/classic/Level;

    .line 2
    .line 3
    return-object v0
.end method

.method public getKey()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->key:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOnHigherOrEqual()Lch/qos/logback/core/spi/FilterReply;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->onHigherOrEqual:Lch/qos/logback/core/spi/FilterReply;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOnLower()Lch/qos/logback/core/spi/FilterReply;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->onLower:Lch/qos/logback/core/spi/FilterReply;

    .line 2
    .line 3
    return-object v0
.end method

.method public setDefaultThreshold(Lch/qos/logback/classic/Level;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->defaultThreshold:Lch/qos/logback/classic/Level;

    .line 2
    .line 3
    return-void
.end method

.method public setKey(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->key:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setOnHigherOrEqual(Lch/qos/logback/core/spi/FilterReply;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->onHigherOrEqual:Lch/qos/logback/core/spi/FilterReply;

    .line 2
    .line 3
    return-void
.end method

.method public setOnLower(Lch/qos/logback/core/spi/FilterReply;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->onLower:Lch/qos/logback/core/spi/FilterReply;

    .line 2
    .line 3
    return-void
.end method

.method public start()V
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/turbo/DynamicThresholdFilter;->key:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "No key name was specified"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-super {p0}, Lch/qos/logback/classic/turbo/TurboFilter;->start()V

    .line 11
    .line 12
    .line 13
    return-void
.end method
