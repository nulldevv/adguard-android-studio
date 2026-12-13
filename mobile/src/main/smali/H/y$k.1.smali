.class public final LH/y$k;
.super Lkotlin/jvm/internal/r;
.source "FirewallManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH/y;->Jb(LX/a;)V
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
.field public final synthetic e:LH/y;

.field public final synthetic i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz1/l;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LH/y;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH/y;",
            "Ljava/util/List<",
            "+",
            "Lz1/l;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LH/y$k;->e:LH/y;

    .line 2
    .line 3
    iput-object p2, p0, LH/y$k;->i:Ljava/util/List;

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
    invoke-virtual {p0}, LH/y$k;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LH/y$k;->e:LH/y;

    iget-object v1, p0, LH/y$k;->i:Ljava/util/List;

    .line 3
    invoke-static {v0}, LH/y;->S2(LH/y;)Ljava/util/List;

    move-result-object v2

    .line 4
    invoke-static {v2}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v2

    .line 5
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 6
    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 7
    invoke-static {v0, v2}, LH/y;->Eb(LH/y;Ljava/util/List;)V

    .line 8
    iget-object v0, p0, LH/y$k;->e:LH/y;

    invoke-static {v0}, LH/y;->K1(LH/y;)Lj3/a;

    move-result-object v0

    invoke-virtual {v0}, Lj3/a;->g()V

    return-void
.end method
