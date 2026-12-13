.class public final LI2/I$f;
.super Lkotlin/jvm/internal/r;
.source "HttpsInstallCaViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/I;->m()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/I$f$a;
    }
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
.field public final synthetic e:LI2/I;


# direct methods
.method public constructor <init>(LI2/I;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/I$f;->e:LI2/I;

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/I$f;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 11

    .line 2
    iget-object v0, p0, LI2/I$f;->e:LI2/I;

    invoke-static {v0}, LI2/I;->e(LI2/I;)LJ/i;

    move-result-object v0

    invoke-interface {v0}, LJ/i;->B4()LJ/l;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, LJ/l;->d()Z

    move-result v2

    .line 4
    invoke-virtual {v0}, LJ/l;->a()Z

    move-result v3

    .line 5
    iget-object v0, p0, LI2/I$f;->e:LI2/I;

    invoke-virtual {v0}, LI2/I;->l()Lg5/l;

    move-result-object v0

    .line 6
    new-instance v9, LI2/I$c;

    .line 7
    iget-object v1, p0, LI2/I$f;->e:LI2/I;

    invoke-static {v1}, LI2/I;->d(LI2/I;)Lw/a;

    move-result-object v1

    invoke-virtual {v1}, Lw/a;->b()Lw/a$b;

    move-result-object v1

    sget-object v4, LI2/I$f$a;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v4, v1

    packed-switch v1, :pswitch_data_0

    .line 8
    new-instance v0, Le7/l;

    invoke-direct {v0}, Le7/l;-><init>()V

    throw v0

    :pswitch_0
    iget-object v1, p0, LI2/I$f;->e:LI2/I;

    invoke-static {v1}, LI2/I;->g(LI2/I;)Ljava/util/List;

    move-result-object v1

    :goto_0
    move-object v5, v1

    goto :goto_1

    .line 9
    :pswitch_1
    iget-object v1, p0, LI2/I$f;->e:LI2/I;

    invoke-static {v1}, LI2/I;->i(LI2/I;)Ljava/util/List;

    move-result-object v1

    goto :goto_0

    .line 10
    :pswitch_2
    iget-object v1, p0, LI2/I$f;->e:LI2/I;

    invoke-static {v1}, LI2/I;->f(LI2/I;)Ljava/util/List;

    move-result-object v1

    goto :goto_0

    .line 11
    :pswitch_3
    iget-object v1, p0, LI2/I$f;->e:LI2/I;

    invoke-static {v1}, LI2/I;->h(LI2/I;)Ljava/util/List;

    move-result-object v1

    goto :goto_0

    .line 12
    :pswitch_4
    iget-object v1, p0, LI2/I$f;->e:LI2/I;

    invoke-static {v1}, LI2/I;->j(LI2/I;)Ljava/util/List;

    move-result-object v1

    goto :goto_0

    .line 13
    :goto_1
    iget-object v1, p0, LI2/I$f;->e:LI2/I;

    invoke-static {v1}, LI2/I;->d(LI2/I;)Lw/a;

    move-result-object v6

    invoke-virtual {v6}, Lw/a;->b()Lw/a$b;

    move-result-object v6

    iget-object v7, p0, LI2/I$f;->e:LI2/I;

    invoke-static {v7}, LI2/I;->d(LI2/I;)Lw/a;

    move-result-object v7

    invoke-virtual {v7}, Lw/a;->a()Lw/a$a;

    move-result-object v7

    invoke-static {v6, v7}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v6

    invoke-static {v1, v6}, LI2/I;->k(LI2/I;Le7/n;)LI2/I$a;

    move-result-object v6

    .line 14
    iget-object v1, p0, LI2/I$f;->e:LI2/I;

    invoke-static {v1}, LI2/I;->d(LI2/I;)Lw/a;

    move-result-object v1

    invoke-virtual {v1}, Lw/a;->b()Lw/a$b;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v4, v1

    packed-switch v1, :pswitch_data_1

    .line 15
    new-instance v0, Le7/l;

    invoke-direct {v0}, Le7/l;-><init>()V

    throw v0

    :pswitch_5
    sget-object v1, LI2/I$e;->Settings:LI2/I$e;

    :goto_2
    move-object v7, v1

    goto :goto_3

    .line 16
    :pswitch_6
    sget-object v1, LI2/I$e;->SecuritySettings:LI2/I$e;

    goto :goto_2

    .line 17
    :goto_3
    iget-object v1, p0, LI2/I$f;->e:LI2/I;

    invoke-static {v1}, LI2/I;->c(LI2/I;)Z

    move-result v8

    .line 18
    const-string v10, "ca_certificate"

    move-object v1, v9

    move-object v4, v5

    move-object v5, v6

    move-object v6, v7

    move v7, v8

    move-object v8, v10

    .line 19
    invoke-direct/range {v1 .. v8}, LI2/I$c;-><init>(ZZLjava/util/List;LI2/I$a;LI2/I$e;ZLjava/lang/String;)V

    .line 20
    invoke-virtual {v0, v9}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
    .end packed-switch
.end method
