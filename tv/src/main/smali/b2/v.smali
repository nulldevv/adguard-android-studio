.class public final Lb2/v;
.super Landroidx/lifecycle/ViewModel;
.source "TvDnsProtectionViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb2/v$a;,
        Lb2/v$b;,
        Lb2/v$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 +2\u00020\u0001:\u0003\u001e\"(B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\u00082\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00082\u0006\u0010\u0010\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0011\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00082\u0006\u0010\u0010\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0012\u0010\u000fJ\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J#\u0010\u001c\u001a\u00020\u00132\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u00132\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u0013H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR\u001d\u0010&\u001a\u0008\u0012\u0004\u0012\u00020!0 8\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%R\u0014\u0010*\u001a\u00020\'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010)\u00a8\u0006,"
    }
    d2 = {
        "Lb2/v;",
        "Landroidx/lifecycle/ViewModel;",
        "Lw/b;",
        "dnsFilteringManager",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Lw/b;Lp2/M;)V",
        "Lm6/E;",
        "j",
        "()V",
        "i",
        "",
        "state",
        "l",
        "(Z)V",
        "enabled",
        "m",
        "k",
        "",
        "stamp",
        "f",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "Lb2/v$c;",
        "h",
        "()Lb2/v$c;",
        "scheme",
        "upstream",
        "e",
        "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;",
        "a",
        "Lw/b;",
        "Lc4/h;",
        "Lb2/v$b;",
        "b",
        "Lc4/h;",
        "g",
        "()Lc4/h;",
        "liveData",
        "Lp2/K;",
        "c",
        "Lp2/K;",
        "singleThread",
        "d",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final d:Lb2/v$a;

.field public static final e:LF2/n;


# instance fields
.field public final a:Lw/b;

.field public final b:Lc4/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc4/h<",
            "Lb2/v$b;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lp2/K;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lb2/v$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lb2/v$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lb2/v;->d:Lb2/v$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Lb2/v;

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
    sput-object v0, Lb2/v;->e:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lw/b;Lp2/M;)V
    .locals 1

    .line 1
    const-string v0, "dnsFilteringManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "threading"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Landroidx/lifecycle/ViewModel;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lb2/v;->a:Lw/b;

    .line 16
    .line 17
    new-instance p1, Lc4/h;

    .line 18
    .line 19
    invoke-direct {p1}, Lc4/h;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lb2/v;->b:Lc4/h;

    .line 23
    .line 24
    const-string/jumbo p1, "tv-dns-protection-view-model"

    .line 25
    .line 26
    .line 27
    invoke-interface {p2, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lb2/v;->c:Lp2/K;

    .line 32
    .line 33
    return-void
.end method

.method public static final synthetic a(Lb2/v;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lb2/v;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Lb2/v;)Lw/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/v;->a:Lw/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c()LF2/n;
    .locals 1

    .line 1
    sget-object v0, Lb2/v;->e:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic d(Lb2/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb2/v;->j()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final j()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lb2/v;->h()Lb2/v$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lb2/v;->a:Lw/b;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-interface {v1, v2}, Lw/b;->u0(I)Lg1/b;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v3, 0x0

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, Lg1/b;->c()Lg1/a;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v1}, Lg1/a;->a()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-ne v1, v2, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v2, v3

    .line 29
    :goto_0
    iget-object v1, p0, Lb2/v;->b:Lc4/h;

    .line 30
    .line 31
    new-instance v3, Lb2/v$b;

    .line 32
    .line 33
    iget-object v4, p0, Lb2/v;->a:Lw/b;

    .line 34
    .line 35
    invoke-interface {v4}, Lw/b;->R()Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    iget-object v5, p0, Lb2/v;->a:Lw/b;

    .line 40
    .line 41
    invoke-interface {v5}, Lw/b;->d()Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    invoke-direct {v3, v4, v2, v5, v0}, Lb2/v$b;-><init>(ZZZLb2/v$c;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v3}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public final e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {p2, p1, v2, v0, v1}, LV7/o;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    :goto_0
    return-object p2

    .line 31
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 32
    .line 33
    const-string p2, "Upstream is empty"

    .line 34
    .line 35
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p1

    .line 39
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 40
    .line 41
    const-string p2, "Proto is empty"

    .line 42
    .line 43
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1
.end method

.method public final f(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string/jumbo v0, "stamp"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lb2/v;->c:Lp2/K;

    .line 8
    .line 9
    new-instance v1, Lb2/v$d;

    .line 10
    .line 11
    invoke-direct {v1, p1, p0}, Lb2/v$d;-><init>(Ljava/lang/String;Lb2/v;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lp2/K;->b(LB6/a;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Ly4/b;

    .line 19
    .line 20
    invoke-virtual {p1}, Ly4/b;->a()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Ljava/lang/String;

    .line 25
    .line 26
    return-object p1
.end method

.method public final g()Lc4/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc4/h<",
            "Lb2/v$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb2/v;->b:Lc4/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()Lb2/v$c;
    .locals 3

    .line 1
    iget-object v0, p0, Lb2/v;->a:Lw/b;

    .line 2
    .line 3
    invoke-interface {v0}, Lw/b;->g1()LL2/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lb2/v$c$c;->a:Lb2/v$c$c;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v1, p0, Lb2/v;->a:Lw/b;

    .line 13
    .line 14
    invoke-interface {v1, v0}, Lw/b;->R0(LL2/b;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    new-instance v1, Lb2/v$c$a;

    .line 21
    .line 22
    invoke-direct {v1, v0}, Lb2/v$c$a;-><init>(LL2/b;)V

    .line 23
    .line 24
    .line 25
    return-object v1

    .line 26
    :cond_1
    iget-object v1, p0, Lb2/v;->a:Lw/b;

    .line 27
    .line 28
    invoke-interface {v1, v0}, Lw/b;->i1(LL2/b;)LL2/a;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-nez v1, :cond_2

    .line 33
    .line 34
    new-instance v1, Lb2/v$c$a;

    .line 35
    .line 36
    invoke-direct {v1, v0}, Lb2/v$c$a;-><init>(LL2/b;)V

    .line 37
    .line 38
    .line 39
    return-object v1

    .line 40
    :cond_2
    new-instance v2, Lb2/v$c$b;

    .line 41
    .line 42
    invoke-direct {v2, v0, v1}, Lb2/v$c$b;-><init>(LL2/b;LL2/a;)V

    .line 43
    .line 44
    .line 45
    return-object v2
.end method

.method public final i()V
    .locals 2

    .line 1
    iget-object v0, p0, Lb2/v;->c:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lb2/v$e;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lb2/v$e;-><init>(Lb2/v;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final k(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb2/v;->c:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lb2/v$f;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lb2/v$f;-><init>(Lb2/v;Z)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final l(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb2/v;->c:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lb2/v$g;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lb2/v$g;-><init>(Lb2/v;Z)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final m(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb2/v;->c:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lb2/v$h;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lb2/v$h;-><init>(Lb2/v;Z)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
