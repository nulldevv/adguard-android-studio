.class public abstract Lch/qos/logback/core/joran/JoranConfiguratorBase;
.super Lch/qos/logback/core/joran/GenericConfigurator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lch/qos/logback/core/joran/GenericConfigurator;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/joran/GenericConfigurator;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public addImplicitRules(Lch/qos/logback/core/joran/spi/Interpreter;)V
    .locals 2

    .line 1
    new-instance v0, Lch/qos/logback/core/joran/action/NestedComplexPropertyIA;

    .line 2
    .line 3
    invoke-direct {v0}, Lch/qos/logback/core/joran/action/NestedComplexPropertyIA;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lch/qos/logback/core/spi/ContextAwareBase;->context:Lch/qos/logback/core/Context;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lch/qos/logback/core/spi/ContextAwareBase;->setContext(Lch/qos/logback/core/Context;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lch/qos/logback/core/joran/spi/Interpreter;->addImplicitAction(Lch/qos/logback/core/joran/action/ImplicitAction;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Lch/qos/logback/core/joran/action/NestedBasicPropertyIA;

    .line 15
    .line 16
    invoke-direct {v0}, Lch/qos/logback/core/joran/action/NestedBasicPropertyIA;-><init>()V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lch/qos/logback/core/spi/ContextAwareBase;->context:Lch/qos/logback/core/Context;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lch/qos/logback/core/spi/ContextAwareBase;->setContext(Lch/qos/logback/core/Context;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lch/qos/logback/core/joran/spi/Interpreter;->addImplicitAction(Lch/qos/logback/core/joran/action/ImplicitAction;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public addInstanceRules(Lch/qos/logback/core/joran/spi/RuleStore;)V
    .locals 2

    .line 1
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 2
    .line 3
    const-string v1, "configuration/property"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lch/qos/logback/core/joran/action/PropertyAction;

    .line 9
    .line 10
    invoke-direct {v1}, Lch/qos/logback/core/joran/action/PropertyAction;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 17
    .line 18
    const-string v1, "configuration/substitutionProperty"

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Lch/qos/logback/core/joran/action/PropertyAction;

    .line 24
    .line 25
    invoke-direct {v1}, Lch/qos/logback/core/joran/action/PropertyAction;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 29
    .line 30
    .line 31
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 32
    .line 33
    const-string v1, "configuration/timestamp"

    .line 34
    .line 35
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    new-instance v1, Lch/qos/logback/core/joran/action/TimestampAction;

    .line 39
    .line 40
    invoke-direct {v1}, Lch/qos/logback/core/joran/action/TimestampAction;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 44
    .line 45
    .line 46
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 47
    .line 48
    const-string v1, "configuration/shutdownHook"

    .line 49
    .line 50
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    new-instance v1, Lch/qos/logback/core/joran/action/ShutdownHookAction;

    .line 54
    .line 55
    invoke-direct {v1}, Lch/qos/logback/core/joran/action/ShutdownHookAction;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 59
    .line 60
    .line 61
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 62
    .line 63
    const-string v1, "configuration/define"

    .line 64
    .line 65
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    new-instance v1, Lch/qos/logback/core/joran/action/DefinePropertyAction;

    .line 69
    .line 70
    invoke-direct {v1}, Lch/qos/logback/core/joran/action/DefinePropertyAction;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 74
    .line 75
    .line 76
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 77
    .line 78
    const-string v1, "configuration/conversionRule"

    .line 79
    .line 80
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    new-instance v1, Lch/qos/logback/core/joran/action/ConversionRuleAction;

    .line 84
    .line 85
    invoke-direct {v1}, Lch/qos/logback/core/joran/action/ConversionRuleAction;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 89
    .line 90
    .line 91
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 92
    .line 93
    const-string v1, "configuration/statusListener"

    .line 94
    .line 95
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    new-instance v1, Lch/qos/logback/core/joran/action/StatusListenerAction;

    .line 99
    .line 100
    invoke-direct {v1}, Lch/qos/logback/core/joran/action/StatusListenerAction;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 104
    .line 105
    .line 106
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 107
    .line 108
    const-string v1, "configuration/appender"

    .line 109
    .line 110
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    new-instance v1, Lch/qos/logback/core/joran/action/AppenderAction;

    .line 114
    .line 115
    invoke-direct {v1}, Lch/qos/logback/core/joran/action/AppenderAction;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 119
    .line 120
    .line 121
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 122
    .line 123
    const-string v1, "configuration/appender/appender-ref"

    .line 124
    .line 125
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    new-instance v1, Lch/qos/logback/core/joran/action/AppenderRefAction;

    .line 129
    .line 130
    invoke-direct {v1}, Lch/qos/logback/core/joran/action/AppenderRefAction;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 134
    .line 135
    .line 136
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 137
    .line 138
    const-string v1, "configuration/newRule"

    .line 139
    .line 140
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    new-instance v1, Lch/qos/logback/core/joran/action/NewRuleAction;

    .line 144
    .line 145
    invoke-direct {v1}, Lch/qos/logback/core/joran/action/NewRuleAction;-><init>()V

    .line 146
    .line 147
    .line 148
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 149
    .line 150
    .line 151
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 152
    .line 153
    const-string v1, "*/param"

    .line 154
    .line 155
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    new-instance v1, Lch/qos/logback/core/joran/action/ParamAction;

    .line 159
    .line 160
    invoke-direct {v1}, Lch/qos/logback/core/joran/action/ParamAction;-><init>()V

    .line 161
    .line 162
    .line 163
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 164
    .line 165
    .line 166
    return-void
.end method

.method public buildInterpreter()V
    .locals 3

    .line 1
    invoke-super {p0}, Lch/qos/logback/core/joran/GenericConfigurator;->buildInterpreter()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lch/qos/logback/core/joran/GenericConfigurator;->interpreter:Lch/qos/logback/core/joran/spi/Interpreter;

    .line 5
    .line 6
    invoke-virtual {v0}, Lch/qos/logback/core/joran/spi/Interpreter;->getInterpretationContext()Lch/qos/logback/core/joran/spi/InterpretationContext;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lch/qos/logback/core/joran/spi/InterpretationContext;->getObjectMap()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v2, "APPENDER_BAG"

    .line 20
    .line 21
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public getErrorList()Ljava/util/List;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public getInterpretationContext()Lch/qos/logback/core/joran/spi/InterpretationContext;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/joran/GenericConfigurator;->interpreter:Lch/qos/logback/core/joran/spi/Interpreter;

    .line 2
    .line 3
    invoke-virtual {v0}, Lch/qos/logback/core/joran/spi/Interpreter;->getInterpretationContext()Lch/qos/logback/core/joran/spi/InterpretationContext;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
