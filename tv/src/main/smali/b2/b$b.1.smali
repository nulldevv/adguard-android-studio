.class public final Lb2/b$b;
.super Lkotlin/jvm/internal/r;
.source "TvAdBlockingViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/b;->c()V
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
.field public final synthetic e:Lb2/b;


# direct methods
.method public constructor <init>(Lb2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/b$b;->e:Lb2/b;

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
    invoke-virtual {p0}, Lb2/b$b;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    iget-object v0, p0, Lb2/b$b;->e:Lb2/b;

    invoke-static {v0}, Lb2/b;->a(Lb2/b;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    const/4 v1, 0x2

    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->u0(I)Lh1/d;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lh1/d;->c()Lh1/b;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lh1/b;->a()Z

    move-result v0

    if-ne v0, v2, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    .line 3
    :goto_0
    iget-object v3, p0, Lb2/b$b;->e:Lb2/b;

    invoke-static {v3}, Lb2/b;->a(Lb2/b;)Lcom/adguard/android/management/filtering/a;

    move-result-object v3

    const/16 v4, 0xb

    invoke-interface {v3, v4}, Lcom/adguard/android/management/filtering/a;->u0(I)Lh1/d;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Lh1/d;->c()Lh1/b;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Lh1/b;->a()Z

    move-result v3

    if-ne v3, v2, :cond_1

    move v3, v2

    goto :goto_1

    :cond_1
    move v3, v1

    .line 4
    :goto_1
    iget-object v4, p0, Lb2/b$b;->e:Lb2/b;

    invoke-virtual {v4}, Lb2/b;->b()Lc4/h;

    move-result-object v4

    .line 5
    new-instance v5, Lb2/b$a;

    .line 6
    iget-object v6, p0, Lb2/b$b;->e:Lb2/b;

    invoke-static {v6}, Lb2/b;->a(Lb2/b;)Lcom/adguard/android/management/filtering/a;

    move-result-object v6

    invoke-interface {v6}, Lcom/adguard/android/management/filtering/a;->u()Z

    move-result v6

    if-nez v0, :cond_2

    if-eqz v3, :cond_3

    :cond_2
    move v1, v2

    .line 7
    :cond_3
    iget-object v0, p0, Lb2/b$b;->e:Lb2/b;

    invoke-static {v0}, Lb2/b;->a(Lb2/b;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->g()Z

    move-result v0

    .line 8
    iget-object v2, p0, Lb2/b$b;->e:Lb2/b;

    invoke-static {v2}, Lb2/b;->a(Lb2/b;)Lcom/adguard/android/management/filtering/a;

    move-result-object v2

    invoke-interface {v2}, Lcom/adguard/android/management/filtering/a;->d()Z

    move-result v2

    .line 9
    invoke-direct {v5, v6, v1, v0, v2}, Lb2/b$a;-><init>(ZZZZ)V

    .line 10
    invoke-virtual {v4, v5}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
