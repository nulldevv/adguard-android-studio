.class public final Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$U;
.super Lkotlin/jvm/internal/r;
.source "BrowserViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->k1(Ljava/lang/String;Ljava/lang/String;)V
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

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$U;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$U;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$U;->j:Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$U;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$U;->e:Ljava/lang/String;

    if-nez v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$U;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->n(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LK2/c;

    move-result-object v0

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$U;->i:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->y(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Ljava/util/HashMap;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$U;->e:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LK2/d;

    :goto_0
    if-nez v0, :cond_1

    .line 5
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$U;->e:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Cannot find assistant for session "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LC3/a;->warn(Ljava/lang/String;)V

    return-void

    .line 6
    :cond_1
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$U;->j:Ljava/lang/String;

    invoke-virtual {v0, v1}, LK2/d;->q(Ljava/lang/String;)V

    return-void
.end method
