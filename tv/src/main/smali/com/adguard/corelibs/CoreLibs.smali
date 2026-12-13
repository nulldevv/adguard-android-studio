.class public Lcom/adguard/corelibs/CoreLibs;
.super Ljava/lang/Object;
.source "CoreLibs.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/corelibs/CoreLibs$NetworkReceiver;,
        Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;,
        Lcom/adguard/corelibs/CoreLibs$UpdateResult;,
        Lcom/adguard/corelibs/CoreLibs$Versions;
    }
.end annotation


# static fields
.field public static final LIBNAME:Ljava/lang/String; = "adguard-core"

.field private static final LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

.field private static networkReceiver:Lcom/adguard/corelibs/CoreLibs$NetworkReceiver;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/corelibs/CoreLibs;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/corelibs/logger/NativeLogger;->getFacade(Ljava/lang/Class;)Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/adguard/corelibs/CoreLibs;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 8
    .line 9
    invoke-static {}, Lcom/adguard/corelibs/CoreLibs;->load()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000()Lcom/adguard/corelibs/logger/NativeLogger$Facade;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/CoreLibs;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 2
    .line 3
    return-object v0
.end method

.method public static native checkCoreLibs()V
.end method

.method public static native deinitNative()V
.end method

.method public static native getCallbacksProfilingThresholdNanos()J
.end method

.method public static native getCoreLibsVersions()Lcom/adguard/corelibs/CoreLibs$Versions;
.end method

.method public static native getDebugContext()J
.end method

.method public static getDeveloperModeFlags()Ljava/util/EnumSet;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/EnumSet<",
            "Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/EnumSet;->allOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/adguard/corelibs/CoreLibs;->getDeveloperModeFlags0()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-static {}, Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;->values()[Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    array-length v3, v2

    .line 16
    const/4 v4, 0x0

    .line 17
    :goto_0
    if-ge v4, v3, :cond_1

    .line 18
    .line 19
    aget-object v5, v2, v4

    .line 20
    .line 21
    iget v6, v5, Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;->value:I

    .line 22
    .line 23
    and-int/2addr v6, v1

    .line 24
    if-nez v6, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0, v5}, Ljava/util/AbstractCollection;->remove(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-object v0
.end method

.method private static native getDeveloperModeFlags0()I
.end method

.method public static native getOpenDescriptorsLimit()J
.end method

.method public static declared-synchronized init(Landroid/content/Context;Lcom/adguard/corelibs/CoreLibsConfig;)Z
    .locals 4

    .line 1
    const-class v0, Lcom/adguard/corelibs/CoreLibs;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-static {p1}, Lcom/adguard/corelibs/CoreLibs;->initNative(Lcom/adguard/corelibs/CoreLibsConfig;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    new-instance v1, Lcom/adguard/corelibs/CoreLibs$NetworkReceiver;

    .line 15
    .line 16
    invoke-direct {v1}, Lcom/adguard/corelibs/CoreLibs$NetworkReceiver;-><init>()V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/adguard/corelibs/CoreLibs;->networkReceiver:Lcom/adguard/corelibs/CoreLibs$NetworkReceiver;

    .line 20
    .line 21
    new-instance v2, Landroid/content/IntentFilter;

    .line 22
    .line 23
    const-string v3, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 24
    .line 25
    invoke-direct {v2, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v1, v2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p0

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    :goto_0
    monitor-exit v0

    .line 35
    return p1

    .line 36
    :goto_1
    monitor-exit v0

    .line 37
    throw p0
.end method

.method public static native initNative(Lcom/adguard/corelibs/CoreLibsConfig;)Z
.end method

.method public static load()V
    .locals 1

    .line 1
    const-string v0, "adguard-core"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static native performCRLiteDBUpdate(Lcom/adguard/corelibs/HttpRequestHelper;)Lcom/adguard/corelibs/CoreLibs$UpdateResult;
    .annotation build Landroidx/annotation/NonNull;
    .end annotation
.end method

.method public static native performSafeBrowsingUpdate(Lcom/adguard/corelibs/HttpRequestHelper;)Lcom/adguard/corelibs/CoreLibs$UpdateResult;
.end method

.method public static refreshNetworkParams(Landroid/content/Context;)V
    .locals 3

    .line 1
    sget-object p0, Lcom/adguard/corelibs/CoreLibs;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    new-array v1, v0, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v2, "Refreshing network parameters (reachability cache and DNS servers)"

    .line 7
    .line 8
    invoke-interface {p0, v2, v1}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/adguard/corelibs/proxy/ProxyUtils;->flushReachabilityCache()V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/adguard/corelibs/proxy/ProxyUtils;->dnsChangedNotify()V

    .line 15
    .line 16
    .line 17
    const-string v1, "Finished refreshing network parameters"

    .line 18
    .line 19
    new-array v0, v0, [Ljava/lang/Object;

    .line 20
    .line 21
    invoke-interface {p0, v1, v0}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private static native setDeveloperModeFlags(I)V
.end method

.method public static setDeveloperModeFlags(Ljava/util/EnumSet;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/EnumSet<",
            "Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const/4 v0, 0x0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;

    .line 2
    iget v1, v1, Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;->value:I

    or-int/2addr v0, v1

    goto :goto_0

    .line 3
    :cond_0
    invoke-static {v0}, Lcom/adguard/corelibs/CoreLibs;->setDeveloperModeFlags(I)V

    return-void
.end method


# virtual methods
.method public declared-synchronized deinit(Landroid/content/Context;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    sget-object v0, Lcom/adguard/corelibs/CoreLibs;->networkReceiver:Lcom/adguard/corelibs/CoreLibs$NetworkReceiver;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lcom/adguard/corelibs/CoreLibs;->networkReceiver:Lcom/adguard/corelibs/CoreLibs$NetworkReceiver;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/adguard/corelibs/utils/IOUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    sput-object p1, Lcom/adguard/corelibs/CoreLibs;->networkReceiver:Lcom/adguard/corelibs/CoreLibs$NetworkReceiver;

    .line 20
    .line 21
    invoke-static {}, Lcom/adguard/corelibs/CoreLibs;->deinitNative()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    monitor-exit p0

    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    :try_start_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string v0, "CoreLibs are already deinitialized"

    .line 31
    .line 32
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    :goto_0
    monitor-exit p0

    .line 37
    throw p1
.end method
