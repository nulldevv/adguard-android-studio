.class public final synthetic Ld2/s;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/core/view/OnApplyWindowInsetsListener;


# instance fields
.field public final synthetic a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

.field public final synthetic b:I

.field public final synthetic c:Landroid/widget/Button;

.field public final synthetic d:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;


# direct methods
.method public synthetic constructor <init>(Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;ILandroid/widget/Button;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ld2/s;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 5
    .line 6
    iput p2, p0, Ld2/s;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Ld2/s;->c:Landroid/widget/Button;

    .line 9
    .line 10
    iput-object p4, p0, Ld2/s;->d:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 11
    .line 12
    iput-object p5, p0, Ld2/s;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;
    .locals 7

    .line 1
    iget-object v0, p0, Ld2/s;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 2
    .line 3
    iget v1, p0, Ld2/s;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Ld2/s;->c:Landroid/widget/Button;

    .line 6
    .line 7
    iget-object v3, p0, Ld2/s;->d:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 8
    .line 9
    iget-object v4, p0, Ld2/s;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    move-object v6, p2

    .line 13
    invoke-static/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->B(Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;ILandroid/widget/Button;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
