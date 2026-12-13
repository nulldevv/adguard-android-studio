.class public final LI2/o;
.super LQ2/b;
.source "BrowsingSecurityViewModel.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR$\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u00158F\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "LI2/o;",
        "LQ2/b;",
        "LK0/a;",
        "plusManager",
        "Lcom/adguard/android/management/filtering/a;",
        "filteringManager",
        "LJ3/t;",
        "eventsManager",
        "Lm3/N;",
        "threading",
        "<init>",
        "(LK0/a;Lcom/adguard/android/management/filtering/a;LJ3/t;Lm3/N;)V",
        "d",
        "Lcom/adguard/android/management/filtering/a;",
        "",
        "value",
        "e",
        "()Z",
        "g",
        "(Z)V",
        "browsingSecurityEnabled",
        "LX4/a;",
        "f",
        "()LX4/a;",
        "colorStrategy",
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
.field public final d:Lcom/adguard/android/management/filtering/a;


# direct methods
.method public constructor <init>(LK0/a;Lcom/adguard/android/management/filtering/a;LJ3/t;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "plusManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "filteringManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "eventsManager"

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
    invoke-direct {p0, p1, p3, p4}, LQ2/b;-><init>(LK0/a;LJ3/t;Lm3/N;)V

    .line 22
    .line 23
    .line 24
    iput-object p2, p0, LI2/o;->d:Lcom/adguard/android/management/filtering/a;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final e()Z
    .locals 1

    .line 1
    iget-object v0, p0, LI2/o;->d:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->j3()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final f()LX4/a;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/o;->d:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->j3()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, LX4/b;->j(Z)LX4/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final g(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LI2/o;->d:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/adguard/android/management/filtering/a;->i5(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
