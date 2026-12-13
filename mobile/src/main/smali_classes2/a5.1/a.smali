.class public final synthetic La5/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/core/view/OnApplyWindowInsetsListener;


# instance fields
.field public final synthetic a:La5/b;

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(La5/b;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La5/a;->a:La5/b;

    .line 5
    .line 6
    iput-object p2, p0, La5/a;->b:Landroid/view/View;

    .line 7
    .line 8
    iput p3, p0, La5/a;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;
    .locals 3

    .line 1
    iget-object v0, p0, La5/a;->a:La5/b;

    .line 2
    .line 3
    iget-object v1, p0, La5/a;->b:Landroid/view/View;

    .line 4
    .line 5
    iget v2, p0, La5/a;->c:I

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1, p2}, La5/b;->c(La5/b;Landroid/view/View;ILandroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
