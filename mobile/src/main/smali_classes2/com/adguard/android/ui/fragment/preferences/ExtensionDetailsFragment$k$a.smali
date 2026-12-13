.class public final Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k$a;
.super Lkotlin/jvm/internal/r;
.source "ExtensionDetailsFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->invoke()V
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
.field public final synthetic e:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LI2/u$a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;

.field public final synthetic j:LI2/u$a;

.field public final synthetic k:Landroid/view/View;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;LI2/u$a;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/u$a;",
            ">;",
            "Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;",
            "LI2/u$a;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k$a;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k$a;->i:Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k$a;->j:LI2/u$a;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k$a;->k:Landroid/view/View;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 11

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k$a;->e:LC5/b;

    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/u$a;

    if-eqz v0, :cond_1

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k$a;->i:Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k$a;->j:LI2/u$a;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k$a;->k:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, LI2/u$a;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;->G(Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;)LI2/u;

    move-result-object v0

    invoke-virtual {v2}, LI2/u$a;->b()LC/a;

    move-result-object v1

    invoke-virtual {v0, v1}, LI2/u;->l(LC/a;)V

    goto :goto_0

    .line 5
    :cond_0
    sget-object v2, Lg5/k;->a:Lg5/k;

    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    const/16 v9, 0x3c

    const/4 v10, 0x0

    const-class v4, Lcom/adguard/android/ui/activity/PromoActivity;

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v2 .. v10}, Lg5/k;->x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    :cond_1
    :goto_0
    return-void
.end method
