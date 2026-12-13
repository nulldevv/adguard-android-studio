.class public final LI2/d0$k;
.super Lkotlin/jvm/internal/r;
.source "UpdatesViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/d0;->J()V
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
.field public final synthetic e:LI2/d0;


# direct methods
.method public constructor <init>(LI2/d0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/d0$k;->e:LI2/d0;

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
    invoke-virtual {p0}, LI2/d0$k;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, LI2/d0$k;->e:LI2/d0;

    sget-object v1, LI2/d0$i;->Application:LI2/d0$i;

    invoke-static {v0, v1}, LI2/d0;->k(LI2/d0;LI2/d0$i;)V

    .line 3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 4
    iget-object v2, p0, LI2/d0$k;->e:LI2/d0;

    invoke-virtual {v2}, LI2/d0;->o()Lg5/l;

    move-result-object v2

    sget-object v3, LI2/d0$a$c;->a:LI2/d0$a$c;

    invoke-virtual {v2, v3}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 5
    iget-object v2, p0, LI2/d0$k;->e:LI2/d0;

    invoke-virtual {v2}, LI2/d0;->D()Lk1/d;

    move-result-object v2

    new-instance v3, LI2/d0$k$a;

    iget-object v4, p0, LI2/d0$k;->e:LI2/d0;

    invoke-direct {v3, v4, v0, v1}, LI2/d0$k$a;-><init>(LI2/d0;J)V

    const-string v0, "application"

    invoke-virtual {v2, v0, v3}, LM3/c;->c(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method
