.class public final LS6/f$a;
.super Lkotlin/jvm/internal/r;
.source "annotationUtil.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS6/f;->a(LO6/h;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)LS6/c;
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
.field public final synthetic e:LO6/h;


# direct methods
.method public constructor <init>(LO6/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS6/f$a;->e:LO6/h;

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
    .locals 2

    .line 1
    const-string v0, "module"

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
    sget-object v0, LI7/x0;->INVARIANT:LI7/x0;

    .line 11
    .line 12
    iget-object v1, p0, LS6/f$a;->e:LO6/h;

    .line 13
    .line 14
    invoke-virtual {v1}, LO6/h;->W()LI7/O;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p1, v0, v1}, LO6/h;->l(LI7/x0;LI7/G;)LI7/O;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string v0, "getArrayType(...)"

    .line 23
    .line 24
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LR6/H;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LS6/f$a;->a(LR6/H;)LI7/G;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
