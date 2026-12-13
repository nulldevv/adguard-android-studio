.class public final Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f$a;
.super Lkotlin/jvm/internal/r;
.source "PermissionsForAutoUpdateFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/view/View;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroid/view/View;",
        "it",
        "Le7/E;",
        "a",
        "(Landroid/view/View;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/app/Activity;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f$a;->e:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f$a;->i:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;)V
    .locals 8

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lg5/k;->a:Lg5/k;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f$a;->e:Landroid/app/Activity;

    .line 9
    .line 10
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f$a;->i:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->D(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)LD1/h;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p1}, LD1/h;->e()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    const/16 v6, 0xc

    .line 21
    .line 22
    const/4 v7, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x0

    .line 25
    invoke-static/range {v1 .. v7}, Lg5/k;->F(Lg5/k;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f$a;->a(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
