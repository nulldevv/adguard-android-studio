.class public Lch/qos/logback/classic/spi/LoggingEventVO;
.super Ljava/lang/Object;

# interfaces
.implements Lch/qos/logback/classic/spi/ILoggingEvent;
.implements Ljava/io/Serializable;


# static fields
.field private static final NULL_ARGUMENT_ARRAY:I = -0x1

.field private static final NULL_ARGUMENT_ARRAY_ELEMENT:Ljava/lang/String; = "NULL_ARGUMENT_ARRAY_ELEMENT"

.field private static final serialVersionUID:J = 0x5af38006fcec0a48L


# instance fields
.field private transient argumentArray:[Ljava/lang/Object;

.field private callerDataArray:[Ljava/lang/StackTraceElement;

.field private transient formattedMessage:Ljava/lang/String;

.field private transient level:Lch/qos/logback/classic/Level;

.field private loggerContextVO:Lch/qos/logback/classic/spi/LoggerContextVO;

.field private loggerName:Ljava/lang/String;

.field private marker:Lo9/f;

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

.field private throwableProxy:Lch/qos/logback/classic/spi/ThrowableProxyVO;

.field private timeStamp:J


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

.method public static build(Lch/qos/logback/classic/spi/ILoggingEvent;)Lch/qos/logback/classic/spi/LoggingEventVO;
    .locals 3

    .line 1
    new-instance v0, Lch/qos/logback/classic/spi/LoggingEventVO;

    .line 2
    .line 3
    invoke-direct {v0}, Lch/qos/logback/classic/spi/LoggingEventVO;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getLoggerName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iput-object v1, v0, Lch/qos/logback/classic/spi/LoggingEventVO;->loggerName:Ljava/lang/String;

    .line 11
    .line 12
    invoke-interface {p0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getLoggerContextVO()Lch/qos/logback/classic/spi/LoggerContextVO;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iput-object v1, v0, Lch/qos/logback/classic/spi/LoggingEventVO;->loggerContextVO:Lch/qos/logback/classic/spi/LoggerContextVO;

    .line 17
    .line 18
    invoke-interface {p0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getThreadName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iput-object v1, v0, Lch/qos/logback/classic/spi/LoggingEventVO;->threadName:Ljava/lang/String;

    .line 23
    .line 24
    invoke-interface {p0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getLevel()Lch/qos/logback/classic/Level;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iput-object v1, v0, Lch/qos/logback/classic/spi/LoggingEventVO;->level:Lch/qos/logback/classic/Level;

    .line 29
    .line 30
    invoke-interface {p0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getMessage()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iput-object v1, v0, Lch/qos/logback/classic/spi/LoggingEventVO;->message:Ljava/lang/String;

    .line 35
    .line 36
    invoke-interface {p0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getArgumentArray()[Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    iput-object v1, v0, Lch/qos/logback/classic/spi/LoggingEventVO;->argumentArray:[Ljava/lang/Object;

    .line 41
    .line 42
    invoke-interface {p0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getMarker()Lo9/f;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iput-object v1, v0, Lch/qos/logback/classic/spi/LoggingEventVO;->marker:Lo9/f;

    .line 47
    .line 48
    invoke-interface {p0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getMDCPropertyMap()Ljava/util/Map;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iput-object v1, v0, Lch/qos/logback/classic/spi/LoggingEventVO;->mdcPropertyMap:Ljava/util/Map;

    .line 53
    .line 54
    invoke-interface {p0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getTimeStamp()J

    .line 55
    .line 56
    .line 57
    move-result-wide v1

    .line 58
    iput-wide v1, v0, Lch/qos/logback/classic/spi/LoggingEventVO;->timeStamp:J

    .line 59
    .line 60
    invoke-interface {p0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getThrowableProxy()Lch/qos/logback/classic/spi/IThrowableProxy;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-static {v1}, Lch/qos/logback/classic/spi/ThrowableProxyVO;->build(Lch/qos/logback/classic/spi/IThrowableProxy;)Lch/qos/logback/classic/spi/ThrowableProxyVO;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    iput-object v1, v0, Lch/qos/logback/classic/spi/LoggingEventVO;->throwableProxy:Lch/qos/logback/classic/spi/ThrowableProxyVO;

    .line 69
    .line 70
    invoke-interface {p0}, Lch/qos/logback/classic/spi/ILoggingEvent;->hasCallerData()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_0

    .line 75
    .line 76
    invoke-interface {p0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getCallerData()[Ljava/lang/StackTraceElement;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    iput-object p0, v0, Lch/qos/logback/classic/spi/LoggingEventVO;->callerDataArray:[Ljava/lang/StackTraceElement;

    .line 81
    .line 82
    :cond_0
    return-object v0
.end method

.method private readObject(Ljava/io/ObjectInputStream;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->defaultReadObject()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-static {v0}, Lch/qos/logback/classic/Level;->toLevel(I)Lch/qos/logback/classic/Level;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->level:Lch/qos/logback/classic/Level;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, -0x1

    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    new-array v1, v0, [Ljava/lang/String;

    .line 22
    .line 23
    iput-object v1, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->argumentArray:[Ljava/lang/Object;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    :goto_0
    if-ge v1, v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const-string v3, "NULL_ARGUMENT_ARRAY_ELEMENT"

    .line 33
    .line 34
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-nez v3, :cond_0

    .line 39
    .line 40
    iget-object v3, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->argumentArray:[Ljava/lang/Object;

    .line 41
    .line 42
    aput-object v2, v3, v1

    .line 43
    .line 44
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return-void
.end method

.method private writeObject(Ljava/io/ObjectOutputStream;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/io/ObjectOutputStream;->defaultWriteObject()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->level:Lch/qos/logback/classic/Level;

    .line 5
    .line 6
    iget v0, v0, Lch/qos/logback/classic/Level;->levelInt:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->argumentArray:[Ljava/lang/Object;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    array-length v0, v0

    .line 16
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    :goto_0
    iget-object v1, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->argumentArray:[Ljava/lang/Object;

    .line 21
    .line 22
    array-length v2, v1

    .line 23
    if-ge v0, v2, :cond_2

    .line 24
    .line 25
    aget-object v1, v1, v0

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    :goto_1
    invoke-virtual {p1, v1}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_0
    const-string v1, "NULL_ARGUMENT_ARRAY_ELEMENT"

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 v0, -0x1

    .line 44
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 6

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
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    if-eq v2, v3, :cond_2

    .line 18
    .line 19
    return v1

    .line 20
    :cond_2
    check-cast p1, Lch/qos/logback/classic/spi/LoggingEventVO;

    .line 21
    .line 22
    iget-object v2, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->message:Ljava/lang/String;

    .line 23
    .line 24
    if-nez v2, :cond_3

    .line 25
    .line 26
    iget-object v2, p1, Lch/qos/logback/classic/spi/LoggingEventVO;->message:Ljava/lang/String;

    .line 27
    .line 28
    if-eqz v2, :cond_4

    .line 29
    .line 30
    return v1

    .line 31
    :cond_3
    iget-object v3, p1, Lch/qos/logback/classic/spi/LoggingEventVO;->message:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_4

    .line 38
    .line 39
    return v1

    .line 40
    :cond_4
    iget-object v2, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->loggerName:Ljava/lang/String;

    .line 41
    .line 42
    if-nez v2, :cond_5

    .line 43
    .line 44
    iget-object v2, p1, Lch/qos/logback/classic/spi/LoggingEventVO;->loggerName:Ljava/lang/String;

    .line 45
    .line 46
    if-eqz v2, :cond_6

    .line 47
    .line 48
    return v1

    .line 49
    :cond_5
    iget-object v3, p1, Lch/qos/logback/classic/spi/LoggingEventVO;->loggerName:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-nez v2, :cond_6

    .line 56
    .line 57
    return v1

    .line 58
    :cond_6
    iget-object v2, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->threadName:Ljava/lang/String;

    .line 59
    .line 60
    if-nez v2, :cond_7

    .line 61
    .line 62
    iget-object v2, p1, Lch/qos/logback/classic/spi/LoggingEventVO;->threadName:Ljava/lang/String;

    .line 63
    .line 64
    if-eqz v2, :cond_8

    .line 65
    .line 66
    return v1

    .line 67
    :cond_7
    iget-object v3, p1, Lch/qos/logback/classic/spi/LoggingEventVO;->threadName:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-nez v2, :cond_8

    .line 74
    .line 75
    return v1

    .line 76
    :cond_8
    iget-wide v2, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->timeStamp:J

    .line 77
    .line 78
    iget-wide v4, p1, Lch/qos/logback/classic/spi/LoggingEventVO;->timeStamp:J

    .line 79
    .line 80
    cmp-long v2, v2, v4

    .line 81
    .line 82
    if-eqz v2, :cond_9

    .line 83
    .line 84
    return v1

    .line 85
    :cond_9
    iget-object v2, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->marker:Lo9/f;

    .line 86
    .line 87
    if-nez v2, :cond_a

    .line 88
    .line 89
    iget-object v2, p1, Lch/qos/logback/classic/spi/LoggingEventVO;->marker:Lo9/f;

    .line 90
    .line 91
    if-eqz v2, :cond_b

    .line 92
    .line 93
    return v1

    .line 94
    :cond_a
    iget-object v3, p1, Lch/qos/logback/classic/spi/LoggingEventVO;->marker:Lo9/f;

    .line 95
    .line 96
    invoke-interface {v2, v3}, Lo9/f;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-nez v2, :cond_b

    .line 101
    .line 102
    return v1

    .line 103
    :cond_b
    iget-object v2, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->mdcPropertyMap:Ljava/util/Map;

    .line 104
    .line 105
    iget-object p1, p1, Lch/qos/logback/classic/spi/LoggingEventVO;->mdcPropertyMap:Ljava/util/Map;

    .line 106
    .line 107
    if-nez v2, :cond_c

    .line 108
    .line 109
    if-eqz p1, :cond_d

    .line 110
    .line 111
    return v1

    .line 112
    :cond_c
    invoke-interface {v2, p1}, Ljava/util/Map;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-nez p1, :cond_d

    .line 117
    .line 118
    return v1

    .line 119
    :cond_d
    return v0
.end method

.method public getArgumentArray()[Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->argumentArray:[Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCallerData()[Ljava/lang/StackTraceElement;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->callerDataArray:[Ljava/lang/StackTraceElement;

    .line 2
    .line 3
    return-object v0
.end method

.method public getContextBirthTime()J
    .locals 2

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->loggerContextVO:Lch/qos/logback/classic/spi/LoggerContextVO;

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

.method public getContextLoggerRemoteView()Lch/qos/logback/classic/spi/LoggerContextVO;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->loggerContextVO:Lch/qos/logback/classic/spi/LoggerContextVO;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFormattedMessage()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->formattedMessage:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->argumentArray:[Ljava/lang/Object;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->message:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v1, v0}, Lq9/e;->a(Ljava/lang/String;[Ljava/lang/Object;)Lq9/c;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lq9/c;->a()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    iput-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->formattedMessage:Ljava/lang/String;

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->message:Ljava/lang/String;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :goto_1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->formattedMessage:Ljava/lang/String;

    .line 27
    .line 28
    return-object v0
.end method

.method public getLevel()Lch/qos/logback/classic/Level;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->level:Lch/qos/logback/classic/Level;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLoggerContextVO()Lch/qos/logback/classic/spi/LoggerContextVO;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->loggerContextVO:Lch/qos/logback/classic/spi/LoggerContextVO;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLoggerName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->loggerName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMDCPropertyMap()Ljava/util/Map;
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
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->mdcPropertyMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMarker()Lo9/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->marker:Lo9/f;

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
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->mdcPropertyMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMessage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->message:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getThreadName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->threadName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getThrowableProxy()Lch/qos/logback/classic/spi/IThrowableProxy;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->throwableProxy:Lch/qos/logback/classic/spi/ThrowableProxyVO;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTimeStamp()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->timeStamp:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public hasCallerData()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->callerDataArray:[Ljava/lang/StackTraceElement;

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

.method public hashCode()I
    .locals 5

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->message:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    const/16 v2, 0x1f

    .line 13
    .line 14
    add-int/2addr v0, v2

    .line 15
    mul-int/2addr v0, v2

    .line 16
    iget-object v3, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->threadName:Ljava/lang/String;

    .line 17
    .line 18
    if-nez v3, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    :goto_1
    add-int/2addr v0, v1

    .line 26
    mul-int/2addr v0, v2

    .line 27
    iget-wide v1, p0, Lch/qos/logback/classic/spi/LoggingEventVO;->timeStamp:J

    .line 28
    .line 29
    const/16 v3, 0x20

    .line 30
    .line 31
    ushr-long v3, v1, v3

    .line 32
    .line 33
    xor-long/2addr v1, v3

    .line 34
    long-to-int v1, v1

    .line 35
    add-int/2addr v0, v1

    .line 36
    return v0
.end method

.method public prepareForDeferredProcessing()V
    .locals 0

    .line 1
    return-void
.end method
