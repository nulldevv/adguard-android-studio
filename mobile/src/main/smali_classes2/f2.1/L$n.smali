.class public final Lf2/L$n;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/view/ConstructIEII;

.field public final synthetic i:Lf2/L;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/view/ConstructIEII;Lf2/L;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/L$n;->e:Lcom/adguard/android/ui/view/ConstructIEII;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$n;->i:Lf2/L;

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
    invoke-virtual {p0}, Lf2/L$n;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lf2/L$n;->e:Lcom/adguard/android/ui/view/ConstructIEII;

    invoke-virtual {v0}, Lcom/adguard/android/ui/view/ConstructIEII;->getText()Landroid/text/Editable;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v1, p0, Lf2/L$n;->e:Lcom/adguard/android/ui/view/ConstructIEII;

    iget-object v2, p0, Lf2/L$n;->i:Lf2/L;

    .line 3
    invoke-virtual {v1}, Lcom/adguard/android/ui/view/ConstructIEII;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/view/View;->clearFocus()V

    .line 4
    :cond_0
    invoke-static {v2}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->f(Landroidx/fragment/app/Fragment;)V

    .line 5
    invoke-virtual {v2}, Lf2/l;->I()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    move-result-object v1

    invoke-virtual {v2}, Lf2/L;->b1()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2, v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->t0(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-void
.end method
