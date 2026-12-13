.class public Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;
.super Lch/qos/logback/classic/turbo/TurboFilter;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter$ReconfiguringThread;
    }
.end annotation


# static fields
.field public static final DEFAULT_REFRESH_PERIOD:J = 0xea60L

.field private static final MASK_DECREASE_THRESHOLD:J = 0x320L

.field private static final MASK_INCREASE_THRESHOLD:J = 0x64L

.field private static final MAX_MASK:I = 0xffff


# instance fields
.field configurationWatchList:Lch/qos/logback/core/joran/spi/ConfigurationWatchList;

.field private invocationCounter:J

.field private volatile lastMaskCheck:J

.field mainConfigurationURL:Ljava/net/URL;

.field private volatile mask:J

.field protected volatile nextCheck:J

.field refreshPeriod:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lch/qos/logback/classic/turbo/TurboFilter;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/32 v0, 0xea60

    .line 5
    .line 6
    .line 7
    iput-wide v0, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->refreshPeriod:J

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    iput-wide v0, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->invocationCounter:J

    .line 12
    .line 13
    const-wide/16 v0, 0xf

    .line 14
    .line 15
    iput-wide v0, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->mask:J

    .line 16
    .line 17
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    iput-wide v0, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->lastMaskCheck:J

    .line 22
    .line 23
    return-void
.end method

.method public static synthetic access$000(Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;)Lch/qos/logback/core/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lch/qos/logback/core/spi/ContextAwareBase;->context:Lch/qos/logback/core/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;)Lch/qos/logback/core/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lch/qos/logback/core/spi/ContextAwareBase;->context:Lch/qos/logback/core/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method private updateMaskIfNecessary(J)V
    .locals 4

    .line 1
    iget-wide v0, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->lastMaskCheck:J

    .line 2
    .line 3
    sub-long v0, p1, v0

    .line 4
    .line 5
    iput-wide p1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->lastMaskCheck:J

    .line 6
    .line 7
    const-wide/16 p1, 0x64

    .line 8
    .line 9
    cmp-long p1, v0, p1

    .line 10
    .line 11
    if-gez p1, :cond_0

    .line 12
    .line 13
    iget-wide p1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->mask:J

    .line 14
    .line 15
    const-wide/32 v2, 0xffff

    .line 16
    .line 17
    .line 18
    cmp-long p1, p1, v2

    .line 19
    .line 20
    if-gez p1, :cond_0

    .line 21
    .line 22
    iget-wide p1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->mask:J

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    shl-long/2addr p1, v0

    .line 26
    const-wide/16 v0, 0x1

    .line 27
    .line 28
    or-long/2addr p1, v0

    .line 29
    :goto_0
    iput-wide p1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->mask:J

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    const-wide/16 p1, 0x320

    .line 33
    .line 34
    cmp-long p1, v0, p1

    .line 35
    .line 36
    if-lez p1, :cond_1

    .line 37
    .line 38
    iget-wide p1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->mask:J

    .line 39
    .line 40
    const/4 v0, 0x2

    .line 41
    ushr-long/2addr p1, v0

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    :goto_1
    return-void
.end method


# virtual methods
.method public changeDetected(J)Z
    .locals 2

    .line 1
    iget-wide v0, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->nextCheck:J

    .line 2
    .line 3
    cmp-long v0, p1, v0

    .line 4
    .line 5
    if-ltz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->updateNextCheck(J)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->configurationWatchList:Lch/qos/logback/core/joran/spi/ConfigurationWatchList;

    .line 11
    .line 12
    invoke-virtual {p1}, Lch/qos/logback/core/joran/spi/ConfigurationWatchList;->changeDetected()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return p1
.end method

.method public decide(Lr8/f;Lch/qos/logback/classic/Logger;Lch/qos/logback/classic/Level;Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)Lch/qos/logback/core/spi/FilterReply;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lch/qos/logback/classic/turbo/TurboFilter;->isStarted()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    sget-object p1, Lch/qos/logback/core/spi/FilterReply;->NEUTRAL:Lch/qos/logback/core/spi/FilterReply;

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-wide p1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->invocationCounter:J

    .line 11
    .line 12
    const-wide/16 p3, 0x1

    .line 13
    .line 14
    add-long/2addr p3, p1

    .line 15
    iput-wide p3, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->invocationCounter:J

    .line 16
    .line 17
    iget-wide p3, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->mask:J

    .line 18
    .line 19
    and-long/2addr p1, p3

    .line 20
    iget-wide p3, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->mask:J

    .line 21
    .line 22
    cmp-long p1, p1, p3

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    sget-object p1, Lch/qos/logback/core/spi/FilterReply;->NEUTRAL:Lch/qos/logback/core/spi/FilterReply;

    .line 27
    .line 28
    return-object p1

    .line 29
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 30
    .line 31
    .line 32
    move-result-wide p1

    .line 33
    iget-object p3, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->configurationWatchList:Lch/qos/logback/core/joran/spi/ConfigurationWatchList;

    .line 34
    .line 35
    monitor-enter p3

    .line 36
    :try_start_0
    invoke-direct {p0, p1, p2}, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->updateMaskIfNecessary(J)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1, p2}, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->changeDetected(J)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0}, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->disableSubsequentReconfiguration()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->detachReconfigurationToNewThread()V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    :goto_0
    monitor-exit p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    sget-object p1, Lch/qos/logback/core/spi/FilterReply;->NEUTRAL:Lch/qos/logback/core/spi/FilterReply;

    .line 56
    .line 57
    return-object p1

    .line 58
    :goto_1
    :try_start_1
    monitor-exit p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 59
    throw p1
.end method

.method public detachReconfigurationToNewThread()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Detected change in ["

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->configurationWatchList:Lch/qos/logback/core/joran/spi/ConfigurationWatchList;

    .line 12
    .line 13
    invoke-virtual {v1}, Lch/qos/logback/core/joran/spi/ConfigurationWatchList;->getCopyOfFileWatchList()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, "]"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addInfo(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lch/qos/logback/core/spi/ContextAwareBase;->context:Lch/qos/logback/core/Context;

    .line 33
    .line 34
    invoke-interface {v0}, Lch/qos/logback/core/Context;->getScheduledExecutorService()Ljava/util/concurrent/ScheduledExecutorService;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter$ReconfiguringThread;

    .line 39
    .line 40
    invoke-direct {v1, p0}, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter$ReconfiguringThread;-><init>(Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public disableSubsequentReconfiguration()V
    .locals 2

    .line 1
    const-wide v0, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    iput-wide v0, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->nextCheck:J

    .line 7
    .line 8
    return-void
.end method

.method public getRefreshPeriod()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->refreshPeriod:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public setRefreshPeriod(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->refreshPeriod:J

    .line 2
    .line 3
    return-void
.end method

.method public start()V
    .locals 5

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/spi/ContextAwareBase;->context:Lch/qos/logback/core/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lch/qos/logback/core/joran/util/ConfigurationWatchListUtil;->getConfigurationWatchList(Lch/qos/logback/core/Context;)Lch/qos/logback/core/joran/spi/ConfigurationWatchList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->configurationWatchList:Lch/qos/logback/core/joran/spi/ConfigurationWatchList;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Lch/qos/logback/core/joran/spi/ConfigurationWatchList;->getMainURL()Ljava/net/URL;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->mainConfigurationURL:Ljava/net/URL;

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    const-string v0, "Due to missing top level configuration file, automatic reconfiguration is impossible."

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addWarn(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object v0, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->configurationWatchList:Lch/qos/logback/core/joran/spi/ConfigurationWatchList;

    .line 26
    .line 27
    invoke-virtual {v0}, Lch/qos/logback/core/joran/spi/ConfigurationWatchList;->getCopyOfFileWatchList()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-wide v1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->refreshPeriod:J

    .line 32
    .line 33
    const-wide/16 v3, 0x3e8

    .line 34
    .line 35
    div-long/2addr v1, v3

    .line 36
    new-instance v3, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v4, "Will scan for changes in ["

    .line 42
    .line 43
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v0, "] every "

    .line 50
    .line 51
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v0, " seconds. "

    .line 58
    .line 59
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addInfo(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->configurationWatchList:Lch/qos/logback/core/joran/spi/ConfigurationWatchList;

    .line 70
    .line 71
    monitor-enter v0

    .line 72
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 73
    .line 74
    .line 75
    move-result-wide v1

    .line 76
    invoke-virtual {p0, v1, v2}, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->updateNextCheck(J)V

    .line 77
    .line 78
    .line 79
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    invoke-super {p0}, Lch/qos/logback/classic/turbo/TurboFilter;->start()V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :catchall_0
    move-exception v1

    .line 85
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 86
    throw v1

    .line 87
    :cond_1
    const-string v0, "Empty ConfigurationWatchList in context"

    .line 88
    .line 89
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addWarn(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    :goto_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "ReconfigureOnChangeFilter{invocationCounter="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-wide v1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->invocationCounter:J

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x7d

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method public updateNextCheck(J)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->refreshPeriod:J

    .line 2
    .line 3
    add-long/2addr p1, v0

    .line 4
    iput-wide p1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->nextCheck:J

    .line 5
    .line 6
    return-void
.end method
