.class public final LI7/i$e;
.super Lkotlin/jvm/internal/r;
.source "JvmBuiltInsCustomizer.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI7/i;->l(Lz8/n;)LA8/G;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LA8/G;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LI7/i;


# direct methods
.method public constructor <init>(LI7/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI7/i$e;->e:LI7/i;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()LA8/G;
    .locals 2

    .line 1
    iget-object v0, p0, LI7/i$e;->e:LI7/i;

    .line 2
    .line 3
    invoke-static {v0}, LI7/i;->g(LI7/i;)LJ7/H;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LJ7/H;->o()LG7/h;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, LG7/h;->i()LA8/O;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "getAnyType(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI7/i$e;->a()LA8/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
