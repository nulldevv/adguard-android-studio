.class public final LG7/m$a;
.super Lkotlin/jvm/internal/r;
.source "DeserializedTypeParameterDescriptor.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG7/m;-><init>(LE7/m;Ll7/s;I)V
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
.field public final synthetic e:LG7/m;


# direct methods
.method public constructor <init>(LG7/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG7/m$a;->e:LG7/m;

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
    invoke-virtual {p0}, LG7/m$a;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LS6/c;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LG7/m$a;->e:LG7/m;

    invoke-static {v0}, LG7/m;->J0(LG7/m;)LE7/m;

    move-result-object v0

    invoke-virtual {v0}, LE7/m;->c()LE7/k;

    move-result-object v0

    invoke-virtual {v0}, LE7/k;->d()LE7/c;

    move-result-object v0

    iget-object v1, p0, LG7/m$a;->e:LG7/m;

    invoke-virtual {v1}, LG7/m;->L0()Ll7/s;

    move-result-object v1

    iget-object v2, p0, LG7/m$a;->e:LG7/m;

    invoke-static {v2}, LG7/m;->J0(LG7/m;)LE7/m;

    move-result-object v2

    invoke-virtual {v2}, LE7/m;->g()Ln7/c;

    move-result-object v2

    invoke-interface {v0, v1, v2}, LE7/f;->d(Ll7/s;Ln7/c;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ln6/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
