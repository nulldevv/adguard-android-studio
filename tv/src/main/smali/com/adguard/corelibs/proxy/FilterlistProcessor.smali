.class public Lcom/adguard/corelibs/proxy/FilterlistProcessor;
.super Ljava/lang/Object;
.source "FilterlistProcessor.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/corelibs/proxy/FilterlistProcessor$Result;,
        Lcom/adguard/corelibs/proxy/FilterlistProcessor$DownloadTaskOutputStream;,
        Lcom/adguard/corelibs/proxy/FilterlistProcessor$Metadata;,
        Lcom/adguard/corelibs/proxy/FilterlistProcessor$Error;,
        Lcom/adguard/corelibs/proxy/FilterlistProcessor$ErrorCode;
    }
.end annotation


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

.method public static synthetic access$000(J[BII)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/adguard/corelibs/proxy/FilterlistProcessor;->processData(J[BII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static downloadAndCompile(Ljava/lang/String;Lcom/adguard/corelibs/proxy/DownloadHelper;Ljava/lang/Iterable;)Lcom/adguard/corelibs/proxy/FilterlistProcessor$Result;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/adguard/corelibs/proxy/DownloadHelper;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/adguard/corelibs/proxy/FilterlistProcessor$Result;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    check-cast p1, Lcom/adguard/corelibs/proxy/DownloadHelper;

    .line 8
    .line 9
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    check-cast p2, Ljava/lang/Iterable;

    .line 13
    .line 14
    invoke-static {p0, p1, p2}, Lcom/adguard/corelibs/proxy/FilterlistProcessor;->downloadAndCompile0(Ljava/lang/String;Lcom/adguard/corelibs/proxy/DownloadHelper;Ljava/lang/Iterable;)Lcom/adguard/corelibs/proxy/FilterlistProcessor$Result;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method private static native downloadAndCompile0(Ljava/lang/String;Lcom/adguard/corelibs/proxy/DownloadHelper;Ljava/lang/Iterable;)Lcom/adguard/corelibs/proxy/FilterlistProcessor$Result;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/adguard/corelibs/proxy/DownloadHelper;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/adguard/corelibs/proxy/FilterlistProcessor$Result;"
        }
    .end annotation
.end method

.method private static native processData(J[BII)V
.end method
