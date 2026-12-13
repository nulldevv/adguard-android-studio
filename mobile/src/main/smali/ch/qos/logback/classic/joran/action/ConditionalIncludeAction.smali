.class public Lch/qos/logback/classic/joran/action/ConditionalIncludeAction;
.super Lch/qos/logback/core/joran/action/AbstractIncludeAction;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lch/qos/logback/classic/joran/action/ConditionalIncludeAction$State;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/joran/action/AbstractIncludeAction;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private peekPath(Lch/qos/logback/core/joran/spi/InterpretationContext;)Ljava/net/URL;
    .locals 1

    .line 1
    invoke-virtual {p1}, Lch/qos/logback/core/joran/spi/InterpretationContext;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lch/qos/logback/core/joran/spi/InterpretationContext;->peekObject()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    instance-of v0, p1, Lch/qos/logback/classic/joran/action/ConditionalIncludeAction$State;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    check-cast p1, Lch/qos/logback/classic/joran/action/ConditionalIncludeAction$State;

    .line 16
    .line 17
    invoke-virtual {p1}, Lch/qos/logback/classic/joran/action/ConditionalIncludeAction$State;->getUrl()Ljava/net/URL;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    return-object p1
.end method

.method private pushPath(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/net/URL;)Ljava/net/URL;
    .locals 1

    .line 1
    new-instance v0, Lch/qos/logback/classic/joran/action/ConditionalIncludeAction$State;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lch/qos/logback/classic/joran/action/ConditionalIncludeAction$State;-><init>(Lch/qos/logback/classic/joran/action/ConditionalIncludeAction;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p2}, Lch/qos/logback/classic/joran/action/ConditionalIncludeAction$State;->setUrl(Ljava/net/URL;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lch/qos/logback/core/joran/spi/InterpretationContext;->pushObject(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-object p2
.end method


# virtual methods
.method public begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lch/qos/logback/classic/joran/action/ConditionalIncludeAction;->peekPath(Lch/qos/logback/core/joran/spi/InterpretationContext;)Ljava/net/URL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-super {p0, p1, p2, p3}, Lch/qos/logback/core/joran/action/AbstractIncludeAction;->begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public handleError(Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    instance-of v0, p2, Ljava/io/FileNotFoundException;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    instance-of v0, p2, Ljava/net/UnknownHostException;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lch/qos/logback/core/spi/ContextAwareBase;->addWarn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Lch/qos/logback/core/spi/ContextAwareBase;->addInfo(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    return-void
.end method

.method public processInclude(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/net/URL;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lch/qos/logback/classic/joran/action/ConditionalIncludeAction;->pushPath(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/net/URL;)Ljava/net/URL;

    .line 2
    .line 3
    .line 4
    return-void
.end method
