.class public Lch/qos/logback/classic/spi/LoggingEvent;
.super Ljava/lang/Object;

# interfaces
.implements Lch/qos/logback/classic/spi/ILoggingEvent;


# instance fields
.field private transient argumentArray:[Ljava/lang/Object;

.field private callerDataArray:[Ljava/lang/StackTraceElement;

.field transient formattedMessage:Ljava/lang/String;

.field transient fqnOfLoggerClass:Ljava/lang/String;

.field private transient level:Lch/qos/logback/classic/Level;

.field private loggerContext:Lch/qos/logback/classic/LoggerContext;

.field private loggerContextVO:Lch/qos/logback/classic/spi/LoggerContextVO;

.field private loggerName:Ljava/lang/String;

.field private marker:Lr8/f;

.field private mdcPropertyMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private message:Ljava/lang/String;

.field private threadName:Ljava/lang/String;

.field private throwableProxy:Lch/qos/logback/classic/spi/ThrowableProxy;

.field private timeStamp:J


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lch/qos/logback/classic/Logger;Lch/qos/logback/classic/Level;Ljava/lang/String;Ljava/lang/Throwable;[Ljava/lang/Object;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->fqnOfLoggerClass:Ljava/lang/String;

    invoke-virtual {p2}, Lch/qos/logback/classic/Logger;->getName()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->loggerName:Ljava/lang/String;

    invoke-virtual {p2}, Lch/qos/logback/classic/Logger;->getLoggerContext()Lch/qos/logback/classic/LoggerContext;

    move-result-object p1

    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->loggerContext:Lch/qos/logback/classic/LoggerContext;

    invoke-virtual {p1}, Lch/qos/logback/classic/LoggerContext;->getLoggerContextRemoteView()Lch/qos/logback/classic/spi/LoggerContextVO;

    move-result-object p1

    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->loggerContextVO:Lch/qos/logback/classic/spi/LoggerContextVO;

    iput-object p3, p0, Lch/qos/logback/classic/spi/LoggingEvent;->level:Lch/qos/logback/classic/Level;

    iput-object p4, p0, Lch/qos/logback/classic/spi/LoggingEvent;->message:Ljava/lang/String;

    iput-object p6, p0, Lch/qos/logback/classic/spi/LoggingEvent;->argumentArray:[Ljava/lang/Object;

    if-nez p5, :cond_0

    invoke-direct {p0, p6}, Lch/qos/logback/classic/spi/LoggingEvent;->extractThrowableAnRearrangeArguments([Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p5

    :cond_0
    if-eqz p5, :cond_1

    new-instance p1, Lch/qos/logback/classic/spi/ThrowableProxy;

    invoke-direct {p1, p5}, Lch/qos/logback/classic/spi/ThrowableProxy;-><init>(Ljava/lang/Throwable;)V

    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->throwableProxy:Lch/qos/logback/classic/spi/ThrowableProxy;

    invoke-virtual {p2}, Lch/qos/logback/classic/Logger;->getLoggerContext()Lch/qos/logback/classic/LoggerContext;

    move-result-object p1

    invoke-virtual {p1}, Lch/qos/logback/classic/LoggerContext;->isPackagingDataEnabled()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->throwableProxy:Lch/qos/logback/classic/spi/ThrowableProxy;

    invoke-virtual {p1}, Lch/qos/logback/classic/spi/ThrowableProxy;->calculatePackagingData()V

    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    iput-wide p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->timeStamp:J

    return-void
.end method

.method private extractThrowableAnRearrangeArguments([Ljava/lang/Object;)Ljava/lang/Throwable;
    .locals 2

    .line 1
    invoke-static {p1}, Lch/qos/logback/classic/spi/EventArgUtil;->extractThrowable([Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lch/qos/logback/classic/spi/EventArgUtil;->successfulExtraction(Ljava/lang/Throwable;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-static {p1}, Lch/qos/logback/classic/spi/EventArgUtil;->trimmedCopy([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->argumentArray:[Ljava/lang/Object;

    .line 16
    .line 17
    :cond_0
    return-object v0
.end method

.method private writeObject(Ljava/io/ObjectOutputStream;)V
    .locals 2

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, " does not support serialization. Use LoggerEventVO instance instead. See also LoggerEventVO.build method."

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1
.end method


# virtual methods
.method public getArgumentArray()[Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->argumentArray:[Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCallerData()[Ljava/lang/StackTraceElement;
    .locals 4

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->callerDataArray:[Ljava/lang/StackTraceElement;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/Throwable;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Throwable;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->fqnOfLoggerClass:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v2, p0, Lch/qos/logback/classic/spi/LoggingEvent;->loggerContext:Lch/qos/logback/classic/LoggerContext;

    .line 13
    .line 14
    invoke-virtual {v2}, Lch/qos/logback/classic/LoggerContext;->getMaxCallerDataDepth()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iget-object v3, p0, Lch/qos/logback/classic/spi/LoggingEvent;->loggerContext:Lch/qos/logback/classic/LoggerContext;

    .line 19
    .line 20
    invoke-virtual {v3}, Lch/qos/logback/classic/LoggerContext;->getFrameworkPackages()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-static {v0, v1, v2, v3}, Lch/qos/logback/classic/spi/CallerData;->extract(Ljava/lang/Throwable;Ljava/lang/String;ILjava/util/List;)[Ljava/lang/StackTraceElement;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->callerDataArray:[Ljava/lang/StackTraceElement;

    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->callerDataArray:[Ljava/lang/StackTraceElement;

    .line 31
    .line 32
    return-object v0
.end method

.method public getContextBirthTime()J
    .locals 2

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->loggerContextVO:Lch/qos/logback/classic/spi/LoggerContextVO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lch/qos/logback/classic/spi/LoggerContextVO;->getBirthTime()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getFormattedMessage()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->formattedMessage:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->argumentArray:[Ljava/lang/Object;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->message:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v1, v0}, Lt8/e;->a(Ljava/lang/String;[Ljava/lang/Object;)Lt8/c;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lt8/c;->a()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    iput-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->formattedMessage:Ljava/lang/String;

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->message:Ljava/lang/String;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :goto_1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->formattedMessage:Ljava/lang/String;

    .line 27
    .line 28
    return-object v0
.end method

.method public getLevel()Lch/qos/logback/classic/Level;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->level:Lch/qos/logback/classic/Level;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLoggerContextVO()Lch/qos/logback/classic/spi/LoggerContextVO;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->loggerContextVO:Lch/qos/logback/classic/spi/LoggerContextVO;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLoggerName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->loggerName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMDCPropertyMap()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->mdcPropertyMap:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-static {}, Lr8/e;->c()Lv8/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lch/qos/logback/classic/util/LogbackMDCAdapter;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, Lch/qos/logback/classic/util/LogbackMDCAdapter;

    .line 14
    .line 15
    invoke-virtual {v0}, Lch/qos/logback/classic/util/LogbackMDCAdapter;->getPropertyMap()Ljava/util/Map;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :goto_0
    iput-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->mdcPropertyMap:Ljava/util/Map;

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    invoke-interface {v0}, Lv8/a;->getCopyOfContextMap()Ljava/util/Map;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    :goto_1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->mdcPropertyMap:Ljava/util/Map;

    .line 28
    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->mdcPropertyMap:Ljava/util/Map;

    .line 36
    .line 37
    :cond_2
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->mdcPropertyMap:Ljava/util/Map;

    .line 38
    .line 39
    return-object v0
.end method

.method public getMarker()Lr8/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->marker:Lr8/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMdc()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lch/qos/logback/classic/spi/LoggingEvent;->getMDCPropertyMap()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getMessage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->message:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getThreadName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->threadName:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->threadName:Ljava/lang/String;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->threadName:Ljava/lang/String;

    .line 16
    .line 17
    return-object v0
.end method

.method public getThrowableProxy()Lch/qos/logback/classic/spi/IThrowableProxy;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->throwableProxy:Lch/qos/logback/classic/spi/ThrowableProxy;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTimeStamp()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->timeStamp:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public hasCallerData()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->callerDataArray:[Ljava/lang/StackTraceElement;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public prepareForDeferredProcessing()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lch/qos/logback/classic/spi/LoggingEvent;->getFormattedMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lch/qos/logback/classic/spi/LoggingEvent;->getThreadName()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lch/qos/logback/classic/spi/LoggingEvent;->getMDCPropertyMap()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setArgumentArray([Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->argumentArray:[Ljava/lang/Object;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->argumentArray:[Ljava/lang/Object;

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v0, "argArray has been already set"

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public setCallerData([Ljava/lang/StackTraceElement;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->callerDataArray:[Ljava/lang/StackTraceElement;

    .line 2
    .line 3
    return-void
.end method

.method public setLevel(Lch/qos/logback/classic/Level;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->level:Lch/qos/logback/classic/Level;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->level:Lch/qos/logback/classic/Level;

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v0, "The level has been already set for this event."

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public setLoggerContextRemoteView(Lch/qos/logback/classic/spi/LoggerContextVO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->loggerContextVO:Lch/qos/logback/classic/spi/LoggerContextVO;

    .line 2
    .line 3
    return-void
.end method

.method public setLoggerName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->loggerName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMDCPropertyMap(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->mdcPropertyMap:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->mdcPropertyMap:Ljava/util/Map;

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v0, "The MDCPropertyMap has been already set for this event."

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public setMarker(Lr8/f;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->marker:Lr8/f;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->marker:Lr8/f;

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v0, "The marker has been already set for this event."

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public setMessage(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->message:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->message:Ljava/lang/String;

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v0, "The message for this event has been set already."

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public setThreadName(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->threadName:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->threadName:Ljava/lang/String;

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string/jumbo v0, "threadName has been already set"

    .line 11
    .line 12
    .line 13
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p1
.end method

.method public setThrowableProxy(Lch/qos/logback/classic/spi/ThrowableProxy;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEvent;->throwableProxy:Lch/qos/logback/classic/spi/ThrowableProxy;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->throwableProxy:Lch/qos/logback/classic/spi/ThrowableProxy;

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v0, "ThrowableProxy has been already set."

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public setTimeStamp(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->timeStamp:J

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x5b

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lch/qos/logback/classic/spi/LoggingEvent;->level:Lch/qos/logback/classic/Level;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "] "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lch/qos/logback/classic/spi/LoggingEvent;->getFormattedMessage()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method
