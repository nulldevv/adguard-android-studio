.class public final Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;
.super Ljava/lang/Object;
.source "JsonerDriver.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082 \u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0007\u001a\u00020\u0004H\u0082 \u00a2\u0006\u0004\u0008\t\u0010\nJ\u0018\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0082 \u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0008H\u0082 \u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0014\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;",
        "",
        "<init>",
        "()V",
        "",
        "nativeCreateDocument",
        "()J",
        "navDocPtr",
        "",
        "nativeSerialize",
        "(J)Ljava/lang/String;",
        "Lm6/E;",
        "nativeCloseDocument",
        "(J)V",
        "json",
        "nativeCreateDeserializer",
        "(Ljava/lang/String;)J",
        "Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;",
        "c",
        "()Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;",
        "driver",
        "d",
        "(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)Ljava/lang/String;",
        "a",
        "(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)V",
        "Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;",
        "b",
        "(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;",
        "jsoner_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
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

.method private final native nativeCloseDocument(J)V
.end method

.method private final native nativeCreateDeserializer(Ljava/lang/String;)J
.end method

.method private final native nativeCreateDocument()J
.end method

.method private final native nativeSerialize(J)Ljava/lang/String;
.end method


# virtual methods
.method public final a(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)V
    .locals 2

    .line 1
    const-string v0, "driver"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->b()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-direct {p0, v0, v1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;->nativeCloseDocument(J)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final b(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;
    .locals 4

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lb3/a;->a:Lb3/a;

    .line 7
    .line 8
    invoke-virtual {v0}, Lb3/a;->a()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;->nativeCreateDeserializer(Ljava/lang/String;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    const-wide/16 v2, 0x0

    .line 16
    .line 17
    cmp-long v2, v0, v2

    .line 18
    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    return-object p1

    .line 23
    :cond_0
    new-instance v2, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;

    .line 24
    .line 25
    invoke-direct {v2, v0, v1, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;-><init>(JLjava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-object v2
.end method

.method public final c()Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;
    .locals 3

    .line 1
    sget-object v0, Lb3/a;->a:Lb3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb3/a;->a()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;->nativeCreateDocument()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    new-instance v2, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 11
    .line 12
    invoke-direct {v2, v0, v1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;-><init>(J)V

    .line 13
    .line 14
    .line 15
    return-object v2
.end method

.method public final d(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "driver"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->b()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-direct {p0, v0, v1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;->nativeSerialize(J)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method
