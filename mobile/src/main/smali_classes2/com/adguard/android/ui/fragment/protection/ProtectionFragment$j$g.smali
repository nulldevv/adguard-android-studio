.class public final Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$g;
.super Lkotlin/jvm/internal/r;
.source "ProtectionFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->c(LI2/U$b;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

.field public final synthetic i:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$g;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$g;->i:Landroid/view/View;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$g;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$g;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v1, Lb2/a;->a:Lb2/a;

    .line 3
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$g;->i:Landroid/view/View;

    .line 4
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$g$a;

    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$g;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    invoke-direct {v3, v4}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$g$a;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 5
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$g$b;

    iget-object v5, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$g;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    invoke-static {v5}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->H(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)LI2/U;

    move-result-object v5

    invoke-direct {v4, v5}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$g$b;-><init>(Ljava/lang/Object;)V

    .line 6
    invoke-virtual {v1, v0, v2, v3, v4}, Lb2/a;->c(Landroid/app/Activity;Landroid/view/View;Lt7/a;Lt7/a;)V

    :cond_0
    return-void
.end method
