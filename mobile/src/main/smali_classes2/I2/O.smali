.class public final LI2/O;
.super LM5/a;
.source "PermissionsForAutoUpdateViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/O$a;,
        LI2/O$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001:\u0002+\u0016B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\"R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u001d\u0010*\u001a\u0008\u0012\u0004\u0012\u00020&0%8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\'\u001a\u0004\u0008(\u0010)\u00a8\u0006,"
    }
    d2 = {
        "LI2/O;",
        "LM5/a;",
        "Landroid/content/Context;",
        "context",
        "Lo/a;",
        "androidPermissionManager",
        "LJ3/t;",
        "eventsManager",
        "Lm3/e;",
        "bus",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Landroid/content/Context;Lo/a;LJ3/t;Lm3/e;Lm3/N;)V",
        "Le7/E;",
        "i",
        "()V",
        "",
        "delay",
        "Lm3/H;",
        "e",
        "(J)Lm3/H;",
        "b",
        "Landroid/content/Context;",
        "getContext",
        "()Landroid/content/Context;",
        "c",
        "Lo/a;",
        "g",
        "()Lo/a;",
        "d",
        "LJ3/t;",
        "getEventsManager",
        "()LJ3/t;",
        "Lm3/e;",
        "f",
        "Lm3/N;",
        "Lg5/l;",
        "LI2/O$b;",
        "Lg5/l;",
        "h",
        "()Lg5/l;",
        "permissionsLiveData",
        "a",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Lo/a;

.field public final d:LJ3/t;

.field public final e:Lm3/e;

.field public final f:Lm3/N;

.field public final g:Lg5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg5/l<",
            "LI2/O$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Lo/a;LJ3/t;Lm3/e;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "androidPermissionManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "eventsManager"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "bus"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "threading"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, p3}, LM5/a;-><init>(LJ3/t;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, LI2/O;->b:Landroid/content/Context;

    .line 30
    .line 31
    iput-object p2, p0, LI2/O;->c:Lo/a;

    .line 32
    .line 33
    iput-object p3, p0, LI2/O;->d:LJ3/t;

    .line 34
    .line 35
    iput-object p4, p0, LI2/O;->e:Lm3/e;

    .line 36
    .line 37
    iput-object p5, p0, LI2/O;->f:Lm3/N;

    .line 38
    .line 39
    new-instance p1, Lg5/l;

    .line 40
    .line 41
    invoke-direct {p1}, Lg5/l;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LI2/O;->g:Lg5/l;

    .line 45
    .line 46
    return-void
.end method

.method public static final synthetic c(LI2/O;)Lm3/e;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/O;->e:Lm3/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(LI2/O;)Lm3/N;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/O;->f:Lm3/N;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(LI2/O;JILjava/lang/Object;)Lm3/H;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const-wide/16 p1, 0x0

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2}, LI2/O;->e(J)Lm3/H;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final e(J)Lm3/H;
    .locals 2

    .line 1
    iget-object v0, p0, LI2/O;->f:Lm3/N;

    .line 2
    .line 3
    invoke-interface {v0}, Lm3/N;->getBackground()Lm3/P;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LI2/O$c;

    .line 8
    .line 9
    invoke-direct {v1, p0}, LI2/O$c;-><init>(LI2/O;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, p1, p2, v1}, Lm3/P;->a(JLt7/a;)Lm3/H;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final g()Lo/a;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/O;->c:Lo/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()Lg5/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg5/l<",
            "LI2/O$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/O;->g:Lg5/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i()V
    .locals 2

    .line 1
    iget-object v0, p0, LI2/O;->g:Lg5/l;

    .line 2
    .line 3
    sget-object v1, LI2/O$b$f;->a:LI2/O$b$f;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
