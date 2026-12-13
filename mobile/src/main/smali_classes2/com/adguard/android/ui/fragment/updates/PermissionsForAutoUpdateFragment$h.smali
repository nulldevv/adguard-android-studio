.class public final Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h;
.super Lkotlin/jvm/internal/r;
.source "PermissionsForAutoUpdateFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->Q()V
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
.field public final synthetic e:Landroid/widget/LinearLayout;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;

.field public final synthetic j:Landroidx/fragment/app/FragmentActivity;


# direct methods
.method public constructor <init>(Landroid/widget/LinearLayout;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;Landroidx/fragment/app/FragmentActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h;->e:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h;->i:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h;->j:Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h;->invoke(Ljava/lang/Object;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)V
    .locals 9

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h;->e:Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 3
    sget-object v0, Lh5/a;->a:Lh5/a;

    .line 4
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h;->i:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->F(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    move-result-object p1

    const/4 v1, 0x1

    new-array v2, v1, [Landroid/view/View;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    .line 5
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h;->e:Landroid/widget/LinearLayout;

    new-array v4, v1, [Landroid/view/View;

    aput-object p1, v4, v3

    .line 6
    new-instance v5, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h$a;

    iget-object p1, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h;->i:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;

    invoke-direct {v5, p1}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h$a;-><init>(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)V

    const/16 v6, 0xa

    const/4 v7, 0x0

    const/4 p1, 0x0

    const/4 v8, 0x0

    move-object v1, v2

    move v2, p1

    move-object v3, v4

    move v4, v8

    invoke-static/range {v0 .. v7}, Lh5/a;->r(Lh5/a;[Landroid/view/View;Z[Landroid/view/View;ZLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 7
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h;->e:Landroid/widget/LinearLayout;

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h;->i:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;

    sget v1, Le/g;->S3:I

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h;->j:Landroidx/fragment/app/FragmentActivity;

    sget-object v3, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;->Alarm:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;

    invoke-static {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->H(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;ILandroid/app/Activity;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 8
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h;->e:Landroid/widget/LinearLayout;

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h;->i:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;

    sget v1, Le/g;->T3:I

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h;->j:Landroidx/fragment/app/FragmentActivity;

    sget-object v3, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;->Battery:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;

    invoke-static {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->H(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;ILandroid/app/Activity;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-void
.end method
