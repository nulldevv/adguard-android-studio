.class public final LV2/l$u;
.super Lkotlin/jvm/internal/r;
.source "RecentActivityViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/l;->i0(Ljava/util/List;)V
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
.field public final synthetic e:LV2/l;

.field public final synthetic i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Le7/n<",
            "Ljava/lang/Long;",
            "LG/h;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LV2/l;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV2/l;",
            "Ljava/util/List<",
            "+",
            "Le7/n<",
            "Ljava/lang/Long;",
            "+",
            "LG/h;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LV2/l$u;->e:LV2/l;

    .line 2
    .line 3
    iput-object p2, p0, LV2/l$u;->i:Ljava/util/List;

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
    invoke-virtual {p0}, LV2/l$u;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LV2/l$u;->e:LV2/l;

    invoke-static {v0}, LV2/l;->p(LV2/l;)LC5/a;

    move-result-object v0

    invoke-virtual {v0}, LC5/a;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    move-result v0

    .line 3
    iget-object v1, p0, LV2/l$u;->e:LV2/l;

    invoke-static {v1}, LV2/l;->p(LV2/l;)LC5/a;

    move-result-object v1

    iget-object v2, p0, LV2/l$u;->e:LV2/l;

    iget-object v3, p0, LV2/l$u;->i:Ljava/util/List;

    invoke-static {v2, v3}, LV2/l;->G(LV2/l;Ljava/util/List;)Ljava/util/HashMap;

    move-result-object v2

    invoke-virtual {v1, v2}, LC5/a;->b(Ljava/lang/Object;)V

    if-eqz v0, :cond_0

    .line 4
    iget-object v0, p0, LV2/l$u;->e:LV2/l;

    invoke-static {v0}, LV2/l;->J(LV2/l;)V

    :cond_0
    return-void
.end method
