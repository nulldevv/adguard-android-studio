.class public Lch/qos/logback/classic/encoder/PatternLayoutEncoder;
.super Lch/qos/logback/core/pattern/PatternLayoutEncoderBase;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lch/qos/logback/core/pattern/PatternLayoutEncoderBase<",
        "Lch/qos/logback/classic/spi/ILoggingEvent;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/pattern/PatternLayoutEncoderBase;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public start()V
    .locals 2

    .line 1
    new-instance v0, Lch/qos/logback/classic/PatternLayout;

    .line 2
    .line 3
    invoke-direct {v0}, Lch/qos/logback/classic/PatternLayout;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lch/qos/logback/core/spi/ContextAwareBase;->context:Lch/qos/logback/core/Context;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lch/qos/logback/core/LayoutBase;->setContext(Lch/qos/logback/core/Context;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lch/qos/logback/core/pattern/PatternLayoutEncoderBase;->getPattern()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Lch/qos/logback/core/pattern/PatternLayoutBase;->setPattern(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-boolean v1, p0, Lch/qos/logback/core/pattern/PatternLayoutEncoderBase;->outputPatternAsHeader:Z

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lch/qos/logback/core/pattern/PatternLayoutBase;->setOutputPatternAsHeader(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Lch/qos/logback/core/pattern/PatternLayoutBase;->start()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lch/qos/logback/core/encoder/LayoutWrappingEncoder;->layout:Lch/qos/logback/core/Layout;

    .line 27
    .line 28
    invoke-super {p0}, Lch/qos/logback/core/encoder/LayoutWrappingEncoder;->start()V

    .line 29
    .line 30
    .line 31
    return-void
.end method
