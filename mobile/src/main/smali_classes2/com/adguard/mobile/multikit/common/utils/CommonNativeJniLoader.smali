.class public Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;
.super Ljava/lang/Object;
.source "CommonNativeJniLoader.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082 \u00a2\u0006\u0004\u0008\u0005\u0010\u0003J$\u0010\t\u001a\u00020\u00042\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006H\u0082 \u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;",
        "",
        "<init>",
        "()V",
        "Le7/E;",
        "nativeInitialize",
        "Lkotlin/Function1;",
        "",
        "errorCallback",
        "nativeSetErrorCallback",
        "(Lkotlin/jvm/functions/Function1;)V",
        "LC3/n;",
        "a",
        "LC3/n;",
        "log",
        "b",
        "Lkotlin/jvm/functions/Function1;",
        "errorLoggerCallback",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:LC3/n;

.field public final b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LC3/q;->a:LC3/q;

    .line 5
    .line 6
    const-class v1, Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;

    .line 7
    .line 8
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;->a:LC3/n;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader$a;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader$a;-><init>(Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;->b:Lkotlin/jvm/functions/Function1;

    .line 24
    .line 25
    :try_start_0
    const-string v1, "common_native_jni"

    .line 26
    .line 27
    invoke-static {v1}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {p0}, Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;->nativeInitialize()V

    .line 31
    .line 32
    .line 33
    invoke-direct {p0, v0}, Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;->nativeSetErrorCallback(Lkotlin/jvm/functions/Function1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;->a:LC3/n;

    .line 39
    .line 40
    const-string v2, "The error occurred while loading \'common_native_jni\' lib"

    .line 41
    .line 42
    invoke-interface {v1, v2, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    :goto_0
    return-void
.end method

.method public static final synthetic a(Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;)LC3/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;->a:LC3/n;

    .line 2
    .line 3
    return-object p0
.end method

.method private final native nativeInitialize()V
.end method

.method private final native nativeSetErrorCallback(Lkotlin/jvm/functions/Function1;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation
.end method
