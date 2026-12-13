.class public final Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$z;
.super Lkotlin/jvm/internal/r;
.source "BrowserViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->K0()V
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
.field public final synthetic e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$z;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$z;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v0

    const-string v1, "Request \'open current tab or home screen\' received"

    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$z;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->h(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$z;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->v(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Ls1/d;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ls1/d;->g()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_1

    .line 5
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$z;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v2, v0, v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->E(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    .line 6
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$z;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    const/4 v2, 0x1

    invoke-static {v0, v1, v2, v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->z0(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;ILjava/lang/Object;)V

    .line 7
    :goto_1
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v0

    const-string v1, "Request \'open current tab or home screen\' processed"

    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    return-void
.end method
