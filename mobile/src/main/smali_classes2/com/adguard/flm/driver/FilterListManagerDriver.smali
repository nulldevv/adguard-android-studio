.class public final Lcom/adguard/flm/driver/FilterListManagerDriver;
.super Ljava/lang/Object;
.source "FilterListManagerDriver.android.kt"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/flm/driver/FilterListManagerDriver$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\t\u0008\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0008H\u0086 \u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0086 \u00a2\u0006\u0004\u0008\u0015\u0010\u0016J(\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0008H\u0086 \u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u001a\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/adguard/flm/driver/FilterListManagerDriver;",
        "Ljava/lang/AutoCloseable;",
        "Lcom/adguard/flm/protobuf/Configuration;",
        "configuration",
        "<init>",
        "(Lcom/adguard/flm/protobuf/Configuration;)V",
        "Lcom/adguard/flm/support/FFIMethod;",
        "method",
        "",
        "data",
        "Lcom/adguard/flm/driver/RustResponse;",
        "call",
        "(Lcom/adguard/flm/support/FFIMethod;[B)Lcom/adguard/flm/driver/RustResponse;",
        "Le7/E;",
        "close",
        "()V",
        "bytes",
        "nativeInitProtobuf",
        "([B)Lcom/adguard/flm/driver/RustResponse;",
        "",
        "handle",
        "nativeFreeHandle",
        "(J)V",
        "inputBuffer",
        "nativeCall",
        "(JLcom/adguard/flm/support/FFIMethod;[B)Lcom/adguard/flm/driver/RustResponse;",
        "J",
        "Companion",
        "flm_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final Companion:Lcom/adguard/flm/driver/FilterListManagerDriver$Companion;


# instance fields
.field private final handle:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/flm/driver/FilterListManagerDriver$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/flm/driver/FilterListManagerDriver$Companion;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/flm/driver/FilterListManagerDriver;->Companion:Lcom/adguard/flm/driver/FilterListManagerDriver$Companion;

    .line 8
    .line 9
    const-string v0, "filter_list_manager_jni"

    .line 10
    .line 11
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public constructor <init>(Lcom/adguard/flm/protobuf/Configuration;)V
    .locals 4

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/squareup/wire/m;->encode()[B

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/adguard/flm/driver/FilterListManagerDriver;->nativeInitProtobuf([B)Lcom/adguard/flm/driver/RustResponse;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    :try_start_0
    invoke-virtual {p1}, Lcom/adguard/flm/driver/RustResponse;->getFfiError()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/adguard/flm/driver/RustResponse;->getResponseType()Lcom/adguard/flm/support/RustResponseType;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget-object v1, Lcom/adguard/flm/support/RustResponseType;->FLMHandlePointer:Lcom/adguard/flm/support/RustResponseType;

    .line 28
    .line 29
    if-ne v0, v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/adguard/flm/driver/RustResponse;->getFlmHandle()J

    .line 32
    .line 33
    .line 34
    move-result-wide v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    const/4 v2, 0x0

    .line 36
    invoke-static {p1, v2}, Lr7/a;->a(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    iput-wide v0, p0, Lcom/adguard/flm/driver/FilterListManagerDriver;->handle:J

    .line 40
    .line 41
    return-void

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    :try_start_1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/adguard/flm/driver/RustResponse;->getResponseType()Lcom/adguard/flm/support/RustResponseType;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    new-instance v2, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v3, "Expected FLMHandlePointer response type, got: "

    .line 56
    .line 57
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw v0

    .line 71
    :cond_1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 72
    .line 73
    const-string v1, "Failed to initialize FilterListManager: FFI error"

    .line 74
    .line 75
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    :goto_0
    :try_start_2
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 80
    :catchall_1
    move-exception v1

    .line 81
    invoke-static {p1, v0}, Lr7/a;->a(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    throw v1
.end method


# virtual methods
.method public final call(Lcom/adguard/flm/support/FFIMethod;[B)Lcom/adguard/flm/driver/RustResponse;
    .locals 2

    .line 1
    const-string v0, "method"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "data"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-wide v0, p0, Lcom/adguard/flm/driver/FilterListManagerDriver;->handle:J

    .line 12
    .line 13
    invoke-virtual {p0, v0, v1, p1, p2}, Lcom/adguard/flm/driver/FilterListManagerDriver;->nativeCall(JLcom/adguard/flm/support/FFIMethod;[B)Lcom/adguard/flm/driver/RustResponse;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public close()V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/flm/driver/FilterListManagerDriver;->handle:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/adguard/flm/driver/FilterListManagerDriver;->nativeFreeHandle(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final native nativeCall(JLcom/adguard/flm/support/FFIMethod;[B)Lcom/adguard/flm/driver/RustResponse;
.end method

.method public final native nativeFreeHandle(J)V
.end method

.method public final native nativeInitProtobuf([B)Lcom/adguard/flm/driver/RustResponse;
.end method
