.class public final Lb2/F$b;
.super Lkotlin/jvm/internal/r;
.source "TvTrackingProtectionViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/F;->c()V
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
.field public final synthetic e:Lb2/F;


# direct methods
.method public constructor <init>(Lb2/F;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/F$b;->e:Lb2/F;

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
    invoke-virtual {p0}, Lb2/F$b;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lb2/F$b;->e:Lb2/F;

    invoke-static {v0}, Lb2/F;->a(Lb2/F;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    const/4 v1, 0x3

    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->u0(I)Lh1/d;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lh1/d;->c()Lh1/b;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lh1/b;->a()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lb2/F$b;->e:Lb2/F;

    invoke-static {v0}, Lb2/F;->a(Lb2/F;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->b0()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v0, p0, Lb2/F$b;->e:Lb2/F;

    invoke-virtual {v0}, Lb2/F;->b()Lc4/h;

    move-result-object v0

    new-instance v2, Lb2/F$a;

    invoke-direct {v2, v1}, Lb2/F$a;-><init>(Z)V

    invoke-virtual {v0, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
