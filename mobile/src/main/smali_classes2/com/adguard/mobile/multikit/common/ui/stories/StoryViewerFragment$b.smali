.class public final Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;
.super Ljava/lang/Object;
.source "StoryViewerFragment.kt"

# interfaces
.implements Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->C(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "com/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b",
        "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;",
        "",
        "direction",
        "Le7/E;",
        "f",
        "(I)V",
        "a",
        "e",
        "()V",
        "c",
        "b",
        "",
        "translationY",
        "progress",
        "g",
        "(FF)V",
        "",
        "commit",
        "d",
        "(Z)V",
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
.field public final synthetic a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

.field public final synthetic b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->w(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {v1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->K()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->getAdjacentPageContainer()Landroid/widget/FrameLayout;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->z(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Landroid/widget/FrameLayout;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const/4 v1, -0x1

    .line 33
    if-ne p1, v1, :cond_1

    .line 34
    .line 35
    sget-object p1, Ld5/a;->Next:Ld5/a;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    sget-object p1, Ld5/a;->Previous:Ld5/a;

    .line 39
    .line 40
    :goto_0
    invoke-interface {v0, p1}, Lc5/h;->k(Ld5/a;)Z

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->w(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v1, Lc5/l;->PagerDrag:Lc5/l;

    .line 19
    .line 20
    invoke-interface {v0, v1}, Lc5/h;->l(Lc5/l;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public c(I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->w(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 8
    .line 9
    if-eq p1, v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    sget-object v0, Ld5/b;->SwipeBeyondBoundary:Ld5/b;

    .line 19
    .line 20
    invoke-interface {p1, v0}, Lc5/h;->i(Ld5/b;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public d(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->w(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    if-eqz p1, :cond_1

    .line 13
    .line 14
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object v0, Ld5/b;->VerticalDismiss:Ld5/b;

    .line 21
    .line 22
    invoke-interface {p1, v0}, Lc5/h;->i(Ld5/b;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-interface {p1}, Lc5/h;->e()V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method

.method public e()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->w(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->getAdjacentPageContainer()Landroid/widget/FrameLayout;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->z(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Landroid/widget/FrameLayout;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0}, Lc5/h;->e()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public f(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->w(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v1, Lc5/l;->PagerDrag:Lc5/l;

    .line 19
    .line 20
    invoke-interface {v0, v1}, Lc5/h;->l(Lc5/l;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {v0}, Lc5/h;->a()Landroidx/lifecycle/LiveData;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroidx/lifecycle/LiveData;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Le5/c;

    .line 38
    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    invoke-virtual {v0}, Le5/c;->a()Lc5/p;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    const/4 v1, -0x1

    .line 49
    if-ne p1, v1, :cond_2

    .line 50
    .line 51
    invoke-virtual {v0}, Lc5/p;->c()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    add-int/lit8 p1, p1, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    invoke-virtual {v0}, Lc5/p;->c()I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    add-int/lit8 p1, p1, -0x1

    .line 63
    .line 64
    :goto_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 65
    .line 66
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 67
    .line 68
    invoke-virtual {v1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->getAdjacentPageContainer()Landroid/widget/FrameLayout;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-static {v0, p1, v1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->A(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;ILandroid/widget/FrameLayout;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    :goto_1
    return-void
.end method

.method public g(FF)V
    .locals 0

    .line 1
    return-void
.end method
