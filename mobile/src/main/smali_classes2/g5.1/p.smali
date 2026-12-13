.class public final synthetic Lg5/p;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# instance fields
.field public final synthetic e:Landroid/view/View;

.field public final synthetic i:Landroid/graphics/Rect;

.field public final synthetic j:Lt7/a;

.field public final synthetic k:Lkotlin/jvm/internal/E;

.field public final synthetic l:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;Landroid/graphics/Rect;Lt7/a;Lkotlin/jvm/internal/E;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg5/p;->e:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, Lg5/p;->i:Landroid/graphics/Rect;

    .line 7
    .line 8
    iput-object p3, p0, Lg5/p;->j:Lt7/a;

    .line 9
    .line 10
    iput-object p4, p0, Lg5/p;->k:Lkotlin/jvm/internal/E;

    .line 11
    .line 12
    iput-object p5, p0, Lg5/p;->l:Lkotlin/jvm/functions/Function1;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onGlobalLayout()V
    .locals 5

    .line 1
    iget-object v0, p0, Lg5/p;->e:Landroid/view/View;

    .line 2
    .line 3
    iget-object v1, p0, Lg5/p;->i:Landroid/graphics/Rect;

    .line 4
    .line 5
    iget-object v2, p0, Lg5/p;->j:Lt7/a;

    .line 6
    .line 7
    iget-object v3, p0, Lg5/p;->k:Lkotlin/jvm/internal/E;

    .line 8
    .line 9
    iget-object v4, p0, Lg5/p;->l:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    invoke-static {v0, v1, v2, v3, v4}, Lg5/q;->b(Landroid/view/View;Landroid/graphics/Rect;Lt7/a;Lkotlin/jvm/internal/E;Lkotlin/jvm/functions/Function1;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
