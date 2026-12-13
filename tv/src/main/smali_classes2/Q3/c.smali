.class public final synthetic LQ3/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/core/view/OnApplyWindowInsetsListener;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/D;

.field public final synthetic b:LQ3/d;

.field public final synthetic c:Lkotlin/jvm/internal/F;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/D;LQ3/d;Lkotlin/jvm/internal/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQ3/c;->a:Lkotlin/jvm/internal/D;

    .line 5
    .line 6
    iput-object p2, p0, LQ3/c;->b:LQ3/d;

    .line 7
    .line 8
    iput-object p3, p0, LQ3/c;->c:Lkotlin/jvm/internal/F;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;
    .locals 3

    .line 1
    iget-object v0, p0, LQ3/c;->a:Lkotlin/jvm/internal/D;

    .line 2
    .line 3
    iget-object v1, p0, LQ3/c;->b:LQ3/d;

    .line 4
    .line 5
    iget-object v2, p0, LQ3/c;->c:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1, p2}, LQ3/d;->j(Lkotlin/jvm/internal/D;LQ3/d;Lkotlin/jvm/internal/F;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
