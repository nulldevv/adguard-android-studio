.class public final LC3/s;
.super Ljava/lang/Object;
.source "LoggingRuntime.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J5\u0010\t\u001a\u00020\u00062&\u0010\u0008\u001a\"\u0012\u001e\u0012\u001c\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u00070\u0004\u00a2\u0006\u0004\u0008\t\u0010\nJ1\u0010\u000b\u001a$\u0012\u001e\u0012\u001c\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007\u0018\u00010\u0004H\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u000e\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\rR8\u0010\u0011\u001a$\u0012\u001e\u0012\u001c\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "LC3/s;",
        "",
        "<init>",
        "()V",
        "Lkotlin/Function0;",
        "Lkotlin/Function1;",
        "Le7/E;",
        "Lcom/adguard/mobile/multikit/common/logger/LogDispatch;",
        "source",
        "b",
        "(Lt7/a;)V",
        "a",
        "()Lt7/a;",
        "Ljava/lang/Object;",
        "installLock",
        "c",
        "Lt7/a;",
        "installed",
        "logging_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final a:LC3/s;

.field public static final b:Ljava/lang/Object;

.field public static volatile c:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "+",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Le7/E;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LC3/s;

    .line 2
    .line 3
    invoke-direct {v0}, LC3/s;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LC3/s;->a:LC3/s;

    .line 7
    .line 8
    new-instance v0, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LC3/s;->b:Ljava/lang/Object;

    .line 14
    .line 15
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


# virtual methods
.method public final a()Lt7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lt7/a<",
            "Lkotlin/jvm/functions/Function1<",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Le7/E;",
            ">;>;"
        }
    .end annotation

    .line 1
    sget-object v0, LC3/s;->c:Lt7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b(Lt7/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "+",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Le7/E;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LC3/s;->b:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    sget-object v1, LC3/s;->c:Lt7/a;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    sput-object p1, LC3/s;->c:Lt7/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    monitor-exit v0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    if-ne v1, p1, :cond_1

    .line 20
    .line 21
    :try_start_1
    sget-object p1, Le7/E;->a:Le7/E;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    monitor-exit v0

    .line 24
    return-void

    .line 25
    :cond_1
    :try_start_2
    const-string p1, "A logging dispatcher source is already installed; the kit installs one source per process"

    .line 26
    .line 27
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 37
    :goto_0
    monitor-exit v0

    .line 38
    throw p1
.end method
