.class public Lch/qos/logback/core/joran/spi/EventPlayer;
.super Ljava/lang/Object;


# instance fields
.field currentIndex:I

.field eventList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lch/qos/logback/core/joran/event/SaxEvent;",
            ">;"
        }
    .end annotation
.end field

.field final interpreter:Lch/qos/logback/core/joran/spi/Interpreter;


# direct methods
.method public constructor <init>(Lch/qos/logback/core/joran/spi/Interpreter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lch/qos/logback/core/joran/spi/EventPlayer;->interpreter:Lch/qos/logback/core/joran/spi/Interpreter;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public addEventsDynamically(Ljava/util/List;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lch/qos/logback/core/joran/event/SaxEvent;",
            ">;I)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/EventPlayer;->eventList:Ljava/util/List;

    .line 2
    .line 3
    iget v1, p0, Lch/qos/logback/core/joran/spi/EventPlayer;->currentIndex:I

    .line 4
    .line 5
    add-int/2addr v1, p2

    .line 6
    invoke-interface {v0, v1, p1}, Ljava/util/List;->addAll(ILjava/util/Collection;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public getCopyOfPlayerEventList()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lch/qos/logback/core/joran/event/SaxEvent;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lch/qos/logback/core/joran/spi/EventPlayer;->eventList:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public play(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lch/qos/logback/core/joran/event/SaxEvent;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lch/qos/logback/core/joran/spi/EventPlayer;->eventList:Ljava/util/List;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    :goto_0
    iput p1, p0, Lch/qos/logback/core/joran/spi/EventPlayer;->currentIndex:I

    .line 5
    .line 6
    iget p1, p0, Lch/qos/logback/core/joran/spi/EventPlayer;->currentIndex:I

    .line 7
    .line 8
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/EventPlayer;->eventList:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-ge p1, v0, :cond_3

    .line 15
    .line 16
    iget-object p1, p0, Lch/qos/logback/core/joran/spi/EventPlayer;->eventList:Ljava/util/List;

    .line 17
    .line 18
    iget v0, p0, Lch/qos/logback/core/joran/spi/EventPlayer;->currentIndex:I

    .line 19
    .line 20
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lch/qos/logback/core/joran/event/SaxEvent;

    .line 25
    .line 26
    instance-of v0, p1, Lch/qos/logback/core/joran/event/StartEvent;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/EventPlayer;->interpreter:Lch/qos/logback/core/joran/spi/Interpreter;

    .line 31
    .line 32
    move-object v1, p1

    .line 33
    check-cast v1, Lch/qos/logback/core/joran/event/StartEvent;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lch/qos/logback/core/joran/spi/Interpreter;->startElement(Lch/qos/logback/core/joran/event/StartEvent;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/EventPlayer;->interpreter:Lch/qos/logback/core/joran/spi/Interpreter;

    .line 39
    .line 40
    invoke-virtual {v0}, Lch/qos/logback/core/joran/spi/Interpreter;->getInterpretationContext()Lch/qos/logback/core/joran/spi/InterpretationContext;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0, p1}, Lch/qos/logback/core/joran/spi/InterpretationContext;->fireInPlay(Lch/qos/logback/core/joran/event/SaxEvent;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    instance-of v0, p1, Lch/qos/logback/core/joran/event/BodyEvent;

    .line 48
    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/EventPlayer;->interpreter:Lch/qos/logback/core/joran/spi/Interpreter;

    .line 52
    .line 53
    invoke-virtual {v0}, Lch/qos/logback/core/joran/spi/Interpreter;->getInterpretationContext()Lch/qos/logback/core/joran/spi/InterpretationContext;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0, p1}, Lch/qos/logback/core/joran/spi/InterpretationContext;->fireInPlay(Lch/qos/logback/core/joran/event/SaxEvent;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/EventPlayer;->interpreter:Lch/qos/logback/core/joran/spi/Interpreter;

    .line 61
    .line 62
    move-object v1, p1

    .line 63
    check-cast v1, Lch/qos/logback/core/joran/event/BodyEvent;

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Lch/qos/logback/core/joran/spi/Interpreter;->characters(Lch/qos/logback/core/joran/event/BodyEvent;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    instance-of v0, p1, Lch/qos/logback/core/joran/event/EndEvent;

    .line 69
    .line 70
    if-eqz v0, :cond_2

    .line 71
    .line 72
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/EventPlayer;->interpreter:Lch/qos/logback/core/joran/spi/Interpreter;

    .line 73
    .line 74
    invoke-virtual {v0}, Lch/qos/logback/core/joran/spi/Interpreter;->getInterpretationContext()Lch/qos/logback/core/joran/spi/InterpretationContext;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0, p1}, Lch/qos/logback/core/joran/spi/InterpretationContext;->fireInPlay(Lch/qos/logback/core/joran/event/SaxEvent;)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/EventPlayer;->interpreter:Lch/qos/logback/core/joran/spi/Interpreter;

    .line 82
    .line 83
    check-cast p1, Lch/qos/logback/core/joran/event/EndEvent;

    .line 84
    .line 85
    invoke-virtual {v0, p1}, Lch/qos/logback/core/joran/spi/Interpreter;->endElement(Lch/qos/logback/core/joran/event/EndEvent;)V

    .line 86
    .line 87
    .line 88
    :cond_2
    iget p1, p0, Lch/qos/logback/core/joran/spi/EventPlayer;->currentIndex:I

    .line 89
    .line 90
    add-int/lit8 p1, p1, 0x1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_3
    return-void
.end method
