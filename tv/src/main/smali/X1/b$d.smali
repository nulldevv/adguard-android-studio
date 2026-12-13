.class public final LX1/b$d;
.super Lkotlin/jvm/internal/r;
.source "TvLicenseOrTrialExpiredViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX1/b;->k()V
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
.field public final synthetic e:LX1/b;


# direct methods
.method public constructor <init>(LX1/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX1/b$d;->e:LX1/b;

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
    invoke-virtual {p0}, LX1/b$d;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, LX1/b$d;->e:LX1/b;

    invoke-static {v0}, LX1/b;->d(LX1/b;)Ld1/c;

    move-result-object v0

    const/4 v1, 0x1

    invoke-interface {v0, v1}, Ld1/c;->D1(Z)V

    .line 3
    iget-object v0, p0, LX1/b$d;->e:LX1/b;

    invoke-virtual {v0}, LX1/b;->h()Lc4/h;

    move-result-object v0

    iget-object v1, p0, LX1/b$d;->e:LX1/b;

    invoke-static {v1}, LX1/b;->a(LX1/b;)LX1/b$b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
