.class public final LG7/h$b$a;
.super Lkotlin/jvm/internal/r;
.source "DeserializedMemberScope.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG7/h$b;-><init>(LG7/h;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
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
        "LR6/a0;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LG7/h$b;


# direct methods
.method public constructor <init>(LG7/h$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG7/h$b$a;->e:LG7/h$b;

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
    invoke-virtual {p0}, LG7/h$b$a;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/a0;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LG7/h$b$a;->e:LG7/h$b;

    invoke-static {v0}, LG7/h$b;->p(LG7/h$b;)Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, LG7/h$b$a;->e:LG7/h$b;

    invoke-static {v1}, LG7/h$b;->h(LG7/h$b;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, Ln6/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
