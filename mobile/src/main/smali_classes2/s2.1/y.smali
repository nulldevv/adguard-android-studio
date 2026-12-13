.class public final Ls2/y;
.super LZ4/k;
.source "WatchVideosAdFreeStoryFragment.kt"

# interfaces
.implements Ls2/t;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J+\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Ls2/y;",
        "LZ4/k;",
        "Ls2/t;",
        "<init>",
        "()V",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Landroid/view/View;",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "Lz/e;",
        "j",
        "Lz/e;",
        "w",
        "()Lz/e;",
        "page",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final j:Lz/e;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LZ4/k;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lz/e;->WatchVideosAdFreeStory:Lz/e;

    .line 5
    .line 6
    iput-object v0, p0, Ls2/y;->j:Lz/e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public b(Landroidx/lifecycle/LifecycleOwner;Lm3/e;LJ3/k;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Ls2/t$a;->c(Ls2/t;Landroidx/lifecycle/LifecycleOwner;Lm3/e;LJ3/k;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public c()LJ3/k;
    .locals 1

    .line 1
    invoke-static {p0}, Ls2/t$a;->a(Ls2/t;)LJ3/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic d()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls2/y;->w()Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public i(LM5/a;LJ3/k;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Ls2/t$a;->b(Ls2/t;LM5/a;LJ3/k;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Le/g;->s2:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string p2, "inflate(...)"

    .line 14
    .line 15
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object p1
.end method

.method public w()Lz/e;
    .locals 1

    .line 1
    iget-object v0, p0, Ls2/y;->j:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method
