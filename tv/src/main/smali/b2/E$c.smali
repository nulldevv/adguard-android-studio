.class public final Lb2/E$c;
.super Lkotlin/jvm/internal/r;
.source "TvSuccessLicenseOrTrialActivatedViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/E;->e(LP1/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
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
.field public final synthetic e:Lb2/E;

.field public final synthetic i:LP1/a;


# direct methods
.method public constructor <init>(Lb2/E;LP1/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/E$c;->e:Lb2/E;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/E$c;->i:LP1/a;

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
    invoke-virtual {p0}, Lb2/E$c;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    iget-object v0, p0, Lb2/E$c;->e:Lb2/E;

    invoke-static {v0}, Lb2/E;->c(Lb2/E;)LE0/a;

    move-result-object v0

    invoke-interface {v0}, LE0/a;->L1()LH0/i;

    move-result-object v0

    .line 3
    instance-of v1, v0, LH0/i$e;

    if-eqz v1, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    instance-of v1, v0, LH0/i$n;

    if-eqz v1, :cond_1

    goto :goto_0

    .line 5
    :cond_1
    instance-of v1, v0, LH0/i$o;

    if-eqz v1, :cond_2

    goto :goto_0

    .line 6
    :cond_2
    instance-of v1, v0, LH0/i$p;

    if-eqz v1, :cond_4

    :goto_0
    iget-object v0, p0, Lb2/E$c;->e:Lb2/E;

    invoke-virtual {v0}, Lb2/E;->d()Lc4/h;

    move-result-object v0

    iget-object v1, p0, Lb2/E$c;->i:LP1/a;

    sget-object v2, LP1/a;->License:LP1/a;

    if-ne v1, v2, :cond_3

    sget-object v1, Lb2/E$b$a;->a:Lb2/E$b$a;

    goto :goto_1

    :cond_3
    sget-object v1, Lb2/E$b$c;->a:Lb2/E$b$c;

    :goto_1
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    goto/16 :goto_5

    .line 7
    :cond_4
    instance-of v1, v0, LH0/i$s;

    const/4 v2, 0x0

    if-eqz v1, :cond_7

    iget-object v1, p0, Lb2/E$c;->e:Lb2/E;

    invoke-virtual {v1}, Lb2/E;->d()Lc4/h;

    move-result-object v1

    iget-object v3, p0, Lb2/E$c;->i:LP1/a;

    sget-object v4, LP1/a;->Trial:LP1/a;

    if-ne v3, v4, :cond_6

    new-instance v3, Lb2/E$b$b;

    check-cast v0, LH0/i$s;

    invoke-virtual {v0}, LH0/i$s;->a()Ljava/util/Date;

    move-result-object v0

    if-eqz v0, :cond_5

    sget-object v2, Lf2/c;->a:Lf2/c;

    invoke-static {}, Lb2/E;->a()LF2/n;

    move-result-object v4

    iget-object v5, p0, Lb2/E$c;->e:Lb2/E;

    invoke-static {v5}, Lb2/E;->b(Lb2/E;)LB4/f;

    move-result-object v5

    sget-object v6, Lf2/b;->MonthAndDay:Lf2/b;

    invoke-virtual {v2, v0, v4, v5, v6}, Lf2/c;->b(Ljava/util/Date;LF2/n;LB4/f;Lf2/b;)Ljava/lang/String;

    move-result-object v2

    :cond_5
    invoke-direct {v3, v2}, Lb2/E$b$b;-><init>(Ljava/lang/String;)V

    goto :goto_2

    :cond_6
    sget-object v3, Lb2/E$b$c;->a:Lb2/E$b$c;

    :goto_2
    invoke-virtual {v1, v3}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    goto/16 :goto_5

    .line 8
    :cond_7
    instance-of v1, v0, LH0/i$f;

    if-eqz v1, :cond_a

    iget-object v1, p0, Lb2/E$c;->e:Lb2/E;

    invoke-virtual {v1}, Lb2/E;->d()Lc4/h;

    move-result-object v1

    iget-object v3, p0, Lb2/E$c;->i:LP1/a;

    sget-object v4, LP1/a;->Trial:LP1/a;

    if-ne v3, v4, :cond_9

    new-instance v3, Lb2/E$b$b;

    check-cast v0, LH0/i$f;

    invoke-virtual {v0}, LH0/i$f;->a()Ljava/util/Date;

    move-result-object v0

    if-eqz v0, :cond_8

    sget-object v2, Lf2/c;->a:Lf2/c;

    invoke-static {}, Lb2/E;->a()LF2/n;

    move-result-object v4

    iget-object v5, p0, Lb2/E$c;->e:Lb2/E;

    invoke-static {v5}, Lb2/E;->b(Lb2/E;)LB4/f;

    move-result-object v5

    sget-object v6, Lf2/b;->MonthAndDay:Lf2/b;

    invoke-virtual {v2, v0, v4, v5, v6}, Lf2/c;->b(Ljava/util/Date;LF2/n;LB4/f;Lf2/b;)Ljava/lang/String;

    move-result-object v2

    :cond_8
    invoke-direct {v3, v2}, Lb2/E$b$b;-><init>(Ljava/lang/String;)V

    goto :goto_3

    :cond_9
    sget-object v3, Lb2/E$b$c;->a:Lb2/E$b$c;

    :goto_3
    invoke-virtual {v1, v3}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    goto :goto_5

    .line 9
    :cond_a
    sget-object v1, LH0/i$a;->e:LH0/i$a;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_b

    goto :goto_4

    .line 10
    :cond_b
    instance-of v1, v0, LH0/i$b;

    if-eqz v1, :cond_c

    goto :goto_4

    .line 11
    :cond_c
    instance-of v1, v0, LH0/i$c;

    if-eqz v1, :cond_d

    goto :goto_4

    .line 12
    :cond_d
    sget-object v1, LH0/i$d;->e:LH0/i$d;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_e

    goto :goto_4

    .line 13
    :cond_e
    instance-of v1, v0, LH0/i$i;

    if-eqz v1, :cond_f

    goto :goto_4

    .line 14
    :cond_f
    instance-of v1, v0, LH0/i$j;

    if-eqz v1, :cond_10

    goto :goto_4

    .line 15
    :cond_10
    instance-of v1, v0, LH0/i$k;

    if-eqz v1, :cond_11

    goto :goto_4

    .line 16
    :cond_11
    sget-object v1, LH0/i$t;->e:LH0/i$t;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_12

    :goto_4
    iget-object v0, p0, Lb2/E$c;->e:Lb2/E;

    invoke-virtual {v0}, Lb2/E;->d()Lc4/h;

    move-result-object v0

    sget-object v1, Lb2/E$b$c;->a:Lb2/E$b$c;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    :cond_12
    :goto_5
    return-void
.end method
