.class public final Lg3/d$b;
.super Ljava/lang/Object;
.source "BaseYoutubeActivity.kt"

# interfaces
.implements Lv6/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg3/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lg3/d$b;",
        "Lv6/b;",
        "<init>",
        "(Lg3/d;)V",
        "Landroid/view/View;",
        "fullscreenView",
        "Lkotlin/Function0;",
        "Le7/E;",
        "exitFullscreen",
        "a",
        "(Landroid/view/View;Lt7/a;)V",
        "b",
        "()V",
        "adguard_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic a:Lg3/d;


# direct methods
.method public constructor <init>(Lg3/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lg3/d$b;->a:Lg3/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Lt7/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "fullscreenView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "exitFullscreen"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lg3/d$b;->a:Lg3/d;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-static {p2, v0}, Lg3/d;->G(Lg3/d;Z)V

    .line 15
    .line 16
    .line 17
    iget-object p2, p0, Lg3/d$b;->a:Lg3/d;

    .line 18
    .line 19
    invoke-static {p2}, Lg3/d;->v(Lg3/d;)Lg3/e;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p2}, Lg3/e;->a()V

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, Lg3/d$b;->a:Lg3/d;

    .line 27
    .line 28
    invoke-static {p2}, Lg3/d;->y(Lg3/d;)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    if-eqz p2, :cond_0

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    const/4 v2, 0x0

    .line 36
    invoke-static {p2, v1, v0, v2}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    iget-object p2, p0, Lg3/d$b;->a:Lg3/d;

    .line 40
    .line 41
    invoke-static {p2}, Lg3/d;->w(Lg3/d;)Landroid/widget/FrameLayout;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    if-eqz p2, :cond_1

    .line 46
    .line 47
    invoke-static {p2}, LW4/r;->c(Landroid/view/View;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    iget-object p2, p0, Lg3/d$b;->a:Lg3/d;

    .line 51
    .line 52
    invoke-static {p2}, Lg3/d;->w(Lg3/d;)Landroid/widget/FrameLayout;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    if-eqz p2, :cond_2

    .line 57
    .line 58
    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 59
    .line 60
    .line 61
    :cond_2
    iget-object p1, p0, Lg3/d$b;->a:Lg3/d;

    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/app/Activity;->getRequestedOrientation()I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_3

    .line 68
    .line 69
    iget-object p1, p0, Lg3/d$b;->a:Lg3/d;

    .line 70
    .line 71
    const/4 p2, 0x6

    .line 72
    invoke-virtual {p1, p2}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 73
    .line 74
    .line 75
    :cond_3
    return-void
.end method

.method public b()V
    .locals 4

    .line 1
    iget-object v0, p0, Lg3/d$b;->a:Lg3/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lg3/d;->G(Lg3/d;Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lg3/d$b;->a:Lg3/d;

    .line 8
    .line 9
    invoke-static {v0}, Lg3/d;->v(Lg3/d;)Lg3/e;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lg3/e;->b()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lg3/d$b;->a:Lg3/d;

    .line 17
    .line 18
    invoke-static {v0}, Lg3/d;->y(Lg3/d;)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-static {v0}, LW4/r;->c(Landroid/view/View;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object v0, p0, Lg3/d$b;->a:Lg3/d;

    .line 28
    .line 29
    invoke-static {v0}, Lg3/d;->w(Lg3/d;)Landroid/widget/FrameLayout;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    const/4 v2, 0x1

    .line 36
    const/4 v3, 0x0

    .line 37
    invoke-static {v0, v1, v2, v3}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    iget-object v0, p0, Lg3/d$b;->a:Lg3/d;

    .line 41
    .line 42
    invoke-static {v0}, Lg3/d;->w(Lg3/d;)Landroid/widget/FrameLayout;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 49
    .line 50
    .line 51
    :cond_2
    iget-object v0, p0, Lg3/d$b;->a:Lg3/d;

    .line 52
    .line 53
    invoke-virtual {v0}, Landroid/app/Activity;->getRequestedOrientation()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    const/4 v1, 0x4

    .line 58
    if-eq v0, v1, :cond_3

    .line 59
    .line 60
    iget-object v0, p0, Lg3/d$b;->a:Lg3/d;

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 63
    .line 64
    .line 65
    :cond_3
    return-void
.end method
