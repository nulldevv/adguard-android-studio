.class public final LI7/e$c;
.super Lkotlin/jvm/internal/r;
.source "JvmBuiltInClassDescriptorFactory.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI7/e;-><init>(Lz8/n;LJ7/H;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LM7/h;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LI7/e;

.field public final synthetic i:Lz8/n;


# direct methods
.method public constructor <init>(LI7/e;Lz8/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI7/e$c;->e:LI7/e;

    .line 2
    .line 3
    iput-object p2, p0, LI7/e$c;->i:Lz8/n;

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
.method public final a()LM7/h;
    .locals 10

    .line 1
    new-instance v9, LM7/h;

    .line 2
    .line 3
    iget-object v0, p0, LI7/e$c;->e:LI7/e;

    .line 4
    .line 5
    invoke-static {v0}, LI7/e;->f(LI7/e;)Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LI7/e$c;->e:LI7/e;

    .line 10
    .line 11
    invoke-static {v1}, LI7/e;->h(LI7/e;)LJ7/H;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    move-object v1, v0

    .line 20
    check-cast v1, LJ7/m;

    .line 21
    .line 22
    invoke-static {}, LI7/e;->e()Li8/f;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    sget-object v3, LJ7/E;->ABSTRACT:LJ7/E;

    .line 27
    .line 28
    sget-object v4, LJ7/f;->INTERFACE:LJ7/f;

    .line 29
    .line 30
    iget-object v0, p0, LI7/e$c;->e:LI7/e;

    .line 31
    .line 32
    invoke-static {v0}, LI7/e;->h(LI7/e;)LJ7/H;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-interface {v0}, LJ7/H;->o()LG7/h;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, LG7/h;->i()LA8/O;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    sget-object v6, LJ7/b0;->a:LJ7/b0;

    .line 49
    .line 50
    const/4 v7, 0x0

    .line 51
    iget-object v8, p0, LI7/e$c;->i:Lz8/n;

    .line 52
    .line 53
    move-object v0, v9

    .line 54
    invoke-direct/range {v0 .. v8}, LM7/h;-><init>(LJ7/m;Li8/f;LJ7/E;LJ7/f;Ljava/util/Collection;LJ7/b0;ZLz8/n;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, LI7/e$c;->i:Lz8/n;

    .line 58
    .line 59
    new-instance v1, LI7/a;

    .line 60
    .line 61
    invoke-direct {v1, v0, v9}, LI7/a;-><init>(Lz8/n;LJ7/e;)V

    .line 62
    .line 63
    .line 64
    invoke-static {}, Lf7/V;->d()Ljava/util/Set;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const/4 v2, 0x0

    .line 69
    invoke-virtual {v9, v1, v0, v2}, LM7/h;->H0(Lt8/h;Ljava/util/Set;LJ7/d;)V

    .line 70
    .line 71
    .line 72
    return-object v9
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI7/e$c;->a()LM7/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
