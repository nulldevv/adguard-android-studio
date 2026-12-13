.class public final LI2/S;
.super LM5/a;
.source "PrivateBrowserSettingsViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/S$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001:\u0001\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\r\u0010\r\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u001d\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u00148\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001d\u00a8\u0006 "
    }
    d2 = {
        "LI2/S;",
        "LM5/a;",
        "LO0/a;",
        "privateBrowserManager",
        "LJ3/t;",
        "eventsManager",
        "Lm3/N;",
        "threading",
        "<init>",
        "(LO0/a;LJ3/t;Lm3/N;)V",
        "Le7/E;",
        "g",
        "()V",
        "f",
        "",
        "enabled",
        "h",
        "(Z)V",
        "b",
        "LO0/a;",
        "Lg5/l;",
        "LI2/S$a;",
        "c",
        "Lg5/l;",
        "e",
        "()Lg5/l;",
        "configurationLiveData",
        "Lm3/L;",
        "d",
        "Lm3/L;",
        "singleThread",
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
.field public final b:LO0/a;

.field public final c:Lg5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg5/l<",
            "LI2/S$a;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lm3/L;


# direct methods
.method public constructor <init>(LO0/a;LJ3/t;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "privateBrowserManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "eventsManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "threading"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p2}, LM5/a;-><init>(LJ3/t;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LI2/S;->b:LO0/a;

    .line 20
    .line 21
    new-instance p1, Lg5/l;

    .line 22
    .line 23
    invoke-direct {p1}, Lg5/l;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, LI2/S;->c:Lg5/l;

    .line 27
    .line 28
    const-string p1, "private-browser-settings-view-model"

    .line 29
    .line 30
    invoke-interface {p3, p1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, LI2/S;->d:Lm3/L;

    .line 35
    .line 36
    return-void
.end method

.method public static final synthetic c(LI2/S;)LO0/a;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/S;->b:LO0/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(LI2/S;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LI2/S;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final g()V
    .locals 4

    .line 1
    iget-object v0, p0, LI2/S;->c:Lg5/l;

    .line 2
    .line 3
    new-instance v1, LI2/S$a;

    .line 4
    .line 5
    iget-object v2, p0, LI2/S;->b:LO0/a;

    .line 6
    .line 7
    invoke-interface {v2}, LO0/a;->f3()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    iget-object v3, p0, LI2/S;->b:LO0/a;

    .line 12
    .line 13
    invoke-interface {v3}, LO0/a;->x1()Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-direct {v1, v2, v3}, LI2/S$a;-><init>(ZLcom/adguard/android/model/private_browser/SearchEngine;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final e()Lg5/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg5/l<",
            "LI2/S$a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/S;->c:Lg5/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()V
    .locals 2

    .line 1
    iget-object v0, p0, LI2/S;->d:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LI2/S$b;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LI2/S$b;-><init>(LI2/S;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final h(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, LI2/S;->d:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LI2/S$c;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LI2/S$c;-><init>(LI2/S;Z)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
