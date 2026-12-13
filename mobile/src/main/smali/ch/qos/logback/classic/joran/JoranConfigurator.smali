.class public Lch/qos/logback/classic/joran/JoranConfigurator;
.super Lch/qos/logback/core/joran/JoranConfiguratorBase;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lch/qos/logback/core/joran/JoranConfiguratorBase<",
        "Lch/qos/logback/classic/spi/ILoggingEvent;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/joran/JoranConfiguratorBase;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public addDefaultNestedComponentRegistryRules(Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lch/qos/logback/classic/util/DefaultNestedComponentRules;->addDefaultNestedComponentRegistryRules(Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public addInstanceRules(Lch/qos/logback/core/joran/spi/RuleStore;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lch/qos/logback/core/joran/JoranConfiguratorBase;->addInstanceRules(Lch/qos/logback/core/joran/spi/RuleStore;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 5
    .line 6
    const-string v1, "configuration"

    .line 7
    .line 8
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lch/qos/logback/classic/joran/action/ConfigurationAction;

    .line 12
    .line 13
    invoke-direct {v1}, Lch/qos/logback/classic/joran/action/ConfigurationAction;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 17
    .line 18
    .line 19
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 20
    .line 21
    const-string v1, "configuration/contextName"

    .line 22
    .line 23
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance v1, Lch/qos/logback/classic/joran/action/ContextNameAction;

    .line 27
    .line 28
    invoke-direct {v1}, Lch/qos/logback/classic/joran/action/ContextNameAction;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 32
    .line 33
    .line 34
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 35
    .line 36
    const-string v1, "configuration/contextListener"

    .line 37
    .line 38
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    new-instance v1, Lch/qos/logback/classic/joran/action/LoggerContextListenerAction;

    .line 42
    .line 43
    invoke-direct {v1}, Lch/qos/logback/classic/joran/action/LoggerContextListenerAction;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 47
    .line 48
    .line 49
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 50
    .line 51
    const-string v1, "configuration/appender/sift"

    .line 52
    .line 53
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    new-instance v1, Lch/qos/logback/classic/sift/SiftAction;

    .line 57
    .line 58
    invoke-direct {v1}, Lch/qos/logback/classic/sift/SiftAction;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 62
    .line 63
    .line 64
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 65
    .line 66
    const-string v1, "configuration/appender/sift/*"

    .line 67
    .line 68
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    new-instance v1, Lch/qos/logback/core/joran/action/NOPAction;

    .line 72
    .line 73
    invoke-direct {v1}, Lch/qos/logback/core/joran/action/NOPAction;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 77
    .line 78
    .line 79
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 80
    .line 81
    const-string v1, "configuration/logger"

    .line 82
    .line 83
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    new-instance v1, Lch/qos/logback/classic/joran/action/LoggerAction;

    .line 87
    .line 88
    invoke-direct {v1}, Lch/qos/logback/classic/joran/action/LoggerAction;-><init>()V

    .line 89
    .line 90
    .line 91
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 92
    .line 93
    .line 94
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 95
    .line 96
    const-string v1, "configuration/logger/level"

    .line 97
    .line 98
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    new-instance v1, Lch/qos/logback/classic/joran/action/LevelAction;

    .line 102
    .line 103
    invoke-direct {v1}, Lch/qos/logback/classic/joran/action/LevelAction;-><init>()V

    .line 104
    .line 105
    .line 106
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 107
    .line 108
    .line 109
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 110
    .line 111
    const-string v1, "configuration/root"

    .line 112
    .line 113
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    new-instance v1, Lch/qos/logback/classic/joran/action/RootLoggerAction;

    .line 117
    .line 118
    invoke-direct {v1}, Lch/qos/logback/classic/joran/action/RootLoggerAction;-><init>()V

    .line 119
    .line 120
    .line 121
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 122
    .line 123
    .line 124
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 125
    .line 126
    const-string v1, "configuration/root/level"

    .line 127
    .line 128
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    new-instance v1, Lch/qos/logback/classic/joran/action/LevelAction;

    .line 132
    .line 133
    invoke-direct {v1}, Lch/qos/logback/classic/joran/action/LevelAction;-><init>()V

    .line 134
    .line 135
    .line 136
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 137
    .line 138
    .line 139
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 140
    .line 141
    const-string v1, "configuration/logger/appender-ref"

    .line 142
    .line 143
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    new-instance v1, Lch/qos/logback/core/joran/action/AppenderRefAction;

    .line 147
    .line 148
    invoke-direct {v1}, Lch/qos/logback/core/joran/action/AppenderRefAction;-><init>()V

    .line 149
    .line 150
    .line 151
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 152
    .line 153
    .line 154
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 155
    .line 156
    const-string v1, "configuration/root/appender-ref"

    .line 157
    .line 158
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    new-instance v1, Lch/qos/logback/core/joran/action/AppenderRefAction;

    .line 162
    .line 163
    invoke-direct {v1}, Lch/qos/logback/core/joran/action/AppenderRefAction;-><init>()V

    .line 164
    .line 165
    .line 166
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 167
    .line 168
    .line 169
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 170
    .line 171
    const-string v1, "configuration/include"

    .line 172
    .line 173
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    new-instance v1, Lch/qos/logback/core/joran/action/IncludeAction;

    .line 177
    .line 178
    invoke-direct {v1}, Lch/qos/logback/core/joran/action/IncludeAction;-><init>()V

    .line 179
    .line 180
    .line 181
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 182
    .line 183
    .line 184
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 185
    .line 186
    const-string v1, "configuration/includes"

    .line 187
    .line 188
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    new-instance v1, Lch/qos/logback/classic/joran/action/FindIncludeAction;

    .line 192
    .line 193
    invoke-direct {v1}, Lch/qos/logback/classic/joran/action/FindIncludeAction;-><init>()V

    .line 194
    .line 195
    .line 196
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 197
    .line 198
    .line 199
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 200
    .line 201
    const-string v1, "configuration/includes/include"

    .line 202
    .line 203
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    new-instance v1, Lch/qos/logback/classic/joran/action/ConditionalIncludeAction;

    .line 207
    .line 208
    invoke-direct {v1}, Lch/qos/logback/classic/joran/action/ConditionalIncludeAction;-><init>()V

    .line 209
    .line 210
    .line 211
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 212
    .line 213
    .line 214
    new-instance v0, Lch/qos/logback/core/joran/spi/ElementSelector;

    .line 215
    .line 216
    const-string v1, "configuration/receiver"

    .line 217
    .line 218
    invoke-direct {v0, v1}, Lch/qos/logback/core/joran/spi/ElementSelector;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    new-instance v1, Lch/qos/logback/classic/joran/action/ReceiverAction;

    .line 222
    .line 223
    invoke-direct {v1}, Lch/qos/logback/classic/joran/action/ReceiverAction;-><init>()V

    .line 224
    .line 225
    .line 226
    invoke-interface {p1, v0, v1}, Lch/qos/logback/core/joran/spi/RuleStore;->addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V

    .line 227
    .line 228
    .line 229
    return-void
.end method
