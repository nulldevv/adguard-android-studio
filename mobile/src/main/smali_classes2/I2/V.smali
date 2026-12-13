.class public final LI2/V;
.super Landroidx/lifecycle/ViewModel;
.source "ProxyServerViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/V$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\u00082\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00082\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00082\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\u00082\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR#\u0010$\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001f0\u001e0\u001d8\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010!\u001a\u0004\u0008\"\u0010#R\u001a\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010%R\u0014\u0010)\u001a\u00020\'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010(\u00a8\u0006*"
    }
    d2 = {
        "LI2/V;",
        "Landroidx/lifecycle/ViewModel;",
        "LI0/d;",
        "outboundProxyManager",
        "Lm3/N;",
        "threading",
        "<init>",
        "(LI0/d;Lm3/N;)V",
        "Le7/E;",
        "e",
        "()V",
        "d",
        "",
        "enabled",
        "j",
        "(Z)V",
        "LI0/c;",
        "outboundProxy",
        "h",
        "(LI0/c;)V",
        "i",
        "",
        "f",
        "(LI0/c;)I",
        "position",
        "g",
        "(LI0/c;I)V",
        "a",
        "LI0/d;",
        "Lg5/l;",
        "LC5/b;",
        "LI2/V$a;",
        "b",
        "Lg5/l;",
        "c",
        "()Lg5/l;",
        "configurationLiveData",
        "LC5/b;",
        "configurationHolder",
        "Lm3/L;",
        "Lm3/L;",
        "singleThread",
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
.field public final a:LI0/d;

.field public final b:Lg5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg5/l<",
            "LC5/b<",
            "LI2/V$a;",
            ">;>;"
        }
    .end annotation
.end field

.field public final c:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LI2/V$a;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lm3/L;


# direct methods
.method public constructor <init>(LI0/d;Lm3/N;)V
    .locals 2

    .line 1
    const-string v0, "outboundProxyManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "threading"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Landroidx/lifecycle/ViewModel;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LI2/V;->a:LI0/d;

    .line 15
    .line 16
    new-instance p1, Lg5/l;

    .line 17
    .line 18
    invoke-direct {p1}, Lg5/l;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LI2/V;->b:Lg5/l;

    .line 22
    .line 23
    new-instance p1, LC5/b;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    const/4 v1, 0x1

    .line 27
    invoke-direct {p1, v0, v1, v0}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, LI2/V;->c:LC5/b;

    .line 31
    .line 32
    const-string p1, "proxy-server-view-model"

    .line 33
    .line 34
    invoke-interface {p2, p1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, LI2/V;->d:Lm3/L;

    .line 39
    .line 40
    return-void
.end method

.method public static final synthetic a(LI2/V;)LI0/d;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/V;->a:LI0/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(LI2/V;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LI2/V;->e()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final e()V
    .locals 6

    .line 1
    iget-object v0, p0, LI2/V;->a:LI0/d;

    .line 2
    .line 3
    invoke-interface {v0}, LI0/d;->f0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, LI2/V;->c:LC5/b;

    .line 8
    .line 9
    new-instance v2, LI2/V$a;

    .line 10
    .line 11
    iget-object v3, p0, LI2/V;->a:LI0/d;

    .line 12
    .line 13
    invoke-interface {v3}, LI0/d;->p2()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    iget-object v4, p0, LI2/V;->a:LI0/d;

    .line 18
    .line 19
    invoke-interface {v4}, LI0/d;->h5()LI0/c;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-static {v0}, LX4/b;->j(Z)LX4/a;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-direct {v2, v0, v3, v4, v5}, LI2/V$a;-><init>(ZLjava/util/List;LI0/c;LX4/a;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v2}, LC5/b;->e(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, LI2/V;->b:Lg5/l;

    .line 34
    .line 35
    iget-object v1, p0, LI2/V;->c:LC5/b;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final c()Lg5/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg5/l<",
            "LC5/b<",
            "LI2/V$a;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/V;->b:Lg5/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()V
    .locals 2

    .line 1
    iget-object v0, p0, LI2/V;->d:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LI2/V$b;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LI2/V$b;-><init>(LI2/V;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final f(LI0/c;)I
    .locals 2

    .line 1
    const-string v0, "outboundProxy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI2/V;->d:Lm3/L;

    .line 7
    .line 8
    new-instance v1, LI2/V$c;

    .line 9
    .line 10
    invoke-direct {v1, p1, p0}, LI2/V$c;-><init>(LI0/c;LI2/V;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1}, Lm3/Q;->a(Lm3/P;Lt7/a;)Lm3/s;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Lm3/s;->c()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1
.end method

.method public final g(LI0/c;I)V
    .locals 2

    .line 1
    const-string v0, "outboundProxy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI2/V;->d:Lm3/L;

    .line 7
    .line 8
    new-instance v1, LI2/V$d;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1, p2}, LI2/V$d;-><init>(LI2/V;LI0/c;I)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final h(LI0/c;)V
    .locals 2

    .line 1
    const-string v0, "outboundProxy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI2/V;->d:Lm3/L;

    .line 7
    .line 8
    new-instance v1, LI2/V$e;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, LI2/V$e;-><init>(LI2/V;LI0/c;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final i(LI0/c;)V
    .locals 2

    .line 1
    const-string v0, "outboundProxy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI2/V;->d:Lm3/L;

    .line 7
    .line 8
    new-instance v1, LI2/V$f;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, LI2/V$f;-><init>(LI2/V;LI0/c;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final j(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, LI2/V;->d:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LI2/V$g;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LI2/V$g;-><init>(LI2/V;Z)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
