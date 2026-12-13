.class public final LI2/N$c;
.super Lkotlin/jvm/internal/r;
.source "LicenseOrTrialSuccessActivationViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/N;->g(Lw2/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LI2/N;

.field public final synthetic i:Lw2/b;


# direct methods
.method public constructor <init>(LI2/N;Lw2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/N$c;->e:LI2/N;

    .line 2
    .line 3
    iput-object p2, p0, LI2/N$c;->i:Lw2/b;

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/N$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    iget-object v0, p0, LI2/N$c;->e:LI2/N;

    invoke-static {v0}, LI2/N;->e(LI2/N;)LK0/a;

    move-result-object v0

    sget-object v1, LK0/a$a$a;->a:LK0/a$a$a;

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {v0, v1, v3, v2, v3}, LK0/a$b;->a(LK0/a;LK0/a$a;LK0/a$e;ILjava/lang/Object;)LN0/k;

    move-result-object v0

    .line 3
    instance-of v1, v0, LN0/k$e;

    if-eqz v1, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    instance-of v1, v0, LN0/k$n;

    if-eqz v1, :cond_1

    goto :goto_0

    .line 5
    :cond_1
    instance-of v1, v0, LN0/k$o;

    if-eqz v1, :cond_2

    goto :goto_0

    .line 6
    :cond_2
    instance-of v1, v0, LN0/k$p;

    if-eqz v1, :cond_4

    :goto_0
    iget-object v0, p0, LI2/N$c;->e:LI2/N;

    invoke-virtual {v0}, LI2/N;->f()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LI2/N$c;->i:Lw2/b;

    sget-object v2, Lw2/b;->License:Lw2/b;

    if-ne v1, v2, :cond_3

    sget-object v1, LI2/N$b$a;->a:LI2/N$b$a;

    goto :goto_1

    :cond_3
    sget-object v1, LI2/N$b$c;->a:LI2/N$b$c;

    :goto_1
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    goto/16 :goto_5

    .line 7
    :cond_4
    instance-of v1, v0, LN0/k$s;

    if-eqz v1, :cond_7

    iget-object v1, p0, LI2/N$c;->e:LI2/N;

    invoke-virtual {v1}, LI2/N;->f()Lg5/l;

    move-result-object v1

    iget-object v2, p0, LI2/N$c;->i:Lw2/b;

    sget-object v4, Lw2/b;->Trial:Lw2/b;

    if-ne v2, v4, :cond_6

    new-instance v2, LI2/N$b$b;

    check-cast v0, LN0/k$s;

    invoke-virtual {v0}, LN0/k$s;->a()Ljava/util/Date;

    move-result-object v0

    if-eqz v0, :cond_5

    sget-object v3, La3/c;->a:La3/c;

    invoke-static {}, LI2/N;->c()LC3/n;

    move-result-object v4

    iget-object v5, p0, LI2/N$c;->e:LI2/N;

    invoke-static {v5}, LI2/N;->d(LI2/N;)LF5/f;

    move-result-object v5

    sget-object v6, La3/b;->MonthAndDay:La3/b;

    invoke-virtual {v3, v0, v4, v5, v6}, La3/c;->b(Ljava/util/Date;LC3/n;LF5/f;La3/b;)Ljava/lang/String;

    move-result-object v3

    :cond_5
    invoke-direct {v2, v3}, LI2/N$b$b;-><init>(Ljava/lang/String;)V

    goto :goto_2

    :cond_6
    sget-object v2, LI2/N$b$c;->a:LI2/N$b$c;

    :goto_2
    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    goto/16 :goto_5

    .line 8
    :cond_7
    instance-of v1, v0, LN0/k$f;

    if-eqz v1, :cond_a

    iget-object v1, p0, LI2/N$c;->e:LI2/N;

    invoke-virtual {v1}, LI2/N;->f()Lg5/l;

    move-result-object v1

    iget-object v2, p0, LI2/N$c;->i:Lw2/b;

    sget-object v4, Lw2/b;->Trial:Lw2/b;

    if-ne v2, v4, :cond_9

    new-instance v2, LI2/N$b$b;

    check-cast v0, LN0/k$f;

    invoke-virtual {v0}, LN0/k$f;->a()Ljava/util/Date;

    move-result-object v0

    if-eqz v0, :cond_8

    sget-object v3, La3/c;->a:La3/c;

    invoke-static {}, LI2/N;->c()LC3/n;

    move-result-object v4

    iget-object v5, p0, LI2/N$c;->e:LI2/N;

    invoke-static {v5}, LI2/N;->d(LI2/N;)LF5/f;

    move-result-object v5

    sget-object v6, La3/b;->MonthAndDay:La3/b;

    invoke-virtual {v3, v0, v4, v5, v6}, La3/c;->b(Ljava/util/Date;LC3/n;LF5/f;La3/b;)Ljava/lang/String;

    move-result-object v3

    :cond_8
    invoke-direct {v2, v3}, LI2/N$b$b;-><init>(Ljava/lang/String;)V

    goto :goto_3

    :cond_9
    sget-object v2, LI2/N$b$c;->a:LI2/N$b$c;

    :goto_3
    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    goto :goto_5

    .line 9
    :cond_a
    sget-object v1, LN0/k$a;->e:LN0/k$a;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_b

    goto :goto_4

    .line 10
    :cond_b
    instance-of v1, v0, LN0/k$b;

    if-eqz v1, :cond_c

    goto :goto_4

    .line 11
    :cond_c
    sget-object v1, LN0/k$d;->e:LN0/k$d;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_d

    goto :goto_4

    .line 12
    :cond_d
    instance-of v1, v0, LN0/k$i;

    if-eqz v1, :cond_e

    goto :goto_4

    .line 13
    :cond_e
    instance-of v1, v0, LN0/k$j;

    if-eqz v1, :cond_f

    goto :goto_4

    .line 14
    :cond_f
    instance-of v1, v0, LN0/k$c;

    if-eqz v1, :cond_10

    goto :goto_4

    .line 15
    :cond_10
    instance-of v1, v0, LN0/k$k;

    if-eqz v1, :cond_11

    goto :goto_4

    .line 16
    :cond_11
    sget-object v1, LN0/k$t;->e:LN0/k$t;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_12

    :goto_4
    iget-object v0, p0, LI2/N$c;->e:LI2/N;

    invoke-virtual {v0}, LI2/N;->f()Lg5/l;

    move-result-object v0

    sget-object v1, LI2/N$b$c;->a:LI2/N$b$c;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    :cond_12
    :goto_5
    return-void
.end method
