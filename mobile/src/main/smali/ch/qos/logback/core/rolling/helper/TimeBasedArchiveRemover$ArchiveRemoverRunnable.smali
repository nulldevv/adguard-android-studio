.class Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$ArchiveRemoverRunnable;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ArchiveRemoverRunnable"
.end annotation


# instance fields
.field now:Ljava/util/Date;

.field final synthetic this$0:Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;


# direct methods
.method public constructor <init>(Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$ArchiveRemoverRunnable;->this$0:Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$ArchiveRemoverRunnable;->now:Ljava/util/Date;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$ArchiveRemoverRunnable;->this$0:Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;

    .line 2
    .line 3
    iget-object v1, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$ArchiveRemoverRunnable;->now:Ljava/util/Date;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->clean(Ljava/util/Date;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
