.class public Lch/qos/logback/core/net/ssl/SSLNestedComponentRegistryRules;
.super Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static addDefaultNestedComponentRegistryRules(Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;)V
    .locals 3

    .line 1
    const-class v0, Lch/qos/logback/core/net/ssl/SSLComponent;

    .line 2
    .line 3
    const-string v1, "ssl"

    .line 4
    .line 5
    const-class v2, Lch/qos/logback/core/net/ssl/SSLConfiguration;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1, v2}, Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;->add(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "parameters"

    .line 11
    .line 12
    const-class v1, Lch/qos/logback/core/net/ssl/SSLParametersConfiguration;

    .line 13
    .line 14
    invoke-virtual {p0, v2, v0, v1}, Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;->add(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "keyStore"

    .line 18
    .line 19
    const-class v1, Lch/qos/logback/core/net/ssl/KeyStoreFactoryBean;

    .line 20
    .line 21
    invoke-virtual {p0, v2, v0, v1}, Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;->add(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)V

    .line 22
    .line 23
    .line 24
    const-string/jumbo v0, "trustStore"

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v2, v0, v1}, Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;->add(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)V

    .line 28
    .line 29
    .line 30
    const-string v0, "keyManagerFactory"

    .line 31
    .line 32
    const-class v1, Lch/qos/logback/core/net/ssl/KeyManagerFactoryFactoryBean;

    .line 33
    .line 34
    invoke-virtual {p0, v2, v0, v1}, Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;->add(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)V

    .line 35
    .line 36
    .line 37
    const-string/jumbo v0, "trustManagerFactory"

    .line 38
    .line 39
    .line 40
    const-class v1, Lch/qos/logback/core/net/ssl/TrustManagerFactoryFactoryBean;

    .line 41
    .line 42
    invoke-virtual {p0, v2, v0, v1}, Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;->add(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)V

    .line 43
    .line 44
    .line 45
    const-string v0, "secureRandom"

    .line 46
    .line 47
    const-class v1, Lch/qos/logback/core/net/ssl/SecureRandomFactoryBean;

    .line 48
    .line 49
    invoke-virtual {p0, v2, v0, v1}, Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;->add(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method
