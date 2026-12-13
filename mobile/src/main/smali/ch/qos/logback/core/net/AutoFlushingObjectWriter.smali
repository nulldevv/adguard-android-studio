.class public Lch/qos/logback/core/net/AutoFlushingObjectWriter;
.super Ljava/lang/Object;

# interfaces
.implements Lch/qos/logback/core/net/ObjectWriter;


# instance fields
.field private final objectOutputStream:Ljava/io/ObjectOutputStream;

.field private final resetFrequency:I

.field private writeCounter:I


# direct methods
.method public constructor <init>(Ljava/io/ObjectOutputStream;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lch/qos/logback/core/net/AutoFlushingObjectWriter;->writeCounter:I

    .line 6
    .line 7
    iput-object p1, p0, Lch/qos/logback/core/net/AutoFlushingObjectWriter;->objectOutputStream:Ljava/io/ObjectOutputStream;

    .line 8
    .line 9
    iput p2, p0, Lch/qos/logback/core/net/AutoFlushingObjectWriter;->resetFrequency:I

    .line 10
    .line 11
    return-void
.end method

.method private preventMemoryLeak()V
    .locals 2

    .line 1
    iget v0, p0, Lch/qos/logback/core/net/AutoFlushingObjectWriter;->writeCounter:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lch/qos/logback/core/net/AutoFlushingObjectWriter;->writeCounter:I

    .line 6
    .line 7
    iget v1, p0, Lch/qos/logback/core/net/AutoFlushingObjectWriter;->resetFrequency:I

    .line 8
    .line 9
    if-lt v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lch/qos/logback/core/net/AutoFlushingObjectWriter;->objectOutputStream:Ljava/io/ObjectOutputStream;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/io/ObjectOutputStream;->reset()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput v0, p0, Lch/qos/logback/core/net/AutoFlushingObjectWriter;->writeCounter:I

    .line 18
    .line 19
    :cond_0
    return-void
.end method


# virtual methods
.method public write(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/net/AutoFlushingObjectWriter;->objectOutputStream:Ljava/io/ObjectOutputStream;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lch/qos/logback/core/net/AutoFlushingObjectWriter;->objectOutputStream:Ljava/io/ObjectOutputStream;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/io/ObjectOutputStream;->flush()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lch/qos/logback/core/net/AutoFlushingObjectWriter;->preventMemoryLeak()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
