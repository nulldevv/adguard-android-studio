.class public final Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;
.super Ljava/lang/Object;
.source "DeserializedJsonViewDriver.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001a\u0010\u0008\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 \u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 \u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001a\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 \u00a2\u0006\u0004\u0008\r\u0010\tJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 \u00a2\u0006\u0004\u0008\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0012\u0010\u0010J\r\u0010\u0013\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u0010\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;",
        "",
        "",
        "deserializerPtr",
        "",
        "json",
        "<init>",
        "(JLjava/lang/String;)V",
        "nativeGetString",
        "(J)Ljava/lang/String;",
        "Lm6/E;",
        "nativeCloseDeserializer",
        "(J)V",
        "nativePackObject",
        "nativePackArray",
        "d",
        "()Ljava/lang/String;",
        "c",
        "b",
        "a",
        "()V",
        "J",
        "getDeserializerPtr",
        "()J",
        "Ljava/lang/String;",
        "getJson",
        "jsoner_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:J

.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(JLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method private final native nativeCloseDeserializer(J)V
.end method

.method private final native nativeGetString(J)Ljava/lang/String;
.end method

.method private final native nativePackArray(J)Ljava/lang/String;
.end method

.method private final native nativePackObject(J)Ljava/lang/String;
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->a:J

    .line 2
    .line 3
    invoke-direct {p0, v0, v1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->nativeCloseDeserializer(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b()Ljava/lang/String;
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->a:J

    .line 2
    .line 3
    invoke-direct {p0, v0, v1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->nativeGetString(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->a:J

    .line 2
    .line 3
    invoke-direct {p0, v0, v1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->nativePackArray(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final d()Ljava/lang/String;
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->a:J

    .line 2
    .line 3
    invoke-direct {p0, v0, v1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->nativePackObject(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
