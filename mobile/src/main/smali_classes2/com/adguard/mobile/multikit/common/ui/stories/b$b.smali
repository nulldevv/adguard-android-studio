.class public final Lcom/adguard/mobile/multikit/common/ui/stories/b$b;
.super Ljava/lang/Object;
.source "StoryGroupFragment.kt"

# interfaces
.implements Lc5/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/stories/b;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0004\u00a8\u0006\u0008"
    }
    d2 = {
        "com/adguard/mobile/multikit/common/ui/stories/b$b",
        "Lc5/q;",
        "Le7/E;",
        "b",
        "()V",
        "d",
        "a",
        "c",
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
.field public final synthetic a:Lcom/adguard/mobile/multikit/common/ui/stories/b;

.field public final synthetic b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/stories/b;Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/b;->A(Lcom/adguard/mobile/multikit/common/ui/stories/b;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;

    .line 16
    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/b;->B(Lcom/adguard/mobile/multikit/common/ui/stories/b;)Lc5/h;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    sget-object v1, Lc5/l;->UserLongPress:Lc5/l;

    .line 28
    .line 29
    invoke-interface {v0, v1}, Lc5/h;->l(Lc5/l;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/b;->A(Lcom/adguard/mobile/multikit/common/ui/stories/b;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;

    .line 16
    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/b;->B(Lcom/adguard/mobile/multikit/common/ui/stories/b;)Lc5/h;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-interface {v0}, Lc5/h;->previous()V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public c()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/b;->A(Lcom/adguard/mobile/multikit/common/ui/stories/b;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;

    .line 16
    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/b;->B(Lcom/adguard/mobile/multikit/common/ui/stories/b;)Lc5/h;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    sget-object v1, Lc5/l;->UserLongPress:Lc5/l;

    .line 28
    .line 29
    invoke-interface {v0, v1}, Lc5/h;->j(Lc5/l;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public d()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/b;->A(Lcom/adguard/mobile/multikit/common/ui/stories/b;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;

    .line 16
    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/b;->B(Lcom/adguard/mobile/multikit/common/ui/stories/b;)Lc5/h;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-interface {v0}, Lc5/h;->next()V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method
