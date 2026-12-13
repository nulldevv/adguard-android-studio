.class public final LO6/b;
.super Ljava/lang/Object;
.source "AndroidSchedulers.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO6/b$a;
    }
.end annotation


# static fields
.field public static final a:LP6/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LO6/a;

    .line 2
    .line 3
    invoke-direct {v0}, LO6/a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LN6/a;->d(Ljava/util/concurrent/Callable;)LP6/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, LO6/b;->a:LP6/g;

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic a()LP6/g;
    .locals 1

    .line 1
    invoke-static {}, LO6/b;->d()LP6/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic b(Landroid/os/Looper;Z)LP6/g;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LO6/b;->c(Landroid/os/Looper;Z)LP6/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static c(Landroid/os/Looper;Z)LP6/g;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .line 1
    new-instance v0, LO6/c;

    .line 2
    .line 3
    new-instance v1, Landroid/os/Handler;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1, p1}, LO6/c;-><init>(Landroid/os/Handler;Z)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static synthetic d()LP6/g;
    .locals 1

    .line 1
    sget-object v0, LO6/b$a;->a:LP6/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public static e()LP6/g;
    .locals 1

    .line 1
    sget-object v0, LO6/b;->a:LP6/g;

    .line 2
    .line 3
    invoke-static {v0}, LN6/a;->e(LP6/g;)LP6/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
