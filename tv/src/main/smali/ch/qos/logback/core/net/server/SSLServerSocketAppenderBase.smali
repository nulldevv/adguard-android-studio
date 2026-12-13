.class public abstract Lch/qos/logback/core/net/server/SSLServerSocketAppenderBase;
.super Lch/qos/logback/core/net/server/AbstractServerSocketAppender;

# interfaces
.implements Lch/qos/logback/core/net/ssl/SSLComponent;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lch/qos/logback/core/net/server/AbstractServerSocketAppender<",
        "TE;>;",
        "Lch/qos/logback/core/net/ssl/SSLComponent;"
    }
.end annotation


# instance fields
.field private socketFactory:Ljavax/net/ServerSocketFactory;

.field private ssl:Lch/qos/logback/core/net/ssl/SSLConfiguration;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/net/server/AbstractServerSocketAppender;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getServerSocketFactory()Ljavax/net/ServerSocketFactory;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/net/server/SSLServerSocketAppenderBase;->socketFactory:Ljavax/net/ServerSocketFactory;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSsl()Lch/qos/logback/core/net/ssl/SSLConfiguration;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/net/server/SSLServerSocketAppenderBase;->ssl:Lch/qos/logback/core/net/ssl/SSLConfiguration;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lch/qos/logback/core/net/ssl/SSLConfiguration;

    .line 6
    .line 7
    invoke-direct {v0}, Lch/qos/logback/core/net/ssl/SSLConfiguration;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lch/qos/logback/core/net/server/SSLServerSocketAppenderBase;->ssl:Lch/qos/logback/core/net/ssl/SSLConfiguration;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lch/qos/logback/core/net/server/SSLServerSocketAppenderBase;->ssl:Lch/qos/logback/core/net/ssl/SSLConfiguration;

    .line 13
    .line 14
    return-object v0
.end method

.method public setSsl(Lch/qos/logback/core/net/ssl/SSLConfiguration;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/core/net/server/SSLServerSocketAppenderBase;->ssl:Lch/qos/logback/core/net/ssl/SSLConfiguration;

    .line 2
    .line 3
    return-void
.end method

.method public start()V
    .locals 3

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lch/qos/logback/core/net/server/SSLServerSocketAppenderBase;->getSsl()Lch/qos/logback/core/net/ssl/SSLConfiguration;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lch/qos/logback/core/net/ssl/SSLContextFactoryBean;->createContext(Lch/qos/logback/core/spi/ContextAware;)Ljavax/net/ssl/SSLContext;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Lch/qos/logback/core/net/server/SSLServerSocketAppenderBase;->getSsl()Lch/qos/logback/core/net/ssl/SSLConfiguration;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lch/qos/logback/core/net/ssl/SSLConfiguration;->getParameters()Lch/qos/logback/core/net/ssl/SSLParametersConfiguration;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p0}, Lch/qos/logback/core/spi/ContextAwareBase;->getContext()Lch/qos/logback/core/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Lch/qos/logback/core/spi/ContextAwareBase;->setContext(Lch/qos/logback/core/Context;)V

    .line 22
    .line 23
    .line 24
    new-instance v2, Lch/qos/logback/core/net/ssl/ConfigurableSSLServerSocketFactory;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljavax/net/ssl/SSLContext;->getServerSocketFactory()Ljavax/net/ssl/SSLServerSocketFactory;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-direct {v2, v1, v0}, Lch/qos/logback/core/net/ssl/ConfigurableSSLServerSocketFactory;-><init>(Lch/qos/logback/core/net/ssl/SSLParametersConfiguration;Ljavax/net/ssl/SSLServerSocketFactory;)V

    .line 31
    .line 32
    .line 33
    iput-object v2, p0, Lch/qos/logback/core/net/server/SSLServerSocketAppenderBase;->socketFactory:Ljavax/net/ServerSocketFactory;

    .line 34
    .line 35
    invoke-super {p0}, Lch/qos/logback/core/net/server/AbstractServerSocketAppender;->start()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catch_0
    move-exception v0

    .line 40
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {p0, v1, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    return-void
.end method
