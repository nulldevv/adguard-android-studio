.class Lch/qos/logback/core/net/SocketConnectorBase$FixedDelay;
.super Ljava/lang/Object;

# interfaces
.implements Lch/qos/logback/core/net/SocketConnectorBase$DelayStrategy;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lch/qos/logback/core/net/SocketConnectorBase;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "FixedDelay"
.end annotation


# instance fields
.field private nextDelay:I

.field private final retryDelay:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lch/qos/logback/core/net/SocketConnectorBase$FixedDelay;->nextDelay:I

    .line 5
    .line 6
    iput p2, p0, Lch/qos/logback/core/net/SocketConnectorBase$FixedDelay;->retryDelay:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public nextDelay()I
    .locals 2

    .line 1
    iget v0, p0, Lch/qos/logback/core/net/SocketConnectorBase$FixedDelay;->nextDelay:I

    .line 2
    .line 3
    iget v1, p0, Lch/qos/logback/core/net/SocketConnectorBase$FixedDelay;->retryDelay:I

    .line 4
    .line 5
    iput v1, p0, Lch/qos/logback/core/net/SocketConnectorBase$FixedDelay;->nextDelay:I

    .line 6
    .line 7
    return v0
.end method
