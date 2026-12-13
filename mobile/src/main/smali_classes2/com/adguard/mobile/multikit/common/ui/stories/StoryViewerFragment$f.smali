.class public final Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$f;
.super Lkotlin/jvm/internal/r;
.source "StoryViewerFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Le5/c;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Le5/c;",
        "kotlin.jvm.PlatformType",
        "snapshot",
        "Le7/E;",
        "a",
        "(Le5/c;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

.field public final synthetic j:Lkotlin/jvm/internal/D;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Lkotlin/jvm/internal/D;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$f;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$f;->i:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$f;->j:Lkotlin/jvm/internal/D;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Le5/c;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$f;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->w(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$f;->i:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p1}, Le5/c;->b()Lcom/adguard/mobile/multikit/common/ui/stories/c;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lcom/adguard/mobile/multikit/common/ui/stories/c$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/c$b;

    .line 17
    .line 18
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$f;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$f;->i:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$f;->j:Lkotlin/jvm/internal/D;

    .line 29
    .line 30
    invoke-static {v0, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->x(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Lkotlin/jvm/internal/D;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    invoke-virtual {p1}, Le5/c;->a()Lc5/p;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$f;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 40
    .line 41
    invoke-static {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->B(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lc5/p;)V

    .line 42
    .line 43
    .line 44
    :cond_2
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Le5/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$f;->a(Le5/c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
