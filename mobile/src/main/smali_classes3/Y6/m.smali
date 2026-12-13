.class public final LY6/m;
.super LP6/g;
.source "TrampolineScheduler.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY6/m$a;,
        LY6/m$b;,
        LY6/m$c;
    }
.end annotation


# static fields
.field public static final c:LY6/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LY6/m;

    .line 2
    .line 3
    invoke-direct {v0}, LY6/m;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LY6/m;->c:LY6/m;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LP6/g;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static e()LY6/m;
    .locals 1

    .line 1
    sget-object v0, LY6/m;->c:LY6/m;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public c()LP6/g$b;
    .locals 1

    .line 1
    new-instance v0, LY6/m$c;

    .line 2
    .line 3
    invoke-direct {v0}, LY6/m$c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LQ6/b;
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p4, p2, p3}, Ljava/util/concurrent/TimeUnit;->sleep(J)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lb7/a;->l(Ljava/lang/Runnable;)Ljava/lang/Runnable;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception p1

    .line 13
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p2}, Ljava/lang/Thread;->interrupt()V

    .line 18
    .line 19
    .line 20
    invoke-static {p1}, Lb7/a;->k(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    sget-object p1, LT6/b;->INSTANCE:LT6/b;

    .line 24
    .line 25
    return-object p1
.end method
