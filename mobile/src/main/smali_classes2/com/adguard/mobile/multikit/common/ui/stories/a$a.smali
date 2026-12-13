.class public final Lcom/adguard/mobile/multikit/common/ui/stories/a$a;
.super Lkotlin/jvm/internal/r;
.source "DefaultStoriesPlayer.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/stories/a;->z(J)V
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
.field public final synthetic e:J

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/stories/a;


# direct methods
.method public constructor <init>(JLcom/adguard/mobile/multikit/common/ui/stories/a;)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/a$a;->e:J

    .line 2
    .line 3
    iput-object p3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/a$a;->i:Lcom/adguard/mobile/multikit/common/ui/stories/a;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/a$a;->e:J

    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/a$a;->i:Lcom/adguard/mobile/multikit/common/ui/stories/a;

    invoke-static {v2}, Lcom/adguard/mobile/multikit/common/ui/stories/a;->s(Lcom/adguard/mobile/multikit/common/ui/stories/a;)J

    move-result-wide v2

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/a$a;->i:Lcom/adguard/mobile/multikit/common/ui/stories/a;

    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/a;->r(Lcom/adguard/mobile/multikit/common/ui/stories/a;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/a$a;->i:Lcom/adguard/mobile/multikit/common/ui/stories/a;

    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/a;->o(Lcom/adguard/mobile/multikit/common/ui/stories/a;)Lcom/adguard/mobile/multikit/common/ui/stories/c;

    move-result-object v0

    sget-object v1, Lcom/adguard/mobile/multikit/common/ui/stories/c$a;->a:Lcom/adguard/mobile/multikit/common/ui/stories/c$a;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/a$a;->i:Lcom/adguard/mobile/multikit/common/ui/stories/a;

    const-wide/16 v1, 0x0

    invoke-static {v0, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/stories/a;->v(Lcom/adguard/mobile/multikit/common/ui/stories/a;J)V

    .line 4
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/a$a;->i:Lcom/adguard/mobile/multikit/common/ui/stories/a;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/stories/a;->w(Lcom/adguard/mobile/multikit/common/ui/stories/a;Z)V

    .line 5
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/a$a;->i:Lcom/adguard/mobile/multikit/common/ui/stories/a;

    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/a;->next()V

    :cond_0
    return-void
.end method
