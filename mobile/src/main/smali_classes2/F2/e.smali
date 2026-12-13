.class public final LF2/e;
.super Ljava/lang/Object;
.source "PauseCountdownTicker.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF2/e$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0008\u0004*\u0001\u001b\u0018\u0000 \u000c2\u00020\u0001:\u0001\u000eB\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\u000c\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000c\u0010\rR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "LF2/e;",
        "",
        "Lkotlin/Function1;",
        "",
        "Le7/E;",
        "onUpdate",
        "<init>",
        "(Lkotlin/jvm/functions/Function1;)V",
        "",
        "deadlineMillis",
        "e",
        "(J)V",
        "f",
        "()V",
        "a",
        "Lkotlin/jvm/functions/Function1;",
        "Landroid/os/Handler;",
        "b",
        "Landroid/os/Handler;",
        "handler",
        "c",
        "J",
        "deadlineElapsedMillis",
        "",
        "d",
        "Z",
        "isRunning",
        "F2/e$b",
        "LF2/e$b;",
        "tickRunnable",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final f:LF2/e$a;


# instance fields
.field public final a:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Landroid/os/Handler;

.field public c:J

.field public d:Z

.field public final e:LF2/e$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LF2/e$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LF2/e$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LF2/e;->f:LF2/e$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "onUpdate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LF2/e;->a:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    new-instance p1, Landroid/os/Handler;

    .line 12
    .line 13
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LF2/e;->b:Landroid/os/Handler;

    .line 21
    .line 22
    new-instance p1, LF2/e$b;

    .line 23
    .line 24
    invoke-direct {p1, p0}, LF2/e$b;-><init>(LF2/e;)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, LF2/e;->e:LF2/e$b;

    .line 28
    .line 29
    return-void
.end method

.method public static final synthetic a(LF2/e;)J
    .locals 2

    .line 1
    iget-wide v0, p0, LF2/e;->c:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static final synthetic b(LF2/e;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, LF2/e;->b:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(LF2/e;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .line 1
    iget-object p0, p0, LF2/e;->a:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(LF2/e;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LF2/e;->d:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public final e(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, LF2/e;->c:J

    .line 2
    .line 3
    iget-object p1, p0, LF2/e;->b:Landroid/os/Handler;

    .line 4
    .line 5
    iget-object p2, p0, LF2/e;->e:LF2/e$b;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, LF2/e;->d:Z

    .line 12
    .line 13
    iget-object p1, p0, LF2/e;->e:LF2/e$b;

    .line 14
    .line 15
    invoke-virtual {p1}, LF2/e$b;->run()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final f()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LF2/e;->d:Z

    .line 3
    .line 4
    iget-object v0, p0, LF2/e;->b:Landroid/os/Handler;

    .line 5
    .line 6
    iget-object v1, p0, LF2/e;->e:LF2/e$b;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
