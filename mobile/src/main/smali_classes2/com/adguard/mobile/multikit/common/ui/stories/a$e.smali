.class public final Lcom/adguard/mobile/multikit/common/ui/stories/a$e;
.super Lkotlin/jvm/internal/r;
.source "DefaultStoriesPlayer.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/stories/a;->I(Ld5/a;)V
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
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/stories/a;

.field public final synthetic i:J

.field public final synthetic j:Ld5/a;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/stories/a;JLd5/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/a$e;->e:Lcom/adguard/mobile/multikit/common/ui/stories/a;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/a$e;->i:J

    .line 4
    .line 5
    iput-object p4, p0, Lcom/adguard/mobile/multikit/common/ui/stories/a$e;->j:Ld5/a;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/a$e;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/a$e;->e:Lcom/adguard/mobile/multikit/common/ui/stories/a;

    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/a;->p(Lcom/adguard/mobile/multikit/common/ui/stories/a;)J

    move-result-wide v0

    iget-wide v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/a$e;->i:J

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/a$e;->e:Lcom/adguard/mobile/multikit/common/ui/stories/a;

    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/a;->o(Lcom/adguard/mobile/multikit/common/ui/stories/a;)Lcom/adguard/mobile/multikit/common/ui/stories/c;

    move-result-object v0

    sget-object v1, Lcom/adguard/mobile/multikit/common/ui/stories/c$e;->a:Lcom/adguard/mobile/multikit/common/ui/stories/c$e;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/a$e;->e:Lcom/adguard/mobile/multikit/common/ui/stories/a;

    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/a;->b()Lg5/l;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/a$e;->j:Ld5/a;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
