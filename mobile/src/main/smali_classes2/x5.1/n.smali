.class public final Lx5/n;
.super Ljava/lang/Object;
.source "MemCache.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx5/n$b;,
        Lx5/n$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 \u001c*\u0004\u0008\u0000\u0010\u0001*\u0008\u0008\u0001\u0010\u0003*\u00020\u00022\u00020\u0002:\u0002/1BO\u0008\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\n\u001a\u00020\u0008\u0012\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r0\u000c\u0012\u0004\u0012\u00020\r0\u000b\u00a2\u0006\u0004\u0008\u000f\u0010\u0010B-\u0008\u0016\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u000f\u0010\u0013B%\u0008\u0016\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u000f\u0010\u0014JE\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00028\u00002\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u000c2\u0014\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00020\r0\u000b2\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ-\u0010\u001c\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0015\u001a\u00028\u00002\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0015\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ3\u0010\"\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010!0 2\u0006\u0010\u0015\u001a\u00028\u00002\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u000cH\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u001f\u0010%\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010$\u001a\u00028\u0001H\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u0019\u0010\'\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0015\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008\'\u0010\u001fJ\u0017\u0010(\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008(\u0010)J7\u0010+\u001a\u00020\r2\u0008\u0010$\u001a\u0004\u0018\u00018\u00012\u0014\u0010*\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008+\u0010,R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u0014\u0010\n\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u00102R&\u0010\u000e\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r0\u000c\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00105R0\u0010:\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000106j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`78\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u001a\u0010=\u001a\u0008\u0012\u0004\u0012\u00028\u00000;8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010<RH\u0010>\u001a6\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010!0 06j\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010!0 `78\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u00109R\u0014\u0010@\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010?\u00a8\u0006A"
    }
    d2 = {
        "Lx5/n;",
        "K",
        "",
        "V",
        "Lx5/n$c;",
        "defaultValueProvider",
        "",
        "capacity",
        "Lm3/P;",
        "loadExecutor",
        "provideExecutor",
        "Lkotlin/Function1;",
        "Lkotlin/Function0;",
        "Le7/E;",
        "runOnMain",
        "<init>",
        "(Lx5/n$c;ILm3/P;Lm3/P;Lkotlin/jvm/functions/Function1;)V",
        "Lm3/N;",
        "threading",
        "(Lx5/n$c;ILm3/N;)V",
        "(Lx5/n$c;Lm3/N;)V",
        "key",
        "valueProvider",
        "receiver",
        "",
        "onUiThread",
        "l",
        "(Ljava/lang/Object;Lt7/a;Lkotlin/jvm/functions/Function1;Z)V",
        "j",
        "(Ljava/lang/Object;Lx5/n$c;)Ljava/lang/Object;",
        "i",
        "(Ljava/lang/Object;)Ljava/lang/Object;",
        "Lm3/s;",
        "LC5/b;",
        "k",
        "(Ljava/lang/Object;Lt7/a;)Lm3/s;",
        "value",
        "n",
        "(Ljava/lang/Object;Ljava/lang/Object;)V",
        "h",
        "o",
        "(Ljava/lang/Object;)V",
        "block",
        "g",
        "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Z)V",
        "a",
        "Lx5/n$c;",
        "b",
        "I",
        "c",
        "Lm3/P;",
        "d",
        "e",
        "Lkotlin/jvm/functions/Function1;",
        "Ljava/util/HashMap;",
        "Lkotlin/collections/HashMap;",
        "f",
        "Ljava/util/HashMap;",
        "cache",
        "Lf7/h;",
        "Lf7/h;",
        "order",
        "futures",
        "Ljava/lang/Object;",
        "sync",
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
.field public static final j:Lx5/n$b;


# instance fields
.field public final a:Lx5/n$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lx5/n$c<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public final b:I

.field public final c:Lm3/P;

.field public final d:Lm3/P;

.field public final e:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public final g:Lf7/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf7/h<",
            "TK;>;"
        }
    .end annotation
.end field

.field public final h:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "TK;",
            "Lm3/s<",
            "LC5/b<",
            "TV;>;>;>;"
        }
    .end annotation
.end field

.field public final i:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lx5/n$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lx5/n$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lx5/n;->j:Lx5/n$b;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lx5/n$c;ILm3/N;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx5/n$c<",
            "TK;TV;>;I",
            "Lm3/N;",
            ")V"
        }
    .end annotation

    const-string v0, "defaultValueProvider"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threading"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "mem-cache-loader"

    const/4 v1, 0x2

    invoke-interface {p3, v0, v1}, Lm3/N;->c(Ljava/lang/String;I)Lm3/P;

    move-result-object v5

    .line 12
    const-string v0, "mem-cache-provider"

    invoke-interface {p3, v0, v1}, Lm3/N;->c(Ljava/lang/String;I)Lm3/P;

    move-result-object v6

    .line 13
    new-instance v7, Lx5/n$a;

    invoke-direct {v7, p3}, Lx5/n$a;-><init>(Lm3/N;)V

    move-object v2, p0

    move-object v3, p1

    move v4, p2

    .line 14
    invoke-direct/range {v2 .. v7}, Lx5/n;-><init>(Lx5/n$c;ILm3/P;Lm3/P;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public constructor <init>(Lx5/n$c;ILm3/P;Lm3/P;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx5/n$c<",
            "TK;TV;>;I",
            "Lm3/P;",
            "Lm3/P;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lx5/n;->a:Lx5/n$c;

    .line 3
    iput p2, p0, Lx5/n;->b:I

    .line 4
    iput-object p3, p0, Lx5/n;->c:Lm3/P;

    .line 5
    iput-object p4, p0, Lx5/n;->d:Lm3/P;

    .line 6
    iput-object p5, p0, Lx5/n;->e:Lkotlin/jvm/functions/Function1;

    .line 7
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1, p2}, Ljava/util/HashMap;-><init>(I)V

    iput-object p1, p0, Lx5/n;->f:Ljava/util/HashMap;

    .line 8
    new-instance p1, Lf7/h;

    invoke-direct {p1, p2}, Lf7/h;-><init>(I)V

    iput-object p1, p0, Lx5/n;->g:Lf7/h;

    .line 9
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lx5/n;->h:Ljava/util/HashMap;

    .line 10
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx5/n;->i:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lx5/n$c;Lm3/N;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx5/n$c<",
            "TK;TV;>;",
            "Lm3/N;",
            ")V"
        }
    .end annotation

    const-string v0, "defaultValueProvider"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threading"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0x12c

    .line 15
    invoke-direct {p0, p1, v0, p2}, Lx5/n;-><init>(Lx5/n$c;ILm3/N;)V

    return-void
.end method

.method public static final synthetic a(Lx5/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lx5/n;->g(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic b(Lx5/n;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lx5/n;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(Lx5/n;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lx5/n;->h:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Lx5/n;Ljava/lang/Object;Lt7/a;)Lm3/s;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lx5/n;->k(Ljava/lang/Object;Lt7/a;)Lm3/s;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Lx5/n;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lx5/n;->i:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(Lx5/n;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lx5/n;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(Lx5/n;Ljava/lang/Object;Lt7/a;Lkotlin/jvm/functions/Function1;ZILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x8

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lx5/n;->l(Ljava/lang/Object;Lt7/a;Lkotlin/jvm/functions/Function1;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final g(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;",
            "Lkotlin/jvm/functions/Function1<",
            "-TV;",
            "Le7/E;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    iget-object p3, p0, Lx5/n;->e:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    new-instance v0, Lx5/n$d;

    .line 6
    .line 7
    invoke-direct {v0, p2, p1}, Lx5/n$d;-><init>(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    :goto_0
    return-void
.end method

.method public final h(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)TV;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx5/n;->f:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lx5/n;->f:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-interface {v1, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lx5/n;->o(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :cond_1
    :goto_0
    return-object v0
.end method

.method public final i(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)TV;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lx5/n;->j(Ljava/lang/Object;Lx5/n$c;)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final j(Ljava/lang/Object;Lx5/n$c;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Lx5/n$c<",
            "TK;TV;>;)TV;"
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lx5/n;->a:Lx5/n$c;

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, Lx5/n;->i:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    invoke-virtual {p0, p1}, Lx5/n;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-nez v1, :cond_2

    .line 13
    .line 14
    invoke-interface {p2, p1}, Lx5/n$c;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0, p1, v1}, Lx5/n;->n(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const/4 v1, 0x0

    .line 27
    :cond_2
    :goto_0
    monitor-exit v0

    .line 28
    return-object v1

    .line 29
    :goto_1
    monitor-exit v0

    .line 30
    throw p1
.end method

.method public final k(Ljava/lang/Object;Lt7/a;)Lm3/s;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Lt7/a<",
            "+TV;>;)",
            "Lm3/s<",
            "LC5/b<",
            "TV;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx5/n;->i:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lx5/n;->h:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Lm3/s;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-object v1

    .line 16
    :cond_0
    :try_start_1
    new-instance v1, Lx5/n$f;

    .line 17
    .line 18
    invoke-direct {v1}, Lx5/n$f;-><init>()V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Lx5/n;->c:Lm3/P;

    .line 22
    .line 23
    new-instance v3, Lx5/n$e;

    .line 24
    .line 25
    invoke-direct {v3, v1, p2}, Lx5/n$e;-><init>(Lx5/n$f;Lt7/a;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v2, v3}, Lm3/F;->b(Lm3/P;Lt7/a;)Lm3/s;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    iget-object v1, p0, Lx5/n;->h:Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-interface {v1, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    .line 36
    .line 37
    monitor-exit v0

    .line 38
    return-object p2

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    monitor-exit v0

    .line 41
    throw p1
.end method

.method public final l(Ljava/lang/Object;Lt7/a;Lkotlin/jvm/functions/Function1;Z)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Lt7/a<",
            "+TV;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TV;",
            "Le7/E;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    const-string v0, "valueProvider"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "receiver"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lx5/n;->d:Lm3/P;

    .line 12
    .line 13
    new-instance v7, Lx5/n$g;

    .line 14
    .line 15
    move-object v1, v7

    .line 16
    move-object v2, p0

    .line 17
    move-object v3, p1

    .line 18
    move-object v4, p2

    .line 19
    move-object v5, p3

    .line 20
    move v6, p4

    .line 21
    invoke-direct/range {v1 .. v6}, Lx5/n$g;-><init>(Lx5/n;Ljava/lang/Object;Lt7/a;Lkotlin/jvm/functions/Function1;Z)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, v7}, Lm3/P;->d(Lt7/a;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final n(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx5/n;->f:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lx5/n;->b:I

    .line 8
    .line 9
    if-lt v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lx5/n;->f:Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lx5/n;->g:Lf7/h;

    .line 20
    .line 21
    invoke-virtual {v0}, Lf7/h;->r()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget-object v1, p0, Lx5/n;->f:Ljava/util/HashMap;

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    :cond_0
    iget-object v0, p0, Lx5/n;->f:Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lx5/n;->o(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final o(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx5/n;->f:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lx5/n;->g:Lf7/h;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lf7/h;->remove(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lx5/n;->g:Lf7/h;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lf7/h;->addLast(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
