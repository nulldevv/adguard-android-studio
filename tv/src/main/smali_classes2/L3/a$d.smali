.class public final LL3/a$d;
.super Lkotlin/jvm/internal/r;
.source "AbstractRecyclerPackager.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL3/a;->i(Ly4/b;Lm2/a;)LM3/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LM3/e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003\"\u000c\u0008\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;",
        "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;",
        "T",
        "LM3/e;",
        "a",
        "()LM3/e;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LL3/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LL3/a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic i:LM3/e;

.field public final synthetic j:LM3/e;


# direct methods
.method public constructor <init>(LL3/a;LM3/e;LM3/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL3/a<",
            "TT;>;",
            "LM3/e;",
            "LM3/e;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LL3/a$d;->e:LL3/a;

    .line 2
    .line 3
    iput-object p2, p0, LL3/a$d;->i:LM3/e;

    .line 4
    .line 5
    iput-object p3, p0, LL3/a$d;->j:LM3/e;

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
.method public final a()LM3/e;
    .locals 1

    .line 1
    iget-object v0, p0, LL3/a$d;->e:LL3/a;

    .line 2
    .line 3
    invoke-static {v0}, LL3/a;->e(LL3/a;)LL3/g;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL3/a$d;->i:LM3/e;

    .line 7
    .line 8
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LL3/a$d;->a()LM3/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
