.class public final Ly8/m$a;
.super Lkotlin/jvm/internal/r;
.source "DeserializedTypeParameterDescriptor.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly8/m;-><init>(Lw8/m;Ld8/s;I)V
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
.field public final synthetic e:Ly8/m;


# direct methods
.method public constructor <init>(Ly8/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly8/m$a;->e:Ly8/m;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly8/m$a;->invoke()Ljava/util/List;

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
    iget-object v0, p0, Ly8/m$a;->e:Ly8/m;

    invoke-static {v0}, Ly8/m;->J0(Ly8/m;)Lw8/m;

    move-result-object v0

    invoke-virtual {v0}, Lw8/m;->c()Lw8/k;

    move-result-object v0

    invoke-virtual {v0}, Lw8/k;->d()Lw8/c;

    move-result-object v0

    iget-object v1, p0, Ly8/m$a;->e:Ly8/m;

    invoke-virtual {v1}, Ly8/m;->L0()Ld8/s;

    move-result-object v1

    iget-object v2, p0, Ly8/m$a;->e:Ly8/m;

    invoke-static {v2}, Ly8/m;->J0(Ly8/m;)Lw8/m;

    move-result-object v2

    invoke-virtual {v2}, Lw8/m;->g()Lf8/c;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lw8/f;->j(Ld8/s;Lf8/c;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lf7/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
