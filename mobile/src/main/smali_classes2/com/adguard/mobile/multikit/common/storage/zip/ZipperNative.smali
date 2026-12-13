.class public final Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative;
.super Ljava/lang/Object;
.source "ZipperNative.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\u0008\u0003\u0008\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JJ\u0010\u0010\u001a\u00020\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000b2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0082 \u00a2\u0006\u0004\u0008\u0010\u0010\u0011J(\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000bH\u0082 \u00a2\u0006\u0004\u0008\u0016\u0010\u0017J5\u0010\u0018\u001a\u00020\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\"\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0086 \u00a2\u0006\u0004\u0008\u001f\u0010 \u00a8\u0006!"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative;",
        "",
        "<init>",
        "()V",
        "",
        "Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry;",
        "entries",
        "",
        "compression",
        "Lcom/adguard/mobile/multikit/common/storage/zip/WriteCallback;",
        "writeCallback",
        "Ljava/lang/reflect/Method;",
        "writeMethod",
        "Lcom/adguard/mobile/multikit/common/storage/zip/ProgressCallback;",
        "progressCallback",
        "progressMethod",
        "nativeZipStreamingWithMethod",
        "([Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry;ILcom/adguard/mobile/multikit/common/storage/zip/WriteCallback;Ljava/lang/reflect/Method;Lcom/adguard/mobile/multikit/common/storage/zip/ProgressCallback;Ljava/lang/reflect/Method;)I",
        "fd",
        "Lcom/adguard/mobile/multikit/common/storage/zip/EntryInfoCallback;",
        "callback",
        "callbackMethod",
        "nativeListEntriesWithMethod",
        "(ILcom/adguard/mobile/multikit/common/storage/zip/EntryInfoCallback;Ljava/lang/reflect/Method;)I",
        "b",
        "([Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry;ILcom/adguard/mobile/multikit/common/storage/zip/WriteCallback;Lcom/adguard/mobile/multikit/common/storage/zip/ProgressCallback;)I",
        "a",
        "(ILcom/adguard/mobile/multikit/common/storage/zip/EntryInfoCallback;)I",
        "",
        "entryPath",
        "",
        "nativeReadEntry",
        "(ILjava/lang/String;)[B",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final a:Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative;->a:Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative$a;

    .line 8
    .line 9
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

.method private final native nativeListEntriesWithMethod(ILcom/adguard/mobile/multikit/common/storage/zip/EntryInfoCallback;Ljava/lang/reflect/Method;)I
.end method

.method private final native nativeZipStreamingWithMethod([Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry;ILcom/adguard/mobile/multikit/common/storage/zip/WriteCallback;Ljava/lang/reflect/Method;Lcom/adguard/mobile/multikit/common/storage/zip/ProgressCallback;Ljava/lang/reflect/Method;)I
.end method


# virtual methods
.method public final a(ILcom/adguard/mobile/multikit/common/storage/zip/EntryInfoCallback;)I
    .locals 1

    .line 1
    const-string v0, "callback"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative$b;

    .line 7
    .line 8
    invoke-direct {v0, p2}, Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative$b;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LC7/c;->f(LA7/f;)Ljava/lang/reflect/Method;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x4

    .line 18
    return p1

    .line 19
    :cond_0
    invoke-direct {p0, p1, p2, v0}, Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative;->nativeListEntriesWithMethod(ILcom/adguard/mobile/multikit/common/storage/zip/EntryInfoCallback;Ljava/lang/reflect/Method;)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1
.end method

.method public final b([Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry;ILcom/adguard/mobile/multikit/common/storage/zip/WriteCallback;Lcom/adguard/mobile/multikit/common/storage/zip/ProgressCallback;)I
    .locals 8

    .line 1
    const-string v0, "entries"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "writeCallback"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative$d;

    .line 12
    .line 13
    invoke-direct {v0, p3}, Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative$d;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LC7/c;->f(LA7/f;)Ljava/lang/reflect/Method;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    if-nez v5, :cond_0

    .line 21
    .line 22
    const/4 p1, 0x4

    .line 23
    return p1

    .line 24
    :cond_0
    if-eqz p4, :cond_1

    .line 25
    .line 26
    new-instance v0, Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative$c;

    .line 27
    .line 28
    invoke-direct {v0, p4}, Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative$c;-><init>(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, LC7/c;->f(LA7/f;)Ljava/lang/reflect/Method;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    :goto_0
    move-object v7, v0

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/4 v0, 0x0

    .line 38
    goto :goto_0

    .line 39
    :goto_1
    move-object v1, p0

    .line 40
    move-object v2, p1

    .line 41
    move v3, p2

    .line 42
    move-object v4, p3

    .line 43
    move-object v6, p4

    .line 44
    invoke-direct/range {v1 .. v7}, Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative;->nativeZipStreamingWithMethod([Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry;ILcom/adguard/mobile/multikit/common/storage/zip/WriteCallback;Ljava/lang/reflect/Method;Lcom/adguard/mobile/multikit/common/storage/zip/ProgressCallback;Ljava/lang/reflect/Method;)I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    return p1
.end method

.method public final native nativeReadEntry(ILjava/lang/String;)[B
.end method
