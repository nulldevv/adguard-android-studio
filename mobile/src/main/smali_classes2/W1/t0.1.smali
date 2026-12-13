.class public final synthetic LW1/t0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/core/view/OnApplyWindowInsetsListener;


# instance fields
.field public final synthetic a:Landroid/widget/Button;

.field public final synthetic b:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public final synthetic c:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

.field public final synthetic d:I

.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/Button;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;ILcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW1/t0;->a:Landroid/widget/Button;

    .line 5
    .line 6
    iput-object p2, p0, LW1/t0;->b:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 7
    .line 8
    iput-object p3, p0, LW1/t0;->c:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 9
    .line 10
    iput p4, p0, LW1/t0;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LW1/t0;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;
    .locals 7

    .line 1
    iget-object v0, p0, LW1/t0;->a:Landroid/widget/Button;

    .line 2
    .line 3
    iget-object v1, p0, LW1/t0;->b:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 4
    .line 5
    iget-object v2, p0, LW1/t0;->c:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 6
    .line 7
    iget v3, p0, LW1/t0;->d:I

    .line 8
    .line 9
    iget-object v4, p0, LW1/t0;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    move-object v6, p2

    .line 13
    invoke-static/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;->B(Landroid/widget/Button;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;ILcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
