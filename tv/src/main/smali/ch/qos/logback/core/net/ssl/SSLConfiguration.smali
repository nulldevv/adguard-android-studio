.class public Lch/qos/logback/core/net/ssl/SSLConfiguration;
.super Lch/qos/logback/core/net/ssl/SSLContextFactoryBean;


# instance fields
.field private parameters:Lch/qos/logback/core/net/ssl/SSLParametersConfiguration;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/net/ssl/SSLContextFactoryBean;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getParameters()Lch/qos/logback/core/net/ssl/SSLParametersConfiguration;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/net/ssl/SSLConfiguration;->parameters:Lch/qos/logback/core/net/ssl/SSLParametersConfiguration;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lch/qos/logback/core/net/ssl/SSLParametersConfiguration;

    .line 6
    .line 7
    invoke-direct {v0}, Lch/qos/logback/core/net/ssl/SSLParametersConfiguration;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lch/qos/logback/core/net/ssl/SSLConfiguration;->parameters:Lch/qos/logback/core/net/ssl/SSLParametersConfiguration;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lch/qos/logback/core/net/ssl/SSLConfiguration;->parameters:Lch/qos/logback/core/net/ssl/SSLParametersConfiguration;

    .line 13
    .line 14
    return-object v0
.end method

.method public setParameters(Lch/qos/logback/core/net/ssl/SSLParametersConfiguration;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/core/net/ssl/SSLConfiguration;->parameters:Lch/qos/logback/core/net/ssl/SSLParametersConfiguration;

    .line 2
    .line 3
    return-void
.end method
