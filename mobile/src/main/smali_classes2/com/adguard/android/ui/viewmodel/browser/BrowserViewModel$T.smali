.class public final Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;
.super Lkotlin/jvm/internal/r;
.source "BrowserViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->h1(Ljava/lang/String;Landroid/webkit/WebView;Z)V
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

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Landroid/webkit/WebView;

.field public final synthetic k:Z


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;Landroid/webkit/WebView;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->j:Landroid/webkit/WebView;

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->k:Z

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Ljava/util/HashMap;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->i:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LK2/g;

    if-nez v0, :cond_0

    .line 3
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->i:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Failed to get tab assistant for session="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->j:Landroid/webkit/WebView;

    iget-boolean v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->k:Z

    invoke-virtual {v0, v1, v2}, LK2/g;->O(Landroid/webkit/WebView;Z)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_1

    .line 5
    invoke-virtual {v0}, LK2/g;->M()V

    .line 6
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v0

    iget-boolean v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->k:Z

    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->i:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Failed to set filtering state enabled to "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, " for sessionId "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    return-void

    .line 7
    :cond_1
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->m(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lcom/adguard/android/management/filtering/a;

    move-result-object v2

    invoke-interface {v2}, Lcom/adguard/android/management/filtering/a;->a()Ljava/util/List;

    move-result-object v2

    .line 8
    iget-object v3, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v3}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->m(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lcom/adguard/android/management/filtering/a;

    move-result-object v3

    invoke-interface {v3}, Lcom/adguard/android/management/filtering/a;->c()Ljava/util/List;

    move-result-object v3

    .line 9
    invoke-interface {v2, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    .line 10
    iget-boolean v4, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->k:Z

    if-eqz v4, :cond_2

    .line 11
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    sget-object v3, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;->Remove:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;

    invoke-static {v2, v1, v3}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->G(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;)V

    .line 12
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->m(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lcom/adguard/android/management/filtering/a;

    move-result-object v2

    invoke-interface {v2, v1}, Lcom/adguard/android/management/filtering/a;->g3(Ljava/lang/String;)V

    .line 13
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Enable web filtering, filtering rule "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " should be removed from user rules"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, LC3/a;->debug(Ljava/lang/String;)V

    goto/16 :goto_0

    .line 14
    :cond_2
    const-string v4, "Disable web filtering, filtering rule "

    if-eqz v2, :cond_3

    iget-boolean v5, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->k:Z

    if-nez v5, :cond_3

    invoke-interface {v3, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    .line 15
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    sget-object v3, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;->Add:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;

    invoke-static {v2, v1, v3}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->G(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;)V

    .line 16
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->m(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lcom/adguard/android/management/filtering/a;

    move-result-object v2

    invoke-interface {v2, v1}, Lcom/adguard/android/management/filtering/a;->E1(Ljava/lang/String;)V

    .line 17
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " already exists but disabled"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, LC3/a;->debug(Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    if-nez v2, :cond_4

    .line 18
    iget-boolean v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->k:Z

    if-nez v2, :cond_4

    .line 19
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    sget-object v3, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;->Add:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;

    invoke-static {v2, v1, v3}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->G(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;)V

    .line 20
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$T;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->m(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lcom/adguard/android/management/filtering/a;

    move-result-object v2

    invoke-interface {v2, v1}, Lcom/adguard/android/management/filtering/a;->h0(Ljava/lang/String;)V

    .line 21
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " should be added to user rules"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, LC3/a;->debug(Ljava/lang/String;)V

    goto :goto_0

    .line 22
    :cond_4
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Filtering rule "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " already not exists in all user rules, do nothing"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 23
    :goto_0
    invoke-virtual {v0}, LK2/g;->M()V

    return-void
.end method
