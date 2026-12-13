.class public final Lw8/E$b;
.super Lkotlin/jvm/internal/r;
.source "TypeDeserializer.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw8/E;->l(Ld8/q;Z)LA8/O;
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
.field public final synthetic e:Lw8/E;

.field public final synthetic i:Ld8/q;


# direct methods
.method public constructor <init>(Lw8/E;Ld8/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw8/E$b;->e:Lw8/E;

    .line 2
    .line 3
    iput-object p2, p0, Lw8/E$b;->i:Ld8/q;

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
    invoke-virtual {p0}, Lw8/E$b;->invoke()Ljava/util/List;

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
    iget-object v0, p0, Lw8/E$b;->e:Lw8/E;

    invoke-static {v0}, Lw8/E;->c(Lw8/E;)Lw8/m;

    move-result-object v0

    invoke-virtual {v0}, Lw8/m;->c()Lw8/k;

    move-result-object v0

    invoke-virtual {v0}, Lw8/k;->d()Lw8/c;

    move-result-object v0

    iget-object v1, p0, Lw8/E$b;->i:Ld8/q;

    iget-object v2, p0, Lw8/E$b;->e:Lw8/E;

    invoke-static {v2}, Lw8/E;->c(Lw8/E;)Lw8/m;

    move-result-object v2

    invoke-virtual {v2}, Lw8/m;->g()Lf8/c;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lw8/f;->g(Ld8/q;Lf8/c;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
