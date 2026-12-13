.class public final Lw8/x$b;
.super Lkotlin/jvm/internal/r;
.source "MemberDeserializer.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw8/x;->f(Ld8/n;Z)LK7/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/util/List<",
        "+",
        "LK7/c;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lw8/x;

.field public final synthetic i:Z

.field public final synthetic j:Ld8/n;


# direct methods
.method public constructor <init>(Lw8/x;ZLd8/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw8/x$b;->e:Lw8/x;

    .line 2
    .line 3
    iput-boolean p2, p0, Lw8/x$b;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, Lw8/x$b;->j:Ld8/n;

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw8/x$b;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LK7/c;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lw8/x$b;->e:Lw8/x;

    invoke-static {v0}, Lw8/x;->b(Lw8/x;)Lw8/m;

    move-result-object v1

    invoke-virtual {v1}, Lw8/m;->e()LJ7/m;

    move-result-object v1

    invoke-static {v0, v1}, Lw8/x;->a(Lw8/x;LJ7/m;)Lw8/A;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-boolean v1, p0, Lw8/x$b;->i:Z

    iget-object v2, p0, Lw8/x$b;->e:Lw8/x;

    iget-object v3, p0, Lw8/x$b;->j:Ld8/n;

    if-eqz v1, :cond_0

    .line 3
    invoke-static {v2}, Lw8/x;->b(Lw8/x;)Lw8/m;

    move-result-object v1

    invoke-virtual {v1}, Lw8/m;->c()Lw8/k;

    move-result-object v1

    invoke-virtual {v1}, Lw8/k;->d()Lw8/c;

    move-result-object v1

    invoke-interface {v1, v0, v3}, Lw8/f;->h(Lw8/A;Ld8/n;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lf7/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    goto :goto_0

    .line 4
    :cond_0
    invoke-static {v2}, Lw8/x;->b(Lw8/x;)Lw8/m;

    move-result-object v1

    invoke-virtual {v1}, Lw8/m;->c()Lw8/k;

    move-result-object v1

    invoke-virtual {v1}, Lw8/k;->d()Lw8/c;

    move-result-object v1

    invoke-interface {v1, v0, v3}, Lw8/f;->i(Lw8/A;Ld8/n;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lf7/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_2

    .line 5
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    move-result-object v0

    :cond_2
    return-object v0
.end method
