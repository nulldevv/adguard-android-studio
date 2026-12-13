.class Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter$ReconfiguringThread;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ReconfiguringThread"
.end annotation


# instance fields
.field final synthetic this$0:Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;


# direct methods
.method public constructor <init>(Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter$ReconfiguringThread;->this$0:Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private fallbackConfiguration(Lch/qos/logback/classic/LoggerContext;Ljava/util/List;Ljava/net/URL;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lch/qos/logback/classic/LoggerContext;",
            "Ljava/util/List<",
            "Lch/qos/logback/core/joran/event/SaxEvent;",
            ">;",
            "Ljava/net/URL;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Lch/qos/logback/classic/joran/JoranConfigurator;

    .line 2
    .line 3
    invoke-direct {v0}, Lch/qos/logback/classic/joran/JoranConfigurator;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lch/qos/logback/core/spi/ContextAwareBase;->setContext(Lch/qos/logback/core/Context;)V

    .line 7
    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter$ReconfiguringThread;->this$0:Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;

    .line 12
    .line 13
    const-string v2, "Falling back to previously registered safe configuration."

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Lch/qos/logback/core/spi/ContextAwareBase;->addWarn(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :try_start_0
    invoke-virtual {p1}, Lch/qos/logback/classic/LoggerContext;->reset()V

    .line 19
    .line 20
    .line 21
    new-instance v1, Lch/qos/logback/core/android/AndroidContextUtil;

    .line 22
    .line 23
    invoke-direct {v1}, Lch/qos/logback/core/android/AndroidContextUtil;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, p1}, Lch/qos/logback/core/android/AndroidContextUtil;->setupProperties(Lch/qos/logback/classic/LoggerContext;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p1, p3}, Lch/qos/logback/core/joran/GenericConfigurator;->informContextOfURLUsedForConfiguration(Lch/qos/logback/core/Context;Ljava/net/URL;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p2}, Lch/qos/logback/core/joran/GenericConfigurator;->doConfigure(Ljava/util/List;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter$ReconfiguringThread;->this$0:Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;

    .line 36
    .line 37
    const-string p3, "Re-registering previous fallback configuration once more as a fallback configuration point"

    .line 38
    .line 39
    invoke-virtual {p1, p3}, Lch/qos/logback/core/spi/ContextAwareBase;->addInfo(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, p2}, Lch/qos/logback/core/joran/GenericConfigurator;->registerSafeConfiguration(Ljava/util/List;)V
    :try_end_0
    .catch Lch/qos/logback/core/joran/spi/JoranException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catch_0
    move-exception p1

    .line 47
    iget-object p2, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter$ReconfiguringThread;->this$0:Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;

    .line 48
    .line 49
    const-string p3, "Unexpected exception thrown by a configuration considered safe."

    .line 50
    .line 51
    invoke-virtual {p2, p3, p1}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    iget-object p1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter$ReconfiguringThread;->this$0:Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;

    .line 56
    .line 57
    const-string p2, "No previous configuration to fall back on."

    .line 58
    .line 59
    invoke-virtual {p1, p2}, Lch/qos/logback/core/spi/ContextAwareBase;->addWarn(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :goto_0
    return-void
.end method

.method private performXMLConfiguration(Lch/qos/logback/classic/LoggerContext;)V
    .locals 7

    .line 1
    new-instance v0, Lch/qos/logback/classic/joran/JoranConfigurator;

    .line 2
    .line 3
    invoke-direct {v0}, Lch/qos/logback/classic/joran/JoranConfigurator;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lch/qos/logback/core/spi/ContextAwareBase;->setContext(Lch/qos/logback/core/Context;)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Lch/qos/logback/core/status/StatusUtil;

    .line 10
    .line 11
    invoke-direct {v1, p1}, Lch/qos/logback/core/status/StatusUtil;-><init>(Lch/qos/logback/core/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Lch/qos/logback/core/joran/GenericConfigurator;->recallSafeConfiguration()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-static {p1}, Lch/qos/logback/core/joran/util/ConfigurationWatchListUtil;->getMainWatchURL(Lch/qos/logback/core/Context;)Ljava/net/URL;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p1}, Lch/qos/logback/classic/LoggerContext;->reset()V

    .line 23
    .line 24
    .line 25
    new-instance v4, Lch/qos/logback/core/android/AndroidContextUtil;

    .line 26
    .line 27
    invoke-direct {v4}, Lch/qos/logback/core/android/AndroidContextUtil;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v4, p1}, Lch/qos/logback/core/android/AndroidContextUtil;->setupProperties(Lch/qos/logback/classic/LoggerContext;)V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 34
    .line 35
    .line 36
    move-result-wide v4

    .line 37
    :try_start_0
    iget-object v6, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter$ReconfiguringThread;->this$0:Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;

    .line 38
    .line 39
    iget-object v6, v6, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->mainConfigurationURL:Ljava/net/URL;

    .line 40
    .line 41
    invoke-virtual {v0, v6}, Lch/qos/logback/core/joran/GenericConfigurator;->doConfigure(Ljava/net/URL;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v4, v5}, Lch/qos/logback/core/status/StatusUtil;->hasXMLParsingErrors(J)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    invoke-direct {p0, p1, v2, v3}, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter$ReconfiguringThread;->fallbackConfiguration(Lch/qos/logback/classic/LoggerContext;Ljava/util/List;Ljava/net/URL;)V
    :try_end_0
    .catch Lch/qos/logback/core/joran/spi/JoranException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catch_0
    invoke-direct {p0, p1, v2, v3}, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter$ReconfiguringThread;->fallbackConfiguration(Lch/qos/logback/classic/LoggerContext;Ljava/util/List;Ljava/net/URL;)V

    .line 55
    .line 56
    .line 57
    :cond_0
    :goto_0
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter$ReconfiguringThread;->this$0:Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;

    .line 2
    .line 3
    iget-object v1, v0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->mainConfigurationURL:Ljava/net/URL;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    const-string v1, "Due to missing top level configuration file, skipping reconfiguration"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lch/qos/logback/core/spi/ContextAwareBase;->addInfo(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-static {v0}, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->access$000(Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;)Lch/qos/logback/core/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lch/qos/logback/classic/LoggerContext;

    .line 18
    .line 19
    iget-object v1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter$ReconfiguringThread;->this$0:Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;

    .line 20
    .line 21
    new-instance v2, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v3, "Will reset and reconfigure context named ["

    .line 27
    .line 28
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v3, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter$ReconfiguringThread;->this$0:Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;

    .line 32
    .line 33
    invoke-static {v3}, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->access$100(Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;)Lch/qos/logback/core/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-interface {v3}, Lch/qos/logback/core/Context;->getName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v3, "]"

    .line 45
    .line 46
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v1, v2}, Lch/qos/logback/core/spi/ContextAwareBase;->addInfo(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter$ReconfiguringThread;->this$0:Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;

    .line 57
    .line 58
    iget-object v1, v1, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;->mainConfigurationURL:Ljava/net/URL;

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    const-string/jumbo v2, "xml"

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_1

    .line 72
    .line 73
    invoke-direct {p0, v0}, Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter$ReconfiguringThread;->performXMLConfiguration(Lch/qos/logback/classic/LoggerContext;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    return-void
.end method
