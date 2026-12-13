.class public final Lf2/L$y$a$a$a;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L$y$a$a;->a(LN4/J;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/util/List<",
        "LN4/S<",
        "*>;>;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u0002*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "LN4/S;",
        "Le7/E;",
        "invoke",
        "(Ljava/util/List;)V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ls1/c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Lf2/L;

.field public final synthetic k:Ly4/b;


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/lang/String;Lf2/L;Ly4/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Ls1/c;",
            ">;",
            "Ljava/lang/String;",
            "Lf2/L;",
            "Ly4/b;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lf2/L$y$a$a$a;->e:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$y$a$a$a;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/L$y$a$a$a;->j:Lf2/L;

    .line 6
    .line 7
    iput-object p4, p0, Lf2/L$y$a$a$a;->k:Ly4/b;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lf2/L$y$a$a$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;)V"
        }
    .end annotation

    const-string v0, "$this$entities"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lf2/L$y$a$a$a;->e:Ljava/util/List;

    iget-object v7, p0, Lf2/L$y$a$a$a;->i:Ljava/lang/String;

    iget-object v8, p0, Lf2/L$y$a$a$a;->j:Lf2/L;

    iget-object v9, p0, Lf2/L$y$a$a$a;->k:Ly4/b;

    .line 3
    new-instance v10, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v10, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 4
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    .line 5
    check-cast v1, Ls1/c;

    .line 6
    new-instance v11, Lf2/L$y$a$a$c;

    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1}, Ls1/c;->getPackageName()Ljava/lang/String;

    move-result-object v5

    move-object v1, v11

    move-object v2, v8

    move-object v3, v9

    move-object v6, v7

    invoke-direct/range {v1 .. v6}, Lf2/L$y$a$a$c;-><init>(Lf2/L;Ly4/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-interface {v10, v11}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {p1, v10}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    return-void
.end method
