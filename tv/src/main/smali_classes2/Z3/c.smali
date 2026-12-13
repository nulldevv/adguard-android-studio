.class public final synthetic LZ3/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/core/view/OnApplyWindowInsetsListener;


# instance fields
.field public final synthetic a:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;


# direct methods
.method public synthetic constructor <init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ3/c;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;
    .locals 1

    .line 1
    iget-object v0, p0, LZ3/c;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->c(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
