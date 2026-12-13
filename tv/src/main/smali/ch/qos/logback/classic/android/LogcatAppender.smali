.class public Lch/qos/logback/classic/android/LogcatAppender;
.super Lch/qos/logback/core/UnsynchronizedAppenderBase;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lch/qos/logback/core/UnsynchronizedAppenderBase<",
        "Lch/qos/logback/classic/spi/ILoggingEvent;",
        ">;"
    }
.end annotation


# static fields
.field private static final MAX_TAG_LENGTH:I = 0x17


# instance fields
.field private checkLoggable:Z

.field private encoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

.field private tagEncoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/UnsynchronizedAppenderBase;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lch/qos/logback/classic/android/LogcatAppender;->encoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    .line 6
    .line 7
    iput-object v0, p0, Lch/qos/logback/classic/android/LogcatAppender;->tagEncoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lch/qos/logback/classic/android/LogcatAppender;->checkLoggable:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public append(Lch/qos/logback/classic/spi/ILoggingEvent;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lch/qos/logback/core/UnsynchronizedAppenderBase;->isStarted()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Lch/qos/logback/classic/android/LogcatAppender;->getTag(Lch/qos/logback/classic/spi/ILoggingEvent;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1}, Lch/qos/logback/classic/spi/ILoggingEvent;->getLevel()Lch/qos/logback/classic/Level;

    move-result-object v1

    iget v1, v1, Lch/qos/logback/classic/Level;->levelInt:I

    const/high16 v2, -0x80000000

    if-eq v1, v2, :cond_9

    const/16 v2, 0x1388

    if-eq v1, v2, :cond_9

    const/16 v2, 0x2710

    if-eq v1, v2, :cond_7

    const/16 v2, 0x4e20

    if-eq v1, v2, :cond_5

    const/16 v2, 0x7530

    if-eq v1, v2, :cond_3

    const v2, 0x9c40

    if-eq v1, v2, :cond_1

    goto/16 :goto_0

    :cond_1
    iget-boolean v1, p0, Lch/qos/logback/classic/android/LogcatAppender;->checkLoggable:Z

    if-eqz v1, :cond_2

    const/4 v1, 0x6

    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_b

    :cond_2
    iget-object v1, p0, Lch/qos/logback/classic/android/LogcatAppender;->encoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    invoke-virtual {v1}, Lch/qos/logback/core/encoder/LayoutWrappingEncoder;->getLayout()Lch/qos/logback/core/Layout;

    move-result-object v1

    invoke-interface {v1, p1}, Lch/qos/logback/core/Layout;->doLayout(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lio/sentry/android/core/w0;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_3
    iget-boolean v1, p0, Lch/qos/logback/classic/android/LogcatAppender;->checkLoggable:Z

    if-eqz v1, :cond_4

    const/4 v1, 0x5

    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_b

    :cond_4
    iget-object v1, p0, Lch/qos/logback/classic/android/LogcatAppender;->encoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    invoke-virtual {v1}, Lch/qos/logback/core/encoder/LayoutWrappingEncoder;->getLayout()Lch/qos/logback/core/Layout;

    move-result-object v1

    invoke-interface {v1, p1}, Lch/qos/logback/core/Layout;->doLayout(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lio/sentry/android/core/w0;->f(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_5
    iget-boolean v1, p0, Lch/qos/logback/classic/android/LogcatAppender;->checkLoggable:Z

    if-eqz v1, :cond_6

    const/4 v1, 0x4

    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_b

    :cond_6
    iget-object v1, p0, Lch/qos/logback/classic/android/LogcatAppender;->encoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    invoke-virtual {v1}, Lch/qos/logback/core/encoder/LayoutWrappingEncoder;->getLayout()Lch/qos/logback/core/Layout;

    move-result-object v1

    invoke-interface {v1, p1}, Lch/qos/logback/core/Layout;->doLayout(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_7
    iget-boolean v1, p0, Lch/qos/logback/classic/android/LogcatAppender;->checkLoggable:Z

    if-eqz v1, :cond_8

    const/4 v1, 0x3

    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_b

    :cond_8
    iget-object v1, p0, Lch/qos/logback/classic/android/LogcatAppender;->encoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    invoke-virtual {v1}, Lch/qos/logback/core/encoder/LayoutWrappingEncoder;->getLayout()Lch/qos/logback/core/Layout;

    move-result-object v1

    invoke-interface {v1, p1}, Lch/qos/logback/core/Layout;->doLayout(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_9
    iget-boolean v1, p0, Lch/qos/logback/classic/android/LogcatAppender;->checkLoggable:Z

    if-eqz v1, :cond_a

    const/4 v1, 0x2

    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_b

    :cond_a
    iget-object v1, p0, Lch/qos/logback/classic/android/LogcatAppender;->encoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    invoke-virtual {v1}, Lch/qos/logback/core/encoder/LayoutWrappingEncoder;->getLayout()Lch/qos/logback/core/Layout;

    move-result-object v1

    invoke-interface {v1, p1}, Lch/qos/logback/core/Layout;->doLayout(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_b
    :goto_0
    return-void
.end method

.method public bridge synthetic append(Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p1, Lch/qos/logback/classic/spi/ILoggingEvent;

    invoke-virtual {p0, p1}, Lch/qos/logback/classic/android/LogcatAppender;->append(Lch/qos/logback/classic/spi/ILoggingEvent;)V

    return-void
.end method

.method public getCheckLoggable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lch/qos/logback/classic/android/LogcatAppender;->checkLoggable:Z

    .line 2
    .line 3
    return v0
.end method

.method public getEncoder()Lch/qos/logback/classic/encoder/PatternLayoutEncoder;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/android/LogcatAppender;->encoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTag(Lch/qos/logback/classic/spi/ILoggingEvent;)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/android/LogcatAppender;->tagEncoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lch/qos/logback/core/encoder/LayoutWrappingEncoder;->getLayout()Lch/qos/logback/core/Layout;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Lch/qos/logback/core/Layout;->doLayout(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p1}, Lch/qos/logback/classic/spi/ILoggingEvent;->getLoggerName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :goto_0
    iget-boolean v0, p0, Lch/qos/logback/classic/android/LogcatAppender;->checkLoggable:Z

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/16 v1, 0x17

    .line 27
    .line 28
    if-le v0, v1, :cond_1

    .line 29
    .line 30
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    const/16 v2, 0x16

    .line 37
    .line 38
    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string p1, "*"

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    :cond_1
    return-object p1
.end method

.method public getTagEncoder()Lch/qos/logback/classic/encoder/PatternLayoutEncoder;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/android/LogcatAppender;->tagEncoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    .line 2
    .line 3
    return-object v0
.end method

.method public setCheckLoggable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lch/qos/logback/classic/android/LogcatAppender;->checkLoggable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setEncoder(Lch/qos/logback/classic/encoder/PatternLayoutEncoder;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/android/LogcatAppender;->encoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    .line 2
    .line 3
    return-void
.end method

.method public setTagEncoder(Lch/qos/logback/classic/encoder/PatternLayoutEncoder;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/android/LogcatAppender;->tagEncoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    .line 2
    .line 3
    return-void
.end method

.method public start()V
    .locals 5

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/android/LogcatAppender;->encoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    .line 2
    .line 3
    const-string v1, "]."

    .line 4
    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    invoke-virtual {v0}, Lch/qos/logback/core/encoder/LayoutWrappingEncoder;->getLayout()Lch/qos/logback/core/Layout;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v0, p0, Lch/qos/logback/classic/android/LogcatAppender;->tagEncoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    .line 15
    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    invoke-virtual {v0}, Lch/qos/logback/core/encoder/LayoutWrappingEncoder;->getLayout()Lch/qos/logback/core/Layout;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    new-instance v0, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v2, "No tag layout set for the appender named ["

    .line 30
    .line 31
    :goto_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    iget-object v2, p0, Lch/qos/logback/core/UnsynchronizedAppenderBase;->name:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    instance-of v1, v0, Lch/qos/logback/classic/PatternLayout;

    .line 51
    .line 52
    if-eqz v1, :cond_3

    .line 53
    .line 54
    iget-object v1, p0, Lch/qos/logback/classic/android/LogcatAppender;->tagEncoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    .line 55
    .line 56
    invoke-virtual {v1}, Lch/qos/logback/core/pattern/PatternLayoutEncoderBase;->getPattern()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    const-string v2, "%nopex"

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-nez v3, :cond_2

    .line 67
    .line 68
    iget-object v3, p0, Lch/qos/logback/classic/android/LogcatAppender;->tagEncoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    .line 69
    .line 70
    invoke-virtual {v3}, Lch/qos/logback/core/encoder/LayoutWrappingEncoder;->stop()V

    .line 71
    .line 72
    .line 73
    iget-object v3, p0, Lch/qos/logback/classic/android/LogcatAppender;->tagEncoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    .line 74
    .line 75
    new-instance v4, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v3, v1}, Lch/qos/logback/core/pattern/PatternLayoutEncoderBase;->setPattern(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iget-object v1, p0, Lch/qos/logback/classic/android/LogcatAppender;->tagEncoder:Lch/qos/logback/classic/encoder/PatternLayoutEncoder;

    .line 94
    .line 95
    invoke-virtual {v1}, Lch/qos/logback/classic/encoder/PatternLayoutEncoder;->start()V

    .line 96
    .line 97
    .line 98
    :cond_2
    check-cast v0, Lch/qos/logback/classic/PatternLayout;

    .line 99
    .line 100
    const/4 v1, 0x0

    .line 101
    invoke-virtual {v0, v1}, Lch/qos/logback/core/pattern/PatternLayoutBase;->setPostCompileProcessor(Lch/qos/logback/core/pattern/PostCompileProcessor;)V

    .line 102
    .line 103
    .line 104
    :cond_3
    invoke-super {p0}, Lch/qos/logback/core/UnsynchronizedAppenderBase;->start()V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_4
    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string v2, "No layout set for the appender named ["

    .line 114
    .line 115
    goto :goto_0
.end method
