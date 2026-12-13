.class public final synthetic LW4/n;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# instance fields
.field public final synthetic e:Landroid/view/View;

.field public final synthetic i:Landroid/graphics/Rect;

.field public final synthetic j:LW4/m;

.field public final synthetic k:LW4/m;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;Landroid/graphics/Rect;LW4/m;LW4/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW4/n;->e:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, LW4/n;->i:Landroid/graphics/Rect;

    .line 7
    .line 8
    iput-object p3, p0, LW4/n;->j:LW4/m;

    .line 9
    .line 10
    iput-object p4, p0, LW4/n;->k:LW4/m;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onPreDraw()Z
    .locals 4

    .line 1
    iget-object v0, p0, LW4/n;->e:Landroid/view/View;

    .line 2
    .line 3
    iget-object v1, p0, LW4/n;->i:Landroid/graphics/Rect;

    .line 4
    .line 5
    iget-object v2, p0, LW4/n;->j:LW4/m;

    .line 6
    .line 7
    iget-object v3, p0, LW4/n;->k:LW4/m;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, LW4/o;->a(Landroid/view/View;Landroid/graphics/Rect;LW4/m;LW4/m;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method
