.class Lch/qos/logback/core/net/SMTPAppenderBase$SenderRunnable;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lch/qos/logback/core/net/SMTPAppenderBase;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SenderRunnable"
.end annotation


# instance fields
.field final cyclicBuffer:Lch/qos/logback/core/helpers/CyclicBuffer;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lch/qos/logback/core/helpers/CyclicBuffer<",
            "TE;>;"
        }
    .end annotation
.end field

.field final e:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TE;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lch/qos/logback/core/net/SMTPAppenderBase;


# direct methods
.method public constructor <init>(Lch/qos/logback/core/net/SMTPAppenderBase;Lch/qos/logback/core/helpers/CyclicBuffer;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lch/qos/logback/core/helpers/CyclicBuffer<",
            "TE;>;TE;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lch/qos/logback/core/net/SMTPAppenderBase$SenderRunnable;->this$0:Lch/qos/logback/core/net/SMTPAppenderBase;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lch/qos/logback/core/net/SMTPAppenderBase$SenderRunnable;->cyclicBuffer:Lch/qos/logback/core/helpers/CyclicBuffer;

    .line 7
    .line 8
    iput-object p3, p0, Lch/qos/logback/core/net/SMTPAppenderBase$SenderRunnable;->e:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/net/SMTPAppenderBase$SenderRunnable;->this$0:Lch/qos/logback/core/net/SMTPAppenderBase;

    .line 2
    .line 3
    iget-object v1, p0, Lch/qos/logback/core/net/SMTPAppenderBase$SenderRunnable;->cyclicBuffer:Lch/qos/logback/core/helpers/CyclicBuffer;

    .line 4
    .line 5
    iget-object v2, p0, Lch/qos/logback/core/net/SMTPAppenderBase$SenderRunnable;->e:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, Lch/qos/logback/core/net/SMTPAppenderBase;->sendBuffer(Lch/qos/logback/core/helpers/CyclicBuffer;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
