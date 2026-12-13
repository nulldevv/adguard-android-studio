.class public final LN4/a$m;
.super Lkotlin/jvm/internal/r;
.source "AbstractRecyclerPackager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN4/a;->w()LN4/Q;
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
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0006\u001a\u00020\u0003\"\u000c\u0008\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;",
        "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;",
        "T",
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
.field public final synthetic e:LO4/c;

.field public final synthetic i:LN4/P;


# direct methods
.method public constructor <init>(LO4/c;LN4/P;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN4/a$m;->e:LO4/c;

    .line 2
    .line 3
    iput-object p2, p0, LN4/a$m;->i:LN4/P;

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
    invoke-virtual {p0}, LN4/a$m;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, LN4/a$m;->e:LO4/c;

    invoke-virtual {v0}, LO4/c;->m()V

    .line 3
    iget-object v0, p0, LN4/a$m;->e:LO4/c;

    invoke-virtual {v0}, LO4/c;->f()Z

    .line 4
    iget-object v0, p0, LN4/a$m;->i:LN4/P;

    iget-object v1, p0, LN4/a$m;->e:LO4/c;

    invoke-virtual {v1}, LO4/c;->h()Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, LN4/P;->q(Ljava/util/List;)V

    return-void
.end method
