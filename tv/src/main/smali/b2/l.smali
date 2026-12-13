.class public final Lb2/l;
.super Landroidx/lifecycle/ViewModel;
.source "TvDialogAllowlistViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb2/l$a;,
        Lb2/l$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010!\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001:\u0002\u0011\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R#\u0010\u001a\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00150\u00140\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u001a\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\"8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008#\u0010$R\u001a\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\"8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008&\u0010$\u00a8\u0006("
    }
    d2 = {
        "Lb2/l;",
        "Landroidx/lifecycle/ViewModel;",
        "Lcom/adguard/android/management/filtering/a;",
        "filteringManager",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Lcom/adguard/android/management/filtering/a;Lp2/M;)V",
        "Lm6/E;",
        "h",
        "()V",
        "",
        "rule",
        "",
        "enabled",
        "i",
        "(Ljava/lang/String;Z)V",
        "a",
        "Lcom/adguard/android/management/filtering/a;",
        "Lc4/h;",
        "Ly4/b;",
        "Lb2/l$b;",
        "b",
        "Lc4/h;",
        "f",
        "()Lc4/h;",
        "configurationLiveData",
        "c",
        "Ly4/b;",
        "configurationHolder",
        "Lp2/K;",
        "d",
        "Lp2/K;",
        "singleThread",
        "",
        "e",
        "()Ljava/util/List;",
        "allowList",
        "g",
        "disabledAllowList",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lcom/adguard/android/management/filtering/a;

.field public final b:Lc4/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc4/h<",
            "Ly4/b<",
            "Lb2/l$b;",
            ">;>;"
        }
    .end annotation
.end field

.field public final c:Ly4/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly4/b<",
            "Lb2/l$b;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lp2/K;


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/filtering/a;Lp2/M;)V
    .locals 2

    .line 1
    const-string v0, "filteringManager"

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
    iput-object p1, p0, Lb2/l;->a:Lcom/adguard/android/management/filtering/a;

    .line 16
    .line 17
    new-instance p1, Lc4/h;

    .line 18
    .line 19
    invoke-direct {p1}, Lc4/h;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lb2/l;->b:Lc4/h;

    .line 23
    .line 24
    new-instance p1, Ly4/b;

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-direct {p1, v0, v1, v0}, Ly4/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lb2/l;->c:Ly4/b;

    .line 32
    .line 33
    const-string/jumbo p1, "tv-allow-list-view-model"

    .line 34
    .line 35
    .line 36
    invoke-interface {p2, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Lb2/l;->d:Lp2/K;

    .line 41
    .line 42
    return-void
.end method

.method public static final synthetic a(Lb2/l;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0}, Lb2/l;->e()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Lb2/l;)Ly4/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/l;->c:Ly4/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(Lb2/l;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0}, Lb2/l;->g()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(Lb2/l;)Lcom/adguard/android/management/filtering/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/l;->a:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    return-object p0
.end method

.method private final e()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb2/l;->a:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->v1()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x2

    .line 8
    const/4 v2, 0x0

    .line 9
    const-string v3, "\n"

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-static {v0, v3, v4, v1, v2}, LA2/e;->e(Ljava/lang/CharSequence;Ljava/lang/String;ZILjava/lang/Object;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method private final g()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb2/l;->a:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->r0()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x2

    .line 8
    const/4 v2, 0x0

    .line 9
    const-string v3, "\n"

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-static {v0, v3, v4, v1, v2}, LA2/e;->e(Ljava/lang/CharSequence;Ljava/lang/String;ZILjava/lang/Object;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method


# virtual methods
.method public final f()Lc4/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc4/h<",
            "Ly4/b<",
            "Lb2/l$b;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb2/l;->b:Lc4/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()V
    .locals 2

    .line 1
    iget-object v0, p0, Lb2/l;->d:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lb2/l$c;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lb2/l$c;-><init>(Lb2/l;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final i(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    const-string v0, "rule"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lb2/l;->d:Lp2/K;

    .line 7
    .line 8
    new-instance v1, Lb2/l$d;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1, p2}, Lb2/l$d;-><init>(Lb2/l;Ljava/lang/String;Z)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
