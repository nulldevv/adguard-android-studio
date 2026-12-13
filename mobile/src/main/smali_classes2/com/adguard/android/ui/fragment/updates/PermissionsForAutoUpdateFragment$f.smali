.class public final Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f;
.super Lkotlin/jvm/internal/r;
.source "PermissionsForAutoUpdateFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->P(Landroid/app/Activity;Landroid/view/View;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;Landroid/view/View;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f;->e:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f;->j:Landroid/app/Activity;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 10

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f;->e:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->G(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)LI2/O;

    move-result-object v0

    const-wide/16 v1, 0x0

    const/4 v3, 0x1

    const/4 v4, 0x0

    invoke-static {v0, v1, v2, v3, v4}, LI2/O;->f(LI2/O;JILjava/lang/Object;)Lm3/H;

    .line 3
    new-instance v0, La5/h;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f;->i:Landroid/view/View;

    invoke-direct {v0, v1}, La5/h;-><init>(Landroid/view/View;)V

    .line 4
    sget v1, Le/e;->d1:I

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {v0, v1, v3, v2, v4}, La5/j$a;->b(La5/j;IZILjava/lang/Object;)La5/j;

    move-result-object v0

    check-cast v0, La5/h;

    .line 5
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f;->e:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;

    sget v5, Le/l;->Rg:I

    new-array v6, v3, [Ljava/lang/Object;

    const/4 v8, 0x4

    const/4 v9, 0x0

    const/4 v7, 0x0

    invoke-static/range {v4 .. v9}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f$a;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f;->j:Landroid/app/Activity;

    iget-object v4, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f;->e:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;

    invoke-direct {v2, v3, v4}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f$a;-><init>(Landroid/app/Activity;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)V

    invoke-virtual {v0, v1, v2}, La5/e;->E(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)La5/e;

    move-result-object v0

    check-cast v0, La5/h;

    .line 6
    sget v1, Le/l;->Qg:I

    invoke-virtual {v0, v1}, La5/b;->r(I)La5/b;

    move-result-object v0

    check-cast v0, La5/h;

    .line 7
    invoke-virtual {v0}, La5/b;->y()V

    return-void
.end method
