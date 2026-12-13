.class public final Lcom/adguard/android/ui/viewmodel/onboarding/a$e;
.super Lkotlin/jvm/internal/r;
.source "OnboardingViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/viewmodel/onboarding/a;->B()V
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
.field public final synthetic e:Lcom/adguard/android/ui/viewmodel/onboarding/a;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/viewmodel/onboarding/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/onboarding/a$e;->e:Lcom/adguard/android/ui/viewmodel/onboarding/a;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/onboarding/a$e;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/onboarding/a$e;->e:Lcom/adguard/android/ui/viewmodel/onboarding/a;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->c(Lcom/adguard/android/ui/viewmodel/onboarding/a;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->p7()Ljava/util/Set;

    move-result-object v0

    .line 3
    sget-object v1, Lcom/adguard/android/management/filtering/a;->b:Lcom/adguard/android/management/filtering/a$b;

    invoke-virtual {v1}, Lcom/adguard/android/management/filtering/a$b;->d()Ljava/util/List;

    move-result-object v1

    .line 4
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/onboarding/a$e;->e:Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 5
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 7
    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    .line 8
    invoke-static {v2}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->c(Lcom/adguard/android/ui/viewmodel/onboarding/a;)Lcom/adguard/android/management/filtering/a;

    move-result-object v5

    invoke-interface {v5, v4}, Lcom/adguard/android/management/filtering/a;->L3(I)Lp1/d;

    move-result-object v4

    if-eqz v4, :cond_0

    .line 9
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 10
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lp1/d;

    .line 12
    invoke-virtual {v4}, Lp1/d;->b()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v0, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    xor-int/lit8 v4, v4, 0x1

    if-eqz v4, :cond_2

    .line 13
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 14
    :cond_3
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/onboarding/a$e;->e:Lcom/adguard/android/ui/viewmodel/onboarding/a;

    invoke-virtual {v0}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->m()Lg5/l;

    move-result-object v0

    .line 15
    new-instance v2, Lcom/adguard/android/ui/viewmodel/onboarding/a$a;

    .line 16
    iget-object v3, p0, Lcom/adguard/android/ui/viewmodel/onboarding/a$e;->e:Lcom/adguard/android/ui/viewmodel/onboarding/a;

    invoke-static {v3}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->e(Lcom/adguard/android/ui/viewmodel/onboarding/a;)LD1/h;

    move-result-object v3

    invoke-interface {v3}, LD1/h;->i()Ljava/lang/String;

    move-result-object v3

    .line 17
    invoke-direct {v2, v1, v3}, Lcom/adguard/android/ui/viewmodel/onboarding/a$a;-><init>(Ljava/util/List;Ljava/lang/String;)V

    .line 18
    invoke-virtual {v0, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
