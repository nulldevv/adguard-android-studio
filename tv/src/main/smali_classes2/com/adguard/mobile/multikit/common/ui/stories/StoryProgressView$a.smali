.class public final Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a;
.super Ljava/lang/Object;
.source "StoryProgressView.kt"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "com/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a",
        "Ljava/lang/Runnable;",
        "Lm6/E;",
        "run",
        "()V",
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
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->a(Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->b(Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;

    .line 21
    .line 22
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->a(Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;

    .line 29
    .line 30
    invoke-virtual {v0, p0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method
