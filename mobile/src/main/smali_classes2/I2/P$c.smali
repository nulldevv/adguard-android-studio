.class public final LI2/P$c;
.super Lkotlin/jvm/internal/r;
.source "PreferencesViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/P;->L()V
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
.field public final synthetic e:LI2/P;


# direct methods
.method public constructor <init>(LI2/P;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/P$c;->e:LI2/P;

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
    invoke-virtual {p0}, LI2/P$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LI2/P$c;->e:LI2/P;

    invoke-virtual {v0}, LI2/P;->G()Lg5/l;

    move-result-object v0

    new-instance v1, LI2/P$a;

    iget-object v2, p0, LI2/P$c;->e:LI2/P;

    invoke-static {v2}, LI2/P;->o(LI2/P;)La1/a;

    move-result-object v2

    invoke-interface {v2}, La1/a;->e()Lcom/adguard/android/storage/Theme;

    move-result-object v2

    iget-object v3, p0, LI2/P$c;->e:LI2/P;

    invoke-static {v3}, LI2/P;->o(LI2/P;)La1/a;

    move-result-object v3

    invoke-interface {v3}, La1/a;->J3()Z

    move-result v3

    invoke-direct {v1, v2, v3}, LI2/P$a;-><init>(Lcom/adguard/android/storage/Theme;Z)V

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
