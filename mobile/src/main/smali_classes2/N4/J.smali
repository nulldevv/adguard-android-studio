.class public final LN4/J;
.super LN4/a;
.source "LinearRecyclerPackager.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN4/J$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/a<",
        "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000bH\u0014\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "LN4/J;",
        "LN4/a;",
        "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recycler",
        "LN4/T;",
        "orientation",
        "Lm3/e;",
        "bus",
        "<init>",
        "(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lm3/e;)V",
        "LN4/P;",
        "adapter",
        "S",
        "(LN4/P;)Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;",
        "k",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "l",
        "LN4/T;",
        "m",
        "Lm3/e;",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final k:Landroidx/recyclerview/widget/RecyclerView;

.field public final l:LN4/T;

.field public final m:Lm3/e;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lm3/e;)V
    .locals 1

    .line 1
    const-string v0, "recycler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "orientation"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "bus"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1, p3}, LN4/a;-><init>(Landroidx/recyclerview/widget/RecyclerView;Lm3/e;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LN4/J;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 20
    .line 21
    iput-object p2, p0, LN4/J;->l:LN4/T;

    .line 22
    .line 23
    iput-object p3, p0, LN4/J;->m:Lm3/e;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public S(LN4/P;)Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;
    .locals 4

    .line 1
    const-string v0, "adapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN4/J;->l:LN4/T;

    .line 7
    .line 8
    sget-object v1, LN4/J$a;->a:[I

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    aget v0, v1, v0

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    if-eq v0, v1, :cond_1

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    if-ne v0, v2, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p1, Le7/l;

    .line 24
    .line 25
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 26
    .line 27
    .line 28
    throw p1

    .line 29
    :cond_1
    const/4 v1, 0x0

    .line 30
    :goto_0
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;

    .line 31
    .line 32
    iget-object v2, p0, LN4/J;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 33
    .line 34
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const-string v3, "getContext(...)"

    .line 39
    .line 40
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-direct {v0, v2, v1}, Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, LN4/P;->j()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;->i(Z)V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method

.method public bridge synthetic k(LN4/P;)Landroidx/recyclerview/widget/RecyclerView$LayoutManager;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN4/J;->S(LN4/P;)Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
