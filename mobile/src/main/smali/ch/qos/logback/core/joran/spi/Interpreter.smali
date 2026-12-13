.class public Lch/qos/logback/core/joran/spi/Interpreter;
.super Ljava/lang/Object;


# static fields
.field private static EMPTY_LIST:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lch/qos/logback/core/joran/action/Action;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field actionListStack:Ljava/util/Stack;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Stack<",
            "Ljava/util/List<",
            "Lch/qos/logback/core/joran/action/Action;",
            ">;>;"
        }
    .end annotation
.end field

.field private final cai:Lch/qos/logback/core/joran/spi/CAI_WithLocatorSupport;

.field private elementPath:Lch/qos/logback/core/joran/spi/ElementPath;

.field eventPlayer:Lch/qos/logback/core/joran/spi/EventPlayer;

.field private final implicitActions:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lch/qos/logback/core/joran/action/ImplicitAction;",
            ">;"
        }
    .end annotation
.end field

.field private final interpretationContext:Lch/qos/logback/core/joran/spi/InterpretationContext;

.field locator:Lorg/xml/sax/Locator;

.field private final ruleStore:Lch/qos/logback/core/joran/spi/RuleStore;

.field skip:Lch/qos/logback/core/joran/spi/ElementPath;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/Vector;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ljava/util/Vector;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lch/qos/logback/core/joran/spi/Interpreter;->EMPTY_LIST:Ljava/util/List;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lch/qos/logback/core/Context;Lch/qos/logback/core/joran/spi/RuleStore;Lch/qos/logback/core/joran/spi/ElementPath;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lch/qos/logback/core/joran/spi/Interpreter;->skip:Lch/qos/logback/core/joran/spi/ElementPath;

    .line 6
    .line 7
    new-instance v0, Lch/qos/logback/core/joran/spi/CAI_WithLocatorSupport;

    .line 8
    .line 9
    invoke-direct {v0, p1, p0}, Lch/qos/logback/core/joran/spi/CAI_WithLocatorSupport;-><init>(Lch/qos/logback/core/Context;Lch/qos/logback/core/joran/spi/Interpreter;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lch/qos/logback/core/joran/spi/Interpreter;->cai:Lch/qos/logback/core/joran/spi/CAI_WithLocatorSupport;

    .line 13
    .line 14
    iput-object p2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->ruleStore:Lch/qos/logback/core/joran/spi/RuleStore;

    .line 15
    .line 16
    new-instance p2, Lch/qos/logback/core/joran/spi/InterpretationContext;

    .line 17
    .line 18
    invoke-direct {p2, p1, p0}, Lch/qos/logback/core/joran/spi/InterpretationContext;-><init>(Lch/qos/logback/core/Context;Lch/qos/logback/core/joran/spi/Interpreter;)V

    .line 19
    .line 20
    .line 21
    iput-object p2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->interpretationContext:Lch/qos/logback/core/joran/spi/InterpretationContext;

    .line 22
    .line 23
    new-instance p1, Ljava/util/ArrayList;

    .line 24
    .line 25
    const/4 p2, 0x3

    .line 26
    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lch/qos/logback/core/joran/spi/Interpreter;->implicitActions:Ljava/util/ArrayList;

    .line 30
    .line 31
    iput-object p3, p0, Lch/qos/logback/core/joran/spi/Interpreter;->elementPath:Lch/qos/logback/core/joran/spi/ElementPath;

    .line 32
    .line 33
    new-instance p1, Ljava/util/Stack;

    .line 34
    .line 35
    invoke-direct {p1}, Ljava/util/Stack;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lch/qos/logback/core/joran/spi/Interpreter;->actionListStack:Ljava/util/Stack;

    .line 39
    .line 40
    new-instance p1, Lch/qos/logback/core/joran/spi/EventPlayer;

    .line 41
    .line 42
    invoke-direct {p1, p0}, Lch/qos/logback/core/joran/spi/EventPlayer;-><init>(Lch/qos/logback/core/joran/spi/Interpreter;)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Lch/qos/logback/core/joran/spi/Interpreter;->eventPlayer:Lch/qos/logback/core/joran/spi/EventPlayer;

    .line 46
    .line 47
    return-void
.end method

.method private callBodyAction(Ljava/util/List;Ljava/lang/String;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lch/qos/logback/core/joran/action/Action;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lch/qos/logback/core/joran/action/Action;

    .line 19
    .line 20
    :try_start_0
    iget-object v1, p0, Lch/qos/logback/core/joran/spi/Interpreter;->interpretationContext:Lch/qos/logback/core/joran/spi/InterpretationContext;

    .line 21
    .line 22
    invoke-virtual {v0, v1, p2}, Lch/qos/logback/core/joran/action/Action;->body(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V
    :try_end_0
    .catch Lch/qos/logback/core/joran/spi/ActionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception v1

    .line 27
    iget-object v2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->cai:Lch/qos/logback/core/joran/spi/CAI_WithLocatorSupport;

    .line 28
    .line 29
    new-instance v3, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v4, "Exception in end() methd for action ["

    .line 35
    .line 36
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v0, "]"

    .line 43
    .line 44
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v2, v0, v1}, Lch/qos/logback/core/spi/ContextAwareImpl;->addError(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    return-void
.end method

.method private callEndAction(Ljava/util/List;Ljava/lang/String;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lch/qos/logback/core/joran/action/Action;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "]"

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lch/qos/logback/core/joran/action/Action;

    .line 21
    .line 22
    :try_start_0
    iget-object v2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->interpretationContext:Lch/qos/logback/core/joran/spi/InterpretationContext;

    .line 23
    .line 24
    invoke-virtual {v1, v2, p2}, Lch/qos/logback/core/joran/action/Action;->end(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V
    :try_end_0
    .catch Lch/qos/logback/core/joran/spi/ActionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catch_0
    move-exception v1

    .line 29
    goto :goto_1

    .line 30
    :catch_1
    move-exception v1

    .line 31
    goto :goto_3

    .line 32
    :goto_1
    iget-object v2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->cai:Lch/qos/logback/core/joran/spi/CAI_WithLocatorSupport;

    .line 33
    .line 34
    new-instance v3, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v4, "RuntimeException in Action for tag ["

    .line 40
    .line 41
    :goto_2
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v2, v3, v1}, Lch/qos/logback/core/spi/ContextAwareImpl;->addError(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :goto_3
    iget-object v2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->cai:Lch/qos/logback/core/joran/spi/CAI_WithLocatorSupport;

    .line 59
    .line 60
    new-instance v3, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    const-string v4, "ActionException in Action for tag ["

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_1
    return-void
.end method

.method private endElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 2
    iget-object p1, p0, Lch/qos/logback/core/joran/spi/Interpreter;->actionListStack:Ljava/util/Stack;

    invoke-virtual {p1}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    iget-object v0, p0, Lch/qos/logback/core/joran/spi/Interpreter;->skip:Lch/qos/logback/core/joran/spi/ElementPath;

    if-eqz v0, :cond_0

    iget-object p1, p0, Lch/qos/logback/core/joran/spi/Interpreter;->elementPath:Lch/qos/logback/core/joran/spi/ElementPath;

    invoke-virtual {v0, p1}, Lch/qos/logback/core/joran/spi/ElementPath;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x0

    iput-object p1, p0, Lch/qos/logback/core/joran/spi/Interpreter;->skip:Lch/qos/logback/core/joran/spi/ElementPath;

    goto :goto_0

    :cond_0
    sget-object v0, Lch/qos/logback/core/joran/spi/Interpreter;->EMPTY_LIST:Ljava/util/List;

    if-eq p1, v0, :cond_1

    invoke-virtual {p0, p2, p3}, Lch/qos/logback/core/joran/spi/Interpreter;->getTagName(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lch/qos/logback/core/joran/spi/Interpreter;->callEndAction(Ljava/util/List;Ljava/lang/String;)V

    :cond_1
    :goto_0
    iget-object p1, p0, Lch/qos/logback/core/joran/spi/Interpreter;->elementPath:Lch/qos/logback/core/joran/spi/ElementPath;

    invoke-virtual {p1}, Lch/qos/logback/core/joran/spi/ElementPath;->pop()V

    return-void
.end method

.method private pushEmptyActionList()V
    .locals 2

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/Interpreter;->actionListStack:Ljava/util/Stack;

    .line 2
    .line 3
    sget-object v1, Lch/qos/logback/core/joran/spi/Interpreter;->EMPTY_LIST:Ljava/util/List;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private startElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/xml/sax/Attributes;)V
    .locals 0

    .line 2
    invoke-virtual {p0, p2, p3}, Lch/qos/logback/core/joran/spi/Interpreter;->getTagName(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->elementPath:Lch/qos/logback/core/joran/spi/ElementPath;

    invoke-virtual {p2, p1}, Lch/qos/logback/core/joran/spi/ElementPath;->push(Ljava/lang/String;)V

    iget-object p2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->skip:Lch/qos/logback/core/joran/spi/ElementPath;

    if-eqz p2, :cond_0

    invoke-direct {p0}, Lch/qos/logback/core/joran/spi/Interpreter;->pushEmptyActionList()V

    return-void

    :cond_0
    iget-object p2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->elementPath:Lch/qos/logback/core/joran/spi/ElementPath;

    invoke-virtual {p0, p2, p4}, Lch/qos/logback/core/joran/spi/Interpreter;->getApplicableActionList(Lch/qos/logback/core/joran/spi/ElementPath;Lorg/xml/sax/Attributes;)Ljava/util/List;

    move-result-object p2

    if-eqz p2, :cond_1

    iget-object p3, p0, Lch/qos/logback/core/joran/spi/Interpreter;->actionListStack:Ljava/util/Stack;

    invoke-virtual {p3, p2}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0, p2, p1, p4}, Lch/qos/logback/core/joran/spi/Interpreter;->callBeginAction(Ljava/util/List;Ljava/lang/String;Lorg/xml/sax/Attributes;)V

    goto :goto_0

    :cond_1
    invoke-direct {p0}, Lch/qos/logback/core/joran/spi/Interpreter;->pushEmptyActionList()V

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "no applicable action for ["

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "], current ElementPath  is ["

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lch/qos/logback/core/joran/spi/Interpreter;->elementPath:Lch/qos/logback/core/joran/spi/ElementPath;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, "]"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->cai:Lch/qos/logback/core/joran/spi/CAI_WithLocatorSupport;

    invoke-virtual {p2, p1}, Lch/qos/logback/core/spi/ContextAwareImpl;->addError(Ljava/lang/String;)V

    :goto_0
    return-void
.end method


# virtual methods
.method public addImplicitAction(Lch/qos/logback/core/joran/action/ImplicitAction;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/Interpreter;->implicitActions:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public callBeginAction(Ljava/util/List;Ljava/lang/String;Lorg/xml/sax/Attributes;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lch/qos/logback/core/joran/action/Action;",
            ">;",
            "Ljava/lang/String;",
            "Lorg/xml/sax/Attributes;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "]"

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lch/qos/logback/core/joran/action/Action;

    .line 21
    .line 22
    :try_start_0
    iget-object v2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->interpretationContext:Lch/qos/logback/core/joran/spi/InterpretationContext;

    .line 23
    .line 24
    invoke-virtual {v1, v2, p2, p3}, Lch/qos/logback/core/joran/action/Action;->begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V
    :try_end_0
    .catch Lch/qos/logback/core/joran/spi/ActionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catch_0
    move-exception v1

    .line 29
    goto :goto_1

    .line 30
    :catch_1
    move-exception v1

    .line 31
    goto :goto_3

    .line 32
    :goto_1
    iget-object v2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->elementPath:Lch/qos/logback/core/joran/spi/ElementPath;

    .line 33
    .line 34
    invoke-virtual {v2}, Lch/qos/logback/core/joran/spi/ElementPath;->duplicate()Lch/qos/logback/core/joran/spi/ElementPath;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    iput-object v2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->skip:Lch/qos/logback/core/joran/spi/ElementPath;

    .line 39
    .line 40
    iget-object v2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->cai:Lch/qos/logback/core/joran/spi/CAI_WithLocatorSupport;

    .line 41
    .line 42
    new-instance v3, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string v4, "RuntimeException in Action for tag ["

    .line 48
    .line 49
    :goto_2
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {v2, v3, v1}, Lch/qos/logback/core/spi/ContextAwareImpl;->addError(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :goto_3
    iget-object v2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->elementPath:Lch/qos/logback/core/joran/spi/ElementPath;

    .line 67
    .line 68
    invoke-virtual {v2}, Lch/qos/logback/core/joran/spi/ElementPath;->duplicate()Lch/qos/logback/core/joran/spi/ElementPath;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    iput-object v2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->skip:Lch/qos/logback/core/joran/spi/ElementPath;

    .line 73
    .line 74
    iget-object v2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->cai:Lch/qos/logback/core/joran/spi/CAI_WithLocatorSupport;

    .line 75
    .line 76
    new-instance v3, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    const-string v4, "ActionException in Action for tag ["

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_1
    return-void
.end method

.method public characters(Lch/qos/logback/core/joran/event/BodyEvent;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lch/qos/logback/core/joran/event/SaxEvent;->locator:Lorg/xml/sax/Locator;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lch/qos/logback/core/joran/spi/Interpreter;->setDocumentLocator(Lorg/xml/sax/Locator;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lch/qos/logback/core/joran/event/BodyEvent;->getText()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/Interpreter;->actionListStack:Ljava/util/Stack;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/Stack;->peek()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/List;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-lez v1, :cond_0

    .line 29
    .line 30
    invoke-direct {p0, v0, p1}, Lch/qos/logback/core/joran/spi/Interpreter;->callBodyAction(Ljava/util/List;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public endElement(Lch/qos/logback/core/joran/event/EndEvent;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lch/qos/logback/core/joran/event/SaxEvent;->locator:Lorg/xml/sax/Locator;

    invoke-virtual {p0, v0}, Lch/qos/logback/core/joran/spi/Interpreter;->setDocumentLocator(Lorg/xml/sax/Locator;)V

    iget-object v0, p1, Lch/qos/logback/core/joran/event/SaxEvent;->namespaceURI:Ljava/lang/String;

    iget-object v1, p1, Lch/qos/logback/core/joran/event/SaxEvent;->localName:Ljava/lang/String;

    iget-object p1, p1, Lch/qos/logback/core/joran/event/SaxEvent;->qName:Ljava/lang/String;

    invoke-direct {p0, v0, v1, p1}, Lch/qos/logback/core/joran/spi/Interpreter;->endElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public getApplicableActionList(Lch/qos/logback/core/joran/spi/ElementPath;Lorg/xml/sax/Attributes;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lch/qos/logback/core/joran/spi/ElementPath;",
            "Lorg/xml/sax/Attributes;",
            ")",
            "Ljava/util/List<",
            "Lch/qos/logback/core/joran/action/Action;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/Interpreter;->ruleStore:Lch/qos/logback/core/joran/spi/RuleStore;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lch/qos/logback/core/joran/spi/RuleStore;->matchActions(Lch/qos/logback/core/joran/spi/ElementPath;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/Interpreter;->interpretationContext:Lch/qos/logback/core/joran/spi/InterpretationContext;

    .line 10
    .line 11
    invoke-virtual {p0, p1, p2, v0}, Lch/qos/logback/core/joran/spi/Interpreter;->lookupImplicitAction(Lch/qos/logback/core/joran/spi/ElementPath;Lorg/xml/sax/Attributes;Lch/qos/logback/core/joran/spi/InterpretationContext;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public getEventPlayer()Lch/qos/logback/core/joran/spi/EventPlayer;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/Interpreter;->eventPlayer:Lch/qos/logback/core/joran/spi/EventPlayer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getExecutionContext()Lch/qos/logback/core/joran/spi/InterpretationContext;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lch/qos/logback/core/joran/spi/Interpreter;->getInterpretationContext()Lch/qos/logback/core/joran/spi/InterpretationContext;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getInterpretationContext()Lch/qos/logback/core/joran/spi/InterpretationContext;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/Interpreter;->interpretationContext:Lch/qos/logback/core/joran/spi/InterpretationContext;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLocator()Lorg/xml/sax/Locator;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/Interpreter;->locator:Lorg/xml/sax/Locator;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRuleStore()Lch/qos/logback/core/joran/spi/RuleStore;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/Interpreter;->ruleStore:Lch/qos/logback/core/joran/spi/RuleStore;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTagName(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ge v0, v1, :cond_1

    .line 9
    .line 10
    :cond_0
    move-object p1, p2

    .line 11
    :cond_1
    return-object p1
.end method

.method public lookupImplicitAction(Lch/qos/logback/core/joran/spi/ElementPath;Lorg/xml/sax/Attributes;Lch/qos/logback/core/joran/spi/InterpretationContext;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lch/qos/logback/core/joran/spi/ElementPath;",
            "Lorg/xml/sax/Attributes;",
            "Lch/qos/logback/core/joran/spi/InterpretationContext;",
            ")",
            "Ljava/util/List<",
            "Lch/qos/logback/core/joran/action/Action;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/Interpreter;->implicitActions:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_1

    .line 9
    .line 10
    iget-object v2, p0, Lch/qos/logback/core/joran/spi/Interpreter;->implicitActions:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Lch/qos/logback/core/joran/action/ImplicitAction;

    .line 17
    .line 18
    invoke-virtual {v2, p1, p2, p3}, Lch/qos/logback/core/joran/action/ImplicitAction;->isApplicable(Lch/qos/logback/core/joran/spi/ElementPath;Lorg/xml/sax/Attributes;Lch/qos/logback/core/joran/spi/InterpretationContext;)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    new-instance p1, Ljava/util/ArrayList;

    .line 25
    .line 26
    const/4 p2, 0x1

    .line 27
    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    return-object p1

    .line 34
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 p1, 0x0

    .line 38
    return-object p1
.end method

.method public setDocumentLocator(Lorg/xml/sax/Locator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/core/joran/spi/Interpreter;->locator:Lorg/xml/sax/Locator;

    .line 2
    .line 3
    return-void
.end method

.method public setInterpretationContextPropertiesMap(Ljava/util/Map;)V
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
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/Interpreter;->interpretationContext:Lch/qos/logback/core/joran/spi/InterpretationContext;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lch/qos/logback/core/joran/spi/InterpretationContext;->setPropertiesMap(Ljava/util/Map;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public startDocument()V
    .locals 0

    .line 1
    return-void
.end method

.method public startElement(Lch/qos/logback/core/joran/event/StartEvent;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lch/qos/logback/core/joran/event/SaxEvent;->getLocator()Lorg/xml/sax/Locator;

    move-result-object v0

    invoke-virtual {p0, v0}, Lch/qos/logback/core/joran/spi/Interpreter;->setDocumentLocator(Lorg/xml/sax/Locator;)V

    iget-object v0, p1, Lch/qos/logback/core/joran/event/SaxEvent;->namespaceURI:Ljava/lang/String;

    iget-object v1, p1, Lch/qos/logback/core/joran/event/SaxEvent;->localName:Ljava/lang/String;

    iget-object v2, p1, Lch/qos/logback/core/joran/event/SaxEvent;->qName:Ljava/lang/String;

    iget-object p1, p1, Lch/qos/logback/core/joran/event/StartEvent;->attributes:Lorg/xml/sax/Attributes;

    invoke-direct {p0, v0, v1, v2, p1}, Lch/qos/logback/core/joran/spi/Interpreter;->startElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/xml/sax/Attributes;)V

    return-void
.end method
