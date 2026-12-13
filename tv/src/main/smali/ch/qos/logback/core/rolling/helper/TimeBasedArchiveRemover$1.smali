.class Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$1;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/io/FilenameFilter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->createExpiredFileFilter(Ljava/util/Date;)Ljava/io/FilenameFilter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;

.field final synthetic val$baseDate:Ljava/util/Date;


# direct methods
.method public constructor <init>(Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$1;->this$0:Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;

    .line 2
    .line 3
    iput-object p2, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$1;->val$baseDate:Ljava/util/Date;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/io/File;Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object p1, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$1;->this$0:Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;

    .line 2
    .line 3
    invoke-static {p1}, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->access$000(Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;)Lch/qos/logback/core/rolling/helper/DateParser;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p2}, Lch/qos/logback/core/rolling/helper/DateParser;->parseFilename(Ljava/lang/String;)Ljava/util/Date;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$1;->this$0:Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;

    .line 12
    .line 13
    invoke-static {p2}, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->access$100(Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;)Lch/qos/logback/core/rolling/helper/RollingCalendar;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p2, p1}, Lch/qos/logback/core/rolling/helper/RollingCalendar;->normalizeDate(Ljava/util/Date;)Ljava/util/Date;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object p2, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$1;->this$0:Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;

    .line 22
    .line 23
    invoke-static {p2}, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->access$100(Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;)Lch/qos/logback/core/rolling/helper/RollingCalendar;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    iget-object v0, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$1;->val$baseDate:Ljava/util/Date;

    .line 28
    .line 29
    iget-object v1, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$1;->this$0:Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;

    .line 30
    .line 31
    invoke-static {v1}, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->access$200(Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    neg-int v1, v1

    .line 36
    invoke-virtual {p2, v0, v1}, Lch/qos/logback/core/rolling/helper/RollingCalendar;->getEndOfNextNthPeriod(Ljava/util/Date;I)Ljava/util/Date;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    iget-object v0, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$1;->this$0:Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;

    .line 41
    .line 42
    invoke-static {v0}, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->access$100(Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;)Lch/qos/logback/core/rolling/helper/RollingCalendar;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0, p2}, Lch/qos/logback/core/rolling/helper/RollingCalendar;->normalizeDate(Ljava/util/Date;)Ljava/util/Date;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-virtual {p1, p2}, Ljava/util/Date;->compareTo(Ljava/util/Date;)I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-gez p1, :cond_0

    .line 55
    .line 56
    const/4 p1, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const/4 p1, 0x0

    .line 59
    :goto_0
    return p1
.end method
