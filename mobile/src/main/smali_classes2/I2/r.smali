.class public final LI2/r;
.super Landroidx/lifecycle/ViewModel;
.source "DefaultSearchEngineViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/r$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R#\u0010\u0019\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u001bR\u001a\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u001dR\u001a\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u001f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010 \u00a8\u0006\""
    }
    d2 = {
        "LI2/r;",
        "Landroidx/lifecycle/ViewModel;",
        "LO0/a;",
        "privateBrowserManager",
        "Lm3/N;",
        "threading",
        "<init>",
        "(LO0/a;Lm3/N;)V",
        "Le7/E;",
        "d",
        "()V",
        "Lcom/adguard/android/model/private_browser/SearchEngine;",
        "searchEngine",
        "f",
        "(Lcom/adguard/android/model/private_browser/SearchEngine;)V",
        "e",
        "a",
        "LO0/a;",
        "Lg5/l;",
        "LC5/b;",
        "LI2/r$a;",
        "b",
        "Lg5/l;",
        "c",
        "()Lg5/l;",
        "configurationLiveData",
        "Lm3/L;",
        "Lm3/L;",
        "singleThread",
        "LC5/b;",
        "configurationHolder",
        "Lm7/a;",
        "Lm7/a;",
        "listOfEngine",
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
.field public final a:LO0/a;

.field public final b:Lg5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg5/l<",
            "LC5/b<",
            "LI2/r$a;",
            ">;>;"
        }
    .end annotation
.end field

.field public final c:Lm3/L;

.field public final d:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LI2/r$a;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lm7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm7/a<",
            "Lcom/adguard/android/model/private_browser/SearchEngine;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LO0/a;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "privateBrowserManager"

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
    iput-object p1, p0, LI2/r;->a:LO0/a;

    .line 15
    .line 16
    new-instance p1, Lg5/l;

    .line 17
    .line 18
    invoke-direct {p1}, Lg5/l;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LI2/r;->b:Lg5/l;

    .line 22
    .line 23
    const-string p1, "default-search-engine-view-model"

    .line 24
    .line 25
    invoke-interface {p2, p1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, LI2/r;->c:Lm3/L;

    .line 30
    .line 31
    new-instance p1, LC5/b;

    .line 32
    .line 33
    const/4 p2, 0x0

    .line 34
    const/4 v0, 0x1

    .line 35
    invoke-direct {p1, p2, v0, p2}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, LI2/r;->d:LC5/b;

    .line 39
    .line 40
    invoke-static {}, Lcom/adguard/android/model/private_browser/SearchEngine;->getEntries()Lm7/a;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iput-object p1, p0, LI2/r;->e:Lm7/a;

    .line 45
    .line 46
    return-void
.end method

.method public static final synthetic a(LI2/r;)LO0/a;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/r;->a:LO0/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(LI2/r;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LI2/r;->e()V

    .line 2
    .line 3
    .line 4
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
            "LI2/r$a;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/r;->b:Lg5/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()V
    .locals 2

    .line 1
    iget-object v0, p0, LI2/r;->c:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LI2/r$b;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LI2/r$b;-><init>(LI2/r;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final e()V
    .locals 4

    .line 1
    iget-object v0, p0, LI2/r;->e:Lm7/a;

    .line 2
    .line 3
    iget-object v1, p0, LI2/r;->d:LC5/b;

    .line 4
    .line 5
    new-instance v2, LI2/r$a;

    .line 6
    .line 7
    iget-object v3, p0, LI2/r;->a:LO0/a;

    .line 8
    .line 9
    invoke-interface {v3}, LO0/a;->x1()Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-direct {v2, v0, v3}, LI2/r$a;-><init>(Ljava/util/List;Lcom/adguard/android/model/private_browser/SearchEngine;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, LC5/b;->e(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LI2/r;->b:Lg5/l;

    .line 20
    .line 21
    iget-object v1, p0, LI2/r;->d:LC5/b;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final f(Lcom/adguard/android/model/private_browser/SearchEngine;)V
    .locals 2

    .line 1
    const-string v0, "searchEngine"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI2/r;->c:Lm3/L;

    .line 7
    .line 8
    new-instance v1, LI2/r$c;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, LI2/r$c;-><init>(LI2/r;Lcom/adguard/android/model/private_browser/SearchEngine;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
