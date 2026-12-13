.class public final Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;
.super Lkotlin/jvm/internal/r;
.source "BrowserViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->N0(Ljava/lang/String;Z)V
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

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->j:Z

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 15

    .line 2
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->e:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Request \'open new tab for input "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' received"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->h(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->e(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v0

    .line 6
    new-instance v1, Ls1/d;

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-string v6, ""

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-object v4, v1

    move-object v5, v0

    invoke-direct/range {v4 .. v14}, Ls1/d;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lv2/k;ZZLH0/a;Ljava/lang/Integer;Z)V

    .line 7
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Ljava/util/HashMap;

    move-result-object v2

    new-instance v12, LK2/g;

    iget-object v4, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v4}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->k(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Landroid/content/Context;

    move-result-object v5

    iget-object v4, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v4}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->t(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LO0/a;

    move-result-object v8

    iget-object v4, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v4}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->i(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lv2/c;

    move-result-object v9

    iget-object v4, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v4}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->x(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lv2/A;

    move-result-object v10

    iget-object v4, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v4}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->z(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lm3/N;

    move-result-object v11

    move-object v4, v12

    move-object v6, v1

    move-object v7, v0

    invoke-direct/range {v4 .. v11}, LK2/g;-><init>(Landroid/content/Context;Ls1/d;Ljava/lang/String;LO0/a;Lv2/c;Lv2/A;Lm3/N;)V

    invoke-interface {v2, v0, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->p(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Ljava/util/ArrayList;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v2, v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->P(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ls1/d;)V

    .line 10
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->j(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LC5/b;

    move-result-object v1

    new-instance v2, Lcom/adguard/android/ui/viewmodel/browser/a$j;

    iget-object v4, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->e:Ljava/lang/String;

    iget-boolean v5, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->j:Z

    invoke-direct {v2, v0, v4, v5}, Lcom/adguard/android/ui/viewmodel/browser/a$j;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    invoke-virtual {v1, v2}, LC5/b;->e(Ljava/lang/Object;)V

    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-virtual {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->i0()Lg5/l;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->j(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LC5/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 12
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$C;->e:Ljava/lang/String;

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
