.class public final LX7/d$a;
.super Lkotlin/jvm/internal/r;
.source "JavaTypeResolver.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX7/d;->d(LZ7/j;Ljava/util/List;LA8/h0;LX7/a;)Ljava/util/List;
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
.field public final synthetic e:LX7/d;

.field public final synthetic i:LJ7/g0;

.field public final synthetic j:LX7/a;

.field public final synthetic k:LA8/h0;

.field public final synthetic l:LZ7/j;


# direct methods
.method public constructor <init>(LX7/d;LJ7/g0;LX7/a;LA8/h0;LZ7/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX7/d$a;->e:LX7/d;

    .line 2
    .line 3
    iput-object p2, p0, LX7/d$a;->i:LJ7/g0;

    .line 4
    .line 5
    iput-object p3, p0, LX7/d$a;->j:LX7/a;

    .line 6
    .line 7
    iput-object p4, p0, LX7/d$a;->k:LA8/h0;

    .line 8
    .line 9
    iput-object p5, p0, LX7/d$a;->l:LZ7/j;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a()LA8/G;
    .locals 4

    .line 1
    iget-object v0, p0, LX7/d$a;->e:LX7/d;

    .line 2
    .line 3
    invoke-static {v0}, LX7/d;->a(LX7/d;)LA8/k0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LX7/d$a;->i:LJ7/g0;

    .line 8
    .line 9
    iget-object v2, p0, LX7/d$a;->j:LX7/a;

    .line 10
    .line 11
    iget-object v3, p0, LX7/d$a;->k:LA8/h0;

    .line 12
    .line 13
    invoke-interface {v3}, LA8/h0;->r()LJ7/h;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    invoke-interface {v3}, LJ7/h;->r()LA8/O;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v3, 0x0

    .line 25
    :goto_0
    invoke-virtual {v2, v3}, LX7/a;->k(LA8/O;)LX7/a;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    iget-object v3, p0, LX7/d$a;->l:LZ7/j;

    .line 30
    .line 31
    invoke-interface {v3}, LZ7/j;->z()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    invoke-virtual {v2, v3}, LX7/a;->j(Z)LX7/a;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v0, v1, v2}, LA8/k0;->c(LJ7/g0;LA8/y;)LA8/G;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LX7/d$a;->a()LA8/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
