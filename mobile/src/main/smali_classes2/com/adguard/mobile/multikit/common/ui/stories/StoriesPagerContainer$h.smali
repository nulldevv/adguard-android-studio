.class public final Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$h;
.super Lkotlin/jvm/internal/r;
.source "StoriesPagerContainer.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->C(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$h;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$h;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$h;->e:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->j(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    invoke-interface {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;->d(Z)V

    :cond_0
    return-void
.end method
