.class public final Lcom/adguard/mobile/multikit/common/ui/stories/b$c;
.super Lkotlin/jvm/internal/r;
.source "StoryGroupFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/stories/b;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "content",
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
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/stories/b;

.field public final synthetic i:Lc5/h;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/stories/b;Lc5/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$c;->e:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$c;->i:Lc5/h;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Le5/e;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$c;->e:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/b;->C(Lcom/adguard/mobile/multikit/common/ui/stories/b;)Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1}, Le5/e;->a()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$c;->e:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 14
    .line 15
    invoke-static {v1}, Lcom/adguard/mobile/multikit/common/ui/stories/b;->z(Lcom/adguard/mobile/multikit/common/ui/stories/b;)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-static {p1, v1}, Lf7/q;->o0(Ljava/util/List;I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Le5/a;

    .line 24
    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1}, Le5/a;->a()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    :goto_0
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->setSegmentsCount(I)V

    .line 40
    .line 41
    .line 42
    :cond_1
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$c;->e:Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 43
    .line 44
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/b$c;->i:Lc5/h;

    .line 45
    .line 46
    invoke-interface {v0}, Lc5/h;->a()Landroidx/lifecycle/LiveData;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Landroidx/lifecycle/LiveData;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Le5/c;

    .line 55
    .line 56
    invoke-static {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/b;->D(Lcom/adguard/mobile/multikit/common/ui/stories/b;Le5/c;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Le5/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/b$c;->a(Le5/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
