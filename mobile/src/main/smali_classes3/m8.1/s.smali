.class public final Lm8/s;
.super Ljava/lang/Object;
.source "StdlibClassFinder.kt"


# static fields
.field public static final a:LJ7/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ7/G<",
            "Lm8/r;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LJ7/G;

    .line 2
    .line 3
    const-string v1, "StdlibClassFinder"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LJ7/G;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lm8/s;->a:LJ7/G;

    .line 9
    .line 10
    return-void
.end method

.method public static final a(LJ7/H;)Lm8/r;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lm8/s;->a:LJ7/G;

    .line 7
    .line 8
    invoke-interface {p0, v0}, LJ7/H;->A(LJ7/G;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lm8/r;

    .line 13
    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    sget-object p0, Lm8/b;->a:Lm8/b;

    .line 17
    .line 18
    :cond_0
    return-object p0
.end method
