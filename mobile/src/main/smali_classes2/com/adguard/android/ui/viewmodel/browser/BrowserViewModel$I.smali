.class public final Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;
.super Lkotlin/jvm/internal/r;
.source "BrowserViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->U0(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V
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

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lv2/p;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Lv2/l;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lv2/p;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lv2/l;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;->k:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;->l:Lv2/l;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 10

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->r(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LK2/b;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v1, v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->q(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;LK2/b;)Lcom/adguard/corelibs/proxy/ProxyFilter;

    move-result-object v3

    .line 4
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 5
    invoke-virtual {v0}, LK2/b;->e()Ln0/d;

    move-result-object v2

    .line 6
    invoke-virtual {v0}, LK2/b;->d()LI0/d$b$a;

    move-result-object v0

    .line 7
    invoke-static {v1, v2, v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->g(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ln0/d;LI0/d$b$a;)Lcom/adguard/corelibs/network/OutboundProxyConfig;

    move-result-object v4

    .line 8
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Ljava/util/HashMap;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;->i:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, LK2/g;

    if-eqz v2, :cond_3

    .line 9
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->p(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Ljava/util/ArrayList;

    move-result-object v0

    .line 10
    instance-of v1, v0, Ljava/util/Collection;

    const/4 v5, 0x0

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_1

    .line 11
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls1/d;

    .line 12
    invoke-virtual {v1}, Ls1/d;->f()Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    if-eqz v1, :cond_1

    add-int/lit8 v5, v5, 0x1

    if-gez v5, :cond_1

    .line 13
    invoke-static {}, Lf7/q;->v()V

    goto :goto_0

    .line 14
    :cond_2
    :goto_1
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->A(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Z

    move-result v7

    .line 15
    iget-object v6, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;->j:Ljava/lang/String;

    .line 16
    iget-object v8, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;->k:Lkotlin/jvm/functions/Function1;

    .line 17
    iget-object v9, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$I;->l:Lv2/l;

    .line 18
    invoke-virtual/range {v2 .. v9}, LK2/g;->P(Lcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/network/OutboundProxyConfig;ILjava/lang/String;ZLkotlin/jvm/functions/Function1;Lv2/l;)V

    :cond_3
    return-void
.end method
