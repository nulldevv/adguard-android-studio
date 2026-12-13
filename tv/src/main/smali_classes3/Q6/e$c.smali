.class public final LQ6/e$c;
.super Lkotlin/jvm/internal/r;
.source "JvmBuiltInClassDescriptorFactory.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ6/e;-><init>(LH7/n;LR6/H;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LU6/h;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LQ6/e;

.field public final synthetic i:LH7/n;


# direct methods
.method public constructor <init>(LQ6/e;LH7/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ6/e$c;->e:LQ6/e;

    .line 2
    .line 3
    iput-object p2, p0, LQ6/e$c;->i:LH7/n;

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
.method public final a()LU6/h;
    .locals 10

    .line 1
    new-instance v9, LU6/h;

    .line 2
    .line 3
    iget-object v0, p0, LQ6/e$c;->e:LQ6/e;

    .line 4
    .line 5
    invoke-static {v0}, LQ6/e;->f(LQ6/e;)Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LQ6/e$c;->e:LQ6/e;

    .line 10
    .line 11
    invoke-static {v1}, LQ6/e;->h(LQ6/e;)LR6/H;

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
    check-cast v1, LR6/m;

    .line 21
    .line 22
    invoke-static {}, LQ6/e;->e()Lq7/f;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    sget-object v3, LR6/E;->ABSTRACT:LR6/E;

    .line 27
    .line 28
    sget-object v4, LR6/f;->INTERFACE:LR6/f;

    .line 29
    .line 30
    iget-object v0, p0, LQ6/e$c;->e:LQ6/e;

    .line 31
    .line 32
    invoke-static {v0}, LQ6/e;->h(LQ6/e;)LR6/H;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-interface {v0}, LR6/H;->n()LO6/h;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, LO6/h;->i()LI7/O;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, Ln6/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    sget-object v6, LR6/b0;->a:LR6/b0;

    .line 49
    .line 50
    const/4 v7, 0x0

    .line 51
    iget-object v8, p0, LQ6/e$c;->i:LH7/n;

    .line 52
    .line 53
    move-object v0, v9

    .line 54
    invoke-direct/range {v0 .. v8}, LU6/h;-><init>(LR6/m;Lq7/f;LR6/E;LR6/f;Ljava/util/Collection;LR6/b0;ZLH7/n;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, LQ6/e$c;->i:LH7/n;

    .line 58
    .line 59
    new-instance v1, LQ6/a;

    .line 60
    .line 61
    invoke-direct {v1, v0, v9}, LQ6/a;-><init>(LH7/n;LR6/e;)V

    .line 62
    .line 63
    .line 64
    invoke-static {}, Ln6/V;->d()Ljava/util/Set;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const/4 v2, 0x0

    .line 69
    invoke-virtual {v9, v1, v0, v2}, LU6/h;->H0(LB7/h;Ljava/util/Set;LR6/d;)V

    .line 70
    .line 71
    .line 72
    return-object v9
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LQ6/e$c;->a()LU6/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
