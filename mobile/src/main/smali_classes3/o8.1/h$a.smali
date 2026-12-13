.class public final Lo8/h$a;
.super Lkotlin/jvm/internal/r;
.source "ConstantValueFactory.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo8/h;->b(Ljava/util/List;LJ7/H;LG7/i;)Lo8/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LJ7/H;",
        "LA8/G;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LG7/i;


# direct methods
.method public constructor <init>(LG7/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo8/h$a;->e:LG7/i;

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
.method public final a(LJ7/H;)LA8/G;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, LJ7/H;->o()LG7/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object v0, p0, Lo8/h$a;->e:LG7/i;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, LG7/h;->O(LG7/i;)LA8/O;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const-string v0, "getPrimitiveArrayKotlinType(...)"

    .line 17
    .line 18
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ7/H;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo8/h$a;->a(LJ7/H;)LA8/G;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
