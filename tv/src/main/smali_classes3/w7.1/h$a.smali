.class public final Lw7/h$a;
.super Lkotlin/jvm/internal/r;
.source "ConstantValueFactory.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw7/h;->b(Ljava/util/List;LR6/H;LO6/i;)Lw7/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LR6/H;",
        "LI7/G;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LO6/i;


# direct methods
.method public constructor <init>(LO6/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw7/h$a;->e:LO6/i;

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
.method public final a(LR6/H;)LI7/G;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, LR6/H;->n()LO6/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object v0, p0, Lw7/h$a;->e:LO6/i;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, LO6/h;->O(LO6/i;)LI7/O;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const-string v0, "getPrimitiveArrayKotlinType(...)"

    .line 17
    .line 18
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LR6/H;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw7/h$a;->a(LR6/H;)LI7/G;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
