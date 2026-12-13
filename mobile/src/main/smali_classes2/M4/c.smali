.class public final LM4/c;
.super Ljava/lang/Object;
.source "PopupRecyclerImpl.kt"

# interfaces
.implements LM4/d;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0017R\u0014\u0010\u0008\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "LM4/c;",
        "LM4/d;",
        "Landroid/widget/PopupWindow;",
        "popupWindow",
        "",
        "gravity",
        "Landroid/view/View;",
        "anchor",
        "layout",
        "<init>",
        "(Landroid/widget/PopupWindow;ILandroid/view/View;Landroid/view/View;)V",
        "offsetX",
        "offsetY",
        "Le7/E;",
        "a",
        "(II)V",
        "x",
        "y",
        "b",
        "c",
        "()V",
        "Landroid/widget/PopupWindow;",
        "I",
        "Landroid/view/View;",
        "d",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Landroid/widget/PopupWindow;

.field public final b:I

.field public final c:Landroid/view/View;

.field public final d:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/widget/PopupWindow;ILandroid/view/View;Landroid/view/View;)V
    .locals 1
    .param p2    # I
        .annotation build Landroidx/annotation/GravityInt;
        .end annotation
    .end param

    .line 1
    const-string v0, "popupWindow"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "anchor"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "layout"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LM4/c;->a:Landroid/widget/PopupWindow;

    .line 20
    .line 21
    iput p2, p0, LM4/c;->b:I

    .line 22
    .line 23
    iput-object p3, p0, LM4/c;->c:Landroid/view/View;

    .line 24
    .line 25
    iput-object p4, p0, LM4/c;->d:Landroid/view/View;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public a(II)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LM4/c;->c()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM4/c;->a:Landroid/widget/PopupWindow;

    .line 5
    .line 6
    iget-object v1, p0, LM4/c;->c:Landroid/view/View;

    .line 7
    .line 8
    iget-object v2, p0, LM4/c;->d:Landroid/view/View;

    .line 9
    .line 10
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    sub-int/2addr p2, v2

    .line 15
    iget-object v2, p0, LM4/c;->c:Landroid/view/View;

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    sub-int/2addr p2, v2

    .line 22
    iget v2, p0, LM4/c;->b:I

    .line 23
    .line 24
    invoke-virtual {v0, v1, p1, p2, v2}, Landroid/widget/PopupWindow;->showAsDropDown(Landroid/view/View;III)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public b(II)V
    .locals 3

    .line 1
    iget-object v0, p0, LM4/c;->c:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sub-int/2addr v0, p2

    .line 8
    iget-object v1, p0, LM4/c;->d:Landroid/view/View;

    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    sub-int/2addr v0, v1

    .line 15
    if-gez v0, :cond_0

    .line 16
    .line 17
    iget-object p2, p0, LM4/c;->d:Landroid/view/View;

    .line 18
    .line 19
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    neg-int p2, p2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, LM4/c;->c:Landroid/view/View;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    sub-int/2addr p2, v0

    .line 32
    :goto_0
    invoke-virtual {p0}, LM4/c;->c()V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, LM4/c;->a:Landroid/widget/PopupWindow;

    .line 36
    .line 37
    iget-object v1, p0, LM4/c;->c:Landroid/view/View;

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    invoke-virtual {v0, v1, p1, p2, v2}, Landroid/widget/PopupWindow;->showAsDropDown(Landroid/view/View;III)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final c()V
    .locals 2

    .line 1
    iget-object v0, p0, LM4/c;->a:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->getContentView()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getContentView(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LW4/r;->c(Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LM4/c;->a:Landroid/widget/PopupWindow;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->getContentView()Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/high16 v1, 0x3f800000    # 1.0f

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
