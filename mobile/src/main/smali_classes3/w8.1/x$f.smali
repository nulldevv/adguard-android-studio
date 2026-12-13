.class public final Lw8/x$f;
.super Lkotlin/jvm/internal/r;
.source "MemberDeserializer.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw8/x;->o(Ljava/util/List;Lk8/q;Lw8/b;)Ljava/util/List;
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

.field public final synthetic i:Lw8/A;

.field public final synthetic j:Lk8/q;

.field public final synthetic k:Lw8/b;

.field public final synthetic l:I

.field public final synthetic m:Ld8/u;


# direct methods
.method public constructor <init>(Lw8/x;Lw8/A;Lk8/q;Lw8/b;ILd8/u;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw8/x$f;->e:Lw8/x;

    .line 2
    .line 3
    iput-object p2, p0, Lw8/x$f;->i:Lw8/A;

    .line 4
    .line 5
    iput-object p3, p0, Lw8/x$f;->j:Lk8/q;

    .line 6
    .line 7
    iput-object p4, p0, Lw8/x$f;->k:Lw8/b;

    .line 8
    .line 9
    iput p5, p0, Lw8/x$f;->l:I

    .line 10
    .line 11
    iput-object p6, p0, Lw8/x$f;->m:Ld8/u;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw8/x$f;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LK7/c;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lw8/x$f;->e:Lw8/x;

    invoke-static {v0}, Lw8/x;->b(Lw8/x;)Lw8/m;

    move-result-object v0

    invoke-virtual {v0}, Lw8/m;->c()Lw8/k;

    move-result-object v0

    invoke-virtual {v0}, Lw8/k;->d()Lw8/c;

    move-result-object v1

    .line 3
    iget-object v2, p0, Lw8/x$f;->i:Lw8/A;

    iget-object v3, p0, Lw8/x$f;->j:Lk8/q;

    iget-object v4, p0, Lw8/x$f;->k:Lw8/b;

    iget v5, p0, Lw8/x$f;->l:I

    iget-object v6, p0, Lw8/x$f;->m:Ld8/u;

    invoke-interface/range {v1 .. v6}, Lw8/f;->e(Lw8/A;Lk8/q;Lw8/b;ILd8/u;)Ljava/util/List;

    move-result-object v0

    .line 4
    invoke-static {v0}, Lf7/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
