.class public Lch/qos/logback/classic/joran/action/LoggerContextListenerAction;
.super Lch/qos/logback/core/joran/action/Action;


# instance fields
.field inError:Z

.field lcl:Lch/qos/logback/classic/spi/LoggerContextListener;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/joran/action/Action;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lch/qos/logback/classic/joran/action/LoggerContextListenerAction;->inError:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V
    .locals 2

    .line 1
    const/4 p2, 0x0

    .line 2
    iput-boolean p2, p0, Lch/qos/logback/classic/joran/action/LoggerContextListenerAction;->inError:Z

    .line 3
    .line 4
    const-string p2, "class"

    .line 5
    .line 6
    invoke-interface {p3, p2}, Lorg/xml/sax/Attributes;->getValue(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-static {p2}, Lch/qos/logback/core/util/OptionHelper;->isEmpty(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result p3

    .line 14
    const/4 v0, 0x1

    .line 15
    if-eqz p3, :cond_0

    .line 16
    .line 17
    const-string p1, "Mandatory \"class\" attribute not set for <loggerContextListener> element"

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iput-boolean v0, p0, Lch/qos/logback/classic/joran/action/LoggerContextListenerAction;->inError:Z

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    :try_start_0
    const-class p3, Lch/qos/logback/classic/spi/LoggerContextListener;

    .line 26
    .line 27
    iget-object v1, p0, Lch/qos/logback/core/spi/ContextAwareBase;->context:Lch/qos/logback/core/Context;

    .line 28
    .line 29
    invoke-static {p2, p3, v1}, Lch/qos/logback/core/util/OptionHelper;->instantiateByClassName(Ljava/lang/String;Ljava/lang/Class;Lch/qos/logback/core/Context;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    check-cast p3, Lch/qos/logback/classic/spi/LoggerContextListener;

    .line 34
    .line 35
    iput-object p3, p0, Lch/qos/logback/classic/joran/action/LoggerContextListenerAction;->lcl:Lch/qos/logback/classic/spi/LoggerContextListener;

    .line 36
    .line 37
    instance-of v1, p3, Lch/qos/logback/core/spi/ContextAware;

    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    check-cast p3, Lch/qos/logback/core/spi/ContextAware;

    .line 42
    .line 43
    iget-object v1, p0, Lch/qos/logback/core/spi/ContextAwareBase;->context:Lch/qos/logback/core/Context;

    .line 44
    .line 45
    invoke-interface {p3, v1}, Lch/qos/logback/core/spi/ContextAware;->setContext(Lch/qos/logback/core/Context;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catch_0
    move-exception p1

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    :goto_0
    iget-object p3, p0, Lch/qos/logback/classic/joran/action/LoggerContextListenerAction;->lcl:Lch/qos/logback/classic/spi/LoggerContextListener;

    .line 52
    .line 53
    invoke-virtual {p1, p3}, Lch/qos/logback/core/joran/spi/InterpretationContext;->pushObject(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    new-instance p1, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    const-string p3, "Adding LoggerContextListener of type ["

    .line 62
    .line 63
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string p3, "] to the object stack"

    .line 70
    .line 71
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p0, p1}, Lch/qos/logback/core/spi/ContextAwareBase;->addInfo(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :goto_1
    iput-boolean v0, p0, Lch/qos/logback/classic/joran/action/LoggerContextListenerAction;->inError:Z

    .line 83
    .line 84
    new-instance p3, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    const-string v0, "Could not create LoggerContextListener of type "

    .line 90
    .line 91
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string p2, "]."

    .line 98
    .line 99
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    invoke-virtual {p0, p2, p1}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    :goto_2
    return-void
.end method

.method public end(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-boolean p2, p0, Lch/qos/logback/classic/joran/action/LoggerContextListenerAction;->inError:Z

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p1}, Lch/qos/logback/core/joran/spi/InterpretationContext;->peekObject()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iget-object v0, p0, Lch/qos/logback/classic/joran/action/LoggerContextListenerAction;->lcl:Lch/qos/logback/classic/spi/LoggerContextListener;

    .line 11
    .line 12
    if-eq p2, v0, :cond_1

    .line 13
    .line 14
    const-string p1, "The object on the top the of the stack is not the LoggerContextListener pushed earlier."

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lch/qos/logback/core/spi/ContextAwareBase;->addWarn(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    instance-of p2, v0, Lch/qos/logback/core/spi/LifeCycle;

    .line 21
    .line 22
    if-eqz p2, :cond_2

    .line 23
    .line 24
    check-cast v0, Lch/qos/logback/core/spi/LifeCycle;

    .line 25
    .line 26
    invoke-interface {v0}, Lch/qos/logback/core/spi/LifeCycle;->start()V

    .line 27
    .line 28
    .line 29
    const-string p2, "Starting LoggerContextListener"

    .line 30
    .line 31
    invoke-virtual {p0, p2}, Lch/qos/logback/core/spi/ContextAwareBase;->addInfo(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_2
    iget-object p2, p0, Lch/qos/logback/core/spi/ContextAwareBase;->context:Lch/qos/logback/core/Context;

    .line 35
    .line 36
    check-cast p2, Lch/qos/logback/classic/LoggerContext;

    .line 37
    .line 38
    iget-object v0, p0, Lch/qos/logback/classic/joran/action/LoggerContextListenerAction;->lcl:Lch/qos/logback/classic/spi/LoggerContextListener;

    .line 39
    .line 40
    invoke-virtual {p2, v0}, Lch/qos/logback/classic/LoggerContext;->addListener(Lch/qos/logback/classic/spi/LoggerContextListener;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Lch/qos/logback/core/joran/spi/InterpretationContext;->popObject()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    :goto_0
    return-void
.end method
