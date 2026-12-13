.class public final Lg/t;
.super Ljava/lang/Object;
.source "ViewExtensions.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a/\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0008\u0008\u0001\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0001\u0010\u0003\u001a\u00020\u00012\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a)\u0010\u000b\u001a\u00020\u0005*\u00020\u00002\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00012\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00050\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Landroid/view/View;",
        "",
        "messageId",
        "actionId",
        "errorId",
        "Le7/E;",
        "e",
        "(Landroid/view/View;III)V",
        "clickLimit",
        "Lkotlin/Function0;",
        "payload",
        "b",
        "(Landroid/view/View;ILt7/a;)V",
        "base_mobileRelease"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static synthetic a(Lkotlin/jvm/internal/E;ILt7/a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lg/t;->d(Lkotlin/jvm/internal/E;ILt7/a;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final b(Landroid/view/View;ILt7/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "I",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "payload"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lkotlin/jvm/internal/E;

    .line 12
    .line 13
    invoke-direct {v0}, Lkotlin/jvm/internal/E;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lg/s;

    .line 17
    .line 18
    invoke-direct {v1, v0, p1, p2}, Lg/s;-><init>(Lkotlin/jvm/internal/E;ILt7/a;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public static synthetic c(Landroid/view/View;ILt7/a;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x7

    .line 6
    :cond_0
    invoke-static {p0, p1, p2}, Lg/t;->b(Landroid/view/View;ILt7/a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final d(Lkotlin/jvm/internal/E;ILt7/a;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p3, "$counter"

    .line 2
    .line 3
    invoke-static {p0, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p3, "$payload"

    .line 7
    .line 8
    invoke-static {p2, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget p3, p0, Lkotlin/jvm/internal/E;->e:I

    .line 12
    .line 13
    add-int/lit8 p3, p3, 0x1

    .line 14
    .line 15
    iput p3, p0, Lkotlin/jvm/internal/E;->e:I

    .line 16
    .line 17
    if-lt p3, p1, :cond_0

    .line 18
    .line 19
    invoke-interface {p2}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    iput p1, p0, Lkotlin/jvm/internal/E;->e:I

    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public static final e(Landroid/view/View;III)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, La5/h;

    .line 7
    .line 8
    invoke-direct {v0, p0}, La5/h;-><init>(Landroid/view/View;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, La5/b;->r(I)La5/b;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, La5/h;

    .line 16
    .line 17
    new-instance v0, Lg/t$a;

    .line 18
    .line 19
    invoke-direct {v0, p0, p3}, Lg/t$a;-><init>(Landroid/view/View;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p2, v0}, La5/e;->D(ILkotlin/jvm/functions/Function1;)La5/e;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, La5/h;

    .line 27
    .line 28
    invoke-virtual {p0}, La5/b;->y()V

    .line 29
    .line 30
    .line 31
    return-void
.end method
