.class public abstract LK2/d;
.super Ljava/lang/Object;
.source "SearchAndSuggestionsAssistant.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK2/d$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010 \n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008&\u0018\u0000 \u001b2\u00020\u0001:\u0001$B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\r2\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\rH\u0004\u00a2\u0006\u0004\u0008\u0015\u0010\u0011J\u0019\u0010\u0016\u001a\u00020\r2\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0002H$\u00a2\u0006\u0004\u0008\u0016\u0010\u000fJ\'\u0010\u0019\u001a\u00020\r2\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u000c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0017H$\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00172\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0004\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\r2\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\'\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00172\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R\u001a\u0010-\u001a\u00020(8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008)\u0010*\u001a\u0004\u0008+\u0010,R\u001a\u00102\u001a\u00020\u00018\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008.\u0010/\u001a\u0004\u00080\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u0018\u00107\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010/R\u0018\u0010:\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u00109\u00a8\u0006;"
    }
    d2 = {
        "LK2/d;",
        "",
        "",
        "name",
        "LO0/a;",
        "privateBrowserManager",
        "Lv2/A;",
        "suggestionProvider",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Ljava/lang/String;LO0/a;Lv2/A;Lm3/N;)V",
        "input",
        "Le7/E;",
        "q",
        "(Ljava/lang/String;)V",
        "o",
        "()V",
        "p",
        "searchQuery",
        "j",
        "f",
        "l",
        "",
        "suggestions",
        "n",
        "(Ljava/lang/String;Ljava/util/List;)V",
        "h",
        "(Ljava/lang/String;)Ljava/util/List;",
        "token",
        "m",
        "(Ljava/lang/String;Ljava/lang/Object;)V",
        "Lcom/adguard/android/model/private_browser/SearchEngine;",
        "searchEngine",
        "i",
        "(Ljava/lang/String;Lcom/adguard/android/model/private_browser/SearchEngine;)Ljava/util/List;",
        "a",
        "LO0/a;",
        "b",
        "Lv2/A;",
        "Lm3/L;",
        "c",
        "Lm3/L;",
        "g",
        "()Lm3/L;",
        "singleThread",
        "d",
        "Ljava/lang/Object;",
        "k",
        "()Ljava/lang/Object;",
        "sync",
        "Lm3/P;",
        "e",
        "Lm3/P;",
        "background",
        "suggestionToken",
        "Lm3/H;",
        "Lm3/H;",
        "suggestionTask",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final h:LK2/d$a;


# instance fields
.field public final a:LO0/a;

.field public final b:Lv2/A;

.field public final c:Lm3/L;

.field public final d:Ljava/lang/Object;

.field public final e:Lm3/P;

.field public f:Ljava/lang/Object;

.field public g:Lm3/H;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LK2/d$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LK2/d$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LK2/d;->h:LK2/d$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;LO0/a;Lv2/A;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "privateBrowserManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "suggestionProvider"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "threading"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p2, p0, LK2/d;->a:LO0/a;

    .line 25
    .line 26
    iput-object p3, p0, LK2/d;->b:Lv2/A;

    .line 27
    .line 28
    invoke-interface {p4, p1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, LK2/d;->c:Lm3/L;

    .line 33
    .line 34
    new-instance p1, Ljava/lang/Object;

    .line 35
    .line 36
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, LK2/d;->d:Ljava/lang/Object;

    .line 40
    .line 41
    invoke-interface {p4}, Lm3/N;->getBackground()Lm3/P;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, LK2/d;->e:Lm3/P;

    .line 46
    .line 47
    return-void
.end method

.method public static final synthetic a(LK2/d;)Lm3/P;
    .locals 0

    .line 1
    iget-object p0, p0, LK2/d;->e:Lm3/P;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(LK2/d;)LO0/a;
    .locals 0

    .line 1
    iget-object p0, p0, LK2/d;->a:LO0/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(LK2/d;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LK2/d;->m(Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic d(LK2/d;Lm3/H;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/d;->g:Lm3/H;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic e(LK2/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/d;->f:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final f()V
    .locals 1

    .line 1
    iget-object v0, p0, LK2/d;->g:Lm3/H;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lm3/H;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LK2/d;->g:Lm3/H;

    .line 10
    .line 11
    iput-object v0, p0, LK2/d;->f:Ljava/lang/Object;

    .line 12
    .line 13
    return-void
.end method

.method public final g()Lm3/L;
    .locals 1

    .line 1
    iget-object v0, p0, LK2/d;->c:Lm3/L;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h(Ljava/lang/String;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK2/d;->a:LO0/a;

    .line 2
    .line 3
    invoke-interface {v0}, LO0/a;->f3()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    if-eqz p1, :cond_4

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-object v0, p0, LK2/d;->a:LO0/a;

    .line 24
    .line 25
    invoke-interface {v0}, LO0/a;->C9()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_3

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    move-object v3, v2

    .line 49
    check-cast v3, Ljava/lang/String;

    .line 50
    .line 51
    const/4 v4, 0x1

    .line 52
    invoke-static {v3, p1, v4}, LN8/o;->I(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_2

    .line 57
    .line 58
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    const/16 v3, 0xa

    .line 66
    .line 67
    if-ne v2, v3, :cond_2

    .line 68
    .line 69
    :cond_3
    new-instance v0, LK2/d$b;

    .line 70
    .line 71
    invoke-direct {v0, p1}, LK2/d$b;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-static {v1, v0}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    const/4 v0, 0x3

    .line 79
    invoke-static {p1, v0}, Lf7/q;->U0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    return-object p1

    .line 84
    :cond_4
    :goto_0
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    return-object p1
.end method

.method public final i(Ljava/lang/String;Lcom/adguard/android/model/private_browser/SearchEngine;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/adguard/android/model/private_browser/SearchEngine;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, LK2/d;->b:Lv2/A;

    .line 11
    .line 12
    invoke-interface {v0, p2, p1}, Lv2/A;->a(Lcom/adguard/android/model/private_browser/SearchEngine;Ljava/lang/String;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_1
    :goto_0
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final j(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LK2/d;->c:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LK2/d$c;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LK2/d$c;-><init>(LK2/d;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final k()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LK2/d;->d:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract l(Ljava/lang/String;)V
.end method

.method public final m(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, LK2/d;->a:LO0/a;

    .line 2
    .line 3
    invoke-interface {v0}, LO0/a;->f3()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LK2/d;->a:LO0/a;

    .line 10
    .line 11
    invoke-interface {v0}, LO0/a;->x1()Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0, p1, v0}, LK2/d;->i(Ljava/lang/String;Lcom/adguard/android/model/private_browser/SearchEngine;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    iget-object v1, p0, LK2/d;->d:Ljava/lang/Object;

    .line 25
    .line 26
    monitor-enter v1

    .line 27
    :try_start_0
    iget-object v2, p0, LK2/d;->f:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    if-eq v2, p2, :cond_1

    .line 30
    .line 31
    monitor-exit v1

    .line 32
    return-void

    .line 33
    :cond_1
    const/4 p2, 0x0

    .line 34
    :try_start_1
    iput-object p2, p0, LK2/d;->f:Ljava/lang/Object;

    .line 35
    .line 36
    iput-object p2, p0, LK2/d;->g:Lm3/H;

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    if-eqz p2, :cond_2

    .line 43
    .line 44
    monitor-exit v1

    .line 45
    return-void

    .line 46
    :cond_2
    :try_start_2
    invoke-virtual {p0, p1, v0}, LK2/d;->n(Ljava/lang/String;Ljava/util/List;)V

    .line 47
    .line 48
    .line 49
    sget-object p1, Le7/E;->a:Le7/E;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 50
    .line 51
    monitor-exit v1

    .line 52
    return-void

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    monitor-exit v1

    .line 55
    throw p1
.end method

.method public abstract n(Ljava/lang/String;Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public final o()V
    .locals 2

    .line 1
    iget-object v0, p0, LK2/d;->c:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LK2/d$d;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LK2/d$d;-><init>(LK2/d;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final p()V
    .locals 2

    .line 1
    iget-object v0, p0, LK2/d;->c:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LK2/d$e;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LK2/d$e;-><init>(LK2/d;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final q(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LK2/d;->c:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LK2/d$f;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LK2/d$f;-><init>(LK2/d;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
