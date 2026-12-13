.class public final LI2/L$g;
.super Lkotlin/jvm/internal/r;
.source "ImportSettingsByLinkViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/L;->e(Lm0/a;)V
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
.field public final synthetic e:Lm0/a;

.field public final synthetic i:LI2/L;


# direct methods
.method public constructor <init>(Lm0/a;LI2/L;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/L$g;->e:Lm0/a;

    .line 2
    .line 3
    iput-object p2, p0, LI2/L$g;->i:LI2/L;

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
    invoke-virtual {p0}, LI2/L$g;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, LI2/L$g;->e:Lm0/a;

    invoke-virtual {v0}, Lm0/a;->d()LJ/k;

    move-result-object v0

    invoke-virtual {v0}, LJ/k;->a()Ljava/lang/Boolean;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LI2/L$g;->i:LI2/L;

    invoke-static {v0}, LI2/L;->a(LI2/L;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    iget-object v0, p0, LI2/L$g;->i:LI2/L;

    invoke-virtual {v0}, LI2/L;->j()Lg5/l;

    move-result-object v0

    sget-object v1, LI2/L$c;->a:LI2/L$c;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LI2/L$g;->i:LI2/L;

    invoke-static {v0}, LI2/L;->c(LI2/L;)Lm0/b;

    move-result-object v0

    iget-object v1, p0, LI2/L$g;->e:Lm0/a;

    invoke-interface {v0, v1}, Lm0/b;->c(Lm0/a;)V

    .line 5
    iget-object v0, p0, LI2/L$g;->i:LI2/L;

    invoke-virtual {v0}, LI2/L;->j()Lg5/l;

    move-result-object v0

    sget-object v1, LI2/L$e;->a:LI2/L$e;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method
