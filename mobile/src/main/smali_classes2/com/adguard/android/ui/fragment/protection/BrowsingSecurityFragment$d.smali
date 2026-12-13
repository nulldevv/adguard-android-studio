.class public final Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$d;
.super Lkotlin/jvm/internal/r;
.source "BrowsingSecurityFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->M(LJ5/b;)LJ5/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Object;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "it",
        "Le7/E;",
        "invoke",
        "(Ljava/lang/Object;)V",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$d;->e:Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$d;->invoke(Ljava/lang/Object;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)V
    .locals 7

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v1, Lh5/a;->a:Lh5/a;

    .line 3
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$d;->e:Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->D(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)Landroid/view/View;

    move-result-object p1

    filled-new-array {p1}, [Landroid/view/View;

    move-result-object v2

    .line 4
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$d;->e:Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->C(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    move-result-object p1

    const/4 v0, 0x1

    new-array v4, v0, [Landroid/view/View;

    const/4 v0, 0x0

    aput-object p1, v4, v0

    .line 5
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$d$a;

    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$d;->e:Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;

    invoke-direct {v6, p1}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$d$a;-><init>(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)V

    const/4 v3, 0x1

    const/4 v5, 0x1

    invoke-virtual/range {v1 .. v6}, Lh5/a;->o([Landroid/view/View;Z[Landroid/view/View;ZLt7/a;)Landroid/animation/Animator;

    return-void
.end method
