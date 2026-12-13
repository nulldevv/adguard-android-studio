.class public abstract Lch/qos/logback/core/hook/ShutdownHookBase;
.super Lch/qos/logback/core/spi/ContextAwareBase;

# interfaces
.implements Lch/qos/logback/core/hook/ShutdownHook;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/spi/ContextAwareBase;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public stop()V
    .locals 2

    .line 1
    const-string v0, "Logback context being closed via shutdown hook"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addInfo(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lch/qos/logback/core/spi/ContextAwareBase;->getContext()Lch/qos/logback/core/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    instance-of v1, v0, Lch/qos/logback/core/ContextBase;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    check-cast v0, Lch/qos/logback/core/ContextBase;

    .line 15
    .line 16
    invoke-virtual {v0}, Lch/qos/logback/core/ContextBase;->stop()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
