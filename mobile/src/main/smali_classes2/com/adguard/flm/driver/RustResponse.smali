.class public final Lcom/adguard/flm/driver/RustResponse;
.super Ljava/lang/Object;
.source "RustResponse.android.kt"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0012\u0008\u0000\u0018\u00002\u00020\u0001B3\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086 \u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R\u0017\u0010\u0008\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\u0013\u001a\u0004\u0008\u001a\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001e\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/adguard/flm/driver/RustResponse;",
        "Ljava/lang/AutoCloseable;",
        "",
        "rustResponseHandle",
        "Ljava/nio/ByteBuffer;",
        "resultDataBuffer",
        "",
        "ffiError",
        "flmHandle",
        "Lcom/adguard/flm/support/RustResponseType;",
        "responseType",
        "<init>",
        "(JLjava/nio/ByteBuffer;ZJLcom/adguard/flm/support/RustResponseType;)V",
        "Le7/E;",
        "close",
        "()V",
        "handle",
        "nativeFreeResponse",
        "(J)V",
        "J",
        "Ljava/nio/ByteBuffer;",
        "getResultDataBuffer",
        "()Ljava/nio/ByteBuffer;",
        "Z",
        "getFfiError",
        "()Z",
        "getFlmHandle",
        "()J",
        "Lcom/adguard/flm/support/RustResponseType;",
        "getResponseType",
        "()Lcom/adguard/flm/support/RustResponseType;",
        "flm_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field private final ffiError:Z

.field private final flmHandle:J

.field private final responseType:Lcom/adguard/flm/support/RustResponseType;

.field private final resultDataBuffer:Ljava/nio/ByteBuffer;

.field private final rustResponseHandle:J


# direct methods
.method public constructor <init>(JLjava/nio/ByteBuffer;ZJLcom/adguard/flm/support/RustResponseType;)V
    .locals 1

    .line 1
    const-string v0, "responseType"

    .line 2
    .line 3
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-wide p1, p0, Lcom/adguard/flm/driver/RustResponse;->rustResponseHandle:J

    .line 10
    .line 11
    iput-object p3, p0, Lcom/adguard/flm/driver/RustResponse;->resultDataBuffer:Ljava/nio/ByteBuffer;

    .line 12
    .line 13
    iput-boolean p4, p0, Lcom/adguard/flm/driver/RustResponse;->ffiError:Z

    .line 14
    .line 15
    iput-wide p5, p0, Lcom/adguard/flm/driver/RustResponse;->flmHandle:J

    .line 16
    .line 17
    iput-object p7, p0, Lcom/adguard/flm/driver/RustResponse;->responseType:Lcom/adguard/flm/support/RustResponseType;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public close()V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/flm/driver/RustResponse;->rustResponseHandle:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/adguard/flm/driver/RustResponse;->nativeFreeResponse(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getFfiError()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/flm/driver/RustResponse;->ffiError:Z

    .line 2
    .line 3
    return v0
.end method

.method public final getFlmHandle()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/flm/driver/RustResponse;->flmHandle:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getResponseType()Lcom/adguard/flm/support/RustResponseType;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/driver/RustResponse;->responseType:Lcom/adguard/flm/support/RustResponseType;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getResultDataBuffer()Ljava/nio/ByteBuffer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/driver/RustResponse;->resultDataBuffer:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    return-object v0
.end method

.method public final native nativeFreeResponse(J)V
.end method
