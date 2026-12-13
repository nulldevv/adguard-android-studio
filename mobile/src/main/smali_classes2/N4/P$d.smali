.class public final LN4/P$d;
.super LN4/P$b;
.source "RecyclerAdapter.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN4/P;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0015\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001b\u0010\r\u001a\u0004\u0018\u00010\u00052\n\u0010\u000c\u001a\u00060\nR\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\u0010\u000c\u001a\u00060\nR\u00020\u000b\u00a2\u0006\u0004\u0008\u000f\u0010\u000eJ\u001b\u0010\u0013\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "LN4/P$d;",
        "LN4/P$b;",
        "LN4/P;",
        "<init>",
        "(LN4/P;)V",
        "LN4/I;",
        "entityPositionInfo",
        "Le7/E;",
        "r",
        "(LN4/I;)V",
        "LN4/e0$a;",
        "LN4/e0;",
        "holderAssistant",
        "u",
        "(LN4/e0$a;)LN4/I;",
        "s",
        "",
        "position",
        "LN4/S;",
        "t",
        "(I)LN4/S;",
        "v",
        "(I)V",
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
.field public final synthetic b:LN4/P;


# direct methods
.method public constructor <init>(LN4/P;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LN4/P$d;->b:LN4/P;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LN4/P$b;-><init>(LN4/P;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final r(LN4/I;)V
    .locals 2

    .line 1
    const-string v0, "entityPositionInfo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN4/P$d;->b:LN4/P;

    .line 7
    .line 8
    invoke-static {v0}, LN4/P;->d(LN4/P;)LO4/c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1}, LN4/I;->a()LN4/S;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p1}, LN4/I;->b()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-virtual {v0, v1, p1}, LO4/c;->c(LN4/S;I)Le7/E;

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, LN4/P$d;->b:LN4/P;

    .line 24
    .line 25
    invoke-static {p1}, LN4/P;->d(LN4/P;)LO4/c;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, LO4/c;->h()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p1, v0}, LN4/P;->q(Ljava/util/List;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final s(LN4/e0$a;)LN4/I;
    .locals 1

    .line 1
    const-string v0, "holderAssistant"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LN4/e0$a;->a()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-virtual {p0, p1}, LN4/P$b;->g(I)LN4/I;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final t(I)LN4/S;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LN4/S<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LN4/P$d;->b:LN4/P;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/ListAdapter;->getCurrentList()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getCurrentList(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, p1}, Lf7/q;->o0(Ljava/util/List;I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, LN4/S;

    .line 17
    .line 18
    return-object p1
.end method

.method public final u(LN4/e0$a;)LN4/I;
    .locals 1

    .line 1
    const-string v0, "holderAssistant"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LN4/e0$a;->a()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-virtual {p0, p1}, LN4/P$b;->j(I)LN4/I;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final v(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LN4/P$d;->b:LN4/P;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->notifyItemChanged(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
