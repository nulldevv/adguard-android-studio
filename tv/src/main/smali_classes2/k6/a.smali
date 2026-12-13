.class public final Lk6/a;
.super Ljava/lang/Object;
.source "Schedulers.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk6/a$b;,
        Lk6/a$h;,
        Lk6/a$f;,
        Lk6/a$c;,
        Lk6/a$e;,
        Lk6/a$d;,
        Lk6/a$a;,
        Lk6/a$g;
    }
.end annotation


# static fields
.field public static final a:LX5/g;

.field public static final b:LX5/g;

.field public static final c:LX5/g;

.field public static final d:LX5/g;

.field public static final e:LX5/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lk6/a$h;

    .line 2
    .line 3
    invoke-direct {v0}, Lk6/a$h;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lj6/a;->h(La6/g;)LX5/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lk6/a;->a:LX5/g;

    .line 11
    .line 12
    new-instance v0, Lk6/a$b;

    .line 13
    .line 14
    invoke-direct {v0}, Lk6/a$b;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Lj6/a;->e(La6/g;)LX5/g;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lk6/a;->b:LX5/g;

    .line 22
    .line 23
    new-instance v0, Lk6/a$c;

    .line 24
    .line 25
    invoke-direct {v0}, Lk6/a$c;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-static {v0}, Lj6/a;->f(La6/g;)LX5/g;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sput-object v0, Lk6/a;->c:LX5/g;

    .line 33
    .line 34
    invoke-static {}, Lg6/m;->e()Lg6/m;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, Lk6/a;->d:LX5/g;

    .line 39
    .line 40
    new-instance v0, Lk6/a$f;

    .line 41
    .line 42
    invoke-direct {v0}, Lk6/a$f;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-static {v0}, Lj6/a;->g(La6/g;)LX5/g;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sput-object v0, Lk6/a;->e:LX5/g;

    .line 50
    .line 51
    return-void
.end method

.method public static a(Ljava/util/concurrent/Executor;)LX5/g;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0, v0}, Lk6/a;->b(Ljava/util/concurrent/Executor;ZZ)LX5/g;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static b(Ljava/util/concurrent/Executor;ZZ)LX5/g;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lj6/a;->d(Ljava/util/concurrent/Executor;ZZ)LX5/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static c()LX5/g;
    .locals 1

    .line 1
    sget-object v0, Lk6/a;->a:LX5/g;

    .line 2
    .line 3
    invoke-static {v0}, Lj6/a;->m(LX5/g;)LX5/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
