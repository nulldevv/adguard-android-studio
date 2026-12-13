.class public Lch/qos/logback/classic/spi/LoggerRemoteView;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field static final synthetic $assertionsDisabled:Z = false

.field private static final serialVersionUID:J = 0x45c7d6c89d9f4ae0L


# instance fields
.field final loggerContextView:Lch/qos/logback/classic/spi/LoggerContextVO;

.field final name:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lch/qos/logback/classic/LoggerContext;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggerRemoteView;->name:Ljava/lang/String;

    .line 5
    .line 6
    invoke-virtual {p2}, Lch/qos/logback/classic/LoggerContext;->getLoggerContextRemoteView()Lch/qos/logback/classic/spi/LoggerContextVO;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lch/qos/logback/classic/spi/LoggerRemoteView;->loggerContextView:Lch/qos/logback/classic/spi/LoggerContextVO;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public getLoggerContextView()Lch/qos/logback/classic/spi/LoggerContextVO;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggerRemoteView;->loggerContextView:Lch/qos/logback/classic/spi/LoggerContextVO;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/spi/LoggerRemoteView;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
