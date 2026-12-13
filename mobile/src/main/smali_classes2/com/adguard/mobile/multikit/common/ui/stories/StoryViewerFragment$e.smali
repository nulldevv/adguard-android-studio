.class public final Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;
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
        "Le5/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Le5/e;",
        "kotlin.jvm.PlatformType",
        "it",
        "Le7/E;",
        "a",
        "(Le5/e;)V"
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
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;->i:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;->j:Lkotlin/jvm/internal/D;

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
.method public final a(Le5/e;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->w(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;->i:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 8
    .line 9
    if-eq p1, v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {p1}, Lc5/h;->a()Landroidx/lifecycle/LiveData;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroidx/lifecycle/LiveData;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Le5/c;

    .line 27
    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    invoke-virtual {p1}, Le5/c;->b()Lcom/adguard/mobile/multikit/common/ui/stories/c;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget-object v1, Lcom/adguard/mobile/multikit/common/ui/stories/c$b;->a:Lcom/adguard/mobile/multikit/common/ui/stories/c$b;

    .line 36
    .line 37
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 44
    .line 45
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;->i:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 46
    .line 47
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;->j:Lkotlin/jvm/internal/D;

    .line 48
    .line 49
    invoke-static {p1, v0, v1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->x(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Lkotlin/jvm/internal/D;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_2
    invoke-virtual {p1}, Le5/c;->a()Lc5/p;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-nez p1, :cond_3

    .line 58
    .line 59
    return-void

    .line 60
    :cond_3
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 61
    .line 62
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->y(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 66
    .line 67
    invoke-virtual {p1}, Lc5/p;->c()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;->i:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 72
    .line 73
    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->getCurrentPageContainer()Landroid/widget/FrameLayout;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-static {v0, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->A(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;ILandroid/widget/FrameLayout;)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 81
    .line 82
    invoke-static {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->B(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lc5/p;)V

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;

    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-interface {p1}, Lc5/h;->start()V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Le5/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;->a(Le5/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
