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
    const-string/jumbo v1, "ssl"

    .line 4
    .line 5
    .line 6
    const-class v2, Lch/qos/logback/core/net/ssl/SSLConfiguration;

    .line 7
    .line 8
    invoke-virtual {p0, v0, v1, v2}, Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;->add(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "parameters"

    .line 12
    .line 13
    const-class v1, Lch/qos/logback/core/net/ssl/SSLParametersConfiguration;

    .line 14
    .line 15
    invoke-virtual {p0, v2, v0, v1}, Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;->add(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "keyStore"

    .line 19
    .line 20
    const-class v1, Lch/qos/logback/core/net/ssl/KeyStoreFactoryBean;

    .line 21
    .line 22
    invoke-virtual {p0, v2, v0, v1}, Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;->add(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)V

    .line 23
    .line 24
    .line 25
    const-string/jumbo v0, "trustStore"

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v2, v0, v1}, Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;->add(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "keyManagerFactory"

    .line 32
    .line 33
    const-class v1, Lch/qos/logback/core/net/ssl/KeyManagerFactoryFactoryBean;

    .line 34
    .line 35
    invoke-virtual {p0, v2, v0, v1}, Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;->add(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)V

    .line 36
    .line 37
    .line 38
    const-string/jumbo v0, "trustManagerFactory"

    .line 39
    .line 40
    .line 41
    const-class v1, Lch/qos/logback/core/net/ssl/TrustManagerFactoryFactoryBean;

    .line 42
    .line 43
    invoke-virtual {p0, v2, v0, v1}, Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;->add(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)V

    .line 44
    .line 45
    .line 46
    const-string v0, "secureRandom"

    .line 47
    .line 48
    const-class v1, Lch/qos/logback/core/net/ssl/SecureRandomFactoryBean;

    .line 49
    .line 50
    invoke-virtual {p0, v2, v0, v1}, Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;->add(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method
