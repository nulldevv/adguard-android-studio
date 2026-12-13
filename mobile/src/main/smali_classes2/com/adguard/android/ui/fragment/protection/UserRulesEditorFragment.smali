.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;
.super LP1/j;
.source "UserRulesEditorFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$a;,
        Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 >2\u00020\u0001:\u0001?B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00042\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u0003J\u0013\u0010\u001e\u001a\u00020\u000b*\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008!\u0010\"\u001a\u0004\u0008#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00087\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u0010<\u00a8\u0006@"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;",
        "LP1/j;",
        "<init>",
        "()V",
        "Landroid/view/View;",
        "rootView",
        "Le7/E;",
        "J",
        "(Landroid/view/View;)V",
        "Landroid/widget/EditText;",
        "editText",
        "",
        "keyboardHeight",
        "G",
        "(Landroid/widget/EditText;I)V",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "view",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "onResume",
        "onPause",
        "onDestroyView",
        "LX2/a;",
        "H",
        "(LX2/a;)I",
        "LX2/b;",
        "m",
        "Le7/g;",
        "I",
        "()LX2/b;",
        "vm",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "n",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "input",
        "Landroid/widget/Button;",
        "o",
        "Landroid/widget/Button;",
        "saveButton",
        "Landroid/widget/TextView;",
        "p",
        "Landroid/widget/TextView;",
        "collapsedTitle",
        "Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;",
        "q",
        "Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;",
        "scrollView",
        "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;",
        "r",
        "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;",
        "collapsingView",
        "Lg5/q;",
        "s",
        "Lg5/q;",
        "softInputModeAssistant",
        "t",
        "a",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final t:Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$a;


# instance fields
.field public final m:Le7/g;

.field public n:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public o:Landroid/widget/Button;

.field public p:Landroid/widget/TextView;

.field public q:Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;

.field public r:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

.field public final s:Lg5/q;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->t:Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LP1/j;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$f;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$f;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$g;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$g;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 16
    .line 17
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$h;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$h;-><init>(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, LX2/b;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$i;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$i;-><init>(Le7/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$j;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$j;-><init>(Lt7/a;Le7/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->m:Le7/g;

    .line 47
    .line 48
    new-instance v0, Lg5/q;

    .line 49
    .line 50
    invoke-direct {v0, p0}, Lg5/q;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->s:Lg5/q;

    .line 54
    .line 55
    return-void
.end method

.method public static synthetic B(Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;ILandroid/widget/Button;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->K(Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;ILandroid/widget/Button;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;Landroid/widget/EditText;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->G(Landroid/widget/EditText;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->p:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->n:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;)Landroid/widget/Button;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->o:Landroid/widget/Button;

    .line 2
    .line 3
    return-object p0
.end method

.method private final G(Landroid/widget/EditText;I)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->isFocused()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    invoke-virtual {p1}, Landroid/widget/TextView;->getSelectionStart()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-gez v1, :cond_2

    .line 20
    .line 21
    return-void

    .line 22
    :cond_2
    invoke-virtual {v0, v1}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-virtual {v0, v1}, Landroid/text/Layout;->getLineTop(I)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-virtual {v0, v1}, Landroid/text/Layout;->getLineBottom(I)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    new-instance v1, Landroid/graphics/Rect;

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    add-int/2addr v0, p2

    .line 41
    const/4 p2, 0x0

    .line 42
    invoke-direct {v1, p2, v2, v3, v0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v1}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;)Z

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method private final J(Landroid/view/View;)V
    .locals 7

    .line 1
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->o:Landroid/widget/Button;

    .line 2
    .line 3
    if-nez v3, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->n:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 7
    .line 8
    if-nez v4, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    instance-of v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 16
    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 20
    .line 21
    :goto_0
    move-object v1, v0

    .line 22
    goto :goto_1

    .line 23
    :cond_2
    const/4 v0, 0x0

    .line 24
    goto :goto_0

    .line 25
    :goto_1
    if-nez v1, :cond_3

    .line 26
    .line 27
    return-void

    .line 28
    :cond_3
    iget v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 29
    .line 30
    new-instance v6, Ld2/s;

    .line 31
    .line 32
    move-object v0, v6

    .line 33
    move-object v5, p0

    .line 34
    invoke-direct/range {v0 .. v5}, Ld2/s;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;ILandroid/widget/Button;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;)V

    .line 35
    .line 36
    .line 37
    invoke-static {p1, v6}, Landroidx/core/view/ViewCompat;->setOnApplyWindowInsetsListener(Landroid/view/View;Landroidx/core/view/OnApplyWindowInsetsListener;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public static final K(Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;ILandroid/widget/Button;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;
    .locals 3

    .line 1
    const-string v0, "$saveButtonLp"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$saveButton"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$input"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "this$0"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "<anonymous parameter 0>"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p5, "windowInsets"

    .line 27
    .line 28
    invoke-static {p6, p5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Landroidx/core/view/WindowInsetsCompat$Type;->ime()I

    .line 32
    .line 33
    .line 34
    move-result p5

    .line 35
    invoke-virtual {p6, p5}, Landroidx/core/view/WindowInsetsCompat;->getInsets(I)Landroidx/core/graphics/Insets;

    .line 36
    .line 37
    .line 38
    move-result-object p5

    .line 39
    const-string v0, "getInsets(...)"

    .line 40
    .line 41
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-static {}, Landroidx/core/view/WindowInsetsCompat$Type;->systemBars()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-virtual {p6, v1}, Landroidx/core/view/WindowInsetsCompat;->getInsets(I)Landroidx/core/graphics/Insets;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {}, Landroidx/core/view/WindowInsetsCompat$Type;->navigationBars()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    invoke-virtual {p6, v2}, Landroidx/core/view/WindowInsetsCompat;->getInsets(I)Landroidx/core/graphics/Insets;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget v0, p5, Landroidx/core/graphics/Insets;->bottom:I

    .line 67
    .line 68
    if-lez v0, :cond_0

    .line 69
    .line 70
    iget p1, v2, Landroidx/core/graphics/Insets;->bottom:I

    .line 71
    .line 72
    sub-int/2addr v0, p1

    .line 73
    iget p1, v1, Landroidx/core/graphics/Insets;->bottom:I

    .line 74
    .line 75
    sub-int/2addr v0, p1

    .line 76
    const/4 p1, 0x0

    .line 77
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    :cond_0
    iput p1, p0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 82
    .line 83
    invoke-virtual {p2, p0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    if-eqz p0, :cond_1

    .line 91
    .line 92
    new-instance p1, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$e;

    .line 93
    .line 94
    invoke-direct {p1, p4, p5, v2}, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$e;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;Landroidx/core/graphics/Insets;Landroidx/core/graphics/Insets;)V

    .line 95
    .line 96
    .line 97
    invoke-static {p0, p1}, LW4/f;->b(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V

    .line 98
    .line 99
    .line 100
    :cond_1
    return-object p6
.end method


# virtual methods
.method public final H(LX2/a;)I
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$b;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    sget p1, Le/g;->i3:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Le7/l;

    .line 19
    .line 20
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    sget p1, Le/g;->H3:I

    .line 25
    .line 26
    :goto_0
    return p1
.end method

.method public final I()LX2/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LX2/b;

    .line 8
    .line 9
    return-object v0
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Le/g;->r2:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public onDestroyView()V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->f(Landroidx/fragment/app/Fragment;)V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->s:Lg5/q;

    .line 5
    .line 6
    invoke-virtual {v0}, Lg5/q;->p()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->s:Lg5/q;

    .line 5
    .line 6
    invoke-virtual {v0}, Lg5/q;->k()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 10

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, LP1/j;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const/4 v0, 0x0

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    const-string v1, "user_filter_mode"

    .line 17
    .line 18
    invoke-virtual {p2, v1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object p2, v0

    .line 24
    :goto_0
    instance-of v1, p2, LX2/a;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    check-cast p2, LX2/a;

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-object p2, v0

    .line 32
    :goto_1
    if-nez p2, :cond_2

    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    const/4 p2, 0x3

    .line 36
    invoke-static {p0, p1, v0, p2, v0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->b(Landroidx/fragment/app/Fragment;ZLt7/a;ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    sget v1, Le/f;->I5:I

    .line 41
    .line 42
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Landroid/widget/LinearLayout;

    .line 47
    .line 48
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->H(LX2/a;)I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    invoke-virtual {v2, v3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 61
    .line 62
    .line 63
    sget v1, Le/f;->z9:I

    .line 64
    .line 65
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    move-object v5, v1

    .line 70
    check-cast v5, Landroid/widget/TextView;

    .line 71
    .line 72
    sget v1, Le/f;->m9:I

    .line 73
    .line 74
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    move-object v6, v1

    .line 79
    check-cast v6, Landroid/widget/TextView;

    .line 80
    .line 81
    sget v1, Le/f;->E3:I

    .line 82
    .line 83
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    move-object v7, v1

    .line 88
    check-cast v7, Landroid/widget/ImageView;

    .line 89
    .line 90
    sget v1, Le/f;->V5:I

    .line 91
    .line 92
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    move-object v3, v1

    .line 97
    check-cast v3, Landroid/widget/ImageView;

    .line 98
    .line 99
    sget v1, Le/f;->u8:I

    .line 100
    .line 101
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    check-cast v1, Landroid/widget/Button;

    .line 106
    .line 107
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->o:Landroid/widget/Button;

    .line 108
    .line 109
    sget v1, Le/f;->l2:I

    .line 110
    .line 111
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    check-cast v1, Landroid/widget/TextView;

    .line 116
    .line 117
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->p:Landroid/widget/TextView;

    .line 118
    .line 119
    sget v1, Le/f;->y8:I

    .line 120
    .line 121
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    check-cast v1, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;

    .line 126
    .line 127
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->q:Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;

    .line 128
    .line 129
    sget v1, Le/f;->m2:I

    .line 130
    .line 131
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    check-cast v1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 136
    .line 137
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 138
    .line 139
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->q:Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;

    .line 140
    .line 141
    const/4 v2, 0x1

    .line 142
    if-nez v1, :cond_3

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_3
    invoke-virtual {v1, v2}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->setFastScrollEnabled(Z)V

    .line 146
    .line 147
    .line 148
    :goto_2
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->s:Lg5/q;

    .line 149
    .line 150
    invoke-static {v1, v0, v2, v0}, Lg5/q;->r(Lg5/q;Landroid/view/View;ILjava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    sget v1, Le/f;->d6:I

    .line 154
    .line 155
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    check-cast v1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 160
    .line 161
    if-eqz v1, :cond_5

    .line 162
    .line 163
    invoke-virtual {v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    if-nez v0, :cond_4

    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_4
    const/4 v2, 0x6

    .line 171
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setMinLines(I)V

    .line 172
    .line 173
    .line 174
    :goto_3
    move-object v0, v1

    .line 175
    :cond_5
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->n:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 176
    .line 177
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->I()LX2/b;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-virtual {v0}, LX2/b;->g()Lg5/l;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    const-string v2, "getViewLifecycleOwner(...)"

    .line 190
    .line 191
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$c;

    .line 195
    .line 196
    move-object v2, v9

    .line 197
    move-object v4, p0

    .line 198
    move-object v8, p1

    .line 199
    invoke-direct/range {v2 .. v8}, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$c;-><init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/view/View;)V

    .line 200
    .line 201
    .line 202
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$d;

    .line 203
    .line 204
    invoke-direct {v2, v9}, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$d;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v0, v1, v2}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 208
    .line 209
    .line 210
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->J(Landroid/view/View;)V

    .line 211
    .line 212
    .line 213
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 214
    .line 215
    if-eqz p1, :cond_6

    .line 216
    .line 217
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 218
    .line 219
    sget v1, Le/f;->l2:I

    .line 220
    .line 221
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    invoke-static {v1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    sget v2, Le/f;->I5:I

    .line 238
    .line 239
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    sget v3, Le/f;->m9:I

    .line 244
    .line 245
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    filled-new-array {v2, v3}, [Ljava/lang/Integer;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    invoke-static {v0, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    invoke-static {v0}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    invoke-virtual {p1, v1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i(Ljava/util/Map;Ljava/util/Map;)V

    .line 266
    .line 267
    .line 268
    :cond_6
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;->I()LX2/b;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    invoke-virtual {p1, p2}, LX2/b;->j(LX2/a;)V

    .line 273
    .line 274
    .line 275
    return-void
.end method
