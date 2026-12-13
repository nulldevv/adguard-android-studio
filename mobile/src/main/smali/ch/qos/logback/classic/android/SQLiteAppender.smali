.class public Lch/qos/logback/classic/android/SQLiteAppender;
.super Lch/qos/logback/core/UnsynchronizedAppenderBase;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lch/qos/logback/core/UnsynchronizedAppenderBase<",
        "Lch/qos/logback/classic/spi/ILoggingEvent;",
        ">;"
    }
.end annotation


# static fields
.field private static final ARG0_INDEX:I = 0x7

.field private static final CALLER_CLASS_INDEX:I = 0xc

.field private static final CALLER_FILENAME_INDEX:I = 0xb

.field private static final CALLER_LINE_INDEX:I = 0xe

.field private static final CALLER_METHOD_INDEX:I = 0xd

.field private static final EXCEPTION_EXISTS:S = 0x2s

.field private static final FORMATTED_MESSAGE_INDEX:I = 0x2

.field private static final LEVEL_STRING_INDEX:I = 0x4

.field private static final LOGGER_NAME_INDEX:I = 0x3

.field private static final PROPERTIES_EXIST:S = 0x1s

.field private static final REFERENCE_FLAG_INDEX:I = 0x6

.field private static final THREAD_NAME_INDEX:I = 0x5

.field private static final TIMESTMP_INDEX:I = 0x1


# instance fields
.field private clock:Lch/qos/logback/classic/android/Clock;

.field private db:Landroid/database/sqlite/SQLiteDatabase;

.field private dbNameResolver:Lch/qos/logback/classic/db/names/DBNameResolver;

.field private filename:Ljava/lang/String;

.field private insertExceptionSQL:Ljava/lang/String;

.field private insertPropertiesSQL:Ljava/lang/String;

.field private insertSQL:Ljava/lang/String;

.field private lastCleanupTime:J

.field private logCleaner:Lch/qos/logback/classic/android/SQLiteLogCleaner;

.field private maxHistory:Lch/qos/logback/core/util/Duration;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/UnsynchronizedAppenderBase;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->lastCleanupTime:J

    .line 7
    .line 8
    new-instance v0, Lch/qos/logback/classic/android/SystemClock;

    .line 9
    .line 10
    invoke-direct {v0}, Lch/qos/logback/classic/android/SystemClock;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->clock:Lch/qos/logback/classic/android/Clock;

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic access$000(Lch/qos/logback/classic/android/SQLiteAppender;)Lch/qos/logback/classic/db/names/DBNameResolver;
    .locals 0

    .line 1
    iget-object p0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->dbNameResolver:Lch/qos/logback/classic/db/names/DBNameResolver;

    .line 2
    .line 3
    return-object p0
.end method

.method private asStringTruncatedTo254(Ljava/lang/Object;)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/16 v1, 0xfe

    .line 16
    .line 17
    if-le v0, v1, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    :cond_1
    if-nez p1, :cond_2

    .line 25
    .line 26
    const-string p1, ""

    .line 27
    .line 28
    :cond_2
    return-object p1
.end method

.method private bindCallerData(Landroid/database/sqlite/SQLiteStatement;[Ljava/lang/StackTraceElement;)V
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    array-length v0, p2

    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    aget-object p2, p2, v0

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    const/16 v0, 0xb

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {p0, p1, v0, v1}, Lch/qos/logback/classic/android/SQLiteAppender;->bindString(Landroid/database/sqlite/SQLiteStatement;ILjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/16 v0, 0xc

    .line 21
    .line 22
    invoke-virtual {p2}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-direct {p0, p1, v0, v1}, Lch/qos/logback/classic/android/SQLiteAppender;->bindString(Landroid/database/sqlite/SQLiteStatement;ILjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const/16 v0, 0xd

    .line 30
    .line 31
    invoke-virtual {p2}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-direct {p0, p1, v0, v1}, Lch/qos/logback/classic/android/SQLiteAppender;->bindString(Landroid/database/sqlite/SQLiteStatement;ILjava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    invoke-static {p2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    const/16 v0, 0xe

    .line 47
    .line 48
    invoke-direct {p0, p1, v0, p2}, Lch/qos/logback/classic/android/SQLiteAppender;->bindString(Landroid/database/sqlite/SQLiteStatement;ILjava/lang/String;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method

.method private bindLoggingEvent(Landroid/database/sqlite/SQLiteStatement;Lch/qos/logback/classic/spi/ILoggingEvent;)V
    .locals 3

    .line 1
    invoke-interface {p2}, Lch/qos/logback/classic/spi/ILoggingEvent;->getTimeStamp()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-virtual {p1, v2, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    invoke-interface {p2}, Lch/qos/logback/classic/spi/ILoggingEvent;->getFormattedMessage()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p1, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    invoke-interface {p2}, Lch/qos/logback/classic/spi/ILoggingEvent;->getLoggerName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p1, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p2}, Lch/qos/logback/classic/spi/ILoggingEvent;->getLevel()Lch/qos/logback/classic/Level;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lch/qos/logback/classic/Level;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x4

    .line 34
    invoke-virtual {p1, v1, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x5

    .line 38
    invoke-interface {p2}, Lch/qos/logback/classic/spi/ILoggingEvent;->getThreadName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {p1, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p2}, Lch/qos/logback/classic/android/SQLiteAppender;->computeReferenceMask(Lch/qos/logback/classic/spi/ILoggingEvent;)S

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    int-to-long v0, p2

    .line 50
    const/4 p2, 0x6

    .line 51
    invoke-virtual {p1, p2, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method private bindLoggingEventArguments(Landroid/database/sqlite/SQLiteStatement;[Ljava/lang/Object;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    array-length v1, p2

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    move v1, v0

    .line 7
    :goto_0
    if-ge v0, v1, :cond_1

    .line 8
    .line 9
    const/4 v2, 0x4

    .line 10
    if-ge v0, v2, :cond_1

    .line 11
    .line 12
    add-int/lit8 v2, v0, 0x7

    .line 13
    .line 14
    aget-object v3, p2, v0

    .line 15
    .line 16
    invoke-direct {p0, v3}, Lch/qos/logback/classic/android/SQLiteAppender;->asStringTruncatedTo254(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {p1, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    return-void
.end method

.method private bindString(Landroid/database/sqlite/SQLiteStatement;ILjava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method private clearExpiredLogs(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->maxHistory:Lch/qos/logback/core/util/Duration;

    .line 2
    .line 3
    iget-wide v1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->lastCleanupTime:J

    .line 4
    .line 5
    invoke-direct {p0, v0, v1, v2}, Lch/qos/logback/classic/android/SQLiteAppender;->lastCheckExpired(Lch/qos/logback/core/util/Duration;J)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->clock:Lch/qos/logback/classic/android/Clock;

    .line 12
    .line 13
    invoke-interface {v0}, Lch/qos/logback/classic/android/Clock;->currentTimeMillis()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->lastCleanupTime:J

    .line 18
    .line 19
    invoke-virtual {p0}, Lch/qos/logback/classic/android/SQLiteAppender;->getLogCleaner()Lch/qos/logback/classic/android/SQLiteLogCleaner;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->maxHistory:Lch/qos/logback/core/util/Duration;

    .line 24
    .line 25
    invoke-interface {v0, p1, v1}, Lch/qos/logback/classic/android/SQLiteLogCleaner;->performLogCleanup(Landroid/database/sqlite/SQLiteDatabase;Lch/qos/logback/core/util/Duration;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method private static computeReferenceMask(Lch/qos/logback/classic/spi/ILoggingEvent;)S
    .locals 3

    .line 1
    invoke-interface {p0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getMDCPropertyMap()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {p0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getMDCPropertyMap()Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v0, v1

    .line 22
    :goto_0
    invoke-interface {p0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getLoggerContextVO()Lch/qos/logback/classic/spi/LoggerContextVO;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2}, Lch/qos/logback/classic/spi/LoggerContextVO;->getPropertyMap()Ljava/util/Map;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-interface {p0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getLoggerContextVO()Lch/qos/logback/classic/spi/LoggerContextVO;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v2}, Lch/qos/logback/classic/spi/LoggerContextVO;->getPropertyMap()Ljava/util/Map;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-interface {v2}, Ljava/util/Map;->size()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move v2, v1

    .line 46
    :goto_1
    if-gtz v0, :cond_2

    .line 47
    .line 48
    if-lez v2, :cond_3

    .line 49
    .line 50
    :cond_2
    const/4 v1, 0x1

    .line 51
    :cond_3
    invoke-interface {p0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getThrowableProxy()Lch/qos/logback/classic/spi/IThrowableProxy;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    if-eqz p0, :cond_4

    .line 56
    .line 57
    or-int/lit8 p0, v1, 0x2

    .line 58
    .line 59
    int-to-short v1, p0

    .line 60
    :cond_4
    return v1
.end method

.method private insertException(Landroid/database/sqlite/SQLiteStatement;Ljava/lang/String;SJ)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p1, v0, p4, p5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 3
    .line 4
    .line 5
    const/4 p4, 0x2

    .line 6
    int-to-long v0, p3

    .line 7
    invoke-virtual {p1, p4, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 8
    .line 9
    .line 10
    const/4 p3, 0x3

    .line 11
    invoke-virtual {p1, p3, p2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private insertProperties(Ljava/util/Map;J)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;J)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->db:Landroid/database/sqlite/SQLiteDatabase;

    .line 8
    .line 9
    iget-object v1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->insertPropertiesSQL:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :try_start_0
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Ljava/util/Map$Entry;

    .line 34
    .line 35
    const/4 v2, 0x1

    .line 36
    invoke-virtual {v0, v2, p2, p3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Ljava/lang/String;

    .line 44
    .line 45
    const/4 v3, 0x2

    .line 46
    invoke-virtual {v0, v3, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Ljava/lang/String;

    .line 54
    .line 55
    const/4 v2, 0x3

    .line 56
    invoke-virtual {v0, v2, v1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception p1

    .line 64
    goto :goto_1

    .line 65
    :cond_0
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :goto_1
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 70
    .line 71
    .line 72
    throw p1

    .line 73
    :cond_1
    :goto_2
    return-void
.end method

.method private insertThrowable(Lch/qos/logback/classic/spi/IThrowableProxy;J)V
    .locals 12

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->db:Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    iget-object v1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->insertExceptionSQL:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    move v5, v1

    .line 11
    :goto_0
    if-eqz p1, :cond_2

    .line 12
    .line 13
    :try_start_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-static {v2, p1}, Lch/qos/logback/classic/spi/ThrowableProxyUtil;->subjoinFirstLine(Ljava/lang/StringBuilder;Lch/qos/logback/classic/spi/IThrowableProxy;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    add-int/lit8 v2, v5, 0x1

    .line 26
    .line 27
    int-to-short v8, v2

    .line 28
    move-object v2, p0

    .line 29
    move-object v3, v0

    .line 30
    move-wide v6, p2

    .line 31
    invoke-direct/range {v2 .. v7}, Lch/qos/logback/classic/android/SQLiteAppender;->insertException(Landroid/database/sqlite/SQLiteStatement;Ljava/lang/String;SJ)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p1}, Lch/qos/logback/classic/spi/IThrowableProxy;->getCommonFrames()I

    .line 35
    .line 36
    .line 37
    move-result v9

    .line 38
    invoke-interface {p1}, Lch/qos/logback/classic/spi/IThrowableProxy;->getStackTraceElementProxyArray()[Lch/qos/logback/classic/spi/StackTraceElementProxy;

    .line 39
    .line 40
    .line 41
    move-result-object v10

    .line 42
    move v5, v8

    .line 43
    move v8, v1

    .line 44
    :goto_1
    array-length v2, v10

    .line 45
    sub-int/2addr v2, v9

    .line 46
    const/16 v3, 0x9

    .line 47
    .line 48
    if-ge v8, v2, :cond_0

    .line 49
    .line 50
    new-instance v2, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    aget-object v3, v10, v8

    .line 59
    .line 60
    invoke-static {v2, v3}, Lch/qos/logback/classic/spi/ThrowableProxyUtil;->subjoinSTEP(Ljava/lang/StringBuilder;Lch/qos/logback/classic/spi/StackTraceElementProxy;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    add-int/lit8 v2, v5, 0x1

    .line 68
    .line 69
    int-to-short v11, v2

    .line 70
    move-object v2, p0

    .line 71
    move-object v3, v0

    .line 72
    move-wide v6, p2

    .line 73
    invoke-direct/range {v2 .. v7}, Lch/qos/logback/classic/android/SQLiteAppender;->insertException(Landroid/database/sqlite/SQLiteStatement;Ljava/lang/String;SJ)V

    .line 74
    .line 75
    .line 76
    add-int/lit8 v8, v8, 0x1

    .line 77
    .line 78
    move v5, v11

    .line 79
    goto :goto_1

    .line 80
    :catchall_0
    move-exception p1

    .line 81
    goto :goto_2

    .line 82
    :cond_0
    if-lez v9, :cond_1

    .line 83
    .line 84
    new-instance v2, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string v3, "... "

    .line 93
    .line 94
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const-string v3, " common frames omitted"

    .line 101
    .line 102
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    add-int/lit8 v2, v5, 0x1

    .line 110
    .line 111
    int-to-short v8, v2

    .line 112
    move-object v2, p0

    .line 113
    move-object v3, v0

    .line 114
    move-wide v6, p2

    .line 115
    invoke-direct/range {v2 .. v7}, Lch/qos/logback/classic/android/SQLiteAppender;->insertException(Landroid/database/sqlite/SQLiteStatement;Ljava/lang/String;SJ)V

    .line 116
    .line 117
    .line 118
    move v5, v8

    .line 119
    :cond_1
    invoke-interface {p1}, Lch/qos/logback/classic/spi/IThrowableProxy;->getCause()Lch/qos/logback/classic/spi/IThrowableProxy;

    .line 120
    .line 121
    .line 122
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 123
    goto :goto_0

    .line 124
    :goto_2
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 125
    .line 126
    .line 127
    throw p1

    .line 128
    :cond_2
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 129
    .line 130
    .line 131
    return-void
.end method

.method private lastCheckExpired(Lch/qos/logback/core/util/Duration;J)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    invoke-virtual {p1}, Lch/qos/logback/core/util/Duration;->getMilliseconds()J

    .line 5
    .line 6
    .line 7
    move-result-wide v1

    .line 8
    const-wide/16 v3, 0x0

    .line 9
    .line 10
    cmp-long v1, v1, v3

    .line 11
    .line 12
    if-lez v1, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->clock:Lch/qos/logback/classic/android/Clock;

    .line 15
    .line 16
    invoke-interface {v1}, Lch/qos/logback/classic/android/Clock;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    sub-long/2addr v1, p2

    .line 21
    cmp-long p2, p2, v3

    .line 22
    .line 23
    if-lez p2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Lch/qos/logback/core/util/Duration;->getMilliseconds()J

    .line 26
    .line 27
    .line 28
    move-result-wide p1

    .line 29
    cmp-long p1, v1, p1

    .line 30
    .line 31
    if-ltz p1, :cond_1

    .line 32
    .line 33
    :cond_0
    const/4 v0, 0x1

    .line 34
    :cond_1
    return v0
.end method

.method private mergePropertyMaps(Lch/qos/logback/classic/spi/ILoggingEvent;)Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lch/qos/logback/classic/spi/ILoggingEvent;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lch/qos/logback/classic/spi/ILoggingEvent;->getLoggerContextVO()Lch/qos/logback/classic/spi/LoggerContextVO;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lch/qos/logback/classic/spi/LoggerContextVO;->getPropertyMap()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-interface {p1}, Lch/qos/logback/classic/spi/ILoggingEvent;->getMDCPropertyMap()Ljava/util/Map;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-interface {v0, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-object v0
.end method

.method private secondarySubAppend(Lch/qos/logback/classic/spi/ILoggingEvent;J)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lch/qos/logback/classic/android/SQLiteAppender;->mergePropertyMaps(Lch/qos/logback/classic/spi/ILoggingEvent;)Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0, p2, p3}, Lch/qos/logback/classic/android/SQLiteAppender;->insertProperties(Ljava/util/Map;J)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1}, Lch/qos/logback/classic/spi/ILoggingEvent;->getThrowableProxy()Lch/qos/logback/classic/spi/IThrowableProxy;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {p1}, Lch/qos/logback/classic/spi/ILoggingEvent;->getThrowableProxy()Lch/qos/logback/classic/spi/IThrowableProxy;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-direct {p0, p1, p2, p3}, Lch/qos/logback/classic/android/SQLiteAppender;->insertThrowable(Lch/qos/logback/classic/spi/IThrowableProxy;J)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method private subAppend(Lch/qos/logback/classic/spi/ILoggingEvent;Landroid/database/sqlite/SQLiteStatement;)J
    .locals 1

    .line 1
    invoke-direct {p0, p2, p1}, Lch/qos/logback/classic/android/SQLiteAppender;->bindLoggingEvent(Landroid/database/sqlite/SQLiteStatement;Lch/qos/logback/classic/spi/ILoggingEvent;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1}, Lch/qos/logback/classic/spi/ILoggingEvent;->getArgumentArray()[Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-direct {p0, p2, v0}, Lch/qos/logback/classic/android/SQLiteAppender;->bindLoggingEventArguments(Landroid/database/sqlite/SQLiteStatement;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Lch/qos/logback/classic/spi/ILoggingEvent;->getCallerData()[Ljava/lang/StackTraceElement;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p0, p2, p1}, Lch/qos/logback/classic/android/SQLiteAppender;->bindCallerData(Landroid/database/sqlite/SQLiteStatement;[Ljava/lang/StackTraceElement;)V

    .line 16
    .line 17
    .line 18
    :try_start_0
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 19
    .line 20
    .line 21
    move-result-wide p1
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception p1

    .line 24
    const-string p2, "Failed to insert loggingEvent"

    .line 25
    .line 26
    invoke-virtual {p0, p2, p1}, Lch/qos/logback/core/spi/ContextAwareBase;->addWarn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    const-wide/16 p1, -0x1

    .line 30
    .line 31
    :goto_0
    return-wide p1
.end method


# virtual methods
.method public append(Lch/qos/logback/classic/spi/ILoggingEvent;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lch/qos/logback/core/UnsynchronizedAppenderBase;->isStarted()Z

    move-result v0

    if-eqz v0, :cond_3

    :try_start_0
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->db:Landroid/database/sqlite/SQLiteDatabase;

    invoke-direct {p0, v0}, Lch/qos/logback/classic/android/SQLiteAppender;->clearExpiredLogs(Landroid/database/sqlite/SQLiteDatabase;)V

    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->db:Landroid/database/sqlite/SQLiteDatabase;

    iget-object v1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->insertSQL:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->db:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    invoke-direct {p0, p1, v0}, Lch/qos/logback/classic/android/SQLiteAppender;->subAppend(Lch/qos/logback/classic/spi/ILoggingEvent;Landroid/database/sqlite/SQLiteStatement;)J

    move-result-wide v1

    const-wide/16 v3, -0x1

    cmp-long v3, v1, v3

    if-eqz v3, :cond_0

    invoke-direct {p0, p1, v1, v2}, Lch/qos/logback/classic/android/SQLiteAppender;->secondarySubAppend(Lch/qos/logback/classic/spi/ILoggingEvent;J)V

    iget-object p1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->db:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_0
    :try_start_2
    iget-object p1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->db:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->db:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    goto :goto_1

    :catchall_1
    move-exception p1

    goto :goto_3

    :cond_1
    :goto_1
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    goto :goto_4

    :goto_2
    iget-object v1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->db:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->db:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    :cond_2
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :goto_3
    const-string v0, "Cannot append event"

    invoke-virtual {p0, v0, p1}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_3
    :goto_4
    return-void
.end method

.method public bridge synthetic append(Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p1, Lch/qos/logback/classic/spi/ILoggingEvent;

    invoke-virtual {p0, p1}, Lch/qos/logback/classic/android/SQLiteAppender;->append(Lch/qos/logback/classic/spi/ILoggingEvent;)V

    return-void
.end method

.method public finalize()V
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->db:Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getDatabaseFile(Ljava/lang/String;)Ljava/io/File;
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-lez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/io/File;

    .line 14
    .line 15
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    :cond_1
    new-instance v0, Ljava/io/File;

    .line 29
    .line 30
    new-instance p1, Lch/qos/logback/core/android/AndroidContextUtil;

    .line 31
    .line 32
    invoke-direct {p1}, Lch/qos/logback/core/android/AndroidContextUtil;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v1, "logback.db"

    .line 36
    .line 37
    invoke-virtual {p1, v1}, Lch/qos/logback/core/android/AndroidContextUtil;->getDatabasePath(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :cond_2
    return-object v0
.end method

.method public getFilename()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->filename:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLogCleaner()Lch/qos/logback/classic/android/SQLiteLogCleaner;
    .locals 2

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->logCleaner:Lch/qos/logback/classic/android/SQLiteLogCleaner;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->clock:Lch/qos/logback/classic/android/Clock;

    .line 6
    .line 7
    new-instance v1, Lch/qos/logback/classic/android/SQLiteAppender$1;

    .line 8
    .line 9
    invoke-direct {v1, p0, v0}, Lch/qos/logback/classic/android/SQLiteAppender$1;-><init>(Lch/qos/logback/classic/android/SQLiteAppender;Lch/qos/logback/classic/android/Clock;)V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->logCleaner:Lch/qos/logback/classic/android/SQLiteLogCleaner;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->logCleaner:Lch/qos/logback/classic/android/SQLiteLogCleaner;

    .line 15
    .line 16
    return-object v0
.end method

.method public getMaxHistory()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->maxHistory:Lch/qos/logback/core/util/Duration;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lch/qos/logback/core/util/Duration;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, ""

    .line 11
    .line 12
    :goto_0
    return-object v0
.end method

.method public getMaxHistoryMs()J
    .locals 2

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->maxHistory:Lch/qos/logback/core/util/Duration;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lch/qos/logback/core/util/Duration;->getMilliseconds()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    :goto_0
    return-wide v0
.end method

.method public setClock(Lch/qos/logback/classic/android/Clock;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->clock:Lch/qos/logback/classic/android/Clock;

    .line 2
    .line 3
    return-void
.end method

.method public setDbNameResolver(Lch/qos/logback/classic/db/names/DBNameResolver;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->dbNameResolver:Lch/qos/logback/classic/db/names/DBNameResolver;

    .line 2
    .line 3
    return-void
.end method

.method public setFilename(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->filename:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLogCleaner(Lch/qos/logback/classic/android/SQLiteLogCleaner;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->logCleaner:Lch/qos/logback/classic/android/SQLiteLogCleaner;

    .line 2
    .line 3
    return-void
.end method

.method public setMaxHistory(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lch/qos/logback/core/util/Duration;->valueOf(Ljava/lang/String;)Lch/qos/logback/core/util/Duration;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->maxHistory:Lch/qos/logback/core/util/Duration;

    .line 6
    .line 7
    return-void
.end method

.method public start()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lch/qos/logback/core/UnsynchronizedAppenderBase;->started:Z

    .line 3
    .line 4
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->filename:Ljava/lang/String;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lch/qos/logback/classic/android/SQLiteAppender;->getDatabaseFile(Ljava/lang/String;)Ljava/io/File;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string v0, "Cannot determine database filename"

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    :try_start_0
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 23
    .line 24
    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v2, "db path: "

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p0, v1}, Lch/qos/logback/core/spi/ContextAwareBase;->addInfo(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const/4 v1, 0x0

    .line 54
    invoke-static {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->openOrCreateDatabase(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;)Landroid/database/sqlite/SQLiteDatabase;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->db:Landroid/database/sqlite/SQLiteDatabase;
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1

    .line 59
    .line 60
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->dbNameResolver:Lch/qos/logback/classic/db/names/DBNameResolver;

    .line 61
    .line 62
    if-nez v0, :cond_1

    .line 63
    .line 64
    new-instance v0, Lch/qos/logback/classic/db/names/DefaultDBNameResolver;

    .line 65
    .line 66
    invoke-direct {v0}, Lch/qos/logback/classic/db/names/DefaultDBNameResolver;-><init>()V

    .line 67
    .line 68
    .line 69
    iput-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->dbNameResolver:Lch/qos/logback/classic/db/names/DBNameResolver;

    .line 70
    .line 71
    :cond_1
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->dbNameResolver:Lch/qos/logback/classic/db/names/DBNameResolver;

    .line 72
    .line 73
    invoke-static {v0}, Lch/qos/logback/classic/db/SQLBuilder;->buildInsertExceptionSQL(Lch/qos/logback/classic/db/names/DBNameResolver;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    iput-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->insertExceptionSQL:Ljava/lang/String;

    .line 78
    .line 79
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->dbNameResolver:Lch/qos/logback/classic/db/names/DBNameResolver;

    .line 80
    .line 81
    invoke-static {v0}, Lch/qos/logback/classic/db/SQLBuilder;->buildInsertPropertiesSQL(Lch/qos/logback/classic/db/names/DBNameResolver;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iput-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->insertPropertiesSQL:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->dbNameResolver:Lch/qos/logback/classic/db/names/DBNameResolver;

    .line 88
    .line 89
    invoke-static {v0}, Lch/qos/logback/classic/db/SQLBuilder;->buildInsertSQL(Lch/qos/logback/classic/db/names/DBNameResolver;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iput-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->insertSQL:Ljava/lang/String;

    .line 94
    .line 95
    :try_start_1
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->db:Landroid/database/sqlite/SQLiteDatabase;

    .line 96
    .line 97
    iget-object v1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->dbNameResolver:Lch/qos/logback/classic/db/names/DBNameResolver;

    .line 98
    .line 99
    invoke-static {v1}, Lch/qos/logback/classic/db/SQLBuilder;->buildCreateLoggingEventTableSQL(Lch/qos/logback/classic/db/names/DBNameResolver;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->db:Landroid/database/sqlite/SQLiteDatabase;

    .line 107
    .line 108
    iget-object v1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->dbNameResolver:Lch/qos/logback/classic/db/names/DBNameResolver;

    .line 109
    .line 110
    invoke-static {v1}, Lch/qos/logback/classic/db/SQLBuilder;->buildCreatePropertyTableSQL(Lch/qos/logback/classic/db/names/DBNameResolver;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->db:Landroid/database/sqlite/SQLiteDatabase;

    .line 118
    .line 119
    iget-object v1, p0, Lch/qos/logback/classic/android/SQLiteAppender;->dbNameResolver:Lch/qos/logback/classic/db/names/DBNameResolver;

    .line 120
    .line 121
    invoke-static {v1}, Lch/qos/logback/classic/db/SQLBuilder;->buildCreateExceptionTableSQL(Lch/qos/logback/classic/db/names/DBNameResolver;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->db:Landroid/database/sqlite/SQLiteDatabase;

    .line 129
    .line 130
    invoke-direct {p0, v0}, Lch/qos/logback/classic/android/SQLiteAppender;->clearExpiredLogs(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 131
    .line 132
    .line 133
    invoke-super {p0}, Lch/qos/logback/core/UnsynchronizedAppenderBase;->start()V

    .line 134
    .line 135
    .line 136
    const/4 v0, 0x1

    .line 137
    iput-boolean v0, p0, Lch/qos/logback/core/UnsynchronizedAppenderBase;->started:Z
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :catch_0
    move-exception v0

    .line 141
    const-string v1, "Cannot create database tables"

    .line 142
    .line 143
    :goto_0
    invoke-virtual {p0, v1, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :catch_1
    move-exception v0

    .line 148
    const-string v1, "Cannot open database"

    .line 149
    .line 150
    goto :goto_0

    .line 151
    :goto_1
    return-void
.end method

.method public stop()V
    .locals 2

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->db:Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v0, 0x0

    .line 7
    .line 8
    iput-wide v0, p0, Lch/qos/logback/classic/android/SQLiteAppender;->lastCleanupTime:J

    .line 9
    .line 10
    return-void
.end method
