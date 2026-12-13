.class public final LH5/c$a$b;
.super Landroid/widget/FrameLayout;
.source "WebViewYouTubePlayer.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH5/c$a;->onShowCustomView(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "H5/c$a$b",
        "Landroid/widget/FrameLayout;",
        "",
        "hasFocus",
        "Lm6/E;",
        "dispatchWindowFocusChanged",
        "(Z)V",
        "",
        "visibility",
        "dispatchWindowVisibilityChanged",
        "(I)V",
        "core_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LH5/c;


# direct methods
.method public constructor <init>(LH5/c;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH5/c$a$b;->e:LH5/c;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public dispatchWindowFocusChanged(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LH5/c$a$b;->e:LH5/c;

    .line 2
    .line 3
    invoke-virtual {v0}, LH5/c;->f()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->dispatchWindowFocusChanged(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public dispatchWindowVisibilityChanged(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LH5/c$a$b;->e:LH5/c;

    .line 2
    .line 3
    invoke-virtual {v0}, LH5/c;->f()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x4

    .line 14
    if-ne p1, v0, :cond_1

    .line 15
    .line 16
    :cond_0
    return-void

    .line 17
    :cond_1
    invoke-super {p0, p1}, Landroid/view/View;->dispatchWindowVisibilityChanged(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
