.class public Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;
.super Lch/qos/logback/core/spi/ContextAwareBase;

# interfaces
.implements Lch/qos/logback/core/rolling/helper/ArchiveRemover;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$ArchiveRemoverRunnable;
    }
.end annotation


# instance fields
.field private final dateParser:Lch/qos/logback/core/rolling/helper/DateParser;

.field protected final fileNamePattern:Lch/qos/logback/core/rolling/helper/FileNamePattern;

.field private final fileProvider:Lch/qos/logback/core/rolling/helper/FileProvider;

.field private final fileSorter:Lch/qos/logback/core/rolling/helper/FileSorter;

.field private maxHistory:I

.field private final rc:Lch/qos/logback/core/rolling/helper/RollingCalendar;

.field private totalSizeCap:J


# direct methods
.method public constructor <init>(Lch/qos/logback/core/rolling/helper/FileNamePattern;Lch/qos/logback/core/rolling/helper/RollingCalendar;Lch/qos/logback/core/rolling/helper/FileProvider;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/spi/ContextAwareBase;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->maxHistory:I

    .line 6
    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    iput-wide v1, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->totalSizeCap:J

    .line 10
    .line 11
    iput-object p1, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->fileNamePattern:Lch/qos/logback/core/rolling/helper/FileNamePattern;

    .line 12
    .line 13
    iput-object p2, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->rc:Lch/qos/logback/core/rolling/helper/RollingCalendar;

    .line 14
    .line 15
    iput-object p3, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->fileProvider:Lch/qos/logback/core/rolling/helper/FileProvider;

    .line 16
    .line 17
    new-instance p2, Lch/qos/logback/core/rolling/helper/DateParser;

    .line 18
    .line 19
    invoke-direct {p2, p1}, Lch/qos/logback/core/rolling/helper/DateParser;-><init>(Lch/qos/logback/core/rolling/helper/FileNamePattern;)V

    .line 20
    .line 21
    .line 22
    iput-object p2, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->dateParser:Lch/qos/logback/core/rolling/helper/DateParser;

    .line 23
    .line 24
    new-instance p3, Lch/qos/logback/core/rolling/helper/FileSorter;

    .line 25
    .line 26
    new-instance v1, Lch/qos/logback/core/rolling/helper/IntParser;

    .line 27
    .line 28
    invoke-direct {v1, p1}, Lch/qos/logback/core/rolling/helper/IntParser;-><init>(Lch/qos/logback/core/rolling/helper/FileNamePattern;)V

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x2

    .line 32
    new-array p1, p1, [Lch/qos/logback/core/rolling/helper/FilenameParser;

    .line 33
    .line 34
    aput-object p2, p1, v0

    .line 35
    .line 36
    const/4 p2, 0x1

    .line 37
    aput-object v1, p1, p2

    .line 38
    .line 39
    invoke-direct {p3, p1}, Lch/qos/logback/core/rolling/helper/FileSorter;-><init>([Lch/qos/logback/core/rolling/helper/FilenameParser;)V

    .line 40
    .line 41
    .line 42
    iput-object p3, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->fileSorter:Lch/qos/logback/core/rolling/helper/FileSorter;

    .line 43
    .line 44
    return-void
.end method

.method public static synthetic access$000(Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;)Lch/qos/logback/core/rolling/helper/DateParser;
    .locals 0

    .line 1
    iget-object p0, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->dateParser:Lch/qos/logback/core/rolling/helper/DateParser;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;)Lch/qos/logback/core/rolling/helper/RollingCalendar;
    .locals 0

    .line 1
    iget-object p0, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->rc:Lch/qos/logback/core/rolling/helper/RollingCalendar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;)I
    .locals 0

    .line 1
    iget p0, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->maxHistory:I

    .line 2
    .line 3
    return p0
.end method

.method private capTotalSize(Ljava/util/List;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v2, v1, [Ljava/lang/String;

    .line 5
    .line 6
    move-object/from16 v3, p1

    .line 7
    .line 8
    invoke-interface {v3, v2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    check-cast v2, [Ljava/lang/String;

    .line 13
    .line 14
    iget-object v3, v0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->fileSorter:Lch/qos/logback/core/rolling/helper/FileSorter;

    .line 15
    .line 16
    invoke-virtual {v3, v2}, Lch/qos/logback/core/rolling/helper/FileSorter;->sort([Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    array-length v3, v2

    .line 20
    const-wide/16 v6, 0x0

    .line 21
    .line 22
    const-wide/16 v8, 0x0

    .line 23
    .line 24
    :goto_0
    if-ge v1, v3, :cond_2

    .line 25
    .line 26
    aget-object v10, v2, v1

    .line 27
    .line 28
    new-instance v11, Ljava/io/File;

    .line 29
    .line 30
    invoke-direct {v11, v10}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v10, v0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->fileProvider:Lch/qos/logback/core/rolling/helper/FileProvider;

    .line 34
    .line 35
    invoke-interface {v10, v11}, Lch/qos/logback/core/rolling/helper/FileProvider;->length(Ljava/io/File;)J

    .line 36
    .line 37
    .line 38
    move-result-wide v12

    .line 39
    add-long v14, v8, v12

    .line 40
    .line 41
    iget-wide v4, v0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->totalSizeCap:J

    .line 42
    .line 43
    cmp-long v4, v14, v4

    .line 44
    .line 45
    if-lez v4, :cond_1

    .line 46
    .line 47
    new-instance v4, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v5, "Deleting ["

    .line 53
    .line 54
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v5, "] of size "

    .line 61
    .line 62
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    new-instance v5, Lch/qos/logback/core/util/FileSize;

    .line 66
    .line 67
    invoke-direct {v5, v12, v13}, Lch/qos/logback/core/util/FileSize;-><init>(J)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v0, v4}, Lch/qos/logback/core/spi/ContextAwareBase;->addInfo(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-direct {v0, v11}, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->delete(Ljava/io/File;)Z

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-nez v4, :cond_0

    .line 85
    .line 86
    const-wide/16 v12, 0x0

    .line 87
    .line 88
    :cond_0
    add-long/2addr v6, v12

    .line 89
    :cond_1
    add-long/2addr v8, v12

    .line 90
    add-int/lit8 v1, v1, 0x1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 96
    .line 97
    .line 98
    const-string v2, "Removed  "

    .line 99
    .line 100
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    new-instance v2, Lch/qos/logback/core/util/FileSize;

    .line 104
    .line 105
    invoke-direct {v2, v6, v7}, Lch/qos/logback/core/util/FileSize;-><init>(J)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string v2, " of files"

    .line 112
    .line 113
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {v0, v1}, Lch/qos/logback/core/spi/ContextAwareBase;->addInfo(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    return-void
.end method

.method private createExpiredFileFilter(Ljava/util/Date;)Ljava/io/FilenameFilter;
    .locals 1

    .line 1
    new-instance v0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$1;-><init>(Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;Ljava/util/Date;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private delete(Ljava/io/File;)Z
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "deleting "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addInfo(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->fileProvider:Lch/qos/logback/core/rolling/helper/FileProvider;

    .line 22
    .line 23
    invoke-interface {v0, p1}, Lch/qos/logback/core/rolling/helper/FileProvider;->deleteFile(Ljava/io/File;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v2, "cannot delete "

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p0, p1}, Lch/qos/logback/core/spi/ContextAwareBase;->addWarn(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return v0
.end method

.method private filterFiles(Ljava/util/List;Ljava/io/FilenameFilter;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/io/FilenameFilter;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    new-array v2, v1, [Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {p1, v2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, [Ljava/lang/String;

    .line 14
    .line 15
    array-length v3, v2

    .line 16
    :goto_0
    if-ge v1, v3, :cond_1

    .line 17
    .line 18
    aget-object v4, v2, v1

    .line 19
    .line 20
    const/4 v5, 0x0

    .line 21
    invoke-interface {p2, v5, v4}, Ljava/io/FilenameFilter;->accept(Ljava/io/File;Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, v4}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-object v0
.end method

.method private findEmptyDirs()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lch/qos/logback/core/rolling/helper/FileFinder;

    .line 2
    .line 3
    iget-object v1, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->fileProvider:Lch/qos/logback/core/rolling/helper/FileProvider;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lch/qos/logback/core/rolling/helper/FileFinder;-><init>(Lch/qos/logback/core/rolling/helper/FileProvider;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->fileNamePattern:Lch/qos/logback/core/rolling/helper/FileNamePattern;

    .line 9
    .line 10
    invoke-virtual {v1}, Lch/qos/logback/core/rolling/helper/FileNamePattern;->toRegex()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lch/qos/logback/core/rolling/helper/FileFinder;->findDirs(Ljava/lang/String;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Ljava/util/ArrayDeque;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/util/ArrayDeque;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Ljava/lang/String;

    .line 41
    .line 42
    iget-object v3, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->fileProvider:Lch/qos/logback/core/rolling/helper/FileProvider;

    .line 43
    .line 44
    new-instance v4, Ljava/io/File;

    .line 45
    .line 46
    invoke-direct {v4, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const/4 v5, 0x0

    .line 50
    invoke-interface {v3, v4, v5}, Lch/qos/logback/core/rolling/helper/FileProvider;->list(Ljava/io/File;Ljava/io/FilenameFilter;)[Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    array-length v3, v3

    .line 55
    if-eqz v3, :cond_1

    .line 56
    .line 57
    const/4 v4, 0x1

    .line 58
    if-ne v3, v4, :cond_0

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->size()I

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-lez v3, :cond_0

    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->peekLast()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-eqz v3, :cond_0

    .line 75
    .line 76
    :cond_1
    invoke-virtual {v1, v2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    const/4 v0, 0x0

    .line 81
    new-array v0, v0, [Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v1, v0}, Ljava/util/ArrayDeque;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    return-object v0
.end method

.method private findFiles()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lch/qos/logback/core/rolling/helper/FileFinder;

    .line 2
    .line 3
    iget-object v1, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->fileProvider:Lch/qos/logback/core/rolling/helper/FileProvider;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lch/qos/logback/core/rolling/helper/FileFinder;-><init>(Lch/qos/logback/core/rolling/helper/FileProvider;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->fileNamePattern:Lch/qos/logback/core/rolling/helper/FileNamePattern;

    .line 9
    .line 10
    invoke-virtual {v1}, Lch/qos/logback/core/rolling/helper/FileNamePattern;->toRegex()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lch/qos/logback/core/rolling/helper/FileFinder;->findFiles(Ljava/lang/String;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method


# virtual methods
.method public clean(Ljava/util/Date;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->findFiles()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->createExpiredFileFilter(Ljava/util/Date;)Ljava/io/FilenameFilter;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, v0, p1}, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->filterFiles(Ljava/util/List;Ljava/io/FilenameFilter;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Ljava/lang/String;

    .line 28
    .line 29
    new-instance v2, Ljava/io/File;

    .line 30
    .line 31
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {p0, v2}, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->delete(Ljava/io/File;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-wide v1, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->totalSizeCap:J

    .line 39
    .line 40
    const-wide/16 v3, 0x0

    .line 41
    .line 42
    cmp-long p1, v1, v3

    .line 43
    .line 44
    if-eqz p1, :cond_1

    .line 45
    .line 46
    cmp-long p1, v1, v3

    .line 47
    .line 48
    if-lez p1, :cond_1

    .line 49
    .line 50
    invoke-direct {p0, v0}, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->capTotalSize(Ljava/util/List;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    invoke-direct {p0}, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->findEmptyDirs()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_2

    .line 66
    .line 67
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Ljava/lang/String;

    .line 72
    .line 73
    new-instance v1, Ljava/io/File;

    .line 74
    .line 75
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-direct {p0, v1}, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->delete(Ljava/io/File;)Z

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    return-void
.end method

.method public cleanAsynchronously(Ljava/util/Date;)Ljava/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Date;",
            ")",
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$ArchiveRemoverRunnable;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover$ArchiveRemoverRunnable;-><init>(Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;Ljava/util/Date;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lch/qos/logback/core/spi/ContextAwareBase;->context:Lch/qos/logback/core/Context;

    .line 7
    .line 8
    invoke-interface {p1}, Lch/qos/logback/core/Context;->getScheduledExecutorService()Ljava/util/concurrent/ScheduledExecutorService;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p1, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public setMaxHistory(I)V
    .locals 0

    .line 1
    iput p1, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->maxHistory:I

    .line 2
    .line 3
    return-void
.end method

.method public setTotalSizeCap(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;->totalSizeCap:J

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "c.q.l.core.rolling.helper.TimeBasedArchiveRemover"

    .line 2
    .line 3
    return-object v0
.end method
