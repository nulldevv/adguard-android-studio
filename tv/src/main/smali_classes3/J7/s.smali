.class public final LJ7/s;
.super Ljava/lang/Object;
.source "utils.kt"


# instance fields
.field public final a:LI7/G;

.field public final b:LJ7/s;


# direct methods
.method public constructor <init>(LI7/G;LJ7/s;)V
    .locals 1

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LJ7/s;->a:LI7/G;

    .line 10
    .line 11
    iput-object p2, p0, LJ7/s;->b:LJ7/s;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()LJ7/s;
    .locals 1

    .line 1
    iget-object v0, p0, LJ7/s;->b:LJ7/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LI7/G;
    .locals 1

    .line 1
    iget-object v0, p0, LJ7/s;->a:LI7/G;

    .line 2
    .line 3
    return-object v0
.end method
