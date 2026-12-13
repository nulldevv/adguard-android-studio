.class public final Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;
.super Lkotlin/jvm/internal/r;
.source "BrowserViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->Q0(Ljava/lang/String;Ljava/lang/String;)V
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

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 17

    move-object/from16 v0, p0

    .line 2
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v1

    iget-object v2, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->e:Ljava/lang/String;

    iget-object v3, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->i:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Request \'open saved session with sessionId "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " and input "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " or open existing tab\' received"

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, LC3/a;->debug(Ljava/lang/String;)V

    .line 3
    iget-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->h(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 4
    iget-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->e(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 5
    iget-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->v(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Ls1/d;

    move-result-object v1

    const/4 v3, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ls1/d;->g()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v3

    :goto_0
    iget-object v4, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->e:Ljava/lang/String;

    invoke-static {v1, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 6
    iget-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    iget-object v4, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->e:Ljava/lang/String;

    invoke-static {v1, v4, v3}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->E(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v1

    iget-object v3, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->e:Ljava/lang/String;

    iget-object v4, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->i:Ljava/lang/String;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " or open existing tab\' processed: already opened tab"

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LC3/a;->debug(Ljava/lang/String;)V

    return-void

    .line 8
    :cond_1
    new-instance v1, Ls1/d;

    iget-object v7, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->e:Ljava/lang/String;

    iget-object v8, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->i:Ljava/lang/String;

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    move-object v6, v1

    invoke-direct/range {v6 .. v16}, Ls1/d;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lv2/k;ZZLH0/a;Ljava/lang/Integer;Z)V

    .line 9
    iget-object v3, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v3}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Ljava/util/HashMap;

    move-result-object v3

    iget-object v4, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->e:Ljava/lang/String;

    new-instance v14, LK2/g;

    iget-object v6, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v6}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->k(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Landroid/content/Context;

    move-result-object v7

    iget-object v9, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->e:Ljava/lang/String;

    iget-object v6, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v6}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->t(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LO0/a;

    move-result-object v10

    iget-object v6, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v6}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->i(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lv2/c;

    move-result-object v11

    iget-object v6, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v6}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->x(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lv2/A;

    move-result-object v12

    iget-object v6, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v6}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->z(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lm3/N;

    move-result-object v13

    move-object v6, v14

    move-object v8, v1

    invoke-direct/range {v6 .. v13}, LK2/g;-><init>(Landroid/content/Context;Ls1/d;Ljava/lang/String;LO0/a;Lv2/c;Lv2/A;Lm3/N;)V

    invoke-interface {v3, v4, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    iget-object v3, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v3}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->p(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 11
    iget-object v3, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v3, v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->P(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ls1/d;)V

    .line 12
    iget-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->j(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LC5/b;

    move-result-object v1

    new-instance v3, Lcom/adguard/android/ui/viewmodel/browser/a$j;

    iget-object v7, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->e:Ljava/lang/String;

    iget-object v8, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->i:Ljava/lang/String;

    const/4 v10, 0x4

    const/4 v11, 0x0

    const/4 v9, 0x0

    move-object v6, v3

    invoke-direct/range {v6 .. v11}, Lcom/adguard/android/ui/viewmodel/browser/a$j;-><init>(Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/h;)V

    invoke-virtual {v1, v3}, LC5/b;->e(Ljava/lang/Object;)V

    .line 13
    iget-object v1, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-virtual {v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->i0()Lg5/l;

    move-result-object v1

    iget-object v3, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v3}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->j(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LC5/b;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 14
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v1

    iget-object v3, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->e:Ljava/lang/String;

    iget-object v4, v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$E;->i:Ljava/lang/String;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " or open existing tab\' processed"

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LC3/a;->debug(Ljava/lang/String;)V

    return-void
.end method
