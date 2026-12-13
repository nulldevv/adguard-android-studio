.class Lch/qos/logback/classic/android/SQLiteAppender$1;
.super Ljava/lang/Object;

# interfaces
.implements Lch/qos/logback/classic/android/SQLiteLogCleaner;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lch/qos/logback/classic/android/SQLiteAppender;->getLogCleaner()Lch/qos/logback/classic/android/SQLiteLogCleaner;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lch/qos/logback/classic/android/SQLiteAppender;

.field final synthetic val$thisClock:Lch/qos/logback/classic/android/Clock;


# direct methods
.method public constructor <init>(Lch/qos/logback/classic/android/SQLiteAppender;Lch/qos/logback/classic/android/Clock;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/android/SQLiteAppender$1;->this$0:Lch/qos/logback/classic/android/SQLiteAppender;

    .line 2
    .line 3
    iput-object p2, p0, Lch/qos/logback/classic/android/SQLiteAppender$1;->val$thisClock:Lch/qos/logback/classic/android/Clock;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public performLogCleanup(Landroid/database/sqlite/SQLiteDatabase;Lch/qos/logback/core/util/Duration;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/android/SQLiteAppender$1;->val$thisClock:Lch/qos/logback/classic/android/Clock;

    .line 2
    .line 3
    invoke-interface {v0}, Lch/qos/logback/classic/android/Clock;->currentTimeMillis()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-virtual {p2}, Lch/qos/logback/core/util/Duration;->getMilliseconds()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    sub-long/2addr v0, v2

    .line 12
    iget-object p2, p0, Lch/qos/logback/classic/android/SQLiteAppender$1;->this$0:Lch/qos/logback/classic/android/SQLiteAppender;

    .line 13
    .line 14
    invoke-static {p2}, Lch/qos/logback/classic/android/SQLiteAppender;->access$000(Lch/qos/logback/classic/android/SQLiteAppender;)Lch/qos/logback/classic/db/names/DBNameResolver;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-static {p2, v0, v1}, Lch/qos/logback/classic/db/SQLBuilder;->buildDeleteExpiredLogsSQL(Lch/qos/logback/classic/db/names/DBNameResolver;J)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
