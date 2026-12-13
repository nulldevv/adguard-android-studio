.class public final Le7/f$e;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaClassDescriptor.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le7/f;-><init>(Ld7/g;LR6/m;Lh7/g;LR6/e;)V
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
        "Lh7/a;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Le7/f;


# direct methods
.method public constructor <init>(Le7/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le7/f$e;->e:Le7/f;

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
    invoke-virtual {p0}, Le7/f$e;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lh7/a;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Le7/f$e;->e:Le7/f;

    invoke-static {v0}, Ly7/c;->k(LR6/h;)Lq7/b;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Le7/f$e;->e:Le7/f;

    invoke-virtual {v1}, Le7/f;->O0()Ld7/g;

    move-result-object v1

    invoke-virtual {v1}, Ld7/g;->a()Ld7/b;

    move-result-object v1

    invoke-virtual {v1}, Ld7/b;->f()La7/u;

    move-result-object v1

    invoke-interface {v1, v0}, La7/u;->a(Lq7/b;)Ljava/util/List;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method
