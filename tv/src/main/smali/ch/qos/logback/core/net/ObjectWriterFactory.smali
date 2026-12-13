.class public Lch/qos/logback/core/net/ObjectWriterFactory;
.super Ljava/lang/Object;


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


# virtual methods
.method public newAutoFlushingObjectWriter(Ljava/io/OutputStream;)Lch/qos/logback/core/net/AutoFlushingObjectWriter;
    .locals 2

    .line 1
    new-instance v0, Lch/qos/logback/core/net/AutoFlushingObjectWriter;

    .line 2
    .line 3
    new-instance v1, Ljava/io/ObjectOutputStream;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Ljava/io/ObjectOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 6
    .line 7
    .line 8
    const/16 p1, 0x46

    .line 9
    .line 10
    invoke-direct {v0, v1, p1}, Lch/qos/logback/core/net/AutoFlushingObjectWriter;-><init>(Ljava/io/ObjectOutputStream;I)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
