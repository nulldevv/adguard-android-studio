.class public final Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$t;
.super Lkotlin/jvm/internal/r;
.source "BrowserViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->onCleared()V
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
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$t;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$t;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v0

    const-string v1, "Request \'remove all sessions and close proxy filter in onCleared\' received"

    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$t;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Ljava/util/HashMap;

    move-result-object v0

    .line 4
    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    .line 6
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 7
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$t;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 9
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 10
    invoke-static {v0, v2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->N(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)V

    goto :goto_1

    .line 11
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$t;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->u(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lcom/adguard/corelibs/proxy/ProxyFilter;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {v0}, Lx3/f;->a(Ljava/io/Closeable;)V

    .line 12
    :cond_2
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v0

    const-string v1, "Request \'remove all sessions and close proxy filter in onCleared\' processed"

    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    return-void
.end method
