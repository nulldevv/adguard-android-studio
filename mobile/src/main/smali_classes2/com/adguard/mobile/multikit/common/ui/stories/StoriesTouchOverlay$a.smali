.class public final Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay$a;
.super Landroid/view/GestureDetector$SimpleOnGestureListener;
.source "StoriesTouchOverlay.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay$a",
        "Landroid/view/GestureDetector$SimpleOnGestureListener;",
        "Landroid/view/MotionEvent;",
        "e",
        "Le7/E;",
        "onLongPress",
        "(Landroid/view/MotionEvent;)V",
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
.field public final synthetic a:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay$a;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/view/GestureDetector$SimpleOnGestureListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onLongPress(Landroid/view/MotionEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay$a;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->b(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;Landroid/view/MotionEvent;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay$a;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-static {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->c(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;Z)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay$a;->a:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->a(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;)Lc5/q;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    invoke-interface {p1}, Lc5/q;->a()V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method
