.class public final synthetic LT3/m;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# instance fields
.field public final synthetic e:Landroid/view/View;

.field public final synthetic i:Landroid/graphics/Rect;

.field public final synthetic j:LT3/l;

.field public final synthetic k:LT3/l;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;Landroid/graphics/Rect;LT3/l;LT3/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT3/m;->e:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, LT3/m;->i:Landroid/graphics/Rect;

    .line 7
    .line 8
    iput-object p3, p0, LT3/m;->j:LT3/l;

    .line 9
    .line 10
    iput-object p4, p0, LT3/m;->k:LT3/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onPreDraw()Z
    .locals 4

    .line 1
    iget-object v0, p0, LT3/m;->e:Landroid/view/View;

    .line 2
    .line 3
    iget-object v1, p0, LT3/m;->i:Landroid/graphics/Rect;

    .line 4
    .line 5
    iget-object v2, p0, LT3/m;->j:LT3/l;

    .line 6
    .line 7
    iget-object v3, p0, LT3/m;->k:LT3/l;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, LT3/n;->a(Landroid/view/View;Landroid/graphics/Rect;LT3/l;LT3/l;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method
