.class public Lch/qos/logback/classic/BasicConfigurator;
.super Lch/qos/logback/core/spi/ContextAwareBase;

# interfaces
.implements Lch/qos/logback/classic/spi/Configurator;


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/spi/ContextAwareBase;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public configure(Lch/qos/logback/classic/LoggerContext;)V
    .locals 3

    .line 1
    const-string v0, "Setting up default configuration."

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addInfo(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lch/qos/logback/core/ConsoleAppender;

    .line 7
    .line 8
    invoke-direct {v0}, Lch/qos/logback/core/ConsoleAppender;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lch/qos/logback/core/spi/ContextAwareBase;->setContext(Lch/qos/logback/core/Context;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "console"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lch/qos/logback/core/UnsynchronizedAppenderBase;->setName(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Lch/qos/logback/core/encoder/LayoutWrappingEncoder;

    .line 20
    .line 21
    invoke-direct {v1}, Lch/qos/logback/core/encoder/LayoutWrappingEncoder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, p1}, Lch/qos/logback/core/spi/ContextAwareBase;->setContext(Lch/qos/logback/core/Context;)V

    .line 25
    .line 26
    .line 27
    new-instance v2, Lch/qos/logback/classic/layout/TTLLLayout;

    .line 28
    .line 29
    invoke-direct {v2}, Lch/qos/logback/classic/layout/TTLLLayout;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, p1}, Lch/qos/logback/core/LayoutBase;->setContext(Lch/qos/logback/core/Context;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Lch/qos/logback/classic/layout/TTLLLayout;->start()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Lch/qos/logback/core/encoder/LayoutWrappingEncoder;->setLayout(Lch/qos/logback/core/Layout;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Lch/qos/logback/core/OutputStreamAppender;->setEncoder(Lch/qos/logback/core/encoder/Encoder;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Lch/qos/logback/core/ConsoleAppender;->start()V

    .line 45
    .line 46
    .line 47
    const-string v1, "ROOT"

    .line 48
    .line 49
    invoke-virtual {p1, v1}, Lch/qos/logback/classic/LoggerContext;->getLogger(Ljava/lang/String;)Lch/qos/logback/classic/Logger;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1, v0}, Lch/qos/logback/classic/Logger;->addAppender(Lch/qos/logback/core/Appender;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method
