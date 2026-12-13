.class public Lr9/a;
.super Ljava/lang/Object;


# static fields
.field public static d:Ljava/lang/String; = "1.6"

.field public static e:Lr9/a;

.field public static f:Ljava/lang/Object;


# instance fields
.field public a:Z

.field public b:Lch/qos/logback/classic/LoggerContext;

.field public final c:Lch/qos/logback/classic/util/ContextSelectorStaticBinder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lr9/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lr9/a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lr9/a;->e:Lr9/a;

    .line 7
    .line 8
    new-instance v1, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lr9/a;->f:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-virtual {v0}, Lr9/a;->d()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lr9/a;->a:Z

    .line 6
    .line 7
    new-instance v0, Lch/qos/logback/classic/LoggerContext;

    .line 8
    .line 9
    invoke-direct {v0}, Lch/qos/logback/classic/LoggerContext;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lr9/a;->b:Lch/qos/logback/classic/LoggerContext;

    .line 13
    .line 14
    invoke-static {}, Lch/qos/logback/classic/util/ContextSelectorStaticBinder;->getSingleton()Lch/qos/logback/classic/util/ContextSelectorStaticBinder;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lr9/a;->c:Lch/qos/logback/classic/util/ContextSelectorStaticBinder;

    .line 19
    .line 20
    iget-object v0, p0, Lr9/a;->b:Lch/qos/logback/classic/LoggerContext;

    .line 21
    .line 22
    const-string v1, "default"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lch/qos/logback/classic/LoggerContext;->setName(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static c()Lr9/a;
    .locals 1

    .line 1
    sget-object v0, Lr9/a;->e:Lr9/a;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a()Lo9/a;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lr9/a;->a:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lr9/a;->b:Lch/qos/logback/classic/LoggerContext;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, Lr9/a;->c:Lch/qos/logback/classic/util/ContextSelectorStaticBinder;

    .line 9
    .line 10
    invoke-virtual {v0}, Lch/qos/logback/classic/util/ContextSelectorStaticBinder;->getContextSelector()Lch/qos/logback/classic/selector/ContextSelector;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lr9/a;->c:Lch/qos/logback/classic/util/ContextSelectorStaticBinder;

    .line 17
    .line 18
    invoke-virtual {v0}, Lch/qos/logback/classic/util/ContextSelectorStaticBinder;->getContextSelector()Lch/qos/logback/classic/selector/ContextSelector;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Lch/qos/logback/classic/selector/ContextSelector;->getLoggerContext()Lch/qos/logback/classic/LoggerContext;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0

    .line 27
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string v1, "contextSelector cannot be null. See also http://logback.qos.ch/codes.html#null_CS"

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0
.end method

.method public b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lr9/a;->c:Lch/qos/logback/classic/util/ContextSelectorStaticBinder;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public d()V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lch/qos/logback/classic/util/ContextInitializer;

    .line 2
    .line 3
    iget-object v1, p0, Lr9/a;->b:Lch/qos/logback/classic/LoggerContext;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lch/qos/logback/classic/util/ContextInitializer;-><init>(Lch/qos/logback/classic/LoggerContext;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lch/qos/logback/classic/util/ContextInitializer;->autoConfig()V
    :try_end_0
    .catch Lch/qos/logback/core/joran/spi/JoranException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    goto :goto_1

    .line 14
    :catch_1
    move-exception v0

    .line 15
    :try_start_1
    const-string v1, "Failed to auto configure default logger context"

    .line 16
    .line 17
    invoke-static {v1, v0}, Lq9/l;->d(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    iget-object v0, p0, Lr9/a;->b:Lch/qos/logback/classic/LoggerContext;

    .line 21
    .line 22
    invoke-static {v0}, Lch/qos/logback/core/status/StatusUtil;->contextHasStatusListener(Lch/qos/logback/core/Context;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    iget-object v0, p0, Lr9/a;->b:Lch/qos/logback/classic/LoggerContext;

    .line 29
    .line 30
    invoke-static {v0}, Lch/qos/logback/core/util/StatusPrinter;->printInCaseOfErrorsOrWarnings(Lch/qos/logback/core/Context;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object v0, p0, Lr9/a;->c:Lch/qos/logback/classic/util/ContextSelectorStaticBinder;

    .line 34
    .line 35
    iget-object v1, p0, Lr9/a;->b:Lch/qos/logback/classic/LoggerContext;

    .line 36
    .line 37
    sget-object v2, Lr9/a;->f:Ljava/lang/Object;

    .line 38
    .line 39
    invoke-virtual {v0, v1, v2}, Lch/qos/logback/classic/util/ContextSelectorStaticBinder;->init(Lch/qos/logback/classic/LoggerContext;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    iput-boolean v0, p0, Lr9/a;->a:Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v2, "Failed to instantiate ["

    .line 52
    .line 53
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-class v2, Lch/qos/logback/classic/LoggerContext;

    .line 57
    .line 58
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v2, "]"

    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-static {v1, v0}, Lq9/l;->d(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    :goto_2
    return-void
.end method
