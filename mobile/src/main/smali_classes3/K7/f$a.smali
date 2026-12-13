.class public final LK7/f$a;
.super Lkotlin/jvm/internal/r;
.source "annotationUtil.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK7/f;->a(LG7/h;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)LK7/c;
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
.field public final synthetic e:LG7/h;


# direct methods
.method public constructor <init>(LG7/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK7/f$a;->e:LG7/h;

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
    .locals 2

    .line 1
    const-string v0, "module"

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
    sget-object v0, LA8/x0;->INVARIANT:LA8/x0;

    .line 11
    .line 12
    iget-object v1, p0, LK7/f$a;->e:LG7/h;

    .line 13
    .line 14
    invoke-virtual {v1}, LG7/h;->W()LA8/O;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p1, v0, v1}, LG7/h;->l(LA8/x0;LA8/G;)LA8/O;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string v0, "getArrayType(...)"

    .line 23
    .line 24
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ7/H;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LK7/f$a;->a(LJ7/H;)LA8/G;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
