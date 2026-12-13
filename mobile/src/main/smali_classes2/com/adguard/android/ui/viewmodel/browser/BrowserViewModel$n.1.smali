.class public final Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$n;
.super Lkotlin/jvm/internal/r;
.source "BrowserViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->b0(Ljava/lang/String;Z)V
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

.field public final synthetic i:Z

.field public final synthetic j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$n;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$n;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$n;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$n;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$n;->e:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Request \'close tab for session "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' received"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 3
    iget-boolean v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$n;->i:Z

    if-eqz v0, :cond_0

    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$n;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$n;->e:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->B(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)Z

    move-result v0

    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$n;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$n;->e:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->C(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)Z

    move-result v0

    :goto_0
    if-nez v0, :cond_1

    return-void

    .line 6
    :cond_1
    iget-boolean v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$n;->i:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$n;->j:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->K(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V

    .line 7
    :cond_2
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->o()LC3/a;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$n;->e:Ljava/lang/String;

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
