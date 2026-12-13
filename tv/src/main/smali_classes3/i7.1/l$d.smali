.class public final Li7/l$d;
.super Lkotlin/jvm/internal/r;
.source "signatureEnhancement.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li7/l;->f(LR6/b;Ld7/g;)LR6/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LR6/b;",
        "LI7/G;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LR6/k0;


# direct methods
.method public constructor <init>(LR6/k0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li7/l$d;->e:LR6/k0;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(LR6/b;)LI7/G;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, LR6/a;->i()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object v0, p0, Li7/l$d;->e:LR6/k0;

    .line 11
    .line 12
    invoke-interface {v0}, LR6/k0;->f()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, LR6/k0;

    .line 21
    .line 22
    invoke-interface {p1}, LR6/j0;->getType()LI7/G;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const-string v0, "getType(...)"

    .line 27
    .line 28
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LR6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Li7/l$d;->a(LR6/b;)LI7/G;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
