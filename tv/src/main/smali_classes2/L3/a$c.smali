.class public final LL3/a$c;
.super Lkotlin/jvm/internal/r;
.source "AbstractRecyclerPackager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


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
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/util/List<",
        "+",
        "LL3/p<",
        "*>;>;",
        "Ljava/util/List<",
        "+",
        "LL3/p<",
        "*>;>;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0006\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00040\u0003\"\u000c\u0008\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\u0010\u0010\u0005\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00040\u0003H\n\u00a2\u0006\u0004\u0008\u0006\u0010\u0007"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;",
        "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;",
        "T",
        "",
        "LL3/p;",
        "cachedList",
        "a",
        "(Ljava/util/List;)Ljava/util/List;"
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

.field public final synthetic i:LB6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB6/a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lm2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm2/a<",
            "Ljava/util/List<",
            "LL3/p<",
            "*>;>;>;"
        }
    .end annotation
.end field

.field public final synthetic k:Ly4/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly4/b<",
            "Ljava/util/List<",
            "LL3/p<",
            "*>;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LL3/a;LB6/a;Lm2/a;Ly4/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL3/a<",
            "TT;>;",
            "LB6/a<",
            "Ljava/lang/String;",
            ">;",
            "Lm2/a<",
            "Ljava/util/List<",
            "LL3/p<",
            "*>;>;>;",
            "Ly4/b<",
            "Ljava/util/List<",
            "LL3/p<",
            "*>;>;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LL3/a$c;->e:LL3/a;

    .line 2
    .line 3
    iput-object p2, p0, LL3/a$c;->i:LB6/a;

    .line 4
    .line 5
    iput-object p3, p0, LL3/a$c;->j:Lm2/a;

    .line 6
    .line 7
    iput-object p4, p0, LL3/a$c;->k:Ly4/b;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LL3/p<",
            "*>;>;)",
            "Ljava/util/List<",
            "LL3/p<",
            "*>;>;"
        }
    .end annotation

    .line 1
    const-string v0, "cachedList"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL3/a$c;->e:LL3/a;

    .line 7
    .line 8
    invoke-static {v0}, LL3/a;->e(LL3/a;)LL3/g;

    .line 9
    .line 10
    .line 11
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LL3/a$c;->a(Ljava/util/List;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
