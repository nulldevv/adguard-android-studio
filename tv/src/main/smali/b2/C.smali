.class public final Lb2/C;
.super Landroidx/lifecycle/ViewModel;
.source "TvRemoveUserRuleViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb2/C$a;,
        Lb2/C$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0015\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR#\u0010\"\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010$R\u001a\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010&\u00a8\u0006("
    }
    d2 = {
        "Lb2/C;",
        "Landroidx/lifecycle/ViewModel;",
        "Lcom/adguard/android/management/filtering/a;",
        "filteringManager",
        "Lw/b;",
        "dnsFilteringManager",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Lcom/adguard/android/management/filtering/a;Lw/b;Lp2/M;)V",
        "Lc2/a;",
        "userRulesType",
        "Lm6/E;",
        "e",
        "(Lc2/a;)V",
        "",
        "rule",
        "i",
        "(Ljava/lang/String;Lc2/a;)V",
        "f",
        "h",
        "()V",
        "g",
        "a",
        "Lcom/adguard/android/management/filtering/a;",
        "b",
        "Lw/b;",
        "Lc4/h;",
        "Ly4/b;",
        "Lb2/C$a;",
        "c",
        "Lc4/h;",
        "d",
        "()Lc4/h;",
        "configurationLiveData",
        "Lp2/K;",
        "Lp2/K;",
        "singleThread",
        "Ly4/b;",
        "configurationHolder",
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

.field public final b:Lw/b;

.field public final c:Lc4/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc4/h<",
            "Ly4/b<",
            "Lb2/C$a;",
            ">;>;"
        }
    .end annotation
.end field

.field public final d:Lp2/K;

.field public final e:Ly4/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly4/b<",
            "Lb2/C$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/filtering/a;Lw/b;Lp2/M;)V
    .locals 1

    .line 1
    const-string v0, "filteringManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dnsFilteringManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string/jumbo v0, "threading"

    .line 12
    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0}, Landroidx/lifecycle/ViewModel;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lb2/C;->a:Lcom/adguard/android/management/filtering/a;

    .line 21
    .line 22
    iput-object p2, p0, Lb2/C;->b:Lw/b;

    .line 23
    .line 24
    new-instance p1, Lc4/h;

    .line 25
    .line 26
    invoke-direct {p1}, Lc4/h;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lb2/C;->c:Lc4/h;

    .line 30
    .line 31
    const-string/jumbo p1, "tv-remove-user-rule-view-model"

    .line 32
    .line 33
    .line 34
    invoke-interface {p3, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lb2/C;->d:Lp2/K;

    .line 39
    .line 40
    new-instance p1, Ly4/b;

    .line 41
    .line 42
    const/4 p2, 0x0

    .line 43
    const/4 p3, 0x1

    .line 44
    invoke-direct {p1, p2, p3, p2}, Ly4/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Lb2/C;->e:Ly4/b;

    .line 48
    .line 49
    return-void
.end method

.method public static final synthetic a(Lb2/C;)Lw/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/C;->b:Lw/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(Lb2/C;)Lcom/adguard/android/management/filtering/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/C;->a:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(Lb2/C;Lc2/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lb2/C;->f(Lc2/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final d()Lc4/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc4/h<",
            "Ly4/b<",
            "Lb2/C$a;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb2/C;->c:Lc4/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e(Lc2/a;)V
    .locals 2

    .line 1
    const-string/jumbo v0, "userRulesType"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lb2/C;->d:Lp2/K;

    .line 8
    .line 9
    new-instance v1, Lb2/C$c;

    .line 10
    .line 11
    invoke-direct {v1, p0, p1}, Lb2/C$c;-><init>(Lb2/C;Lc2/a;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final f(Lc2/a;)V
    .locals 1

    .line 1
    sget-object v0, Lb2/C$b;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lb2/C;->g()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {p0}, Lb2/C;->h()V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method

.method public final g()V
    .locals 2

    .line 1
    new-instance v0, Lb2/C$a;

    .line 2
    .line 3
    iget-object v1, p0, Lb2/C;->b:Lw/b;

    .line 4
    .line 5
    invoke-interface {v1}, Lw/b;->a()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Lb2/C$a;-><init>(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lb2/C;->e:Ly4/b;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ly4/b;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lb2/C;->c:Lc4/h;

    .line 18
    .line 19
    iget-object v1, p0, Lb2/C;->e:Ly4/b;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final h()V
    .locals 2

    .line 1
    new-instance v0, Lb2/C$a;

    .line 2
    .line 3
    iget-object v1, p0, Lb2/C;->a:Lcom/adguard/android/management/filtering/a;

    .line 4
    .line 5
    invoke-interface {v1}, Lcom/adguard/android/management/filtering/a;->a()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Lb2/C$a;-><init>(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lb2/C;->e:Ly4/b;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ly4/b;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lb2/C;->c:Lc4/h;

    .line 18
    .line 19
    iget-object v1, p0, Lb2/C;->e:Ly4/b;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final i(Ljava/lang/String;Lc2/a;)V
    .locals 2

    .line 1
    const-string v0, "rule"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "userRulesType"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lb2/C;->d:Lp2/K;

    .line 13
    .line 14
    new-instance v1, Lb2/C$d;

    .line 15
    .line 16
    invoke-direct {v1, p2, p0, p1}, Lb2/C$d;-><init>(Lc2/a;Lb2/C;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
