.class public final LE7/x$a;
.super Lkotlin/jvm/internal/r;
.source "MemberDeserializer.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE7/x;->d(Ls7/q;ILE7/b;)LS6/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/util/List<",
        "+",
        "LS6/c;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LE7/x;

.field public final synthetic i:Ls7/q;

.field public final synthetic j:LE7/b;


# direct methods
.method public constructor <init>(LE7/x;Ls7/q;LE7/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE7/x$a;->e:LE7/x;

    .line 2
    .line 3
    iput-object p2, p0, LE7/x$a;->i:Ls7/q;

    .line 4
    .line 5
    iput-object p3, p0, LE7/x$a;->j:LE7/b;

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
    invoke-virtual {p0}, LE7/x$a;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LS6/c;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LE7/x$a;->e:LE7/x;

    invoke-static {v0}, LE7/x;->b(LE7/x;)LE7/m;

    move-result-object v1

    invoke-virtual {v1}, LE7/m;->e()LR6/m;

    move-result-object v1

    invoke-static {v0, v1}, LE7/x;->a(LE7/x;LR6/m;)LE7/A;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, LE7/x$a;->e:LE7/x;

    iget-object v2, p0, LE7/x$a;->i:Ls7/q;

    iget-object v3, p0, LE7/x$a;->j:LE7/b;

    .line 3
    invoke-static {v1}, LE7/x;->b(LE7/x;)LE7/m;

    move-result-object v1

    invoke-virtual {v1}, LE7/m;->c()LE7/k;

    move-result-object v1

    invoke-virtual {v1}, LE7/k;->d()LE7/c;

    move-result-object v1

    invoke-interface {v1, v0, v2, v3}, LE7/f;->f(LE7/A;Ls7/q;LE7/b;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ln6/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    .line 4
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    move-result-object v0

    :cond_1
    return-object v0
.end method
