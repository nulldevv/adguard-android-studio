.class public final Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;
.super Ljava/lang/Object;
.source "SerializedJsonViewDriver.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008)\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J \u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0082 \u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0018\u0010\u000c\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0082 \u00a2\u0006\u0004\u0008\u000c\u0010\u0005J\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0082 \u00a2\u0006\u0004\u0008\r\u0010\u0005J(\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0007H\u0082 \u00a2\u0006\u0004\u0008\u000f\u0010\u0010J(\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0011H\u0082 \u00a2\u0006\u0004\u0008\u000f\u0010\u0012J(\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0002H\u0082 \u00a2\u0006\u0004\u0008\u000f\u0010\u0013J(\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0014H\u0082 \u00a2\u0006\u0004\u0008\u000f\u0010\u0015J(\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0016H\u0082 \u00a2\u0006\u0004\u0008\u000f\u0010\u0017J \u0010\u0018\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0007H\u0082 \u00a2\u0006\u0004\u0008\u0018\u0010\u000bJ \u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0007H\u0082 \u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ \u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0007H\u0082 \u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ \u0010\u001c\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0082 \u00a2\u0006\u0004\u0008\u001c\u0010\u000bJ \u0010\u001c\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0011H\u0082 \u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0082 \u00a2\u0006\u0004\u0008\u001e\u0010\u0005J\u0018\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0082 \u00a2\u0006\u0004\u0008\u001f\u0010 J\u0018\u0010!\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0082 \u00a2\u0006\u0004\u0008!\u0010\u0005J\u0015\u0010\"\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\"\u0010#J\r\u0010$\u001a\u00020\t\u00a2\u0006\u0004\u0008$\u0010%J\r\u0010&\u001a\u00020\t\u00a2\u0006\u0004\u0008&\u0010%J\u001d\u0010\'\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\'\u0010(J\u001d\u0010)\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0011\u00a2\u0006\u0004\u0008)\u0010*J\u001d\u0010+\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0002\u00a2\u0006\u0004\u0008+\u0010,J\u001d\u0010-\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0014\u00a2\u0006\u0004\u0008-\u0010.J\u001d\u0010/\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0016\u00a2\u0006\u0004\u0008/\u00100J\u0015\u00101\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0007\u00a2\u0006\u0004\u00081\u0010#J\u0015\u00102\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0007\u00a2\u0006\u0004\u00082\u00103J\u0015\u00104\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0007\u00a2\u0006\u0004\u00084\u00103J\u0015\u00105\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u00085\u0010#J\u0015\u00106\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0011\u00a2\u0006\u0004\u00086\u00107J\r\u00108\u001a\u00020\t\u00a2\u0006\u0004\u00088\u0010%J\r\u00109\u001a\u00020\u0000\u00a2\u0006\u0004\u00089\u0010:J\r\u0010;\u001a\u00020\t\u00a2\u0006\u0004\u0008;\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008;\u0010<\u001a\u0004\u0008=\u0010>\u00a8\u0006?"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;",
        "",
        "",
        "navDocPtr",
        "<init>",
        "(J)V",
        "handle",
        "",
        "value",
        "Lm6/E;",
        "nativeSet",
        "(JLjava/lang/String;)V",
        "nativeSetNull",
        "nativeSetArray",
        "key",
        "nativePut",
        "(JLjava/lang/String;Ljava/lang/String;)V",
        "",
        "(JLjava/lang/String;I)V",
        "(JLjava/lang/String;J)V",
        "",
        "(JLjava/lang/String;D)V",
        "",
        "(JLjava/lang/String;Z)V",
        "nativePutNull",
        "nativePutObjectField",
        "(JLjava/lang/String;)J",
        "nativePutArrayField",
        "nativePush",
        "(JI)V",
        "nativePushNull",
        "nativePushObjectElement",
        "(J)J",
        "nativeCloseChild",
        "o",
        "(Ljava/lang/String;)V",
        "q",
        "()V",
        "p",
        "j",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "h",
        "(Ljava/lang/String;I)V",
        "i",
        "(Ljava/lang/String;J)V",
        "g",
        "(Ljava/lang/String;D)V",
        "k",
        "(Ljava/lang/String;Z)V",
        "m",
        "n",
        "(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;",
        "l",
        "d",
        "c",
        "(I)V",
        "e",
        "f",
        "()Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;",
        "a",
        "J",
        "b",
        "()J",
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


# direct methods
.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 5
    .line 6
    return-void
.end method

.method private final native nativeCloseChild(J)V
.end method

.method private final native nativePush(JI)V
.end method

.method private final native nativePush(JLjava/lang/String;)V
.end method

.method private final native nativePushNull(J)V
.end method

.method private final native nativePushObjectElement(J)J
.end method

.method private final native nativePut(JLjava/lang/String;D)V
.end method

.method private final native nativePut(JLjava/lang/String;I)V
.end method

.method private final native nativePut(JLjava/lang/String;J)V
.end method

.method private final native nativePut(JLjava/lang/String;Ljava/lang/String;)V
.end method

.method private final native nativePut(JLjava/lang/String;Z)V
.end method

.method private final native nativePutArrayField(JLjava/lang/String;)J
.end method

.method private final native nativePutNull(JLjava/lang/String;)V
.end method

.method private final native nativePutObjectField(JLjava/lang/String;)J
.end method

.method private final native nativeSet(JLjava/lang/String;)V
.end method

.method private final native nativeSetArray(J)V
.end method

.method private final native nativeSetNull(J)V
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 2
    .line 3
    invoke-direct {p0, v0, v1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->nativeCloseChild(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final c(I)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 2
    .line 3
    invoke-direct {p0, v0, v1, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->nativePush(JI)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final d(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 7
    .line 8
    invoke-direct {p0, v0, v1, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->nativePush(JLjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final e()V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 2
    .line 3
    invoke-direct {p0, v0, v1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->nativePushNull(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final f()Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;
    .locals 3

    .line 1
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 2
    .line 3
    invoke-direct {p0, v0, v1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->nativePushObjectElement(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    new-instance v2, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 8
    .line 9
    invoke-direct {v2, v0, v1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;-><init>(J)V

    .line 10
    .line 11
    .line 12
    return-object v2
.end method

.method public final g(Ljava/lang/String;D)V
    .locals 7

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v2, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 7
    .line 8
    move-object v1, p0

    .line 9
    move-object v4, p1

    .line 10
    move-wide v5, p2

    .line 11
    invoke-direct/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->nativePut(JLjava/lang/String;D)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final h(Ljava/lang/String;I)V
    .locals 2

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 7
    .line 8
    invoke-direct {p0, v0, v1, p1, p2}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->nativePut(JLjava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final i(Ljava/lang/String;J)V
    .locals 7

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v2, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 7
    .line 8
    move-object v1, p0

    .line 9
    move-object v4, p1

    .line 10
    move-wide v5, p2

    .line 11
    invoke-direct/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->nativePut(JLjava/lang/String;J)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final j(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 12
    .line 13
    invoke-direct {p0, v0, v1, p1, p2}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->nativePut(JLjava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final k(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 7
    .line 8
    invoke-direct {p0, v0, v1, p1, p2}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->nativePut(JLjava/lang/String;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final l(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;
    .locals 2

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 7
    .line 8
    invoke-direct {p0, v0, v1, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->nativePutArrayField(JLjava/lang/String;)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    new-instance p1, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 13
    .line 14
    invoke-direct {p1, v0, v1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;-><init>(J)V

    .line 15
    .line 16
    .line 17
    return-object p1
.end method

.method public final m(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 7
    .line 8
    invoke-direct {p0, v0, v1, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->nativePutNull(JLjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final n(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;
    .locals 2

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 7
    .line 8
    invoke-direct {p0, v0, v1, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->nativePutObjectField(JLjava/lang/String;)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    new-instance p1, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 13
    .line 14
    invoke-direct {p1, v0, v1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;-><init>(J)V

    .line 15
    .line 16
    .line 17
    return-object p1
.end method

.method public final o(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 7
    .line 8
    invoke-direct {p0, v0, v1, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->nativeSet(JLjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final p()V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 2
    .line 3
    invoke-direct {p0, v0, v1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->nativeSetArray(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final q()V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a:J

    .line 2
    .line 3
    invoke-direct {p0, v0, v1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->nativeSetNull(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
