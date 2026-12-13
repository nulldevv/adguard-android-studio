.class public final LB3/u$a;
.super Lkotlin/jvm/internal/r;
.source "SingleChoiceDialogInflater.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LB3/u;->q(LB3/s;Landroid/view/ViewGroup;ILz3/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LL3/k;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\u0008\u0000\u0010\u0000*\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "T",
        "LL3/k;",
        "Lm6/E;",
        "a",
        "(LL3/k;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LB3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB3/s<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic i:Lz3/b;


# direct methods
.method public constructor <init>(LB3/s;Lz3/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB3/s<",
            "TT;>;",
            "Lz3/b;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LB3/u$a;->e:LB3/s;

    .line 2
    .line 3
    iput-object p2, p0, LB3/u$a;->i:Lz3/b;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(LL3/k;)V
    .locals 3

    .line 1
    const-string v0, "$this$linearRecycler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LB3/u$a$a;

    .line 7
    .line 8
    iget-object v1, p0, LB3/u$a;->e:LB3/s;

    .line 9
    .line 10
    iget-object v2, p0, LB3/u$a;->i:Lz3/b;

    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, LB3/u$a$a;-><init>(LB3/s;Lz3/b;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, LL3/a;->n(Lkotlin/jvm/functions/Function1;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LL3/k;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LB3/u$a;->a(LL3/k;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
