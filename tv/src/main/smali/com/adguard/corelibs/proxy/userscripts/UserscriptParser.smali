.class public Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser;
.super Ljava/lang/Object;
.source "UserscriptParser.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser$DownloadTaskOutputStream;,
        Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser$UnsupportedUserstyleException;
    }
.end annotation


# static fields
.field private static final LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;


# instance fields
.field private downloadHelper:Lcom/adguard/corelibs/proxy/DownloadHelper;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/corelibs/logger/NativeLogger;->getFacade(Ljava/lang/Class;)Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 8
    .line 9
    invoke-static {}, Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser;->init()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Lcom/adguard/corelibs/proxy/DownloadHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser;->downloadHelper:Lcom/adguard/corelibs/proxy/DownloadHelper;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic access$000(J[BII)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser;->processData(J[BII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private download(Ljava/lang/String;J)I
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser$DownloadTaskOutputStream;

    .line 2
    .line 3
    invoke-direct {v0, p2, p3}, Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser$DownloadTaskOutputStream;-><init>(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    :try_start_1
    iget-object p2, p0, Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser;->downloadHelper:Lcom/adguard/corelibs/proxy/DownloadHelper;

    .line 7
    .line 8
    invoke-interface {p2, p1, v0}, Lcom/adguard/corelibs/proxy/DownloadHelper;->download(Ljava/lang/String;Ljava/io/OutputStream;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 9
    .line 10
    .line 11
    :try_start_2
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :catchall_0
    move-exception p2

    .line 17
    goto :goto_1

    .line 18
    :catchall_1
    move-exception p2

    .line 19
    :try_start_3
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_2
    move-exception p3

    .line 24
    :try_start_4
    invoke-virtual {p2, p3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 28
    :goto_1
    sget-object p3, Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 29
    .line 30
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v1, "Error downloading userscript: "

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-interface {p3, p1, p2}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->warn(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    const/4 p1, 0x1

    .line 55
    return p1
.end method

.method private static native init()V
.end method

.method private static native processData(J[BII)V
.end method


# virtual methods
.method public native isUpdateAvailable(Ljava/lang/String;Ljava/lang/String;)Z
.end method

.method public native makeMetaJson(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;
.end method
