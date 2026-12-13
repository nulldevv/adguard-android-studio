.class public final LE7/x$f;
.super Lkotlin/jvm/internal/r;
.source "MemberDeserializer.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE7/x;->o(Ljava/util/List;Ls7/q;LE7/b;)Ljava/util/List;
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

.field public final synthetic i:LE7/A;

.field public final synthetic j:Ls7/q;

.field public final synthetic k:LE7/b;

.field public final synthetic l:I

.field public final synthetic m:Ll7/u;


# direct methods
.method public constructor <init>(LE7/x;LE7/A;Ls7/q;LE7/b;ILl7/u;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE7/x$f;->e:LE7/x;

    .line 2
    .line 3
    iput-object p2, p0, LE7/x$f;->i:LE7/A;

    .line 4
    .line 5
    iput-object p3, p0, LE7/x$f;->j:Ls7/q;

    .line 6
    .line 7
    iput-object p4, p0, LE7/x$f;->k:LE7/b;

    .line 8
    .line 9
    iput p5, p0, LE7/x$f;->l:I

    .line 10
    .line 11
    iput-object p6, p0, LE7/x$f;->m:Ll7/u;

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
    invoke-virtual {p0}, LE7/x$f;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LS6/c;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LE7/x$f;->e:LE7/x;

    invoke-static {v0}, LE7/x;->b(LE7/x;)LE7/m;

    move-result-object v0

    invoke-virtual {v0}, LE7/m;->c()LE7/k;

    move-result-object v0

    invoke-virtual {v0}, LE7/k;->d()LE7/c;

    move-result-object v1

    .line 3
    iget-object v2, p0, LE7/x$f;->i:LE7/A;

    iget-object v3, p0, LE7/x$f;->j:Ls7/q;

    iget-object v4, p0, LE7/x$f;->k:LE7/b;

    iget v5, p0, LE7/x$f;->l:I

    iget-object v6, p0, LE7/x$f;->m:Ll7/u;

    invoke-interface/range {v1 .. v6}, LE7/f;->g(LE7/A;Ls7/q;LE7/b;ILl7/u;)Ljava/util/List;

    move-result-object v0

    .line 4
    invoke-static {v0}, Ln6/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
