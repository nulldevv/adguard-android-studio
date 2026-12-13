.class public Lch/qos/logback/classic/net/server/SSLServerSocketReceiver;
.super Lch/qos/logback/classic/net/server/ServerSocketReceiver;

# interfaces
.implements Lch/qos/logback/core/net/ssl/SSLComponent;


# instance fields
.field private socketFactory:Ljavax/net/ServerSocketFactory;

.field private ssl:Lch/qos/logback/core/net/ssl/SSLConfiguration;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lch/qos/logback/classic/net/server/ServerSocketReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getServerSocketFactory()Ljavax/net/ServerSocketFactory;
    .locals 3

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/net/server/SSLServerSocketReceiver;->socketFactory:Ljavax/net/ServerSocketFactory;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lch/qos/logback/classic/net/server/SSLServerSocketReceiver;->getSsl()Lch/qos/logback/core/net/ssl/SSLConfiguration;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p0}, Lch/qos/logback/core/net/ssl/SSLContextFactoryBean;->createContext(Lch/qos/logback/core/spi/ContextAware;)Ljavax/net/ssl/SSLContext;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0}, Lch/qos/logback/classic/net/server/SSLServerSocketReceiver;->getSsl()Lch/qos/logback/core/net/ssl/SSLConfiguration;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lch/qos/logback/core/net/ssl/SSLConfiguration;->getParameters()Lch/qos/logback/core/net/ssl/SSLParametersConfiguration;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p0}, Lch/qos/logback/core/spi/ContextAwareBase;->getContext()Lch/qos/logback/core/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v1, v2}, Lch/qos/logback/core/spi/ContextAwareBase;->setContext(Lch/qos/logback/core/Context;)V

    .line 26
    .line 27
    .line 28
    new-instance v2, Lch/qos/logback/core/net/ssl/ConfigurableSSLServerSocketFactory;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljavax/net/ssl/SSLContext;->getServerSocketFactory()Ljavax/net/ssl/SSLServerSocketFactory;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-direct {v2, v1, v0}, Lch/qos/logback/core/net/ssl/ConfigurableSSLServerSocketFactory;-><init>(Lch/qos/logback/core/net/ssl/SSLParametersConfiguration;Ljavax/net/ssl/SSLServerSocketFactory;)V

    .line 35
    .line 36
    .line 37
    iput-object v2, p0, Lch/qos/logback/classic/net/server/SSLServerSocketReceiver;->socketFactory:Ljavax/net/ServerSocketFactory;

    .line 38
    .line 39
    :cond_0
    iget-object v0, p0, Lch/qos/logback/classic/net/server/SSLServerSocketReceiver;->socketFactory:Ljavax/net/ServerSocketFactory;

    .line 40
    .line 41
    return-object v0
.end method

.method public getSsl()Lch/qos/logback/core/net/ssl/SSLConfiguration;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/net/server/SSLServerSocketReceiver;->ssl:Lch/qos/logback/core/net/ssl/SSLConfiguration;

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
    iput-object v0, p0, Lch/qos/logback/classic/net/server/SSLServerSocketReceiver;->ssl:Lch/qos/logback/core/net/ssl/SSLConfiguration;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lch/qos/logback/classic/net/server/SSLServerSocketReceiver;->ssl:Lch/qos/logback/core/net/ssl/SSLConfiguration;

    .line 13
    .line 14
    return-object v0
.end method

.method public setSsl(Lch/qos/logback/core/net/ssl/SSLConfiguration;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/net/server/SSLServerSocketReceiver;->ssl:Lch/qos/logback/core/net/ssl/SSLConfiguration;

    .line 2
    .line 3
    return-void
.end method
