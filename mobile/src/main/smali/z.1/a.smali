.class public final Lz/a;
.super Ljava/lang/Object;
.source "AdGuardEventsDataSource.kt"

# interfaces
.implements LJ3/s;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u000e8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0010\u001a\u0004\u0008\u0015\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u000e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000f\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u000e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u000e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\u0012R\u0014\u0010\u001d\u001a\u00020\u001a8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001f\u0010 R\u0014\u0010$\u001a\u00020\"8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010#\u00a8\u0006%"
    }
    d2 = {
        "Lz/a;",
        "LJ3/s;",
        "La1/a;",
        "settingsManager",
        "LF5/f;",
        "localization",
        "LD1/a;",
        "configurations",
        "<init>",
        "(La1/a;LF5/f;LD1/a;)V",
        "a",
        "La1/a;",
        "b",
        "LF5/f;",
        "",
        "c",
        "Ljava/lang/String;",
        "g",
        "()Ljava/lang/String;",
        "appType",
        "d",
        "getVersion",
        "version",
        "syntheticId",
        "appLocale",
        "systemLocale",
        "LJ3/n;",
        "e",
        "()LJ3/n;",
        "theme",
        "",
        "f",
        "()Z",
        "sendInteractionsAvailable",
        "LJ3/o;",
        "()LJ3/o;",
        "userAgent",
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
.field public final a:La1/a;

.field public final b:LF5/f;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;


# direct methods
.method public constructor <init>(La1/a;LF5/f;LD1/a;)V
    .locals 1

    .line 1
    const-string v0, "settingsManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "localization"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "configurations"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lz/a;->a:La1/a;

    .line 20
    .line 21
    iput-object p2, p0, Lz/a;->b:LF5/f;

    .line 22
    .line 23
    const-string p1, "ANDROID"

    .line 24
    .line 25
    iput-object p1, p0, Lz/a;->c:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {p3}, LD1/a;->c()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lz/a;->d:Ljava/lang/String;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lz/a;->b:LF5/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LF5/f;->a()LF5/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LF5/e;->c()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lz/a;->b:LF5/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LF5/f;->b()LF5/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LF5/e;->c()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lz/a;->a:La1/a;

    .line 2
    .line 3
    invoke-interface {v0}, La1/a;->a2()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public d()LJ3/o;
    .locals 6

    .line 1
    new-instance v0, LJ3/o;

    .line 2
    .line 3
    new-instance v1, LJ3/p;

    .line 4
    .line 5
    sget-object v2, Lx5/j;->a:Lx5/j;

    .line 6
    .line 7
    invoke-virtual {v2}, Lx5/j;->a()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    sget-object v3, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 12
    .line 13
    const-string v4, "MODEL"

    .line 14
    .line 15
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v1, v2, v3}, LJ3/p;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v2, LJ3/q;

    .line 22
    .line 23
    sget-object v3, Lx5/o;->a:Lx5/o;

    .line 24
    .line 25
    invoke-virtual {v3}, Lx5/o;->b()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v3}, Lx5/o;->a()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {v3}, Lx5/o;->c()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-direct {v2, v4, v5, v3}, LJ3/q;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-direct {v0, v1, v2}, LJ3/o;-><init>(LJ3/p;LJ3/q;)V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method

.method public e()LJ3/n;
    .locals 2

    .line 1
    iget-object v0, p0, Lz/a;->a:La1/a;

    .line 2
    .line 3
    invoke-interface {v0}, La1/a;->e()Lcom/adguard/android/storage/Theme;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lz/a$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    aget v0, v1, v0

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    if-eq v0, v1, :cond_4

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq v0, v1, :cond_3

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq v0, v1, :cond_1

    .line 23
    .line 24
    const/4 v1, 0x4

    .line 25
    if-ne v0, v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v0, Le7/l;

    .line 29
    .line 30
    invoke-direct {v0}, Le7/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw v0

    .line 34
    :cond_1
    :goto_0
    sget-object v0, Lg5/t;->a:Lg5/t;

    .line 35
    .line 36
    invoke-virtual {v0}, Lg5/t;->a()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    sget-object v0, LJ3/n;->System_Dark:LJ3/n;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    sget-object v0, LJ3/n;->System_Light:LJ3/n;

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    sget-object v0, LJ3/n;->Dark:LJ3/n;

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_4
    sget-object v0, LJ3/n;->Light:LJ3/n;

    .line 52
    .line 53
    :goto_1
    return-object v0
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lz/a;->a:La1/a;

    .line 2
    .line 3
    invoke-interface {v0}, La1/a;->N()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public g()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lz/a;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVersion()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lz/a;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
