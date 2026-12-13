.class public Lch/qos/logback/core/net/SyslogOutputStream;
.super Ljava/io/OutputStream;


# static fields
.field private static final MAX_LEN:I = 0x400


# instance fields
.field private address:Ljava/net/InetAddress;

.field private baos:Ljava/io/ByteArrayOutputStream;

.field private ds:Ljava/net/DatagramSocket;

.field private final port:I


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lch/qos/logback/core/net/SyslogOutputStream;->baos:Ljava/io/ByteArrayOutputStream;

    .line 10
    .line 11
    invoke-static {p1}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lch/qos/logback/core/net/SyslogOutputStream;->address:Ljava/net/InetAddress;

    .line 16
    .line 17
    iput p2, p0, Lch/qos/logback/core/net/SyslogOutputStream;->port:I

    .line 18
    .line 19
    new-instance p1, Ljava/net/DatagramSocket;

    .line 20
    .line 21
    invoke-direct {p1}, Ljava/net/DatagramSocket;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lch/qos/logback/core/net/SyslogOutputStream;->ds:Ljava/net/DatagramSocket;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/net/SyslogOutputStream;->ds:Ljava/net/DatagramSocket;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/net/DatagramSocket;->close()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lch/qos/logback/core/net/SyslogOutputStream;->address:Ljava/net/InetAddress;

    .line 10
    .line 11
    iput-object v0, p0, Lch/qos/logback/core/net/SyslogOutputStream;->ds:Ljava/net/DatagramSocket;

    .line 12
    .line 13
    return-void
.end method

.method public flush()V
    .locals 5

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/net/SyslogOutputStream;->baos:Ljava/io/ByteArrayOutputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/net/DatagramPacket;

    .line 8
    .line 9
    array-length v2, v0

    .line 10
    iget-object v3, p0, Lch/qos/logback/core/net/SyslogOutputStream;->address:Ljava/net/InetAddress;

    .line 11
    .line 12
    iget v4, p0, Lch/qos/logback/core/net/SyslogOutputStream;->port:I

    .line 13
    .line 14
    invoke-direct {v1, v0, v2, v3, v4}, Ljava/net/DatagramPacket;-><init>([BILjava/net/InetAddress;I)V

    .line 15
    .line 16
    .line 17
    iget-object v2, p0, Lch/qos/logback/core/net/SyslogOutputStream;->baos:Ljava/io/ByteArrayOutputStream;

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/16 v3, 0x400

    .line 24
    .line 25
    if-le v2, v3, :cond_0

    .line 26
    .line 27
    new-instance v2, Ljava/io/ByteArrayOutputStream;

    .line 28
    .line 29
    invoke-direct {v2}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v2, p0, Lch/qos/logback/core/net/SyslogOutputStream;->baos:Ljava/io/ByteArrayOutputStream;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object v2, p0, Lch/qos/logback/core/net/SyslogOutputStream;->baos:Ljava/io/ByteArrayOutputStream;

    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->reset()V

    .line 38
    .line 39
    .line 40
    :goto_0
    array-length v0, v0

    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    iget-object v0, p0, Lch/qos/logback/core/net/SyslogOutputStream;->ds:Ljava/net/DatagramSocket;

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/net/DatagramSocket;->send(Ljava/net/DatagramPacket;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    return-void
.end method

.method public getPort()I
    .locals 1

    .line 1
    iget v0, p0, Lch/qos/logback/core/net/SyslogOutputStream;->port:I

    .line 2
    .line 3
    return v0
.end method

.method public getSendBufferSize()I
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/net/SyslogOutputStream;->ds:Ljava/net/DatagramSocket;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/net/DatagramSocket;->getSendBufferSize()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public write(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/net/SyslogOutputStream;->baos:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v0, p1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    return-void
.end method

.method public write([BII)V
    .locals 1

    .line 2
    iget-object v0, p0, Lch/qos/logback/core/net/SyslogOutputStream;->baos:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v0, p1, p2, p3}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    return-void
.end method
