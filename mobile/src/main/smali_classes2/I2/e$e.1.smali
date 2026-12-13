.class public final LI2/e$e;
.super Lkotlin/jvm/internal/r;
.source "AdGuardVPNIntegrationViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/e;->n()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/e$e$a;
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
.field public final synthetic e:LI2/e;


# direct methods
.method public constructor <init>(LI2/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/e$e;->e:LI2/e;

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
    invoke-virtual {p0}, LI2/e$e;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    invoke-static {}, LI2/e;->e()LC3/n;

    move-result-object v0

    const-string v1, "Request \'provide\' integration state received"

    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, LI2/e$e;->e:LI2/e;

    invoke-static {v0}, LI2/e;->d(LI2/e;)Ln0/b;

    move-result-object v0

    invoke-interface {v0}, Ln0/b;->u8()Ln0/d;

    move-result-object v0

    .line 4
    iget-object v1, p0, LI2/e$e;->e:LI2/e;

    invoke-static {v1}, LI2/e;->d(LI2/e;)Ln0/b;

    move-result-object v1

    invoke-interface {v1}, Ln0/b;->d5()Le3/d;

    move-result-object v1

    .line 5
    instance-of v2, v1, Le3/d$d;

    if-eqz v2, :cond_4

    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {v0}, Ln0/d;->e()Lcom/adguard/kit/integration/WorkState;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    const/4 v0, -0x1

    goto :goto_1

    :cond_1
    sget-object v1, LI2/e$e$a;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    :goto_1
    const/4 v1, 0x1

    if-eq v0, v1, :cond_3

    const/4 v1, 0x2

    if-eq v0, v1, :cond_2

    .line 7
    sget-object v0, LI2/e$b$f;->a:LI2/e$b$f;

    goto :goto_4

    .line 8
    :cond_2
    sget-object v0, LI2/e$b$e;->a:LI2/e$b$e;

    goto :goto_4

    .line 9
    :cond_3
    sget-object v0, LI2/e$b$d;->a:LI2/e$b$d;

    goto :goto_4

    .line 10
    :cond_4
    instance-of v0, v1, Le3/d$c;

    if-eqz v0, :cond_5

    sget-object v0, LI2/e$b$c;->a:LI2/e$b$c;

    goto :goto_4

    .line 11
    :cond_5
    instance-of v0, v1, Le3/d$a;

    if-eqz v0, :cond_6

    new-instance v0, LI2/e$b$a;

    iget-object v1, p0, LI2/e$e;->e:LI2/e;

    invoke-static {v1}, LI2/e;->f(LI2/e;)La1/a;

    move-result-object v1

    invoke-interface {v1}, La1/a;->k2()Lcom/adguard/android/storage/UpdateChannel;

    move-result-object v1

    invoke-direct {v0, v1}, LI2/e$b$a;-><init>(Lcom/adguard/android/storage/UpdateChannel;)V

    goto :goto_4

    .line 12
    :cond_6
    instance-of v0, v1, Le3/d$g;

    if-eqz v0, :cond_7

    goto :goto_2

    .line 13
    :cond_7
    instance-of v0, v1, Le3/d$b;

    if-eqz v0, :cond_8

    :goto_2
    sget-object v0, LI2/e$b$b;->a:LI2/e$b$b;

    goto :goto_4

    .line 14
    :cond_8
    instance-of v0, v1, Le3/d$f;

    if-eqz v0, :cond_9

    sget-object v0, LI2/e$b$g;->a:LI2/e$b$g;

    goto :goto_4

    .line 15
    :cond_9
    instance-of v0, v1, Le3/d$e;

    if-eqz v0, :cond_a

    goto :goto_3

    .line 16
    :cond_a
    instance-of v0, v1, Le3/d$h;

    if-eqz v0, :cond_b

    :goto_3
    new-instance v0, LI2/e$b$i;

    iget-object v1, p0, LI2/e$e;->e:LI2/e;

    invoke-static {v1}, LI2/e;->f(LI2/e;)La1/a;

    move-result-object v1

    invoke-interface {v1}, La1/a;->k2()Lcom/adguard/android/storage/UpdateChannel;

    move-result-object v1

    invoke-direct {v0, v1}, LI2/e$b$i;-><init>(Lcom/adguard/android/storage/UpdateChannel;)V

    goto :goto_4

    .line 17
    :cond_b
    instance-of v0, v1, Le3/d$i;

    if-eqz v0, :cond_c

    sget-object v0, LI2/e$b$h;->a:LI2/e$b$h;

    .line 18
    :goto_4
    iget-object v1, p0, LI2/e$e;->e:LI2/e;

    invoke-static {v1}, LI2/e;->c(LI2/e;)LC5/b;

    move-result-object v1

    invoke-virtual {v1, v0}, LC5/b;->e(Ljava/lang/Object;)V

    .line 19
    iget-object v0, p0, LI2/e$e;->e:LI2/e;

    invoke-virtual {v0}, LI2/e;->j()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LI2/e$e;->e:LI2/e;

    invoke-static {v1}, LI2/e;->c(LI2/e;)LC5/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void

    .line 20
    :cond_c
    new-instance v0, Le7/l;

    invoke-direct {v0}, Le7/l;-><init>()V

    throw v0
.end method
