.class Lch/qos/logback/core/rolling/helper/Compressor$CompressionRunnable;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lch/qos/logback/core/rolling/helper/Compressor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "CompressionRunnable"
.end annotation


# instance fields
.field final innerEntryName:Ljava/lang/String;

.field final nameOfCompressedFile:Ljava/lang/String;

.field final nameOfFile2Compress:Ljava/lang/String;

.field final synthetic this$0:Lch/qos/logback/core/rolling/helper/Compressor;


# direct methods
.method public constructor <init>(Lch/qos/logback/core/rolling/helper/Compressor;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/core/rolling/helper/Compressor$CompressionRunnable;->this$0:Lch/qos/logback/core/rolling/helper/Compressor;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lch/qos/logback/core/rolling/helper/Compressor$CompressionRunnable;->nameOfFile2Compress:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lch/qos/logback/core/rolling/helper/Compressor$CompressionRunnable;->nameOfCompressedFile:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lch/qos/logback/core/rolling/helper/Compressor$CompressionRunnable;->innerEntryName:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/rolling/helper/Compressor$CompressionRunnable;->this$0:Lch/qos/logback/core/rolling/helper/Compressor;

    .line 2
    .line 3
    iget-object v1, p0, Lch/qos/logback/core/rolling/helper/Compressor$CompressionRunnable;->nameOfFile2Compress:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lch/qos/logback/core/rolling/helper/Compressor$CompressionRunnable;->nameOfCompressedFile:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lch/qos/logback/core/rolling/helper/Compressor$CompressionRunnable;->innerEntryName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2, v3}, Lch/qos/logback/core/rolling/helper/Compressor;->compress(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
