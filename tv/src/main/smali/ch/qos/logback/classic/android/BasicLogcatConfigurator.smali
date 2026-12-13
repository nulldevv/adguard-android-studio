.class public Lch/qos/logback/classic/android/BasicLogcatConfigurator;
.super Ljava/lang/Object;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static configure(Lch/qos/logback/classic/LoggerContext;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lch/qos/logback/core/ContextBase;->getStatusManager()Lch/qos/logback/core/status/StatusManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, Lch/qos/logback/core/status/InfoStatus;

    .line 8
    .line 9
    const-string v2, "Setting up default configuration."

    .line 10
    .line 11
    invoke-direct {v1, v2, p0}, Lch/qos/logback/core/status/InfoStatus;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lch/qos/logback/core/status/StatusManager;->add(Lch/qos/logback/core/status/Status;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    new-instance v0, Lch/qos/logback/classic/android/LogcatAppender;

    .line 18
    .line 19
    invoke-direct {v0}, Lch/qos/logback/classic/android/LogcatAppender;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p0}, Lch/qos/logback/core/spi/ContextAwareBase;->setContext(Lch/qos/logback/core/Context;)V

    .line 23
    .line 24
    .line 25
    const-string v1, "logcat"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lch/qos/logback/core/UnsynchronizedAppenderBase;->setName(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v1, Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    .line 31
    .line 32
    invoke-direct {v1}, Lch/qos/logback/classic/encoder/PatternLayoutEncoder;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, p0}, Lch/qos/logback/core/spi/ContextAwareBase;->setContext(Lch/qos/logback/core/Context;)V

    .line 36
    .line 37
    .line 38
    const-string v2, "%msg"

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Lch/qos/logback/core/pattern/PatternLayoutEncoderBase;->setPattern(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Lch/qos/logback/classic/encoder/PatternLayoutEncoder;->start()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lch/qos/logback/classic/android/LogcatAppender;->setEncoder(Lch/qos/logback/classic/encoder/PatternLayoutEncoder;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Lch/qos/logback/classic/android/LogcatAppender;->start()V

    .line 50
    .line 51
    .line 52
    const-string v1, "ROOT"

    .line 53
    .line 54
    invoke-virtual {p0, v1}, Lch/qos/logback/classic/LoggerContext;->getLogger(Ljava/lang/String;)Lch/qos/logback/classic/Logger;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {p0, v0}, Lch/qos/logback/classic/Logger;->addAppender(Lch/qos/logback/core/Appender;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public static configureDefaultContext()V
    .locals 1

    .line 1
    invoke-static {}, Lr8/d;->h()Lr8/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lch/qos/logback/classic/LoggerContext;

    .line 6
    .line 7
    invoke-static {v0}, Lch/qos/logback/classic/android/BasicLogcatConfigurator;->configure(Lch/qos/logback/classic/LoggerContext;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
