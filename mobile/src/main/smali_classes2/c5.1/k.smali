.class public final synthetic Lc5/k;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/core/view/OnApplyWindowInsetsListener;


# instance fields
.field public final synthetic a:Lcom/adguard/mobile/multikit/common/ui/stories/b;

.field public final synthetic b:Landroid/view/ViewGroup;


# direct methods
.method public synthetic constructor <init>(Lcom/adguard/mobile/multikit/common/ui/stories/b;Landroid/view/ViewGroup;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc5/k;->a:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 5
    .line 6
    iput-object p2, p0, Lc5/k;->b:Landroid/view/ViewGroup;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;
    .locals 2

    .line 1
    iget-object v0, p0, Lc5/k;->a:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 2
    .line 3
    iget-object v1, p0, Lc5/k;->b:Landroid/view/ViewGroup;

    .line 4
    .line 5
    invoke-static {v0, v1, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/stories/b;->x(Lcom/adguard/mobile/multikit/common/ui/stories/b;Landroid/view/ViewGroup;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
