.class public final Ly8/d$c$a$a;
.super Lkotlin/jvm/internal/r;
.source "DeserializedClassDescriptor.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly8/d$c$a;->a(Li8/f;)LJ7/e;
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
.field public final synthetic e:Ly8/d;

.field public final synthetic i:Ld8/g;


# direct methods
.method public constructor <init>(Ly8/d;Ld8/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly8/d$c$a$a;->e:Ly8/d;

    .line 2
    .line 3
    iput-object p2, p0, Ly8/d$c$a$a;->i:Ld8/g;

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
    invoke-virtual {p0}, Ly8/d$c$a$a;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LK7/c;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Ly8/d$c$a$a;->e:Ly8/d;

    invoke-virtual {v0}, Ly8/d;->W0()Lw8/m;

    move-result-object v0

    invoke-virtual {v0}, Lw8/m;->c()Lw8/k;

    move-result-object v0

    invoke-virtual {v0}, Lw8/k;->d()Lw8/c;

    move-result-object v0

    iget-object v1, p0, Ly8/d$c$a$a;->e:Ly8/d;

    invoke-virtual {v1}, Ly8/d;->b1()Lw8/A$a;

    move-result-object v1

    iget-object v2, p0, Ly8/d$c$a$a;->i:Ld8/g;

    invoke-interface {v0, v1, v2}, Lw8/f;->b(Lw8/A;Ld8/g;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lf7/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
