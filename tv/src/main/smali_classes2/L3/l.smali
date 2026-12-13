.class public final LL3/l;
.super Ljava/lang/Object;
.source "LinearRecyclerPackager.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a3\u0010\t\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recycler",
        "LL3/q;",
        "orientation",
        "Lkotlin/Function1;",
        "LL3/k;",
        "Lm6/E;",
        "buildRecyclerManager",
        "LL3/o;",
        "a",
        "(Landroidx/recyclerview/widget/RecyclerView;LL3/q;Lkotlin/jvm/functions/Function1;)LL3/o;",
        "common_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static final a(Landroidx/recyclerview/widget/RecyclerView;LL3/q;Lkotlin/jvm/functions/Function1;)LL3/o;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "LL3/q;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LL3/k;",
            "Lm6/E;",
            ">;)",
            "LL3/o;"
        }
    .end annotation

    .line 1
    const-string v0, "recycler"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "orientation"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "buildRecyclerManager"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, LL3/k;

    .line 17
    .line 18
    sget-object v1, Ly2/d;->a:Ly2/d;

    .line 19
    .line 20
    const-class v2, Lp2/e;

    .line 21
    .line 22
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-virtual {v1, v2, v3}, Ly2/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lp2/e;

    .line 32
    .line 33
    invoke-direct {v0, p0, p1, v1}, LL3/k;-><init>(Landroidx/recyclerview/widget/RecyclerView;LL3/q;Lp2/e;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, LL3/a;->r()LL3/o;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public static synthetic b(Landroidx/recyclerview/widget/RecyclerView;LL3/q;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LL3/o;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p1, LL3/q;->VERTICAL:LL3/q;

    .line 6
    .line 7
    :cond_0
    invoke-static {p0, p1, p2}, LL3/l;->a(Landroidx/recyclerview/widget/RecyclerView;LL3/q;Lkotlin/jvm/functions/Function1;)LL3/o;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
