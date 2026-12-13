.class public final LJ3/u;
.super Ljava/lang/Object;
.source "EventsManagerImpl.kt"

# interfaces
.implements LJ3/t;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ3/u$b;,
        LJ3/u$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u0018\u0000 B2\u00020\u0001:\u0002\u0018\u001cBI\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000c\u001a\u00020\n\u0012\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011B3\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\u0010\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u0019\u0010\'\u001a\u0004\u0018\u00010&2\u0006\u0010%\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J\u0017\u0010+\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008+\u0010,J#\u0010-\u001a\u00020\u00172\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002\u00a2\u0006\u0004\u0008-\u0010.J\'\u00100\u001a\u00020/2\n\u0008\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\u0008\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002\u00a2\u0006\u0004\u00080\u00101J\u0013\u00103\u001a\u000202*\u00020\u000eH\u0002\u00a2\u0006\u0004\u00083\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u00107R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u0014\u0010\u000c\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u0010;R\u001a\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008=\u0010>R\u0016\u0010A\u001a\u00020 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008?\u0010@\u00a8\u0006C"
    }
    d2 = {
        "LJ3/u;",
        "LJ3/t;",
        "LJ3/v;",
        "propertiesProvider",
        "LJ3/s;",
        "dataSource",
        "LJ3/x;",
        "sender",
        "LK3/d;",
        "experimentSource",
        "Lm3/L;",
        "processingThread",
        "senderThread",
        "Lu3/a;",
        "LJ3/i;",
        "propertiesModel",
        "<init>",
        "(LJ3/v;LJ3/s;LJ3/x;LK3/d;Lm3/L;Lm3/L;Lu3/a;)V",
        "Lm3/N;",
        "threading",
        "(LJ3/v;LJ3/s;LJ3/x;Lm3/N;LK3/d;)V",
        "LJ3/h;",
        "pageView",
        "Le7/E;",
        "b",
        "(LJ3/h;)V",
        "LJ3/b;",
        "event",
        "c",
        "(LJ3/b;)V",
        "a",
        "()V",
        "",
        "checkPermissions",
        "LJ3/u$c;",
        "s",
        "(Z)LJ3/u$c;",
        "request",
        "LK3/i;",
        "u",
        "(LJ3/u$c;)LK3/i;",
        "LJ3/j;",
        "type",
        "t",
        "(LJ3/j;)V",
        "r",
        "(LJ3/b;LJ3/h;)V",
        "LJ3/c;",
        "p",
        "(LJ3/b;LJ3/h;)LJ3/c;",
        "LJ3/d;",
        "v",
        "(LJ3/i;)LJ3/d;",
        "LJ3/v;",
        "LJ3/s;",
        "LJ3/x;",
        "d",
        "LK3/d;",
        "e",
        "Lm3/L;",
        "f",
        "g",
        "Lu3/a;",
        "h",
        "Z",
        "sessionStartRequested",
        "i",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final i:LJ3/u$b;

.field public static final j:LC3/n;


# instance fields
.field public final a:LJ3/v;

.field public final b:LJ3/s;

.field public final c:LJ3/x;

.field public final d:LK3/d;

.field public final e:Lm3/L;

.field public final f:Lm3/L;

.field public final g:Lu3/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lu3/a<",
            "LJ3/i;",
            ">;"
        }
    .end annotation
.end field

.field public h:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LJ3/u$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LJ3/u$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LJ3/u;->i:LJ3/u$b;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, LJ3/t;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LJ3/u;->j:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(LJ3/v;LJ3/s;LJ3/x;LK3/d;Lm3/L;Lm3/L;Lu3/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ3/v;",
            "LJ3/s;",
            "LJ3/x;",
            "LK3/d;",
            "Lm3/L;",
            "Lm3/L;",
            "Lu3/a<",
            "LJ3/i;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LJ3/u;->a:LJ3/v;

    .line 3
    iput-object p2, p0, LJ3/u;->b:LJ3/s;

    .line 4
    iput-object p3, p0, LJ3/u;->c:LJ3/x;

    .line 5
    iput-object p4, p0, LJ3/u;->d:LK3/d;

    .line 6
    iput-object p5, p0, LJ3/u;->e:Lm3/L;

    .line 7
    iput-object p6, p0, LJ3/u;->f:Lm3/L;

    .line 8
    iput-object p7, p0, LJ3/u;->g:Lu3/a;

    .line 9
    new-instance p2, LJ3/u$a;

    invoke-direct {p2, p0}, LJ3/u$a;-><init>(LJ3/u;)V

    invoke-interface {p1, p2}, LJ3/v;->c(Lkotlin/jvm/functions/Function1;)V

    .line 10
    sget-object p1, LJ3/j;->Init:LJ3/j;

    invoke-virtual {p0, p1}, LJ3/u;->t(LJ3/j;)V

    return-void
.end method

.method public constructor <init>(LJ3/v;LJ3/s;LJ3/x;Lm3/N;LK3/d;)V
    .locals 9

    const-string v0, "propertiesProvider"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dataSource"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sender"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threading"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "events-manager"

    invoke-interface {p4, v0}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    move-result-object v6

    .line 12
    const-string v0, "events-sender"

    invoke-interface {p4, v0}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    move-result-object v7

    .line 13
    new-instance v8, Lu3/a;

    const-string v0, "data-model-calculate-event-properties"

    invoke-interface {p4, v0}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    move-result-object p4

    const-string v0, "event-properties"

    invoke-direct {v8, v0, p4}, Lu3/a;-><init>(Ljava/lang/String;Lm3/L;)V

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p5

    .line 14
    invoke-direct/range {v1 .. v8}, LJ3/u;-><init>(LJ3/v;LJ3/s;LJ3/x;LK3/d;Lm3/L;Lm3/L;Lu3/a;)V

    return-void
.end method

.method public static final synthetic d(LJ3/u;LJ3/b;LJ3/h;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LJ3/u;->r(LJ3/b;LJ3/h;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic e()LJ3/u$b;
    .locals 1

    .line 1
    sget-object v0, LJ3/u;->i:LJ3/u$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic f(LJ3/u;)LJ3/s;
    .locals 0

    .line 1
    iget-object p0, p0, LJ3/u;->b:LJ3/s;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g()LC3/n;
    .locals 1

    .line 1
    sget-object v0, LJ3/u;->j:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic h(LJ3/u;)Lm3/L;
    .locals 0

    .line 1
    iget-object p0, p0, LJ3/u;->e:Lm3/L;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic i(LJ3/u;)Lu3/a;
    .locals 0

    .line 1
    iget-object p0, p0, LJ3/u;->g:Lu3/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic j(LJ3/u;)LJ3/v;
    .locals 0

    .line 1
    iget-object p0, p0, LJ3/u;->a:LJ3/v;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic k(LJ3/u;)LJ3/x;
    .locals 0

    .line 1
    iget-object p0, p0, LJ3/u;->c:LJ3/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic l(LJ3/u;)Lm3/L;
    .locals 0

    .line 1
    iget-object p0, p0, LJ3/u;->f:Lm3/L;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic m(LJ3/u;Z)LJ3/u$c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ3/u;->s(Z)LJ3/u$c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic n(LJ3/u;LJ3/j;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ3/u;->t(LJ3/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic o(LJ3/u;LJ3/u$c;)LK3/i;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ3/u;->u(LJ3/u$c;)LK3/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic q(LJ3/u;LJ3/b;LJ3/h;ILjava/lang/Object;)LJ3/c;
    .locals 1

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p4, :cond_0

    .line 5
    .line 6
    move-object p1, v0

    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    move-object p2, v0

    .line 12
    :cond_1
    invoke-virtual {p0, p1, p2}, LJ3/u;->p(LJ3/b;LJ3/h;)LJ3/c;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ3/u;->e:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LJ3/u$h;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LJ3/u$h;-><init>(LJ3/u;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public b(LJ3/h;)V
    .locals 2

    .line 1
    const-string v0, "pageView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ3/u;->e:Lm3/L;

    .line 7
    .line 8
    new-instance v1, LJ3/u$f;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, LJ3/u$f;-><init>(LJ3/u;LJ3/h;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public c(LJ3/b;)V
    .locals 2

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ3/u;->e:Lm3/L;

    .line 7
    .line 8
    new-instance v1, LJ3/u$e;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, LJ3/u$e;-><init>(LJ3/u;LJ3/b;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final p(LJ3/b;LJ3/h;)LJ3/c;
    .locals 10

    .line 1
    iget-object v0, p0, LJ3/u;->g:Lu3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lu3/a;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LJ3/i;

    .line 8
    .line 9
    new-instance v9, LJ3/c;

    .line 10
    .line 11
    iget-object v1, p0, LJ3/u;->b:LJ3/s;

    .line 12
    .line 13
    invoke-interface {v1}, LJ3/s;->c()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object v1, p0, LJ3/u;->b:LJ3/s;

    .line 18
    .line 19
    invoke-interface {v1}, LJ3/s;->g()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    iget-object v1, p0, LJ3/u;->b:LJ3/s;

    .line 24
    .line 25
    invoke-interface {v1}, LJ3/s;->getVersion()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    iget-object v1, p0, LJ3/u;->b:LJ3/s;

    .line 30
    .line 31
    invoke-interface {v1}, LJ3/s;->d()LJ3/o;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0, v0}, LJ3/u;->v(LJ3/i;)LJ3/d;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    :goto_0
    move-object v8, v0

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    const/4 v0, 0x0

    .line 44
    goto :goto_0

    .line 45
    :goto_1
    move-object v1, v9

    .line 46
    move-object v6, p2

    .line 47
    move-object v7, p1

    .line 48
    invoke-direct/range {v1 .. v8}, LJ3/c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LJ3/o;LJ3/h;LJ3/b;LJ3/d;)V

    .line 49
    .line 50
    .line 51
    return-object v9
.end method

.method public final r(LJ3/b;LJ3/h;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, LJ3/u;->p(LJ3/b;LJ3/h;)LJ3/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, LJ3/u;->f:Lm3/L;

    .line 6
    .line 7
    new-instance v0, LJ3/u$d;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, LJ3/u$d;-><init>(LJ3/u;LJ3/c;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p2, v0}, Lm3/P;->d(Lt7/a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final s(Z)LJ3/u$c;
    .locals 6

    .line 1
    iget-object v0, p0, LJ3/u;->d:LK3/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    iget-boolean v2, p0, LJ3/u;->h:Z

    .line 8
    .line 9
    if-eqz v2, :cond_1

    .line 10
    .line 11
    sget-object p1, LJ3/u;->j:LC3/n;

    .line 12
    .line 13
    const-string v0, "Session-start already requested in this process, skipping experiment resolution"

    .line 14
    .line 15
    invoke-interface {p1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object v1

    .line 19
    :cond_1
    if-eqz p1, :cond_2

    .line 20
    .line 21
    iget-object p1, p0, LJ3/u;->b:LJ3/s;

    .line 22
    .line 23
    invoke-interface {p1}, LJ3/s;->f()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_2

    .line 28
    .line 29
    sget-object p1, LJ3/u;->j:LC3/n;

    .line 30
    .line 31
    const-string v0, "Telemetry disabled, skipping experiment resolution"

    .line 32
    .line 33
    invoke-interface {p1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-object v1

    .line 37
    :cond_2
    const/4 p1, 0x1

    .line 38
    iput-boolean p1, p0, LJ3/u;->h:Z

    .line 39
    .line 40
    invoke-interface {v0}, LK3/d;->b()Ljava/util/Map;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    sget-object v2, LJ3/u;->j:LC3/n;

    .line 45
    .line 46
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    new-instance v4, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v5, "Requesting experiment resolution: "

    .line 56
    .line 57
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v5, " (count="

    .line 64
    .line 65
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v3, ")"

    .line 72
    .line 73
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-interface {v2, v3}, LC3/n;->info(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    new-instance v2, LJ3/u$c;

    .line 84
    .line 85
    const/4 v3, 0x3

    .line 86
    invoke-static {p0, v1, v1, v3, v1}, LJ3/u;->q(LJ3/u;LJ3/b;LJ3/h;ILjava/lang/Object;)LJ3/c;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-direct {v2, v0, p1, v1}, LJ3/u$c;-><init>(LK3/d;Ljava/util/Map;LJ3/c;)V

    .line 91
    .line 92
    .line 93
    return-object v2
.end method

.method public final t(LJ3/j;)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ3/u;->e:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LJ3/u$g;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, LJ3/u$g;-><init>(LJ3/j;LJ3/u;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final u(LJ3/u$c;)LK3/i;
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, LJ3/u;->c:LJ3/x;

    .line 2
    .line 3
    invoke-virtual {p1}, LJ3/u$c;->a()LJ3/c;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, LJ3/u$c;->c()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {v0, v1, p1}, LJ3/x;->b(LJ3/c;Ljava/util/Map;)LK3/i;

    .line 12
    .line 13
    .line 14
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    sget-object v0, LJ3/u;->j:LC3/n;

    .line 16
    .line 17
    invoke-virtual {p1}, LK3/i;->a()Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    new-instance v2, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v3, "Session-start response: "

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v1, " version(s)"

    .line 39
    .line 40
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-object p1

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    sget-object v0, LJ3/u;->j:LC3/n;

    .line 53
    .line 54
    const-string v1, "Session-start request failed, using defaults"

    .line 55
    .line 56
    invoke-interface {v0, v1, p1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    const/4 p1, 0x0

    .line 60
    return-object p1
.end method

.method public final v(LJ3/i;)LJ3/d;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v16, LJ3/d;

    .line 4
    .line 5
    iget-object v1, v0, LJ3/u;->b:LJ3/s;

    .line 6
    .line 7
    invoke-interface {v1}, LJ3/s;->a()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v1, v0, LJ3/u;->b:LJ3/s;

    .line 12
    .line 13
    invoke-interface {v1}, LJ3/s;->b()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual/range {p1 .. p1}, LJ3/i;->d()Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-virtual/range {p1 .. p1}, LJ3/i;->c()LJ3/f;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    invoke-virtual/range {p1 .. p1}, LJ3/i;->g()LJ3/m;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    iget-object v1, v0, LJ3/u;->b:LJ3/s;

    .line 30
    .line 31
    invoke-interface {v1}, LJ3/s;->e()LJ3/n;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    invoke-virtual/range {p1 .. p1}, LJ3/i;->a()LJ3/a;

    .line 36
    .line 37
    .line 38
    move-result-object v8

    .line 39
    invoke-virtual/range {p1 .. p1}, LJ3/i;->h()LJ3/r;

    .line 40
    .line 41
    .line 42
    move-result-object v9

    .line 43
    invoke-virtual/range {p1 .. p1}, LJ3/i;->b()LJ3/e;

    .line 44
    .line 45
    .line 46
    move-result-object v10

    .line 47
    invoke-virtual/range {p1 .. p1}, LJ3/i;->f()LJ3/l;

    .line 48
    .line 49
    .line 50
    move-result-object v11

    .line 51
    invoke-virtual/range {p1 .. p1}, LJ3/i;->e()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v12

    .line 55
    iget-object v1, v0, LJ3/u;->d:LK3/d;

    .line 56
    .line 57
    const/4 v13, 0x0

    .line 58
    if-eqz v1, :cond_0

    .line 59
    .line 60
    const/4 v14, 0x1

    .line 61
    invoke-interface {v1, v14}, LK3/d;->a(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    move-object v14, v1

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    move-object v14, v13

    .line 68
    :goto_0
    iget-object v1, v0, LJ3/u;->d:LK3/d;

    .line 69
    .line 70
    if-eqz v1, :cond_1

    .line 71
    .line 72
    const/4 v15, 0x2

    .line 73
    invoke-interface {v1, v15}, LK3/d;->a(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    move-object v15, v1

    .line 78
    goto :goto_1

    .line 79
    :cond_1
    move-object v15, v13

    .line 80
    :goto_1
    iget-object v1, v0, LJ3/u;->d:LK3/d;

    .line 81
    .line 82
    if-eqz v1, :cond_2

    .line 83
    .line 84
    const/4 v13, 0x3

    .line 85
    invoke-interface {v1, v13}, LK3/d;->a(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    move-object/from16 v17, v1

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_2
    move-object/from16 v17, v13

    .line 93
    .line 94
    :goto_2
    move-object/from16 v1, v16

    .line 95
    .line 96
    move-object v13, v14

    .line 97
    move-object v14, v15

    .line 98
    move-object/from16 v15, v17

    .line 99
    .line 100
    invoke-direct/range {v1 .. v15}, LJ3/d;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LJ3/f;LJ3/m;LJ3/n;LJ3/a;LJ3/r;LJ3/e;LJ3/l;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    return-object v16
.end method
