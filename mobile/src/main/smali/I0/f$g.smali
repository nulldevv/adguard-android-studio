.class public final LI0/f$g;
.super Lkotlin/jvm/internal/r;
.source "OutboundProxyManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI0/f;->T9(Lb0/a;)V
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
.field public final synthetic e:LI0/f;

.field public final synthetic i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz1/n;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LI0/f;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI0/f;",
            "Ljava/util/List<",
            "+",
            "Lz1/n;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI0/f$g;->e:LI0/f;

    .line 2
    .line 3
    iput-object p2, p0, LI0/f$g;->i:Ljava/util/List;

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
    invoke-virtual {p0}, LI0/f$g;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LI0/f$g;->e:LI0/f;

    new-instance v1, LI0/f$g$a;

    iget-object v2, p0, LI0/f$g;->i:Ljava/util/List;

    invoke-direct {v1, v2}, LI0/f$g$a;-><init>(Ljava/util/List;)V

    invoke-static {v0, v1}, LI0/f;->o7(LI0/f;Lkotlin/jvm/functions/Function1;)V

    .line 3
    iget-object v0, p0, LI0/f$g;->e:LI0/f;

    invoke-static {v0}, LI0/f;->S2(LI0/f;)Lj3/a;

    move-result-object v0

    invoke-virtual {v0}, Lj3/a;->g()V

    return-void
.end method
