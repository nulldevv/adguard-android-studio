.class public Lch/qos/logback/classic/sift/SiftAction;
.super Lch/qos/logback/core/joran/action/Action;

# interfaces
.implements Lch/qos/logback/core/joran/event/InPlayListener;


# instance fields
.field seList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lch/qos/logback/core/joran/event/SaxEvent;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/joran/action/Action;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V
    .locals 0

    .line 1
    new-instance p2, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lch/qos/logback/classic/sift/SiftAction;->seList:Ljava/util/List;

    .line 7
    .line 8
    invoke-virtual {p1, p0}, Lch/qos/logback/core/joran/spi/InterpretationContext;->addInPlayListener(Lch/qos/logback/core/joran/event/InPlayListener;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public end(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p1, p0}, Lch/qos/logback/core/joran/spi/InterpretationContext;->removeInPlayListener(Lch/qos/logback/core/joran/event/InPlayListener;)Z

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lch/qos/logback/core/joran/spi/InterpretationContext;->peekObject()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    instance-of v0, p2, Lch/qos/logback/classic/sift/SiftingAppender;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast p2, Lch/qos/logback/classic/sift/SiftingAppender;

    .line 13
    .line 14
    invoke-virtual {p1}, Lch/qos/logback/core/joran/spi/InterpretationContext;->getCopyOfPropertyMap()Ljava/util/Map;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    new-instance v0, Lch/qos/logback/classic/sift/AppenderFactoryUsingJoran;

    .line 19
    .line 20
    iget-object v1, p0, Lch/qos/logback/classic/sift/SiftAction;->seList:Ljava/util/List;

    .line 21
    .line 22
    invoke-virtual {p2}, Lch/qos/logback/core/sift/SiftingAppenderBase;->getDiscriminatorKey()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-direct {v0, v1, v2, p1}, Lch/qos/logback/classic/sift/AppenderFactoryUsingJoran;-><init>(Ljava/util/List;Ljava/lang/String;Ljava/util/Map;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v0}, Lch/qos/logback/core/sift/SiftingAppenderBase;->setAppenderFactory(Lch/qos/logback/core/sift/AppenderFactory;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public getSeList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lch/qos/logback/core/joran/event/SaxEvent;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/sift/SiftAction;->seList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public inPlay(Lch/qos/logback/core/joran/event/SaxEvent;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/sift/SiftAction;->seList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
