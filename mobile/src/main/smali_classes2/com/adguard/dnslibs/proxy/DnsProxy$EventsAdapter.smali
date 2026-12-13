.class Lcom/adguard/dnslibs/proxy/DnsProxy$EventsAdapter;
.super Ljava/lang/Object;
.source "DnsProxy.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/dnslibs/proxy/DnsProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "EventsAdapter"
.end annotation


# static fields
.field private static final log:Lcom/adguard/dnslibs/proxy/DnsProxy$Logger;


# instance fields
.field private final certificateFactory:Ljava/security/cert/CertificateFactory;

.field private final trustManager:Ljavax/net/ssl/X509TrustManager;

.field private final userEvents:Lcom/adguard/dnslibs/proxy/DnsProxyEvents;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/dnslibs/proxy/DnsProxy$EventsAdapter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/dnslibs/proxy/DnsProxy;->getLogger(Ljava/lang/Class;)Lcom/adguard/dnslibs/proxy/DnsProxy$Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$EventsAdapter;->log:Lcom/adguard/dnslibs/proxy/DnsProxy$Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/adguard/dnslibs/proxy/DnsProxyEvents;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxy$EventsAdapter;->userEvents:Lcom/adguard/dnslibs/proxy/DnsProxyEvents;

    .line 5
    .line 6
    :try_start_0
    const-string p1, "X.509"

    .line 7
    .line 8
    invoke-static {p1}, Ljava/security/cert/CertificateFactory;->getInstance(Ljava/lang/String;)Ljava/security/cert/CertificateFactory;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxy$EventsAdapter;->certificateFactory:Ljava/security/cert/CertificateFactory;

    .line 13
    .line 14
    const-string p1, "AndroidCAStore"

    .line 15
    .line 16
    invoke-static {p1}, Ljava/security/KeyStore;->getInstance(Ljava/lang/String;)Ljava/security/KeyStore;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0}, Ljava/security/KeyStore;->load(Ljava/security/KeyStore$LoadStoreParameter;)V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Ljavax/net/ssl/TrustManagerFactory;->getDefaultAlgorithm()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Ljavax/net/ssl/TrustManagerFactory;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/TrustManagerFactory;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0, p1}, Ljavax/net/ssl/TrustManagerFactory;->init(Ljava/security/KeyStore;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljavax/net/ssl/TrustManagerFactory;->getTrustManagers()[Ljavax/net/ssl/TrustManager;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const/4 v0, 0x0

    .line 40
    aget-object p1, p1, v0

    .line 41
    .line 42
    check-cast p1, Ljavax/net/ssl/X509TrustManager;

    .line 43
    .line 44
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxy$EventsAdapter;->trustManager:Ljavax/net/ssl/X509TrustManager;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    return-void

    .line 47
    :catch_0
    move-exception p1

    .line 48
    new-instance v0, Ljava/lang/RuntimeException;

    .line 49
    .line 50
    const-string v1, "Failed to initialize X509 stuff"

    .line 51
    .line 52
    invoke-direct {v0, v1, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    throw v0
.end method

.method private static logHandlerException(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$EventsAdapter;->log:Lcom/adguard/dnslibs/proxy/DnsProxy$Logger;

    .line 2
    .line 3
    const-string v1, "Unexpected exception in event handler: "

    .line 4
    .line 5
    invoke-interface {v0, v1, p0}, Lcom/adguard/dnslibs/proxy/DnsProxy$Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCertificateVerification(Lcom/adguard/dnslibs/proxy/CertificateVerificationEvent;)Ljava/lang/String;
    .locals 5

    .line 1
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/adguard/dnslibs/proxy/DnsProxy$EventsAdapter;->certificateFactory:Ljava/security/cert/CertificateFactory;

    .line 7
    .line 8
    new-instance v2, Ljava/io/ByteArrayInputStream;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/adguard/dnslibs/proxy/CertificateVerificationEvent;->getCertificate()[B

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    invoke-direct {v2, v3}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/security/cert/CertificateFactory;->generateCertificate(Ljava/io/InputStream;)Ljava/security/cert/Certificate;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/security/cert/X509Certificate;

    .line 22
    .line 23
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/adguard/dnslibs/proxy/CertificateVerificationEvent;->getChain()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, [B

    .line 45
    .line 46
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsProxy$EventsAdapter;->certificateFactory:Ljava/security/cert/CertificateFactory;

    .line 47
    .line 48
    new-instance v3, Ljava/io/ByteArrayInputStream;

    .line 49
    .line 50
    invoke-direct {v3, v1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, v3}, Ljava/security/cert/CertificateFactory;->generateCertificate(Ljava/io/InputStream;)Ljava/security/cert/Certificate;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, Ljava/security/cert/X509Certificate;

    .line 58
    .line 59
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :catch_0
    move-exception p1

    .line 64
    goto :goto_1

    .line 65
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 66
    .line 67
    .line 68
    move-result-wide v1

    .line 69
    iget-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsProxy$EventsAdapter;->trustManager:Ljavax/net/ssl/X509TrustManager;

    .line 70
    .line 71
    const/4 v3, 0x0

    .line 72
    new-array v3, v3, [Ljava/security/cert/X509Certificate;

    .line 73
    .line 74
    invoke-interface {v0, v3}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, [Ljava/security/cert/X509Certificate;

    .line 79
    .line 80
    const-string v3, "UNKNOWN"

    .line 81
    .line 82
    invoke-interface {p1, v0, v3}, Ljavax/net/ssl/X509TrustManager;->checkServerTrusted([Ljava/security/cert/X509Certificate;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 86
    .line 87
    .line 88
    move-result-wide v3

    .line 89
    sget-object p1, Lcom/adguard/dnslibs/proxy/DnsProxy$EventsAdapter;->log:Lcom/adguard/dnslibs/proxy/DnsProxy$Logger;

    .line 90
    .line 91
    const-string v0, "Certificate verification took {}ms"

    .line 92
    .line 93
    sub-long/2addr v3, v1

    .line 94
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-interface {p1, v0, v1}, Lcom/adguard/dnslibs/proxy/DnsProxy$Logger;->debug(Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 103
    .line 104
    .line 105
    const/4 p1, 0x0

    .line 106
    return-object p1

    .line 107
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    return-object p1
.end method

.method public onRequestProcessed(Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsProxy$EventsAdapter;->userEvents:Lcom/adguard/dnslibs/proxy/DnsProxyEvents;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/adguard/dnslibs/proxy/DnsProxyEvents;->onRequestProcessed(Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception p1

    .line 10
    invoke-static {p1}, Lcom/adguard/dnslibs/proxy/DnsProxy$EventsAdapter;->logHandlerException(Ljava/lang/Exception;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    :goto_0
    return-void
.end method
