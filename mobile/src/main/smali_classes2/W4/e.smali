.class public final synthetic LW4/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# instance fields
.field public final synthetic e:Lkotlin/jvm/functions/Function1;

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Lkotlin/jvm/internal/G;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;Landroid/view/View;Lkotlin/jvm/internal/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW4/e;->e:Lkotlin/jvm/functions/Function1;

    .line 5
    .line 6
    iput-object p2, p0, LW4/e;->i:Landroid/view/View;

    .line 7
    .line 8
    iput-object p3, p0, LW4/e;->j:Lkotlin/jvm/internal/G;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onGlobalLayout()V
    .locals 3

    .line 1
    iget-object v0, p0, LW4/e;->e:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    iget-object v1, p0, LW4/e;->i:Landroid/view/View;

    .line 4
    .line 5
    iget-object v2, p0, LW4/e;->j:Lkotlin/jvm/internal/G;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, LW4/f;->a(Lkotlin/jvm/functions/Function1;Landroid/view/View;Lkotlin/jvm/internal/G;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
