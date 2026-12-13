.class public final LI7/i$c;
.super Lkotlin/jvm/internal/r;
.source "JvmBuiltInsCustomizer.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI7/i;-><init>(LJ7/H;Lz8/n;Lt7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LA8/O;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LI7/i;

.field public final synthetic i:Lz8/n;


# direct methods
.method public constructor <init>(LI7/i;Lz8/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI7/i$c;->e:LI7/i;

    .line 2
    .line 3
    iput-object p2, p0, LI7/i$c;->i:Lz8/n;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()LA8/O;
    .locals 5

    .line 1
    iget-object v0, p0, LI7/i$c;->e:LI7/i;

    .line 2
    .line 3
    invoke-static {v0}, LI7/i;->h(LI7/i;)LI7/f$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LI7/f$b;->a()LJ7/H;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, LI7/e;->d:LI7/e$b;

    .line 12
    .line 13
    invoke-virtual {v1}, LI7/e$b;->a()Li8/b;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v2, LJ7/K;

    .line 18
    .line 19
    iget-object v3, p0, LI7/i$c;->i:Lz8/n;

    .line 20
    .line 21
    iget-object v4, p0, LI7/i$c;->e:LI7/i;

    .line 22
    .line 23
    invoke-static {v4}, LI7/i;->h(LI7/i;)LI7/f$b;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v4}, LI7/f$b;->a()LJ7/H;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-direct {v2, v3, v4}, LJ7/K;-><init>(Lz8/n;LJ7/H;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0, v1, v2}, LJ7/x;->c(LJ7/H;Li8/b;LJ7/K;)LJ7/e;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0}, LJ7/e;->r()LA8/O;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI7/i$c;->a()LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
