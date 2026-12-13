.class public final synthetic Lg5/n;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/core/view/OnApplyWindowInsetsListener;


# instance fields
.field public final synthetic a:Lg5/q;

.field public final synthetic b:I

.field public final synthetic c:Z

.field public final synthetic d:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Lg5/q;IZLandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg5/n;->a:Lg5/q;

    .line 5
    .line 6
    iput p2, p0, Lg5/n;->b:I

    .line 7
    .line 8
    iput-boolean p3, p0, Lg5/n;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lg5/n;->d:Landroid/view/View;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;
    .locals 6

    .line 1
    iget-object v0, p0, Lg5/n;->a:Lg5/q;

    .line 2
    .line 3
    iget v1, p0, Lg5/n;->b:I

    .line 4
    .line 5
    iget-boolean v2, p0, Lg5/n;->c:Z

    .line 6
    .line 7
    iget-object v3, p0, Lg5/n;->d:Landroid/view/View;

    .line 8
    .line 9
    move-object v4, p1

    .line 10
    move-object v5, p2

    .line 11
    invoke-static/range {v0 .. v5}, Lg5/q;->c(Lg5/q;IZLandroid/view/View;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
