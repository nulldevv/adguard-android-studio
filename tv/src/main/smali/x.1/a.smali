.class public final Lx/a;
.super Ljava/lang/Object;
.source "AdGuardEventsDataSource.kt"

# interfaces
.implements LM2/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u000e8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0010\u001a\u0004\u0008\u0015\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u000e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0017\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u000e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u000e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\u0012R\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008 \u0010!R\u0014\u0010&\u001a\u00020#8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008$\u0010%\u00a8\u0006\'"
    }
    d2 = {
        "Lx/a;",
        "LM2/r;",
        "LU0/a;",
        "settingsManager",
        "LB4/f;",
        "localization",
        "Ls1/a;",
        "configurations",
        "<init>",
        "(LU0/a;LB4/f;Ls1/a;)V",
        "a",
        "LU0/a;",
        "b",
        "LB4/f;",
        "",
        "c",
        "Ljava/lang/String;",
        "i",
        "()Ljava/lang/String;",
        "appType",
        "d",
        "getVersion",
        "version",
        "f",
        "syntheticId",
        "appLocale",
        "systemLocale",
        "LM2/m;",
        "e",
        "()LM2/m;",
        "theme",
        "",
        "h",
        "()Z",
        "sendInteractionsAvailable",
        "LM2/n;",
        "g",
        "()LM2/n;",
        "userAgent",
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
.field public final a:LU0/a;

.field public final b:LB4/f;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;


# direct methods
.method public constructor <init>(LU0/a;LB4/f;Ls1/a;)V
    .locals 1

    .line 1
    const-string v0, "settingsManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "localization"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "configurations"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lx/a;->a:LU0/a;

    .line 20
    .line 21
    iput-object p2, p0, Lx/a;->b:LB4/f;

    .line 22
    .line 23
    const-string p1, "ANDROID"

    .line 24
    .line 25
    iput-object p1, p0, Lx/a;->c:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {p3}, Ls1/a;->c()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lx/a;->d:Ljava/lang/String;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx/a;->b:LB4/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LB4/f;->a()LB4/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LB4/e;->c()Ljava/lang/String;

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
    iget-object v0, p0, Lx/a;->b:LB4/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LB4/f;->b()LB4/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LB4/e;->c()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public e()LM2/m;
    .locals 2

    .line 1
    iget-object v0, p0, Lx/a;->a:LU0/a;

    .line 2
    .line 3
    invoke-interface {v0}, LU0/a;->e()Lcom/adguard/android/storage/Theme;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lx/a$a;->a:[I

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
    new-instance v0, Lm6/l;

    .line 29
    .line 30
    invoke-direct {v0}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw v0

    .line 34
    :cond_1
    :goto_0
    sget-object v0, Lc4/j;->a:Lc4/j;

    .line 35
    .line 36
    invoke-virtual {v0}, Lc4/j;->a()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    sget-object v0, LM2/m;->System_Dark:LM2/m;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    sget-object v0, LM2/m;->System_Light:LM2/m;

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    sget-object v0, LM2/m;->Dark:LM2/m;

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_4
    sget-object v0, LM2/m;->Light:LM2/m;

    .line 52
    .line 53
    :goto_1
    return-object v0
.end method

.method public f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx/a;->a:LU0/a;

    .line 2
    .line 3
    invoke-interface {v0}, LU0/a;->Q()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public g()LM2/n;
    .locals 6

    .line 1
    new-instance v0, LM2/n;

    .line 2
    .line 3
    new-instance v1, LM2/o;

    .line 4
    .line 5
    sget-object v2, Lt4/j;->a:Lt4/j;

    .line 6
    .line 7
    invoke-virtual {v2}, Lt4/j;->a()Ljava/lang/String;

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
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v1, v2, v3}, LM2/o;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v2, LM2/p;

    .line 22
    .line 23
    sget-object v3, Lt4/o;->a:Lt4/o;

    .line 24
    .line 25
    invoke-virtual {v3}, Lt4/o;->b()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v3}, Lt4/o;->a()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {v3}, Lt4/o;->c()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-direct {v2, v4, v5, v3}, LM2/p;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-direct {v0, v1, v2}, LM2/n;-><init>(LM2/o;LM2/p;)V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method

.method public getVersion()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx/a;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lx/a;->a:LU0/a;

    .line 2
    .line 3
    invoke-interface {v0}, LU0/a;->m()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx/a;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
