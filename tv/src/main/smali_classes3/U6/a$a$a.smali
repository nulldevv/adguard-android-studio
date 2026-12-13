.class public LU6/a$a$a;
.super Ljava/lang/Object;
.source "AbstractClassDescriptor.java"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU6/a$a;->a()LI7/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function1<",
        "LJ7/g;",
        "LI7/O;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LU6/a$a;


# direct methods
.method public constructor <init>(LU6/a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU6/a$a$a;->e:LU6/a$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LJ7/g;)LI7/O;
    .locals 2

    .line 1
    iget-object v0, p0, LU6/a$a$a;->e:LU6/a$a;

    .line 2
    .line 3
    iget-object v0, v0, LU6/a$a;->e:LU6/a;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, LJ7/g;->f(LR6/m;)LR6/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, LU6/a$a$a;->e:LU6/a$a;

    .line 12
    .line 13
    iget-object p1, p1, LU6/a$a;->e:LU6/a;

    .line 14
    .line 15
    iget-object p1, p1, LU6/a;->j:LH7/i;

    .line 16
    .line 17
    invoke-interface {p1}, LB6/a;->invoke()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, LI7/O;

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    instance-of v1, v0, LR6/f0;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    move-object p1, v0

    .line 29
    check-cast p1, LR6/f0;

    .line 30
    .line 31
    invoke-interface {v0}, LR6/h;->h()LI7/h0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0}, LI7/h0;->getParameters()Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {v0}, LI7/t0;->g(Ljava/util/List;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {p1, v0}, LI7/H;->b(LR6/f0;Ljava/util/List;)LI7/O;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1

    .line 48
    :cond_1
    instance-of v1, v0, LU6/t;

    .line 49
    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    invoke-interface {v0}, LR6/h;->h()LI7/h0;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-interface {v1, p1}, LI7/h0;->p(LJ7/g;)LI7/h0;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v0, LU6/t;

    .line 61
    .line 62
    invoke-virtual {v0, p1}, LU6/t;->n0(LJ7/g;)LB7/h;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {v1, p1, p0}, LI7/t0;->u(LI7/h0;LB7/h;Lkotlin/jvm/functions/Function1;)LI7/O;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    return-object p1

    .line 71
    :cond_2
    invoke-interface {v0}, LR6/h;->r()LI7/O;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ7/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LU6/a$a$a;->a(LJ7/g;)LI7/O;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
