.class public final Lc7/a;
.super Ljava/lang/Object;
.source "Schedulers.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc7/a$b;,
        Lc7/a$h;,
        Lc7/a$f;,
        Lc7/a$c;,
        Lc7/a$e;,
        Lc7/a$d;,
        Lc7/a$a;,
        Lc7/a$g;
    }
.end annotation


# static fields
.field public static final a:LP6/g;

.field public static final b:LP6/g;

.field public static final c:LP6/g;

.field public static final d:LP6/g;

.field public static final e:LP6/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lc7/a$h;

    .line 2
    .line 3
    invoke-direct {v0}, Lc7/a$h;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lb7/a;->h(LS6/g;)LP6/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lc7/a;->a:LP6/g;

    .line 11
    .line 12
    new-instance v0, Lc7/a$b;

    .line 13
    .line 14
    invoke-direct {v0}, Lc7/a$b;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Lb7/a;->e(LS6/g;)LP6/g;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lc7/a;->b:LP6/g;

    .line 22
    .line 23
    new-instance v0, Lc7/a$c;

    .line 24
    .line 25
    invoke-direct {v0}, Lc7/a$c;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-static {v0}, Lb7/a;->f(LS6/g;)LP6/g;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sput-object v0, Lc7/a;->c:LP6/g;

    .line 33
    .line 34
    invoke-static {}, LY6/m;->e()LY6/m;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, Lc7/a;->d:LP6/g;

    .line 39
    .line 40
    new-instance v0, Lc7/a$f;

    .line 41
    .line 42
    invoke-direct {v0}, Lc7/a$f;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-static {v0}, Lb7/a;->g(LS6/g;)LP6/g;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sput-object v0, Lc7/a;->e:LP6/g;

    .line 50
    .line 51
    return-void
.end method

.method public static a(Ljava/util/concurrent/Executor;)LP6/g;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0, v0}, Lc7/a;->b(Ljava/util/concurrent/Executor;ZZ)LP6/g;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static b(Ljava/util/concurrent/Executor;ZZ)LP6/g;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lb7/a;->d(Ljava/util/concurrent/Executor;ZZ)LP6/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static c()LP6/g;
    .locals 1

    .line 1
    sget-object v0, Lc7/a;->a:LP6/g;

    .line 2
    .line 3
    invoke-static {v0}, Lb7/a;->m(LP6/g;)LP6/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
