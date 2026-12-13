.class public final Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$X;
.super Lkotlin/jvm/internal/r;
.source "BrowserViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->n1(Ljava/lang/String;)V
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
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$X;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$X;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$X;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$X;->e:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Request \'undo close tab for session "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' received"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$X;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$X;->e:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->O(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)Ls1/d;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 4
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$X;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v1, v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->P(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ls1/d;)V

    .line 5
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$X;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->i(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lv2/c;

    move-result-object v1

    invoke-virtual {v0}, Ls1/d;->g()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lv2/c;->k(Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$X;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->j(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LC5/b;

    move-result-object v0

    new-instance v1, Lcom/adguard/android/ui/viewmodel/browser/a$m;

    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$X;->e:Ljava/lang/String;

    invoke-direct {v1, v2}, Lcom/adguard/android/ui/viewmodel/browser/a$m;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 7
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$X;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-virtual {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->i0()Lg5/l;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$X;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->j(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LC5/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 8
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$X;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->M(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 9
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$X;->e:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' processed"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    return-void
.end method
