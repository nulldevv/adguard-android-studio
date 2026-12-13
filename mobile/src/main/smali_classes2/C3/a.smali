.class public final LC3/a;
.super Ljava/lang/Object;
.source "AsyncLoggerDecorator.kt"

# interfaces
.implements LC3/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC3/a$c;,
        LC3/a$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u0000 @2\u00020\u0001:\u0002*+BG\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012&\u0010\t\u001a\"\u0012\u001e\u0012\u001c\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\u00080\u0003\u00a2\u0006\u0004\u0008\n\u0010\u000bB\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\n\u0010\u000cJ#\u0010\u000e\u001a\u00020\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ3\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0016J)\u0010\u0018\u001a\u001c\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\u0008H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J#\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00042\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001cH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\"\u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008#\u0010!J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008$\u0010!J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008%\u0010!R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R\u001a\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R4\u0010\t\u001a\"\u0012\u001e\u0012\u001c\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\u00080\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010)R0\u0010-\u001a\u001c\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0016\u00104\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u0014\u00106\u001a\u00020.8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u00100R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u0014\u0010<\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u00109R\u0014\u0010>\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008=\u00109R\u0014\u0010?\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00082\u0010\u0016\u00a8\u0006A"
    }
    d2 = {
        "LC3/a;",
        "LC3/n;",
        "delegate",
        "Lkotlin/Function0;",
        "",
        "callerThreadName",
        "Lkotlin/Function1;",
        "Le7/E;",
        "Lcom/adguard/mobile/multikit/common/logger/LogDispatch;",
        "dispatcherSource",
        "<init>",
        "(LC3/n;Lt7/a;Lt7/a;)V",
        "(LC3/n;)V",
        "block",
        "u",
        "(Lkotlin/jvm/functions/Function1;)V",
        "threadName",
        "",
        "asynchronous",
        "w",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Z)V",
        "v",
        "()Ljava/lang/String;",
        "y",
        "x",
        "()Lkotlin/jvm/functions/Function1;",
        "message",
        "Ljava/lang/Exception;",
        "Lkotlin/Exception;",
        "failure",
        "t",
        "(Ljava/lang/String;Ljava/lang/Exception;)V",
        "info",
        "(Ljava/lang/String;)V",
        "warn",
        "error",
        "debug",
        "trace",
        "a",
        "LC3/n;",
        "b",
        "Lt7/a;",
        "c",
        "d",
        "Lkotlin/jvm/functions/Function1;",
        "dispatch",
        "Lm3/c;",
        "e",
        "Lm3/c;",
        "resolution",
        "f",
        "Z",
        "broken",
        "g",
        "diagnosed",
        "LC3/c;",
        "h",
        "LC3/c;",
        "deliveryFailures",
        "i",
        "callerThreadFailures",
        "j",
        "labelFailures",
        "label",
        "k",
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
.field public static final k:LC3/a$c;


# instance fields
.field public final a:LC3/n;

.field public final b:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Lkotlin/jvm/functions/Function1<",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Le7/E;",
            ">;>;"
        }
    .end annotation
.end field

.field public volatile d:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lm3/c;

.field public volatile f:Z

.field public final g:Lm3/c;

.field public final h:LC3/c;

.field public final i:LC3/c;

.field public final j:LC3/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LC3/a$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LC3/a$c;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LC3/a;->k:LC3/a$c;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LC3/n;)V
    .locals 2

    const-string v0, "delegate"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    sget-object v0, LC3/a$a;->e:LC3/a$a;

    .line 11
    sget-object v1, LC3/a$b;->e:LC3/a$b;

    .line 12
    invoke-direct {p0, p1, v0, v1}, LC3/a;-><init>(LC3/n;Lt7/a;Lt7/a;)V

    return-void
.end method

.method public constructor <init>(LC3/n;Lt7/a;Lt7/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC3/n;",
            "Lt7/a<",
            "Ljava/lang/String;",
            ">;",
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

    const-string v0, "delegate"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callerThreadName"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatcherSource"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LC3/a;->a:LC3/n;

    .line 3
    iput-object p2, p0, LC3/a;->b:Lt7/a;

    .line 4
    iput-object p3, p0, LC3/a;->c:Lt7/a;

    .line 5
    new-instance p1, Lm3/c;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Lm3/c;-><init>(I)V

    iput-object p1, p0, LC3/a;->e:Lm3/c;

    .line 6
    new-instance p1, Lm3/c;

    invoke-direct {p1, p2}, Lm3/c;-><init>(I)V

    iput-object p1, p0, LC3/a;->g:Lm3/c;

    .line 7
    new-instance p1, LC3/c;

    invoke-direct {p1}, LC3/c;-><init>()V

    iput-object p1, p0, LC3/a;->h:LC3/c;

    .line 8
    new-instance p1, LC3/c;

    invoke-direct {p1}, LC3/c;-><init>()V

    iput-object p1, p0, LC3/a;->i:LC3/c;

    .line 9
    new-instance p1, LC3/c;

    invoke-direct {p1}, LC3/c;-><init>()V

    iput-object p1, p0, LC3/a;->j:LC3/c;

    return-void
.end method

.method public static final synthetic r(LC3/a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LC3/a;->w(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic s(LC3/a;)LC3/n;
    .locals 0

    .line 1
    iget-object p0, p0, LC3/a;->a:LC3/n;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LC3/n$a;->d(LC3/n;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public b(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LC3/n$a;->e(LC3/n;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public c()Z
    .locals 1

    .line 1
    invoke-static {p0}, LC3/n$a;->k(LC3/n;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public d(Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, LC3/n$a;->b(LC3/n;Lt7/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public debug(Ljava/lang/String;)V
    .locals 1

    const-string v0, "message"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, LC3/a$f;

    invoke-direct {v0, p0, p1}, LC3/a$f;-><init>(LC3/a;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, LC3/a;->u(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public debug(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LC3/n$a;->a(LC3/n;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public e(Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, LC3/n$a;->f(LC3/n;Lt7/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public error(Ljava/lang/String;)V
    .locals 1

    const-string v0, "message"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, LC3/a$g;

    invoke-direct {v0, p0, p1}, LC3/a$g;-><init>(LC3/a;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, LC3/a;->u(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public error(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LC3/n$a;->c(LC3/n;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public f()Ljava/lang/String;
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, LC3/a;->a:LC3/n;

    .line 2
    .line 3
    invoke-interface {v0}, LC3/n;->f()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    goto :goto_1

    .line 8
    :catch_0
    move-exception v0

    .line 9
    goto :goto_0

    .line 10
    :catch_1
    move-exception v0

    .line 11
    goto :goto_2

    .line 12
    :goto_0
    sget-object v1, LC3/g;->a:LC3/g;

    .line 13
    .line 14
    iget-object v2, p0, LC3/a;->j:LC3/c;

    .line 15
    .line 16
    const-string v3, "AsyncLoggerDecorator(unknown)"

    .line 17
    .line 18
    const-string v4, "label"

    .line 19
    .line 20
    invoke-virtual {v1, v2, v3, v4, v0}, LC3/g;->h(LC3/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    const-string v0, "unknown"

    .line 24
    .line 25
    :goto_1
    return-object v0

    .line 26
    :goto_2
    throw v0
.end method

.method public g(Ljava/lang/Throwable;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Throwable;",
            "Lt7/a<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, LC3/n$a;->i(LC3/n;Ljava/lang/Throwable;Lt7/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public info(Ljava/lang/String;)V
    .locals 1

    const-string v0, "message"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, LC3/a$h;

    invoke-direct {v0, p0, p1}, LC3/a$h;-><init>(LC3/a;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, LC3/a;->u(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public info(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LC3/n$a;->g(LC3/n;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public j(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LC3/n$a;->h(LC3/n;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public k(Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, LC3/n$a;->o(LC3/n;Lt7/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public m(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LC3/n$a;->n(LC3/n;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public n(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LC3/n$a;->m(LC3/n;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public o(Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, LC3/n$a;->j(LC3/n;Lt7/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final t(Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LC3/a;->f:Z

    .line 3
    .line 4
    iget-object v1, p0, LC3/a;->g:Lm3/c;

    .line 5
    .line 6
    invoke-virtual {v1, v0}, Lm3/c;->c(I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    sget-object v0, LC3/m;->a:LC3/m;

    .line 14
    .line 15
    invoke-virtual {v0, p0}, LC3/m;->e(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :try_start_0
    sget-object v0, LC3/g;->a:LC3/g;

    .line 19
    .line 20
    invoke-virtual {p0}, LC3/a;->y()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const-string v2, "dispatcher"

    .line 25
    .line 26
    invoke-virtual {v0, v1, v2, p2}, LC3/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string p1, "\n"

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    :try_start_1
    iget-object p2, p0, LC3/a;->a:LC3/n;

    .line 51
    .line 52
    invoke-interface {p2, p1}, LC3/n;->error(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception p1

    .line 57
    goto :goto_1

    .line 58
    :catch_0
    :try_start_2
    sget-object p2, LC3/g;->a:LC3/g;

    .line 59
    .line 60
    invoke-virtual {p2, p1}, LC3/g;->k(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 61
    .line 62
    .line 63
    :goto_0
    sget-object p1, LC3/m;->a:LC3/m;

    .line 64
    .line 65
    invoke-virtual {p1, p0}, LC3/m;->h(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :goto_1
    sget-object p2, LC3/m;->a:LC3/m;

    .line 70
    .line 71
    invoke-virtual {p2, p0}, LC3/m;->h(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    throw p1
.end method

.method public trace(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "message"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LC3/a$i;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LC3/a$i;-><init>(LC3/a;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, LC3/a;->u(Lkotlin/jvm/functions/Function1;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final u(Lkotlin/jvm/functions/Function1;)V
    .locals 5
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
    sget-object v0, LC3/m;->a:LC3/m;

    .line 2
    .line 3
    invoke-virtual {v0}, LC3/m;->m()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_4

    .line 8
    .line 9
    invoke-virtual {v0, p0}, LC3/m;->l(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-virtual {p0}, LC3/a;->v()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-boolean v1, p0, LC3/a;->f:Z

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object v1, p0, LC3/a;->d:Lkotlin/jvm/functions/Function1;

    .line 27
    .line 28
    if-nez v1, :cond_2

    .line 29
    .line 30
    invoke-virtual {p0}, LC3/a;->x()Lkotlin/jvm/functions/Function1;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    :cond_2
    :goto_0
    const/4 v2, 0x0

    .line 35
    if-nez v1, :cond_3

    .line 36
    .line 37
    invoke-virtual {p0, v0, p1, v2}, LC3/a;->w(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Z)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_3
    new-instance v3, LC3/a$d;

    .line 42
    .line 43
    invoke-direct {v3, p0, v0, p1}, LC3/a$d;-><init>(LC3/a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 44
    .line 45
    .line 46
    :try_start_0
    new-instance v4, LC3/a$e;

    .line 47
    .line 48
    invoke-direct {v4, v3}, LC3/a$e;-><init>(LC3/a$d;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v1, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :catch_0
    move-exception v1

    .line 56
    invoke-virtual {v3}, LC3/a$d;->a()Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    const-string v4, "The dispatcher of the asynchronous logger failed; messages are written synchronously from now on"

    .line 61
    .line 62
    invoke-virtual {p0, v4, v1}, LC3/a;->t(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 63
    .line 64
    .line 65
    if-eqz v3, :cond_4

    .line 66
    .line 67
    invoke-virtual {p0, v0, p1, v2}, LC3/a;->w(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Z)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :catch_1
    invoke-virtual {v3}, LC3/a$d;->a()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_4

    .line 76
    .line 77
    invoke-virtual {p0, v0, p1, v2}, LC3/a;->w(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Z)V

    .line 78
    .line 79
    .line 80
    :cond_4
    :goto_1
    return-void
.end method

.method public final v()Ljava/lang/String;
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, LC3/a;->b:Lt7/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/String;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :catch_0
    move-exception v0

    .line 11
    goto :goto_0

    .line 12
    :catch_1
    move-exception v0

    .line 13
    goto :goto_2

    .line 14
    :goto_0
    sget-object v1, LC3/g;->a:LC3/g;

    .line 15
    .line 16
    iget-object v2, p0, LC3/a;->i:LC3/c;

    .line 17
    .line 18
    invoke-virtual {p0}, LC3/a;->y()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    const-string v4, "caller-thread source"

    .line 23
    .line 24
    invoke-virtual {v1, v2, v3, v4, v0}, LC3/g;->h(LC3/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    const-string v0, "unknown"

    .line 28
    .line 29
    :goto_1
    return-object v0

    .line 30
    :goto_2
    throw v0
.end method

.method public final w(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    sget-object v0, LC3/m;->a:LC3/m;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, LC3/m;->e(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p0}, LC3/m;->h(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    goto :goto_1

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_2

    .line 15
    :catch_0
    move-exception p1

    .line 16
    :try_start_1
    sget-object p2, LC3/g;->a:LC3/g;

    .line 17
    .line 18
    iget-object p3, p0, LC3/a;->h:LC3/c;

    .line 19
    .line 20
    invoke-virtual {p0}, LC3/a;->y()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "delivery"

    .line 25
    .line 26
    invoke-virtual {p2, p3, v0, v1, p1}, LC3/g;->h(LC3/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    .line 28
    .line 29
    :goto_0
    sget-object p1, LC3/m;->a:LC3/m;

    .line 30
    .line 31
    invoke-virtual {p1, p0}, LC3/m;->h(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :catch_1
    move-exception p1

    .line 36
    if-eqz p3, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :goto_1
    return-void

    .line 40
    :cond_0
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 41
    :goto_2
    sget-object p2, LC3/m;->a:LC3/m;

    .line 42
    .line 43
    invoke-virtual {p2, p0}, LC3/m;->h(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    throw p1
.end method

.method public warn(Ljava/lang/String;)V
    .locals 1

    const-string v0, "message"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, LC3/a$j;

    invoke-direct {v0, p0, p1}, LC3/a$j;-><init>(LC3/a;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, LC3/a;->u(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public warn(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LC3/n$a;->l(LC3/n;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final x()Lkotlin/jvm/functions/Function1;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC3/a;->e:Lm3/c;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lm3/c;->c(I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v1

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :try_start_0
    iget-object v2, p0, LC3/a;->c:Lt7/a;

    .line 14
    .line 15
    invoke-interface {v2}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    iput-object v2, p0, LC3/a;->d:Lkotlin/jvm/functions/Function1;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    move-object v1, v2

    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception v1

    .line 28
    goto :goto_3

    .line 29
    :catch_0
    move-exception v2

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    iget-object v2, p0, LC3/a;->d:Lkotlin/jvm/functions/Function1;

    .line 32
    .line 33
    if-nez v2, :cond_2

    .line 34
    .line 35
    iget-boolean v2, p0, LC3/a;->f:Z

    .line 36
    .line 37
    if-nez v2, :cond_2

    .line 38
    .line 39
    iget-object v2, p0, LC3/a;->e:Lm3/c;

    .line 40
    .line 41
    invoke-virtual {v2, v0}, Lm3/c;->d(I)V

    .line 42
    .line 43
    .line 44
    :cond_2
    return-object v1

    .line 45
    :goto_1
    :try_start_1
    const-string v3, "Cannot resolve the dispatcher of the asynchronous logger; messages are written synchronously from now on"

    .line 46
    .line 47
    invoke-virtual {p0, v3, v2}, LC3/a;->t(Ljava/lang/String;Ljava/lang/Exception;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    .line 49
    .line 50
    iget-object v2, p0, LC3/a;->d:Lkotlin/jvm/functions/Function1;

    .line 51
    .line 52
    if-nez v2, :cond_4

    .line 53
    .line 54
    iget-boolean v2, p0, LC3/a;->f:Z

    .line 55
    .line 56
    if-nez v2, :cond_4

    .line 57
    .line 58
    :goto_2
    iget-object v2, p0, LC3/a;->e:Lm3/c;

    .line 59
    .line 60
    invoke-virtual {v2, v0}, Lm3/c;->d(I)V

    .line 61
    .line 62
    .line 63
    goto :goto_4

    .line 64
    :goto_3
    iget-object v2, p0, LC3/a;->d:Lkotlin/jvm/functions/Function1;

    .line 65
    .line 66
    if-nez v2, :cond_3

    .line 67
    .line 68
    iget-boolean v2, p0, LC3/a;->f:Z

    .line 69
    .line 70
    if-nez v2, :cond_3

    .line 71
    .line 72
    iget-object v2, p0, LC3/a;->e:Lm3/c;

    .line 73
    .line 74
    invoke-virtual {v2, v0}, Lm3/c;->d(I)V

    .line 75
    .line 76
    .line 77
    :cond_3
    throw v1

    .line 78
    :catch_1
    iget-object v2, p0, LC3/a;->d:Lkotlin/jvm/functions/Function1;

    .line 79
    .line 80
    if-nez v2, :cond_4

    .line 81
    .line 82
    iget-boolean v2, p0, LC3/a;->f:Z

    .line 83
    .line 84
    if-nez v2, :cond_4

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_4
    :goto_4
    return-object v1
.end method

.method public final y()Ljava/lang/String;
    .locals 4

    .line 1
    sget-object v0, LC3/m;->a:LC3/m;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, LC3/m;->e(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v1, p0, LC3/a;->a:LC3/n;

    .line 7
    .line 8
    invoke-static {v1}, LC3/p;->b(LC3/n;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v3, "AsyncLoggerDecorator("

    .line 18
    .line 19
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, ")"

    .line 26
    .line 27
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    invoke-virtual {v0, p0}, LC3/m;->h(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-object v1

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    sget-object v1, LC3/m;->a:LC3/m;

    .line 40
    .line 41
    invoke-virtual {v1, p0}, LC3/m;->h(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    throw v0
.end method
