.class public final LM2/t;
.super Ljava/lang/Object;
.source "EventsManagerImpl.kt"

# interfaces
.implements LM2/s;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM2/t$b;,
        LM2/t$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0012\u0018\u0000 A2\u00020\u0001:\u0002\u00185BI\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000c\u001a\u00020\n\u0012\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011B3\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\u0010\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010\'\u001a\u00020\u00172\u0006\u0010&\u001a\u00020%H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J#\u0010+\u001a\u00020\u00172\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0008\u0010*\u001a\u0004\u0018\u00010)H\u0002\u00a2\u0006\u0004\u0008+\u0010,J\'\u0010.\u001a\u00020-2\n\u0008\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\u0008\u0002\u0010*\u001a\u0004\u0018\u00010)H\u0002\u00a2\u0006\u0004\u0008.\u0010/J\u0013\u00101\u001a\u000200*\u00020\u000eH\u0002\u00a2\u0006\u0004\u00081\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u00106R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u00108R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00089\u0010:R\u0014\u0010\u000c\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u0010:R\u001a\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R\u0016\u0010@\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008>\u0010?\u00a8\u0006B"
    }
    d2 = {
        "LM2/t;",
        "LM2/s;",
        "LM2/u;",
        "propertiesProvider",
        "LM2/r;",
        "dataSource",
        "LM2/w;",
        "sender",
        "LN2/d;",
        "experimentSource",
        "Lp2/K;",
        "processingThread",
        "senderThread",
        "Lx2/a;",
        "LM2/h;",
        "propertiesModel",
        "<init>",
        "(LM2/u;LM2/r;LM2/w;LN2/d;Lp2/K;Lp2/K;Lx2/a;)V",
        "Lp2/M;",
        "threading",
        "(LM2/u;LM2/r;LM2/w;Lp2/M;LN2/d;)V",
        "LM2/b;",
        "event",
        "Lm6/E;",
        "b",
        "(LM2/b;)V",
        "a",
        "()V",
        "",
        "checkPermissions",
        "LM2/t$c;",
        "r",
        "(Z)LM2/t$c;",
        "request",
        "LN2/i;",
        "t",
        "(LM2/t$c;)LN2/i;",
        "LM2/i;",
        "type",
        "s",
        "(LM2/i;)V",
        "LM2/g;",
        "pageView",
        "q",
        "(LM2/b;LM2/g;)V",
        "LM2/c;",
        "o",
        "(LM2/b;LM2/g;)LM2/c;",
        "LM2/d;",
        "u",
        "(LM2/h;)LM2/d;",
        "LM2/u;",
        "LM2/r;",
        "c",
        "LM2/w;",
        "d",
        "LN2/d;",
        "e",
        "Lp2/K;",
        "f",
        "g",
        "Lx2/a;",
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
.field public static final i:LM2/t$b;

.field public static final j:LF2/n;


# instance fields
.field public final a:LM2/u;

.field public final b:LM2/r;

.field public final c:LM2/w;

.field public final d:LN2/d;

.field public final e:Lp2/K;

.field public final f:Lp2/K;

.field public final g:Lx2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lx2/a<",
            "LM2/h;",
            ">;"
        }
    .end annotation
.end field

.field public h:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LM2/t$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LM2/t$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LM2/t;->i:LM2/t$b;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, LM2/s;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LM2/t;->j:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(LM2/u;LM2/r;LM2/w;LN2/d;Lp2/K;Lp2/K;Lx2/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/u;",
            "LM2/r;",
            "LM2/w;",
            "LN2/d;",
            "Lp2/K;",
            "Lp2/K;",
            "Lx2/a<",
            "LM2/h;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LM2/t;->a:LM2/u;

    .line 3
    iput-object p2, p0, LM2/t;->b:LM2/r;

    .line 4
    iput-object p3, p0, LM2/t;->c:LM2/w;

    .line 5
    iput-object p4, p0, LM2/t;->d:LN2/d;

    .line 6
    iput-object p5, p0, LM2/t;->e:Lp2/K;

    .line 7
    iput-object p6, p0, LM2/t;->f:Lp2/K;

    .line 8
    iput-object p7, p0, LM2/t;->g:Lx2/a;

    .line 9
    new-instance p2, LM2/t$a;

    invoke-direct {p2, p0}, LM2/t$a;-><init>(LM2/t;)V

    invoke-interface {p1, p2}, LM2/u;->c(Lkotlin/jvm/functions/Function1;)V

    .line 10
    sget-object p1, LM2/i;->Init:LM2/i;

    invoke-virtual {p0, p1}, LM2/t;->s(LM2/i;)V

    return-void
.end method

.method public constructor <init>(LM2/u;LM2/r;LM2/w;Lp2/M;LN2/d;)V
    .locals 9

    const-string v0, "propertiesProvider"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dataSource"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sender"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threading"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "events-manager"

    invoke-interface {p4, v0}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    move-result-object v6

    .line 12
    const-string v0, "events-sender"

    invoke-interface {p4, v0}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    move-result-object v7

    .line 13
    new-instance v8, Lx2/a;

    const-string v0, "data-model-calculate-event-properties"

    invoke-interface {p4, v0}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    move-result-object p4

    const-string v0, "event-properties"

    invoke-direct {v8, v0, p4}, Lx2/a;-><init>(Ljava/lang/String;Lp2/K;)V

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p5

    .line 14
    invoke-direct/range {v1 .. v8}, LM2/t;-><init>(LM2/u;LM2/r;LM2/w;LN2/d;Lp2/K;Lp2/K;Lx2/a;)V

    return-void
.end method

.method public static final synthetic c(LM2/t;LM2/b;LM2/g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM2/t;->q(LM2/b;LM2/g;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic d()LM2/t$b;
    .locals 1

    .line 1
    sget-object v0, LM2/t;->i:LM2/t$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic e(LM2/t;)LM2/r;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/t;->b:LM2/r;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f()LF2/n;
    .locals 1

    .line 1
    sget-object v0, LM2/t;->j:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic g(LM2/t;)Lp2/K;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/t;->e:Lp2/K;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(LM2/t;)Lx2/a;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/t;->g:Lx2/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic i(LM2/t;)LM2/u;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/t;->a:LM2/u;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic j(LM2/t;)LM2/w;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/t;->c:LM2/w;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic k(LM2/t;)Lp2/K;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/t;->f:Lp2/K;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic l(LM2/t;Z)LM2/t$c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM2/t;->r(Z)LM2/t$c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic m(LM2/t;LM2/i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM2/t;->s(LM2/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic n(LM2/t;LM2/t$c;)LN2/i;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM2/t;->t(LM2/t$c;)LN2/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic p(LM2/t;LM2/b;LM2/g;ILjava/lang/Object;)LM2/c;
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
    invoke-virtual {p0, p1, p2}, LM2/t;->o(LM2/b;LM2/g;)LM2/c;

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
    iget-object v0, p0, LM2/t;->e:Lp2/K;

    .line 2
    .line 3
    new-instance v1, LM2/t$g;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LM2/t$g;-><init>(LM2/t;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public b(LM2/b;)V
    .locals 2

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM2/t;->e:Lp2/K;

    .line 7
    .line 8
    new-instance v1, LM2/t$e;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, LM2/t$e;-><init>(LM2/t;LM2/b;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final o(LM2/b;LM2/g;)LM2/c;
    .locals 10

    .line 1
    iget-object v0, p0, LM2/t;->g:Lx2/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lx2/a;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LM2/h;

    .line 8
    .line 9
    new-instance v9, LM2/c;

    .line 10
    .line 11
    iget-object v1, p0, LM2/t;->b:LM2/r;

    .line 12
    .line 13
    invoke-interface {v1}, LM2/r;->f()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object v1, p0, LM2/t;->b:LM2/r;

    .line 18
    .line 19
    invoke-interface {v1}, LM2/r;->i()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    iget-object v1, p0, LM2/t;->b:LM2/r;

    .line 24
    .line 25
    invoke-interface {v1}, LM2/r;->getVersion()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    iget-object v1, p0, LM2/t;->b:LM2/r;

    .line 30
    .line 31
    invoke-interface {v1}, LM2/r;->g()LM2/n;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0, v0}, LM2/t;->u(LM2/h;)LM2/d;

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
    invoke-direct/range {v1 .. v8}, LM2/c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LM2/n;LM2/g;LM2/b;LM2/d;)V

    .line 49
    .line 50
    .line 51
    return-object v9
.end method

.method public final q(LM2/b;LM2/g;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, LM2/t;->o(LM2/b;LM2/g;)LM2/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, LM2/t;->f:Lp2/K;

    .line 6
    .line 7
    new-instance v0, LM2/t$d;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, LM2/t$d;-><init>(LM2/t;LM2/c;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p2, v0}, Lp2/O;->a(LB6/a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final r(Z)LM2/t$c;
    .locals 6

    .line 1
    iget-object v0, p0, LM2/t;->d:LN2/d;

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
    iget-boolean v2, p0, LM2/t;->h:Z

    .line 8
    .line 9
    if-eqz v2, :cond_1

    .line 10
    .line 11
    sget-object p1, LM2/t;->j:LF2/n;

    .line 12
    .line 13
    const-string v0, "Session-start already requested in this process, skipping experiment resolution"

    .line 14
    .line 15
    invoke-interface {p1, v0}, LF2/n;->debug(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object v1

    .line 19
    :cond_1
    if-eqz p1, :cond_2

    .line 20
    .line 21
    iget-object p1, p0, LM2/t;->b:LM2/r;

    .line 22
    .line 23
    invoke-interface {p1}, LM2/r;->h()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_2

    .line 28
    .line 29
    sget-object p1, LM2/t;->j:LF2/n;

    .line 30
    .line 31
    const-string v0, "Telemetry disabled, skipping experiment resolution"

    .line 32
    .line 33
    invoke-interface {p1, v0}, LF2/n;->debug(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-object v1

    .line 37
    :cond_2
    const/4 p1, 0x1

    .line 38
    iput-boolean p1, p0, LM2/t;->h:Z

    .line 39
    .line 40
    invoke-interface {v0}, LN2/d;->c()Ljava/util/Map;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    sget-object v2, LM2/t;->j:LF2/n;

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
    invoke-interface {v2, v3}, LF2/n;->info(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    new-instance v2, LM2/t$c;

    .line 84
    .line 85
    const/4 v3, 0x3

    .line 86
    invoke-static {p0, v1, v1, v3, v1}, LM2/t;->p(LM2/t;LM2/b;LM2/g;ILjava/lang/Object;)LM2/c;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-direct {v2, v0, p1, v1}, LM2/t$c;-><init>(LN2/d;Ljava/util/Map;LM2/c;)V

    .line 91
    .line 92
    .line 93
    return-object v2
.end method

.method public final s(LM2/i;)V
    .locals 2

    .line 1
    iget-object v0, p0, LM2/t;->e:Lp2/K;

    .line 2
    .line 3
    new-instance v1, LM2/t$f;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, LM2/t$f;-><init>(LM2/i;LM2/t;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final t(LM2/t$c;)LN2/i;
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, LM2/t;->c:LM2/w;

    .line 2
    .line 3
    invoke-virtual {p1}, LM2/t$c;->a()LM2/c;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, LM2/t$c;->c()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {v0, v1, p1}, LM2/w;->b(LM2/c;Ljava/util/Map;)LN2/i;

    .line 12
    .line 13
    .line 14
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    sget-object v0, LM2/t;->j:LF2/n;

    .line 16
    .line 17
    invoke-virtual {p1}, LN2/i;->a()Ljava/util/Map;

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
    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-object p1

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    sget-object v0, LM2/t;->j:LF2/n;

    .line 53
    .line 54
    const-string v1, "Session-start request failed, using defaults"

    .line 55
    .line 56
    invoke-interface {v0, v1, p1}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    const/4 p1, 0x0

    .line 60
    return-object p1
.end method

.method public final u(LM2/h;)LM2/d;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v16, LM2/d;

    .line 4
    .line 5
    iget-object v1, v0, LM2/t;->b:LM2/r;

    .line 6
    .line 7
    invoke-interface {v1}, LM2/r;->a()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v1, v0, LM2/t;->b:LM2/r;

    .line 12
    .line 13
    invoke-interface {v1}, LM2/r;->b()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual/range {p1 .. p1}, LM2/h;->d()Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-virtual/range {p1 .. p1}, LM2/h;->c()LM2/f;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    invoke-virtual/range {p1 .. p1}, LM2/h;->g()LM2/l;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    iget-object v1, v0, LM2/t;->b:LM2/r;

    .line 30
    .line 31
    invoke-interface {v1}, LM2/r;->e()LM2/m;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    invoke-virtual/range {p1 .. p1}, LM2/h;->a()LM2/a;

    .line 36
    .line 37
    .line 38
    move-result-object v8

    .line 39
    invoke-virtual/range {p1 .. p1}, LM2/h;->h()LM2/q;

    .line 40
    .line 41
    .line 42
    move-result-object v9

    .line 43
    invoke-virtual/range {p1 .. p1}, LM2/h;->b()LM2/e;

    .line 44
    .line 45
    .line 46
    move-result-object v10

    .line 47
    invoke-virtual/range {p1 .. p1}, LM2/h;->f()LM2/k;

    .line 48
    .line 49
    .line 50
    move-result-object v11

    .line 51
    invoke-virtual/range {p1 .. p1}, LM2/h;->e()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v12

    .line 55
    iget-object v1, v0, LM2/t;->d:LN2/d;

    .line 56
    .line 57
    const/4 v13, 0x0

    .line 58
    if-eqz v1, :cond_0

    .line 59
    .line 60
    const/4 v14, 0x1

    .line 61
    invoke-interface {v1, v14}, LN2/d;->a(I)Ljava/lang/String;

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
    iget-object v1, v0, LM2/t;->d:LN2/d;

    .line 69
    .line 70
    if-eqz v1, :cond_1

    .line 71
    .line 72
    const/4 v15, 0x2

    .line 73
    invoke-interface {v1, v15}, LN2/d;->a(I)Ljava/lang/String;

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
    iget-object v1, v0, LM2/t;->d:LN2/d;

    .line 81
    .line 82
    if-eqz v1, :cond_2

    .line 83
    .line 84
    const/4 v13, 0x3

    .line 85
    invoke-interface {v1, v13}, LN2/d;->a(I)Ljava/lang/String;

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
    invoke-direct/range {v1 .. v15}, LM2/d;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LM2/f;LM2/l;LM2/m;LM2/a;LM2/q;LM2/e;LM2/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    return-object v16
.end method
