.class public Lch/qos/logback/core/util/ExecutorServiceUtil;
.super Ljava/lang/Object;


# static fields
.field private static final THREAD_FACTORY:Ljava/util/concurrent/ThreadFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lch/qos/logback/core/util/ExecutorServiceUtil$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lch/qos/logback/core/util/ExecutorServiceUtil$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lch/qos/logback/core/util/ExecutorServiceUtil;->THREAD_FACTORY:Ljava/util/concurrent/ThreadFactory;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static newExecutorService()Ljava/util/concurrent/ExecutorService;
    .locals 9

    .line 1
    new-instance v8, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 2
    .line 3
    sget v1, Lch/qos/logback/core/CoreConstants;->CORE_POOL_SIZE:I

    .line 4
    .line 5
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 6
    .line 7
    new-instance v6, Ljava/util/concurrent/SynchronousQueue;

    .line 8
    .line 9
    invoke-direct {v6}, Ljava/util/concurrent/SynchronousQueue;-><init>()V

    .line 10
    .line 11
    .line 12
    sget-object v7, Lch/qos/logback/core/util/ExecutorServiceUtil;->THREAD_FACTORY:Ljava/util/concurrent/ThreadFactory;

    .line 13
    .line 14
    const/16 v2, 0x20

    .line 15
    .line 16
    const-wide/16 v3, 0x0

    .line 17
    .line 18
    move-object v0, v8

    .line 19
    invoke-direct/range {v0 .. v7}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 20
    .line 21
    .line 22
    return-object v8
.end method

.method public static newScheduledExecutorService()Ljava/util/concurrent/ScheduledExecutorService;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/concurrent/ScheduledThreadPoolExecutor;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    sget-object v2, Lch/qos/logback/core/util/ExecutorServiceUtil;->THREAD_FACTORY:Ljava/util/concurrent/ThreadFactory;

    .line 5
    .line 6
    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/ScheduledThreadPoolExecutor;-><init>(ILjava/util/concurrent/ThreadFactory;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static shutdown(Ljava/util/concurrent/ExecutorService;)V
    .locals 0

    .line 1
    invoke-interface {p0}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    return-void
.end method
