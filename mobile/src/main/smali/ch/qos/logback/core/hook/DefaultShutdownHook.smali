.class public Lch/qos/logback/core/hook/DefaultShutdownHook;
.super Lch/qos/logback/core/hook/ShutdownHookBase;


# static fields
.field public static final DEFAULT_DELAY:Lch/qos/logback/core/util/Duration;


# instance fields
.field private delay:Lch/qos/logback/core/util/Duration;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-static {v0, v1}, Lch/qos/logback/core/util/Duration;->buildByMilliseconds(D)Lch/qos/logback/core/util/Duration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lch/qos/logback/core/hook/DefaultShutdownHook;->DEFAULT_DELAY:Lch/qos/logback/core/util/Duration;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/hook/ShutdownHookBase;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lch/qos/logback/core/hook/DefaultShutdownHook;->DEFAULT_DELAY:Lch/qos/logback/core/util/Duration;

    .line 5
    .line 6
    iput-object v0, p0, Lch/qos/logback/core/hook/DefaultShutdownHook;->delay:Lch/qos/logback/core/util/Duration;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getDelay()Lch/qos/logback/core/util/Duration;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/hook/DefaultShutdownHook;->delay:Lch/qos/logback/core/util/Duration;

    .line 2
    .line 3
    return-object v0
.end method

.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/hook/DefaultShutdownHook;->delay:Lch/qos/logback/core/util/Duration;

    .line 2
    .line 3
    invoke-virtual {v0}, Lch/qos/logback/core/util/Duration;->getMilliseconds()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long v0, v0, v2

    .line 10
    .line 11
    if-lez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v1, "Sleeping for "

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lch/qos/logback/core/hook/DefaultShutdownHook;->delay:Lch/qos/logback/core/util/Duration;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addInfo(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :try_start_0
    iget-object v0, p0, Lch/qos/logback/core/hook/DefaultShutdownHook;->delay:Lch/qos/logback/core/util/Duration;

    .line 36
    .line 37
    invoke-virtual {v0}, Lch/qos/logback/core/util/Duration;->getMilliseconds()J

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    :catch_0
    :cond_0
    invoke-super {p0}, Lch/qos/logback/core/hook/ShutdownHookBase;->stop()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public setDelay(Lch/qos/logback/core/util/Duration;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/core/hook/DefaultShutdownHook;->delay:Lch/qos/logback/core/util/Duration;

    .line 2
    .line 3
    return-void
.end method
