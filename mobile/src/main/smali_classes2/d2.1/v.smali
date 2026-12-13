.class public final synthetic Ld2/v;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements LD4/i;


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ld2/v;->a:Landroid/app/Activity;

    .line 5
    .line 6
    iput-object p2, p0, Ld2/v;->b:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;Ly4/d;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ld2/v;->a:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v1, p0, Ld2/v;->b:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 4
    .line 5
    check-cast p2, Ly4/p;

    .line 6
    .line 7
    invoke-static {v0, v1, p1, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->C(Landroid/app/Activity;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;Ly4/p;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
