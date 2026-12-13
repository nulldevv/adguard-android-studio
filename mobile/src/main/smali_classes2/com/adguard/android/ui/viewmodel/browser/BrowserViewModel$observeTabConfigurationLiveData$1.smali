.class public final Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$observeTabConfigurationLiveData$1;
.super Ljava/lang/Object;
.source "BrowserViewModel.kt"

# interfaces
.implements Landroidx/lifecycle/DefaultLifecycleObserver;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->D0(Ljava/lang/String;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/adguard/android/ui/viewmodel/browser/BrowserViewModel$observeTabConfigurationLiveData$1",
        "Landroidx/lifecycle/DefaultLifecycleObserver;",
        "Landroidx/lifecycle/LifecycleOwner;",
        "owner",
        "Le7/E;",
        "onDestroy",
        "(Landroidx/lifecycle/LifecycleOwner;)V",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroidx/lifecycle/LifecycleOwner;

.field public final synthetic i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/LifecycleOwner;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$observeTabConfigurationLiveData$1;->e:Landroidx/lifecycle/LifecycleOwner;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$observeTabConfigurationLiveData$1;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$observeTabConfigurationLiveData$1;->j:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onDestroy(Landroidx/lifecycle/LifecycleOwner;)V
    .locals 3

    .line 1
    const-string v0, "owner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$observeTabConfigurationLiveData$1;->e:Landroidx/lifecycle/LifecycleOwner;

    .line 7
    .line 8
    invoke-interface {p1}, Landroidx/lifecycle/LifecycleOwner;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1, p0}, Landroidx/lifecycle/Lifecycle;->removeObserver(Landroidx/lifecycle/LifecycleObserver;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$observeTabConfigurationLiveData$1;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->w(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lm3/L;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    new-instance v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$observeTabConfigurationLiveData$1$a;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$observeTabConfigurationLiveData$1;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$observeTabConfigurationLiveData$1;->j:Ljava/lang/String;

    .line 26
    .line 27
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$observeTabConfigurationLiveData$1$a;-><init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, v0}, Lm3/P;->d(Lt7/a;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
