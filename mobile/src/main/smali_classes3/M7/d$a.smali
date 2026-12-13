.class public final LM7/d$a;
.super Lkotlin/jvm/internal/r;
.source "AbstractTypeAliasDescriptor.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM7/d;->G0()LA8/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LB8/g;",
        "LA8/O;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LM7/d;


# direct methods
.method public constructor <init>(LM7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM7/d$a;->e:LM7/d;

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
.method public final a(LB8/g;)LA8/O;
    .locals 1

    .line 1
    iget-object v0, p0, LM7/d$a;->e:LM7/d;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, LB8/g;->f(LJ7/m;)LJ7/h;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, LJ7/h;->r()LA8/O;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LB8/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LM7/d$a;->a(LB8/g;)LA8/O;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
