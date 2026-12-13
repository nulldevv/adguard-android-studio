.class public Lcom/adguard/corelibs/proxy/webview/CoreWebClient;
.super Landroid/webkit/WebViewClient;
.source "CoreWebClient.java"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation build Landroidx/annotation/RequiresApi;
    api = 0x18
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;,
        Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;,
        Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;,
        Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AttachmentsManager;,
        Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;,
        Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AuthInfo;
    }
.end annotation


# instance fields
.field private final MAX_REDIRECTS:I

.field private attachmentIdCounter:I

.field private final attachmentsManagers:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroid/webkit/WebView;",
            "Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AttachmentsManager;",
            ">;"
        }
    .end annotation
.end field

.field private lastAuthorization:Landroid/util/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AuthInfo;",
            ">;"
        }
    .end annotation
.end field

.field private final lastAuthorizationLock:Ljava/lang/Object;

.field private nativePtr:J

.field private final nativePtrLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

.field private final postDataMap:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/Integer;",
            "[B>;"
        }
    .end annotation
.end field

.field private proxyFilter:Lcom/adguard/corelibs/proxy/ProxyFilter;

.field public final serviceWorkerClient:Landroid/webkit/ServiceWorkerClient;

.field private settings:Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;

.field private final viewInfoByView:Ljava/util/WeakHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/WeakHashMap<",
            "Landroid/webkit/WebView;",
            "Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->nativePtrLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 10
    .line 11
    new-instance v1, Ljava/util/WeakHashMap;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/util/WeakHashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->attachmentsManagers:Ljava/util/Map;

    .line 17
    .line 18
    new-instance v1, Ljava/lang/Object;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->lastAuthorizationLock:Ljava/lang/Object;

    .line 24
    .line 25
    new-instance v1, Ljava/util/WeakHashMap;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/util/WeakHashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->viewInfoByView:Ljava/util/WeakHashMap;

    .line 31
    .line 32
    const/16 v1, 0x14

    .line 33
    .line 34
    iput v1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->MAX_REDIRECTS:I

    .line 35
    .line 36
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 37
    .line 38
    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object v1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->postDataMap:Ljava/util/concurrent/ConcurrentHashMap;

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    iput v1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->attachmentIdCounter:I

    .line 45
    .line 46
    new-instance v1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$1;

    .line 47
    .line 48
    invoke-direct {v1, p0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$1;-><init>(Lcom/adguard/corelibs/proxy/webview/CoreWebClient;)V

    .line 49
    .line 50
    .line 51
    iput-object v1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->serviceWorkerClient:Landroid/webkit/ServiceWorkerClient;

    .line 52
    .line 53
    iput-object p2, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->proxyFilter:Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 54
    .line 55
    iput-object p3, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->settings:Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;

    .line 56
    .line 57
    new-instance p2, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;

    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-direct {p2, v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;-><init>(Ljava/util/concurrent/locks/Lock;)V

    .line 64
    .line 65
    .line 66
    :try_start_0
    invoke-static {}, Lcom/adguard/corelibs/proxy/ProxyUtils;->getCertificates()[[B

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-static {p1, v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->init(I[[B)J

    .line 71
    .line 72
    .line 73
    move-result-wide v0

    .line 74
    iput-wide v0, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->nativePtr:J

    .line 75
    .line 76
    iget-object p1, p3, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;->outboundProxyConfig:Lcom/adguard/corelibs/network/OutboundProxyConfig;

    .line 77
    .line 78
    invoke-virtual {p0, p1}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->setOutboundProxyConfig(Lcom/adguard/corelibs/network/OutboundProxyConfig;)V

    .line 79
    .line 80
    .line 81
    iget-wide v0, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->nativePtr:J

    .line 82
    .line 83
    iget p1, p3, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;->localDnsProxyTcpPort:I

    .line 84
    .line 85
    invoke-static {v0, v1, p1}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->setDnsProxyPort(JI)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 86
    .line 87
    .line 88
    invoke-virtual {p2}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;->close()V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :catchall_0
    move-exception p1

    .line 93
    :try_start_1
    invoke-virtual {p2}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :catchall_1
    move-exception p2

    .line 98
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 99
    .line 100
    .line 101
    :goto_0
    throw p1
.end method

.method public static synthetic B(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->lambda$shouldInterceptRequest$1(Landroid/webkit/WebView;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$008(Lcom/adguard/corelibs/proxy/webview/CoreWebClient;)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->attachmentIdCounter:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    iput v1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->attachmentIdCounter:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic access$100(Lcom/adguard/corelibs/proxy/webview/CoreWebClient;)Ljava/util/concurrent/ConcurrentHashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->postDataMap:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method private static native close(J)V
.end method

.method private computeRedirectUrl(Lcom/adguard/corelibs/proxy/HttpHeaders;Lcom/adguard/corelibs/proxy/HttpHeaders;)Landroid/net/Uri;
    .locals 3

    .line 1
    invoke-virtual {p2}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getStatus()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x12c

    .line 6
    .line 7
    if-lt v0, v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p2}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getStatus()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/16 v1, 0x18f

    .line 14
    .line 15
    if-gt v0, v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getHeaders()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lcom/adguard/corelibs/proxy/HttpHeader;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/HttpHeader;->getName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const-string v2, "location"

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_0

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/HttpHeader;->getValue()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p0, p1, v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->resolveUri(Lcom/adguard/corelibs/proxy/HttpHeaders;Ljava/lang/String;)Landroid/net/Uri;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-eqz v0, :cond_0

    .line 58
    .line 59
    return-object v0

    .line 60
    :cond_1
    const/4 p1, 0x0

    .line 61
    return-object p1
.end method

.method private convertHttpHeadersToMap(Lcom/adguard/corelibs/proxy/HttpHeaders;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/corelibs/proxy/HttpHeaders;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getHeaders()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/adguard/corelibs/proxy/HttpHeader;

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/HttpHeader;->getName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const-string v3, "Content-Type"

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/HttpHeader;->getName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-interface {v0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_1

    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/HttpHeader;->getName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    new-instance v3, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/HttpHeader;->getName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v4, ", "

    .line 72
    .line 73
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/HttpHeader;->getValue()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_1
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/HttpHeader;->getName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/HttpHeader;->getValue()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_2
    return-object v0
.end method

.method private convertRequestToHttpHeaders(Landroid/webkit/WebResourceRequest;Landroid/net/Uri;)Lcom/adguard/corelibs/proxy/HttpHeaders;
    .locals 11

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-interface {p1}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    :goto_0
    invoke-virtual {p2}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p2}, Landroid/net/Uri;->getQuery()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v0, "?"

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2}, Landroid/net/Uri;->getEncodedQuery()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :cond_1
    move-object v5, v0

    .line 55
    invoke-virtual {p2}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    const/16 v1, 0x40

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/String;->lastIndexOf(I)I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    const/4 v2, -0x1

    .line 69
    const/4 v8, 0x0

    .line 70
    if-eq v1, v2, :cond_2

    .line 71
    .line 72
    const/4 v2, 0x0

    .line 73
    invoke-virtual {v0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    add-int/lit8 v1, v1, 0x1

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    move-object v9, v2

    .line 84
    goto :goto_1

    .line 85
    :cond_2
    move-object v9, v8

    .line 86
    :goto_1
    new-instance v10, Lcom/adguard/corelibs/proxy/HttpHeaders;

    .line 87
    .line 88
    invoke-interface {p1}, Landroid/webkit/WebResourceRequest;->getMethod()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {p2}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    const/4 v6, 0x0

    .line 97
    const/4 v7, 0x0

    .line 98
    move-object v1, v10

    .line 99
    move-object v4, v0

    .line 100
    invoke-direct/range {v1 .. v7}, Lcom/adguard/corelibs/proxy/HttpHeaders;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-interface {p1}, Landroid/webkit/WebResourceRequest;->getRequestHeaders()Ljava/util/Map;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-eqz v1, :cond_3

    .line 120
    .line 121
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    check-cast v1, Ljava/util/Map$Entry;

    .line 126
    .line 127
    invoke-direct {p0, v1}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->processRequestHeaderValue(Ljava/util/Map$Entry;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    new-instance v3, Lcom/adguard/corelibs/proxy/HttpHeader;

    .line 132
    .line 133
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    check-cast v1, Ljava/lang/String;

    .line 138
    .line 139
    invoke-direct {v3, v1, v2}, Lcom/adguard/corelibs/proxy/HttpHeader;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v10, v3}, Lcom/adguard/corelibs/proxy/HttpHeaders;->putHeader(Lcom/adguard/corelibs/proxy/HttpHeader;)V

    .line 143
    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_3
    if-eqz v9, :cond_4

    .line 147
    .line 148
    monitor-enter p0

    .line 149
    :try_start_0
    new-instance p2, Landroid/util/Pair;

    .line 150
    .line 151
    new-instance v1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AuthInfo;

    .line 152
    .line 153
    invoke-direct {v1, v9}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AuthInfo;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-direct {p2, v0, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    iput-object p2, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->lastAuthorization:Landroid/util/Pair;

    .line 160
    .line 161
    monitor-exit p0

    .line 162
    goto :goto_4

    .line 163
    :catchall_0
    move-exception p1

    .line 164
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 165
    throw p1

    .line 166
    :cond_4
    monitor-enter p0

    .line 167
    :try_start_1
    iget-object p2, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->lastAuthorization:Landroid/util/Pair;

    .line 168
    .line 169
    if-eqz p2, :cond_5

    .line 170
    .line 171
    iget-object p2, p2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast p2, Ljava/lang/String;

    .line 174
    .line 175
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result p2

    .line 179
    if-eqz p2, :cond_5

    .line 180
    .line 181
    iget-object p2, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->lastAuthorization:Landroid/util/Pair;

    .line 182
    .line 183
    iget-object p2, p2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 184
    .line 185
    check-cast p2, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AuthInfo;

    .line 186
    .line 187
    iget-object v9, p2, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AuthInfo;->authPart:Ljava/lang/String;

    .line 188
    .line 189
    goto :goto_3

    .line 190
    :catchall_1
    move-exception p1

    .line 191
    goto/16 :goto_5

    .line 192
    .line 193
    :cond_5
    invoke-interface {p1}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    .line 194
    .line 195
    .line 196
    move-result p2

    .line 197
    if-eqz p2, :cond_6

    .line 198
    .line 199
    iput-object v8, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->lastAuthorization:Landroid/util/Pair;

    .line 200
    .line 201
    :cond_6
    :goto_3
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 202
    :goto_4
    if-eqz v9, :cond_7

    .line 203
    .line 204
    new-instance p2, Lcom/adguard/corelibs/proxy/HttpHeader;

    .line 205
    .line 206
    const-string v0, "Authorization"

    .line 207
    .line 208
    new-instance v1, Ljava/lang/StringBuilder;

    .line 209
    .line 210
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 211
    .line 212
    .line 213
    const-string v2, "Basic "

    .line 214
    .line 215
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 219
    .line 220
    invoke-virtual {v9, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    const/4 v3, 0x2

    .line 225
    invoke-static {v2, v3}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    invoke-direct {p2, v0, v1}, Lcom/adguard/corelibs/proxy/HttpHeader;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v10, p2}, Lcom/adguard/corelibs/proxy/HttpHeaders;->putHeader(Lcom/adguard/corelibs/proxy/HttpHeader;)V

    .line 240
    .line 241
    .line 242
    :cond_7
    invoke-interface {p1}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    .line 243
    .line 244
    .line 245
    move-result p1

    .line 246
    if-eqz p1, :cond_8

    .line 247
    .line 248
    new-instance p1, Lcom/adguard/corelibs/proxy/HttpHeader;

    .line 249
    .line 250
    const-string p2, "Pragma"

    .line 251
    .line 252
    const-string v0, "no-cache"

    .line 253
    .line 254
    invoke-direct {p1, p2, v0}, Lcom/adguard/corelibs/proxy/HttpHeader;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v10, p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->putHeader(Lcom/adguard/corelibs/proxy/HttpHeader;)V

    .line 258
    .line 259
    .line 260
    new-instance p1, Lcom/adguard/corelibs/proxy/HttpHeader;

    .line 261
    .line 262
    const-string p2, "Cache-Control"

    .line 263
    .line 264
    const-string v0, "no-cache"

    .line 265
    .line 266
    invoke-direct {p1, p2, v0}, Lcom/adguard/corelibs/proxy/HttpHeader;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v10, p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->putHeader(Lcom/adguard/corelibs/proxy/HttpHeader;)V

    .line 270
    .line 271
    .line 272
    new-instance p1, Lcom/adguard/corelibs/proxy/HttpHeader;

    .line 273
    .line 274
    const-string p2, "Sec-Fetch-Dest"

    .line 275
    .line 276
    const-string v0, "document"

    .line 277
    .line 278
    invoke-direct {p1, p2, v0}, Lcom/adguard/corelibs/proxy/HttpHeader;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v10, p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->putHeader(Lcom/adguard/corelibs/proxy/HttpHeader;)V

    .line 282
    .line 283
    .line 284
    new-instance p1, Lcom/adguard/corelibs/proxy/HttpHeader;

    .line 285
    .line 286
    const-string p2, "Sec-Fetch-Mode"

    .line 287
    .line 288
    const-string v0, "navigate"

    .line 289
    .line 290
    invoke-direct {p1, p2, v0}, Lcom/adguard/corelibs/proxy/HttpHeader;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v10, p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->putHeader(Lcom/adguard/corelibs/proxy/HttpHeader;)V

    .line 294
    .line 295
    .line 296
    new-instance p1, Lcom/adguard/corelibs/proxy/HttpHeader;

    .line 297
    .line 298
    const-string p2, "Sec-Fetch-Site"

    .line 299
    .line 300
    const-string/jumbo v0, "user"

    .line 301
    .line 302
    .line 303
    invoke-direct {p1, p2, v0}, Lcom/adguard/corelibs/proxy/HttpHeader;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v10, p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->putHeader(Lcom/adguard/corelibs/proxy/HttpHeader;)V

    .line 307
    .line 308
    .line 309
    new-instance p1, Lcom/adguard/corelibs/proxy/HttpHeader;

    .line 310
    .line 311
    const-string p2, "Sec-Fetch-User"

    .line 312
    .line 313
    const-string v0, "?1"

    .line 314
    .line 315
    invoke-direct {p1, p2, v0}, Lcom/adguard/corelibs/proxy/HttpHeader;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v10, p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->putHeader(Lcom/adguard/corelibs/proxy/HttpHeader;)V

    .line 319
    .line 320
    .line 321
    new-instance p1, Lcom/adguard/corelibs/proxy/HttpHeader;

    .line 322
    .line 323
    const-string p2, "Accept-Encoding"

    .line 324
    .line 325
    const-string v0, "gzip, deflate, br, zstd"

    .line 326
    .line 327
    invoke-direct {p1, p2, v0}, Lcom/adguard/corelibs/proxy/HttpHeader;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v10, p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->putHeader(Lcom/adguard/corelibs/proxy/HttpHeader;)V

    .line 331
    .line 332
    .line 333
    new-instance p1, Lcom/adguard/corelibs/proxy/HttpHeader;

    .line 334
    .line 335
    const-string p2, "Accept-Language"

    .line 336
    .line 337
    const-string v0, "en-CY,en-US;q=0.9,en;q=0.8"

    .line 338
    .line 339
    invoke-direct {p1, p2, v0}, Lcom/adguard/corelibs/proxy/HttpHeader;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v10, p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->putHeader(Lcom/adguard/corelibs/proxy/HttpHeader;)V

    .line 343
    .line 344
    .line 345
    :cond_8
    return-object v10

    .line 346
    :goto_5
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 347
    throw p1
.end method

.method private static native delete(J)V
.end method

.method private static extractRealm(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "realm=\"([^\"]*)\""

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public static synthetic f(Landroid/webkit/WebView;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->lambda$getViewInfo$4(Landroid/webkit/WebView;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private getHost(Landroid/net/Uri;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    const-string v0, "^.*@"

    .line 9
    .line 10
    const-string v1, ""

    .line 11
    .line 12
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method private getMimeTypeAndCharset(Lcom/adguard/corelibs/proxy/HttpHeaders;)[Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getHeaders()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/adguard/corelibs/proxy/HttpHeader;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/HttpHeader;->getName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "Content-Type"

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/HttpHeader;->getValue()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {p1}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->splitContentType(Ljava/lang/String;)[Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_1
    const/4 p1, 0x2

    .line 43
    new-array p1, p1, [Ljava/lang/String;

    .line 44
    .line 45
    return-object p1
.end method

.method private static native getTooManyRedirectsPage()[B
.end method

.method private native getWebViewAppName()Ljava/lang/String;
.end method

.method private handleHttpAuthentication(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceResponse;)Landroid/webkit/WebResourceResponse;
    .locals 10

    .line 1
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->getHost(Landroid/net/Uri;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 13
    .line 14
    .line 15
    new-instance v8, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 16
    .line 17
    invoke-direct {v8, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p3}, Landroid/webkit/WebResourceResponse;->getResponseHeaders()Ljava/util/Map;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    invoke-interface {p3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    invoke-interface {p3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    const/4 v9, 0x0

    .line 33
    move-object v7, v9

    .line 34
    :cond_0
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Ljava/util/Map$Entry;

    .line 45
    .line 46
    const-string v2, "Www-Authenticate"

    .line 47
    .line 48
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    check-cast v3, Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_0

    .line 59
    .line 60
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {v1}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->extractRealm(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    goto :goto_0

    .line 71
    :cond_1
    new-instance p3, Lcom/adguard/corelibs/proxy/webview/f;

    .line 72
    .line 73
    move-object v1, p3

    .line 74
    move-object v2, p0

    .line 75
    move-object v3, p1

    .line 76
    move-object v4, v0

    .line 77
    move-object v6, v8

    .line 78
    invoke-direct/range {v1 .. v7}, Lcom/adguard/corelibs/proxy/webview/f;-><init>(Lcom/adguard/corelibs/proxy/webview/CoreWebClient;Landroid/webkit/WebView;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, p3}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 82
    .line 83
    .line 84
    iget-object p3, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->lastAuthorizationLock:Ljava/lang/Object;

    .line 85
    .line 86
    monitor-enter p3

    .line 87
    :try_start_0
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 88
    .line 89
    .line 90
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    if-nez v0, :cond_2

    .line 92
    .line 93
    :try_start_1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->lastAuthorizationLock:Ljava/lang/Object;

    .line 94
    .line 95
    const-wide/32 v1, 0x9c40

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v1, v2}, Ljava/lang/Object;->wait(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :catchall_0
    move-exception p1

    .line 103
    goto :goto_2

    .line 104
    :catch_0
    move-exception p1

    .line 105
    :try_start_2
    new-instance p2, Ljava/lang/RuntimeException;

    .line 106
    .line 107
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 108
    .line 109
    .line 110
    throw p2

    .line 111
    :cond_2
    :goto_1
    monitor-exit p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 112
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 113
    .line 114
    .line 115
    move-result p3

    .line 116
    if-eqz p3, :cond_3

    .line 117
    .line 118
    invoke-virtual {p0, p1, p2}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    return-object p1

    .line 123
    :cond_3
    return-object v9

    .line 124
    :goto_2
    :try_start_3
    monitor-exit p3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 125
    throw p1
.end method

.method private handleTooManyRedirects(IZ)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    if-nez p1, :cond_1

    .line 6
    .line 7
    new-instance p1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;

    .line 8
    .line 9
    invoke-direct {p1}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;-><init>()V

    .line 10
    .line 11
    .line 12
    const/4 p2, 0x1

    .line 13
    iput-boolean p2, p1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->isResponseError:Z

    .line 14
    .line 15
    new-instance p2, Landroid/webkit/WebResourceResponse;

    .line 16
    .line 17
    new-instance v1, Ljava/io/ByteArrayInputStream;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    new-array v2, v2, [B

    .line 21
    .line 22
    invoke-direct {v1, v2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 23
    .line 24
    .line 25
    const-string/jumbo v2, "text/plain"

    .line 26
    .line 27
    .line 28
    invoke-direct {p2, v2, v0, v1}, Landroid/webkit/WebResourceResponse;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/io/InputStream;)V

    .line 29
    .line 30
    .line 31
    iput-object p2, p1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->response:Landroid/webkit/WebResourceResponse;

    .line 32
    .line 33
    return-object p1

    .line 34
    :cond_1
    return-object v0
.end method

.method public static synthetic i(Lcom/adguard/corelibs/proxy/webview/CoreWebClient;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->lambda$handleHttpAuthentication$2(Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static native init(I[[B)J
.end method

.method private static synthetic lambda$doUpdateVisitedHistory$5(Landroid/webkit/WebView;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;
    .locals 0

    .line 1
    new-instance p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method private static synthetic lambda$getViewInfo$4(Landroid/webkit/WebView;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;
    .locals 0

    .line 1
    new-instance p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method private synthetic lambda$handleHttpAuthentication$2(Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->lastAuthorizationLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 6
    .line 7
    .line 8
    if-eqz p4, :cond_0

    .line 9
    .line 10
    if-eqz p5, :cond_0

    .line 11
    .line 12
    new-instance p1, Landroid/util/Pair;

    .line 13
    .line 14
    new-instance v2, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AuthInfo;

    .line 15
    .line 16
    new-instance v3, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const/16 p4, 0x3a

    .line 25
    .line 26
    invoke-virtual {v3, p4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p4

    .line 36
    invoke-direct {v2, p4}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AuthInfo;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-direct {p1, p2, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->lastAuthorization:Landroid/util/Pair;

    .line 43
    .line 44
    invoke-virtual {p3, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    :goto_0
    iget-object p1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->lastAuthorizationLock:Ljava/lang/Object;

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Object;->notifyAll()V

    .line 53
    .line 54
    .line 55
    monitor-exit v0

    .line 56
    return-void

    .line 57
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    throw p1
.end method

.method private synthetic lambda$handleHttpAuthentication$3(Landroid/webkit/WebView;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/webview/c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p3, p4}, Lcom/adguard/corelibs/proxy/webview/c;-><init>(Lcom/adguard/corelibs/proxy/webview/CoreWebClient;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicBoolean;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0, p3, p5}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->onReceivedCoreHttpAuthRequest(Landroid/webkit/WebView;Ljava/util/function/BiConsumer;Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static synthetic lambda$shouldInterceptRequest$0(Landroid/webkit/WebView;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;
    .locals 0

    .line 1
    new-instance p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method private static synthetic lambda$shouldInterceptRequest$1(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static varargs log(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lt8/e;->a(Ljava/lang/String;[Ljava/lang/Object;)Lt8/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lt8/c;->a()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string p1, "CoreWebClient"

    .line 10
    .line 11
    invoke-static {p1, p0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic m(Landroid/webkit/WebView;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->lambda$shouldInterceptRequest$0(Landroid/webkit/WebView;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic o(Lcom/adguard/corelibs/proxy/webview/CoreWebClient;Landroid/webkit/WebView;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->lambda$handleHttpAuthentication$3(Landroid/webkit/WebView;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private performFilteredRequest(Lcom/adguard/corelibs/proxy/ProxyFilter;Landroid/webkit/WebResourceRequest;[BILandroid/net/Uri;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;
    .locals 9

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;

    iget-object v1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->nativePtrLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;-><init>(Ljava/util/concurrent/locks/Lock;)V

    .line 2
    :try_start_0
    iget-wide v1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->nativePtr:J

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    if-eqz v1, :cond_0

    const/16 v8, 0x14

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move v6, p4

    move-object v7, p5

    .line 3
    invoke-direct/range {v2 .. v8}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->performFilteredRequest(Lcom/adguard/corelibs/proxy/ProxyFilter;Landroid/webkit/WebResourceRequest;[BILandroid/net/Uri;I)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;->close()V

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 5
    :cond_0
    :try_start_1
    new-instance p1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;

    invoke-direct {p1}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;-><init>()V

    .line 6
    new-instance p2, Landroid/webkit/WebResourceResponse;

    const-string/jumbo v2, "text/plain"

    const-string v5, "CoreWebClient is closing"

    .line 7
    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v6

    new-instance v7, Ljava/io/ByteArrayInputStream;

    const/4 p3, 0x0

    new-array p3, p3, [B

    invoke-direct {v7, p3}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    const/4 v3, 0x0

    const/16 v4, 0x1f4

    move-object v1, p2

    invoke-direct/range {v1 .. v7}, Landroid/webkit/WebResourceResponse;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/Map;Ljava/io/InputStream;)V

    iput-object p2, p1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->response:Landroid/webkit/WebResourceResponse;

    const/4 p2, 0x1

    .line 8
    iput-boolean p2, p1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->isResponseError:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 9
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;->close()V

    return-object p1

    .line 10
    :goto_0
    :try_start_2
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p2

    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_1
    throw p1
.end method

.method private performFilteredRequest(Lcom/adguard/corelibs/proxy/ProxyFilter;Landroid/webkit/WebResourceRequest;[BILandroid/net/Uri;I)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;
    .locals 19

    move-object/from16 v7, p0

    move/from16 v0, p6

    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    .line 12
    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    move-result v3

    invoke-direct {v7, v0, v3}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->handleTooManyRedirects(IZ)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;

    move-result-object v3

    if-eqz v3, :cond_0

    return-object v3

    :cond_0
    move-object/from16 v3, p2

    move-object/from16 v4, p5

    .line 13
    invoke-direct {v7, v3, v4}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->convertRequestToHttpHeaders(Landroid/webkit/WebResourceRequest;Landroid/net/Uri;)Lcom/adguard/corelibs/proxy/HttpHeaders;

    move-result-object v4

    .line 14
    invoke-virtual {v4}, Lcom/adguard/corelibs/proxy/HttpHeaders;->toUri()Landroid/net/Uri;

    move-result-object v5

    invoke-virtual {v5}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v5

    .line 15
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    move-result-object v6

    invoke-virtual {v6, v5}, Landroid/webkit/CookieManager;->getCookie(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_1

    .line 16
    new-instance v8, Lcom/adguard/corelibs/proxy/HttpHeader;

    const-string v9, "Cookie"

    invoke-direct {v8, v9, v6}, Lcom/adguard/corelibs/proxy/HttpHeader;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v4, v8}, Lcom/adguard/corelibs/proxy/HttpHeaders;->putHeader(Lcom/adguard/corelibs/proxy/HttpHeader;)V

    .line 17
    :cond_1
    iget-wide v8, v7, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->nativePtr:J

    invoke-virtual/range {p1 .. p1}, Lcom/adguard/corelibs/proxy/ProxyFilter;->getNativeHandle()J

    move-result-wide v10

    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    move-result v15

    const/16 v16, 0x0

    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->hasGesture()Z

    move-result v17

    move-object v12, v4

    move-object/from16 v13, p3

    move/from16 v14, p4

    invoke-static/range {v8 .. v17}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->performFilteredRequest0(JJLcom/adguard/corelibs/proxy/HttpHeaders;[BIZZZ)[Ljava/lang/Object;

    move-result-object v6

    const/4 v8, 0x0

    .line 18
    aget-object v9, v6, v8

    check-cast v9, Lcom/adguard/corelibs/proxy/HttpHeaders;

    const/4 v10, 0x1

    .line 19
    aget-object v11, v6, v10

    check-cast v11, [B

    .line 20
    invoke-direct {v7, v5, v9}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->setCookiesFromResponseHeaders(Ljava/lang/String;Lcom/adguard/corelibs/proxy/HttpHeaders;)V

    .line 21
    invoke-direct {v7, v4, v9}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->computeRedirectUrl(Lcom/adguard/corelibs/proxy/HttpHeaders;Lcom/adguard/corelibs/proxy/HttpHeaders;)Landroid/net/Uri;

    move-result-object v5

    if-eqz v5, :cond_3

    .line 22
    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    move-result v4

    if-eqz v4, :cond_2

    .line 23
    new-instance v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;

    invoke-direct {v0, v5}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;-><init>(Landroid/net/Uri;)V

    return-object v0

    .line 24
    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    sub-long/2addr v8, v1

    long-to-int v1, v8

    sub-int v1, p4, v1

    .line 25
    invoke-static {v10, v1}, Ljava/lang/Math;->max(II)I

    move-result v4

    add-int/lit8 v6, v0, -0x1

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->performFilteredRequest(Lcom/adguard/corelibs/proxy/ProxyFilter;Landroid/webkit/WebResourceRequest;[BILandroid/net/Uri;I)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;

    move-result-object v0

    return-object v0

    .line 26
    :cond_3
    new-instance v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;

    invoke-direct {v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;-><init>()V

    .line 27
    invoke-direct {v7, v9}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->getMimeTypeAndCharset(Lcom/adguard/corelibs/proxy/HttpHeaders;)[Ljava/lang/String;

    move-result-object v1

    .line 28
    invoke-direct {v7, v9}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->sanitizeStatus(Lcom/adguard/corelibs/proxy/HttpHeaders;)Landroid/util/Pair;

    move-result-object v2

    const/4 v3, 0x6

    .line 29
    aget-object v3, v6, v3

    if-eqz v3, :cond_4

    move v3, v10

    goto :goto_0

    :cond_4
    move v3, v8

    :goto_0
    iput-boolean v3, v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->isBypassed:Z

    if-nez v3, :cond_5

    .line 30
    new-instance v3, Landroid/webkit/WebResourceResponse;

    aget-object v13, v1, v8

    aget-object v14, v1, v10

    iget-object v1, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v15

    iget-object v1, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    move-object/from16 v16, v1

    check-cast v16, Ljava/lang/String;

    .line 31
    invoke-direct {v7, v9}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->convertHttpHeadersToMap(Lcom/adguard/corelibs/proxy/HttpHeaders;)Ljava/util/Map;

    move-result-object v17

    new-instance v1, Ljava/io/ByteArrayInputStream;

    invoke-direct {v1, v11}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    move-object v12, v3

    move-object/from16 v18, v1

    invoke-direct/range {v12 .. v18}, Landroid/webkit/WebResourceResponse;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/Map;Ljava/io/InputStream;)V

    iput-object v3, v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->response:Landroid/webkit/WebResourceResponse;

    :cond_5
    const/4 v1, 0x2

    .line 32
    aget-object v1, v6, v1

    if-eqz v1, :cond_6

    move v1, v10

    goto :goto_1

    :cond_6
    move v1, v8

    :goto_1
    iput-boolean v1, v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->isResponseError:Z

    const/4 v1, 0x3

    .line 33
    aget-object v1, v6, v1

    check-cast v1, [B

    iput-object v1, v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->certificate:[B

    const/4 v1, 0x4

    .line 34
    aget-object v1, v6, v1

    if-eqz v1, :cond_7

    move v1, v10

    goto :goto_2

    :cond_7
    move v1, v8

    :goto_2
    iput-boolean v1, v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->isCertificateValid:Z

    const/4 v1, 0x5

    .line 35
    aget-object v1, v6, v1

    if-eqz v1, :cond_8

    move v8, v10

    :cond_8
    iput-boolean v8, v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->isBlocked:Z

    return-object v0
.end method

.method private static native performFilteredRequest0(JJLcom/adguard/corelibs/proxy/HttpHeaders;[BIZZZ)[Ljava/lang/Object;
.end method

.method private processRequestHeaderValue(Ljava/util/Map$Entry;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/String;

    .line 6
    .line 7
    const-string v1, "Sec-Ch-Ua"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Ljava/lang/String;

    .line 20
    .line 21
    const-string v0, "Android WebView"

    .line 22
    .line 23
    const-string v1, "Google Chrome"

    .line 24
    .line 25
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1

    .line 30
    :cond_0
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Ljava/lang/String;

    .line 35
    .line 36
    return-object p1
.end method

.method private sanitizeStatus(Lcom/adguard/corelibs/proxy/HttpHeaders;)Landroid/util/Pair;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/corelibs/proxy/HttpHeaders;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getStatus()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x12c

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getStatus()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/16 v1, 0x18f

    .line 14
    .line 15
    if-gt v0, v1, :cond_0

    .line 16
    .line 17
    new-instance v0, Landroid/util/Pair;

    .line 18
    .line 19
    const/16 v1, 0xc8

    .line 20
    .line 21
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    new-instance v2, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v3, "Processed with status code changed from "

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getStatus()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-direct {v0, v1, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    return-object v0

    .line 50
    :cond_0
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getStatusString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getStatusString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    new-instance v0, Landroid/util/Pair;

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getStatus()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getStatusString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-direct {v0, v1, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    return-object v0

    .line 85
    :cond_2
    :goto_0
    new-instance v0, Landroid/util/Pair;

    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getStatus()I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    const-string v1, "Processed"

    .line 96
    .line 97
    invoke-direct {v0, p1, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    return-object v0
.end method

.method private setCookiesFromResponseHeaders(Ljava/lang/String;Lcom/adguard/corelibs/proxy/HttpHeaders;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getHeaders()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/adguard/corelibs/proxy/HttpHeader;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/HttpHeader;->getName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "Set-Cookie"

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/HttpHeader;->getValue()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v1, p1, v0}, Landroid/webkit/CookieManager;->setCookie(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    return-void
.end method

.method private static native setDnsProxyPort(JI)V
.end method

.method private static native setOutboundProxyConfig(JLcom/adguard/corelibs/network/OutboundProxyConfig;)V
.end method

.method public static splitContentType(Ljava/lang/String;)[Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, ";"

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const/4 v0, 0x0

    .line 9
    aget-object v0, p0, v0

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    array-length v1, p0

    .line 16
    const/4 v2, 0x1

    .line 17
    if-le v1, v2, :cond_0

    .line 18
    .line 19
    aget-object p0, p0, v2

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const-string v1, "="

    .line 26
    .line 27
    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    array-length v1, p0

    .line 32
    if-le v1, v2, :cond_0

    .line 33
    .line 34
    aget-object p0, p0, v2

    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 p0, 0x0

    .line 42
    :goto_0
    filled-new-array {v0, p0}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method

.method public static synthetic u(Landroid/webkit/WebView;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->lambda$doUpdateVisitedHistory$5(Landroid/webkit/WebView;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public changeFilteringState(Landroid/webkit/WebView;Z)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->getViewInfo(Landroid/webkit/WebView;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p1, p1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->domain:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->proxyFilter:Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/ProxyFilter;->upref()Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :try_start_0
    invoke-virtual {v0, p1, p2}, Lcom/adguard/corelibs/proxy/ProxyFilter;->changeFilteringState(Ljava/lang/String;Z)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/ProxyFilter;->close()V

    .line 18
    .line 19
    .line 20
    return-object p1

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    :try_start_1
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/ProxyFilter;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_1
    move-exception p2

    .line 29
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    :goto_0
    throw p1
.end method

.method public close()V
    .locals 6

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;

    iget-object v1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->nativePtrLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;-><init>(Ljava/util/concurrent/locks/Lock;)V

    .line 2
    :try_start_0
    iget-wide v1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->nativePtr:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-nez v5, :cond_0

    .line 3
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;->close()V

    return-void

    .line 4
    :cond_0
    :try_start_1
    invoke-static {v1, v2}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->close(J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 5
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;->close()V

    .line 6
    new-instance v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;

    iget-object v1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->nativePtrLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;-><init>(Ljava/util/concurrent/locks/Lock;)V

    .line 7
    :try_start_2
    iget-wide v1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->nativePtr:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    cmp-long v5, v1, v3

    if-nez v5, :cond_1

    .line 8
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;->close()V

    return-void

    .line 9
    :cond_1
    :try_start_3
    invoke-static {v1, v2}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->delete(J)V

    .line 10
    iput-wide v3, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->nativePtr:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 11
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;->close()V

    return-void

    :catchall_0
    move-exception v1

    .line 12
    :try_start_4
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw v1

    :catchall_2
    move-exception v1

    .line 13
    :try_start_5
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    goto :goto_1

    :catchall_3
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_1
    throw v1
.end method

.method public doUpdateVisitedHistory(Landroid/webkit/WebView;Ljava/lang/String;Z)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->viewInfoByView:Ljava/util/WeakHashMap;

    .line 3
    .line 4
    new-instance v1, Lcom/adguard/corelibs/proxy/webview/b;

    .line 5
    .line 6
    invoke-direct {v1}, Lcom/adguard/corelibs/proxy/webview/b;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    iput v1, v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->redirectCount:I

    .line 17
    .line 18
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->doUpdateVisitedHistory(Landroid/webkit/WebView;Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    throw p1
.end method

.method public getFilteringState(Landroid/webkit/WebView;)Lcom/adguard/corelibs/proxy/ProxyFilter$FilteringState;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->getViewInfo(Landroid/webkit/WebView;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p1, p1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->url:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->proxyFilter:Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/ProxyFilter;->upref()Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :try_start_0
    invoke-direct {p0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->getWebViewAppName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, p1, v1}, Lcom/adguard/corelibs/proxy/ProxyFilter;->getFilteringState(Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/corelibs/proxy/ProxyFilter$FilteringState;

    .line 18
    .line 19
    .line 20
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/ProxyFilter;->close()V

    .line 22
    .line 23
    .line 24
    return-object p1

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    :try_start_1
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/ProxyFilter;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_1
    move-exception v0

    .line 33
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    :goto_0
    throw p1
.end method

.method public getViewInfo(Landroid/webkit/WebView;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->viewInfoByView:Ljava/util/WeakHashMap;

    .line 3
    .line 4
    new-instance v1, Lcom/adguard/corelibs/proxy/webview/a;

    .line 5
    .line 6
    invoke-direct {v1}, Lcom/adguard/corelibs/proxy/webview/a;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;

    .line 14
    .line 15
    new-instance v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;

    .line 16
    .line 17
    invoke-direct {v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;-><init>()V

    .line 18
    .line 19
    .line 20
    iget v1, p1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->redirectCount:I

    .line 21
    .line 22
    iput v1, v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->redirectCount:I

    .line 23
    .line 24
    iget-object v1, p1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->url:Ljava/lang/String;

    .line 25
    .line 26
    iput-object v1, v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->url:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v1, p1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->domain:Ljava/lang/String;

    .line 29
    .line 30
    iput-object v1, v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->domain:Ljava/lang/String;

    .line 31
    .line 32
    iget v1, p1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->blockedCount:I

    .line 33
    .line 34
    iput v1, v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->blockedCount:I

    .line 35
    .line 36
    iget-boolean v1, p1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->isErrorPage:Z

    .line 37
    .line 38
    iput-boolean v1, v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->isErrorPage:Z

    .line 39
    .line 40
    iget-object v1, p1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->certificate:[B

    .line 41
    .line 42
    iput-object v1, v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->certificate:[B

    .line 43
    .line 44
    iget-boolean p1, p1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->isCertificateValid:Z

    .line 45
    .line 46
    iput-boolean p1, v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->isCertificateValid:Z

    .line 47
    .line 48
    monitor-exit p0

    .line 49
    return-object v0

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    throw p1
.end method

.method public onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 3

    .line 1
    const-string v0, "/* remove service workers */\nif (\'serviceWorker\' in navigator) {\n    navigator.serviceWorker.getRegistrations()\n        .then(registrations => {\n            registrations.forEach(reg => reg.unregister());\n            if (registrations.length !== 0) {\n                window.location.reload();\n            }\n        });\n}\ndelete navigator.__proto__.serviceWorker;"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p1, v0, v1}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->settings:Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;->outboundProxyConfig:Lcom/adguard/corelibs/network/OutboundProxyConfig;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/adguard/corelibs/network/OutboundProxyConfig;->getMode()Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v2, Lcom/adguard/corelibs/network/OutboundProxyMode;->DIRECT:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 18
    .line 19
    if-eq v0, v2, :cond_0

    .line 20
    .line 21
    const-string v0, "(async function () {\nfunction bufferToBase64(buffer) {\n    // Base64 encoding table\n    const base64Table = \'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/\';\n\n    // Convert buffer (ArrayBuffer or Uint8Array) to a Uint8Array\n    const uint8Array = buffer instanceof Uint8Array ? buffer : new Uint8Array(buffer);\n\n    let base64 = \'\';\n    let padding = \'\';\n    const length = uint8Array.length;\n\n    // Process input 3 bytes at a time\n    for (let i = 0; i < length; i += 3) {\n        // Get the next 3 bytes (or less if near the end)\n        const byte1 = uint8Array[i] || 0;\n        const byte2 = i + 1 < length ? uint8Array[i + 1] : 0;\n        const byte3 = i + 2 < length ? uint8Array[i + 2] : 0;\n\n        // Encode into 4 Base64 characters\n        const base64Index1 = byte1 >> 2;\n        const base64Index2 = ((byte1 & 0x03) << 4) | (byte2 >> 4);\n        const base64Index3 = ((byte2 & 0x0F) << 2) | (byte3 >> 6);\n        const base64Index4 = byte3 & 0x3F;\n\n        base64 += base64Table[base64Index1];\n        base64 += base64Table[base64Index2];\n        base64 += i + 1 < length ? base64Table[base64Index3] : \'=\';\n        base64 += i + 2 < length ? base64Table[base64Index4] : \'=\';\n    }\n\n    return base64;\n}\n\n    // Save POST data with AttachmentsManager and get __adg_webview_attachment_id__\n    function saveAttachmentDataWithId(id, data) {\n        if (data instanceof FormData) {            data = Array.from(data.entries())\n                .map(([key, value]) => encodeURIComponent(key) + \'=\' + encodeURIComponent(value))\n                .join(\'&\');\n        }        const utf8EncodedData = new TextEncoder().encode(data);\n        const base64Data = bufferToBase64(utf8EncodedData);\n        attachmentsManager.saveAttachmentData(id, base64Data); // Save and get __adg_webview_attachment_id__\n    }\n\n    // Intercept XMLHttpRequest\n    const originalXHROpen = XMLHttpRequest.prototype.open;\n    XMLHttpRequest.prototype.open = function (method, url) {\n        this._method = method;\n        if (method === \'POST\' || method === \'PUT\') {\n            const attachmentId = attachmentsManager.getCurrentAttachmentId();\n            console.log(\'Generated attachment ID for XHR:\', attachmentId);\n            url += (url.includes(\'?\') ? \'&\' : \'?\') + `__adg_webview_attachment_id__=${attachmentId}`;\n            console.log(\'Modified URL in open:\', url);\n            arguments[1] = url;\n            this._attachmentId = attachmentId;\n        }\n        return originalXHROpen.apply(this, arguments);\n    };\n\n    const originalXHRSend = XMLHttpRequest.prototype.send;\n    XMLHttpRequest.prototype.send = function (body) {\n        console.log(\'Saving attachment body for ID:\', this._attachmentId);\n        if (this._method === \'POST\' && body && this._attachmentId !== undefined) {\n            saveAttachmentDataWithId(this._attachmentId, body); // Save POST data\n        }\n        return originalXHRSend.apply(this, arguments);\n    };\n\n    // Intercept fetch\n    const originalFetch = window.fetch;\n    window.fetch = function (input, init) {\n        let url = typeof input === \'string\' ? input : input.url;\n        const method = (init && init.method) || \'GET\';\n\n        if (method === \'POST\' || method === \'PUT\') {\n            const attachmentId = attachmentsManager.getCurrentAttachmentId();\n            console.log(\'Generated attachment ID for fetch:\', attachmentId);\n            url += (url.includes(\'?\') ? \'&\' : \'?\') + `__adg_webview_attachment_id__=${attachmentId}`;\n            console.log(\'Modified URL in fetch:\', url);\n\n            // Handle body for fetch requests\n            if (init && init.body) {\n                const body = typeof init.body === \'string\' ? init.body : JSON.stringify(init.body);\n                saveAttachmentDataWithId(attachmentId, body);\n            }\n\n            // Update the URL in the request\n            if (typeof input === \'string\') {\n                input = url;\n            } else {\n                input = new Request(url, input);\n            }\n        }\n\n        return originalFetch.apply(this, [input, init]);\n    };\n\n    // Intercept form submissions\n    document.addEventListener(\'submit\', function (event) {\n        const form = event.target;\n\n        // Generate a unique Post ID\n        const attachmentId = attachmentsManager.getCurrentAttachmentId();\n        console.log(\'Generated attachment ID for form:\', attachmentId);\n\n        // Modify the action URL to include the __adg_webview_attachment_id__\n        let action = form.action || window.location.href;\n        action += (action.includes(\'?\') ? \'&\' : \'?\') + `__adg_webview_attachment_id__=${attachmentId}`;\n        console.log(\'Modified form action URL:\', action);\n\n        // Serialize form data into x-www-form-urlencoded format\n        const formData = new FormData(form);\n\n        // Save the serialized form data\n        saveAttachmentDataWithId(attachmentId, formData);\n\n        // Allow the form to submit with the modified action\n        form.action = action;\n    });\n})();"

    .line 22
    .line 23
    invoke-virtual {p1, v0, v1}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 24
    .line 25
    .line 26
    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onReceivedCoreHttpAuthRequest(Landroid/webkit/WebView;Ljava/util/function/BiConsumer;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/webkit/WebView;",
            "Ljava/util/function/BiConsumer<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p2, "Not implemented yet"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public prepareWebView(Landroid/webkit/WebView;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->attachmentsManagers:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AttachmentsManager;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AttachmentsManager;-><init>(Lcom/adguard/corelibs/proxy/webview/CoreWebClient;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->attachmentsManagers:Ljava/util/Map;

    .line 16
    .line 17
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    const-string v1, "attachmentsManager"

    .line 21
    .line 22
    invoke-virtual {p1, v0, v1}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    monitor-exit p0

    .line 29
    return-void

    .line 30
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw p1
.end method

.method public resolveUri(Lcom/adguard/corelibs/proxy/HttpHeaders;Ljava/lang/String;)Landroid/net/Uri;
    .locals 2

    .line 1
    new-instance v0, Landroid/net/Uri$Builder;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/net/Uri$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getScheme()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getAuthority()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/HttpHeaders;->getPath()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v0, p1}, Landroid/net/Uri$Builder;->encodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {p1}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {p2}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p1, p2}, Ljava/net/URI;->resolve(Ljava/net/URI;)Ljava/net/URI;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Ljava/net/URI;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    return-object p1
.end method

.method public setCoreWebClientSettings(Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->settings:Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;->outboundProxyConfig:Lcom/adguard/corelibs/network/OutboundProxyConfig;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->setOutboundProxyConfig(Lcom/adguard/corelibs/network/OutboundProxyConfig;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setOutboundProxyConfig(Lcom/adguard/corelibs/network/OutboundProxyConfig;)V
    .locals 5

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;

    iget-object v1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->nativePtrLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;-><init>(Ljava/util/concurrent/locks/Lock;)V

    .line 2
    :try_start_0
    iget-wide v1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->nativePtr:J

    const-wide/16 v3, 0x0

    cmp-long v3, v1, v3

    if-eqz v3, :cond_0

    .line 3
    invoke-static {v1, v2, p1}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->setOutboundProxyConfig(JLcom/adguard/corelibs/network/OutboundProxyConfig;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 4
    :cond_0
    :goto_0
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;->close()V

    return-void

    .line 5
    :goto_1
    :try_start_1
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$AutoLock;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p1
.end method

.method public setProxyFilter(Lcom/adguard/corelibs/proxy/ProxyFilter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->proxyFilter:Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 2
    .line 3
    return-void
.end method

.method public shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;
    .locals 19
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v1, "file"

    .line 6
    .line 7
    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v8, 0x0

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    return-object v8

    .line 23
    :cond_0
    iget-object v1, v7, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->proxyFilter:Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/ProxyFilter;->upref()Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 26
    .line 27
    .line 28
    move-result-object v9

    .line 29
    :try_start_0
    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->getMethod()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const-string v2, "POST"

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    const/4 v10, 0x0

    .line 40
    const/4 v11, 0x1

    .line 41
    if-nez v1, :cond_2

    .line 42
    .line 43
    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->getMethod()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const-string v2, "PUT"

    .line 48
    .line 49
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    move-object v4, v8

    .line 57
    move-object v6, v4

    .line 58
    goto/16 :goto_4

    .line 59
    .line 60
    :catchall_0
    move-exception v0

    .line 61
    move-object v1, v0

    .line 62
    goto/16 :goto_9

    .line 63
    .line 64
    :cond_2
    :goto_0
    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    const-string v2, "__adg_webview_attachment_id__"

    .line 69
    .line 70
    invoke-virtual {v1, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    if-eqz v1, :cond_3

    .line 75
    .line 76
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    iget-object v3, v7, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->postDataMap:Ljava/util/concurrent/ConcurrentHashMap;

    .line 81
    .line 82
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v3, v2}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    check-cast v2, [B

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_3
    move-object v2, v8

    .line 94
    :goto_1
    iget-object v3, v7, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->settings:Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;

    .line 95
    .line 96
    iget-object v3, v3, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;->outboundProxyConfig:Lcom/adguard/corelibs/network/OutboundProxyConfig;

    .line 97
    .line 98
    if-eqz v3, :cond_4

    .line 99
    .line 100
    invoke-virtual {v3}, Lcom/adguard/corelibs/network/OutboundProxyConfig;->getMode()Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    sget-object v4, Lcom/adguard/corelibs/network/OutboundProxyMode;->DIRECT:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 105
    .line 106
    if-eq v3, v4, :cond_4

    .line 107
    .line 108
    move v3, v11

    .line 109
    goto :goto_2

    .line 110
    :cond_4
    move v3, v10

    .line 111
    :goto_2
    if-nez v2, :cond_7

    .line 112
    .line 113
    if-nez v3, :cond_5

    .line 114
    .line 115
    if-eqz v1, :cond_7

    .line 116
    .line 117
    :cond_5
    new-instance v0, Ljava/util/HashMap;

    .line 118
    .line 119
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 120
    .line 121
    .line 122
    const-string v1, "Access-Control-Allow-Origin"

    .line 123
    .line 124
    const-string v2, "*"

    .line 125
    .line 126
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    new-instance v1, Landroid/webkit/WebResourceResponse;

    .line 130
    .line 131
    const-string/jumbo v13, "text/plain"

    .line 132
    .line 133
    .line 134
    const-string v16, "OK"

    .line 135
    .line 136
    new-instance v2, Ljava/io/ByteArrayInputStream;

    .line 137
    .line 138
    const-string v3, "This POST query is already sent"

    .line 139
    .line 140
    sget-object v4, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 141
    .line 142
    invoke-virtual {v3, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-direct {v2, v3}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 147
    .line 148
    .line 149
    const/4 v14, 0x0

    .line 150
    const/16 v15, 0xc8

    .line 151
    .line 152
    move-object v12, v1

    .line 153
    move-object/from16 v17, v0

    .line 154
    .line 155
    move-object/from16 v18, v2

    .line 156
    .line 157
    invoke-direct/range {v12 .. v18}, Landroid/webkit/WebResourceResponse;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/Map;Ljava/io/InputStream;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 158
    .line 159
    .line 160
    if-eqz v9, :cond_6

    .line 161
    .line 162
    invoke-virtual {v9}, Lcom/adguard/corelibs/proxy/ProxyFilter;->close()V

    .line 163
    .line 164
    .line 165
    :cond_6
    return-object v1

    .line 166
    :cond_7
    :try_start_1
    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-virtual {v1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    invoke-virtual {v3}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 183
    .line 184
    .line 185
    move-result-object v3

    .line 186
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    :cond_8
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 191
    .line 192
    .line 193
    move-result v4

    .line 194
    if-eqz v4, :cond_9

    .line 195
    .line 196
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    check-cast v4, Ljava/lang/String;

    .line 201
    .line 202
    const-string v5, "__adg_webview_attachment_id__"

    .line 203
    .line 204
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v5

    .line 208
    if-nez v5, :cond_8

    .line 209
    .line 210
    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 211
    .line 212
    .line 213
    move-result-object v5

    .line 214
    invoke-virtual {v5, v4}, Landroid/net/Uri;->getQueryParameters(Ljava/lang/String;)Ljava/util/List;

    .line 215
    .line 216
    .line 217
    move-result-object v5

    .line 218
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 219
    .line 220
    .line 221
    move-result-object v5

    .line 222
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 223
    .line 224
    .line 225
    move-result v6

    .line 226
    if-eqz v6, :cond_8

    .line 227
    .line 228
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    check-cast v6, Ljava/lang/String;

    .line 233
    .line 234
    invoke-virtual {v1, v4, v6}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 235
    .line 236
    .line 237
    goto :goto_3

    .line 238
    :cond_9
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    move-object v6, v1

    .line 243
    move-object v4, v2

    .line 244
    :goto_4
    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    if-eqz v1, :cond_a

    .line 249
    .line 250
    iget-object v1, v7, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->settings:Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;

    .line 251
    .line 252
    iget v1, v1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;->mainFrameTimeoutMs:I

    .line 253
    .line 254
    :goto_5
    move v5, v1

    .line 255
    goto :goto_6

    .line 256
    :cond_a
    iget-object v1, v7, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->settings:Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;

    .line 257
    .line 258
    iget v1, v1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;->resourcesTimeoutMs:I

    .line 259
    .line 260
    goto :goto_5

    .line 261
    :goto_6
    move-object/from16 v1, p0

    .line 262
    .line 263
    move-object v2, v9

    .line 264
    move-object/from16 v3, p2

    .line 265
    .line 266
    invoke-direct/range {v1 .. v6}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->performFilteredRequest(Lcom/adguard/corelibs/proxy/ProxyFilter;Landroid/webkit/WebResourceRequest;[BILandroid/net/Uri;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    if-eqz v2, :cond_c

    .line 275
    .line 276
    iget-object v2, v1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->response:Landroid/webkit/WebResourceResponse;

    .line 277
    .line 278
    if-eqz v2, :cond_c

    .line 279
    .line 280
    invoke-virtual {v2}, Landroid/webkit/WebResourceResponse;->getStatusCode()I

    .line 281
    .line 282
    .line 283
    move-result v2

    .line 284
    const/16 v3, 0x191

    .line 285
    .line 286
    if-ne v2, v3, :cond_c

    .line 287
    .line 288
    iget-object v2, v1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->response:Landroid/webkit/WebResourceResponse;

    .line 289
    .line 290
    move-object/from16 v3, p2

    .line 291
    .line 292
    invoke-direct {v7, v0, v3, v2}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->handleHttpAuthentication(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceResponse;)Landroid/webkit/WebResourceResponse;

    .line 293
    .line 294
    .line 295
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 296
    if-eqz v2, :cond_d

    .line 297
    .line 298
    if-eqz v9, :cond_b

    .line 299
    .line 300
    invoke-virtual {v9}, Lcom/adguard/corelibs/proxy/ProxyFilter;->close()V

    .line 301
    .line 302
    .line 303
    :cond_b
    return-object v2

    .line 304
    :cond_c
    move-object/from16 v3, p2

    .line 305
    .line 306
    :cond_d
    :try_start_2
    monitor-enter p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 307
    :try_start_3
    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    .line 308
    .line 309
    .line 310
    move-result v2

    .line 311
    if-eqz v2, :cond_e

    .line 312
    .line 313
    iget-object v2, v1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->redirectUrl:Landroid/net/Uri;

    .line 314
    .line 315
    if-nez v2, :cond_e

    .line 316
    .line 317
    iget-object v2, v7, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->viewInfoByView:Ljava/util/WeakHashMap;

    .line 318
    .line 319
    invoke-virtual {v2, v0}, Ljava/util/WeakHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    goto :goto_7

    .line 323
    :catchall_1
    move-exception v0

    .line 324
    goto/16 :goto_8

    .line 325
    .line 326
    :cond_e
    :goto_7
    iget-object v2, v7, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->viewInfoByView:Ljava/util/WeakHashMap;

    .line 327
    .line 328
    new-instance v4, Lcom/adguard/corelibs/proxy/webview/d;

    .line 329
    .line 330
    invoke-direct {v4}, Lcom/adguard/corelibs/proxy/webview/d;-><init>()V

    .line 331
    .line 332
    .line 333
    invoke-interface {v2, v0, v4}, Ljava/util/Map;->computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    check-cast v2, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;

    .line 338
    .line 339
    iget-boolean v4, v1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->isBlocked:Z

    .line 340
    .line 341
    if-eqz v4, :cond_f

    .line 342
    .line 343
    iget v4, v2, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->blockedCount:I

    .line 344
    .line 345
    add-int/2addr v4, v11

    .line 346
    iput v4, v2, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->blockedCount:I

    .line 347
    .line 348
    :cond_f
    iget-object v4, v1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->redirectUrl:Landroid/net/Uri;

    .line 349
    .line 350
    if-eqz v4, :cond_13

    .line 351
    .line 352
    iget v1, v2, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->redirectCount:I

    .line 353
    .line 354
    add-int/2addr v1, v11

    .line 355
    iput v1, v2, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->redirectCount:I

    .line 356
    .line 357
    const/16 v3, 0x14

    .line 358
    .line 359
    if-le v1, v3, :cond_11

    .line 360
    .line 361
    iput v10, v2, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->redirectCount:I

    .line 362
    .line 363
    new-instance v0, Landroid/webkit/WebResourceResponse;

    .line 364
    .line 365
    const-string/jumbo v1, "text/html"

    .line 366
    .line 367
    .line 368
    new-instance v2, Ljava/io/ByteArrayInputStream;

    .line 369
    .line 370
    invoke-static {}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->getTooManyRedirectsPage()[B

    .line 371
    .line 372
    .line 373
    move-result-object v3

    .line 374
    invoke-direct {v2, v3}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 375
    .line 376
    .line 377
    invoke-direct {v0, v1, v8, v2}, Landroid/webkit/WebResourceResponse;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/io/InputStream;)V

    .line 378
    .line 379
    .line 380
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 381
    if-eqz v9, :cond_10

    .line 382
    .line 383
    invoke-virtual {v9}, Lcom/adguard/corelibs/proxy/ProxyFilter;->close()V

    .line 384
    .line 385
    .line 386
    :cond_10
    return-object v0

    .line 387
    :cond_11
    :try_start_4
    invoke-virtual {v4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v1

    .line 391
    new-instance v2, Lcom/adguard/corelibs/proxy/webview/e;

    .line 392
    .line 393
    invoke-direct {v2, v0, v1}, Lcom/adguard/corelibs/proxy/webview/e;-><init>(Landroid/webkit/WebView;Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v0, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 397
    .line 398
    .line 399
    new-instance v0, Landroid/webkit/WebResourceResponse;

    .line 400
    .line 401
    const-string/jumbo v1, "text/plain"

    .line 402
    .line 403
    .line 404
    new-instance v2, Ljava/io/ByteArrayInputStream;

    .line 405
    .line 406
    new-array v3, v10, [B

    .line 407
    .line 408
    invoke-direct {v2, v3}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 409
    .line 410
    .line 411
    invoke-direct {v0, v1, v8, v2}, Landroid/webkit/WebResourceResponse;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/io/InputStream;)V

    .line 412
    .line 413
    .line 414
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 415
    if-eqz v9, :cond_12

    .line 416
    .line 417
    invoke-virtual {v9}, Lcom/adguard/corelibs/proxy/ProxyFilter;->close()V

    .line 418
    .line 419
    .line 420
    :cond_12
    return-object v0

    .line 421
    :cond_13
    :try_start_5
    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    .line 422
    .line 423
    .line 424
    move-result v0

    .line 425
    if-eqz v0, :cond_14

    .line 426
    .line 427
    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    iput-object v0, v2, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->url:Ljava/lang/String;

    .line 436
    .line 437
    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    invoke-direct {v7, v0}, Lcom/adguard/corelibs/proxy/webview/CoreWebClient;->getHost(Landroid/net/Uri;)Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    iput-object v0, v2, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->domain:Ljava/lang/String;

    .line 446
    .line 447
    iget-boolean v0, v1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->isResponseError:Z

    .line 448
    .line 449
    iput-boolean v0, v2, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->isErrorPage:Z

    .line 450
    .line 451
    iget-object v0, v1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->certificate:[B

    .line 452
    .line 453
    iput-object v0, v2, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->certificate:[B

    .line 454
    .line 455
    iget-boolean v0, v1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->isCertificateValid:Z

    .line 456
    .line 457
    iput-boolean v0, v2, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;->isCertificateValid:Z

    .line 458
    .line 459
    :cond_14
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 460
    :try_start_6
    iget-object v0, v1, Lcom/adguard/corelibs/proxy/webview/CoreWebClient$RequestResult;->response:Landroid/webkit/WebResourceResponse;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 461
    .line 462
    if-eqz v9, :cond_15

    .line 463
    .line 464
    invoke-virtual {v9}, Lcom/adguard/corelibs/proxy/ProxyFilter;->close()V

    .line 465
    .line 466
    .line 467
    :cond_15
    return-object v0

    .line 468
    :goto_8
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 469
    :try_start_8
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 470
    :goto_9
    if-eqz v9, :cond_16

    .line 471
    .line 472
    :try_start_9
    invoke-virtual {v9}, Lcom/adguard/corelibs/proxy/ProxyFilter;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 473
    .line 474
    .line 475
    goto :goto_a

    .line 476
    :catchall_2
    move-exception v0

    .line 477
    move-object v2, v0

    .line 478
    invoke-virtual {v1, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 479
    .line 480
    .line 481
    :cond_16
    :goto_a
    throw v1
.end method

.method public shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method
