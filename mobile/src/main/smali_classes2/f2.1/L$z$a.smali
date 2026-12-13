.class public final Lf2/L$z$a;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L$z;->b(LC4/h;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LF4/c;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LF4/c;",
        "Le7/E;",
        "a",
        "(LF4/c;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lf2/L;

.field public final synthetic i:Ls1/d;

.field public final synthetic j:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:I


# direct methods
.method public constructor <init>(Lf2/L;Ls1/d;Lkotlin/jvm/internal/G;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf2/L;",
            "Ls1/d;",
            "Lkotlin/jvm/internal/G<",
            "Landroid/view/View;",
            ">;I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lf2/L$z$a;->e:Lf2/L;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$z$a;->i:Ls1/d;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/L$z$a;->j:Lkotlin/jvm/internal/G;

    .line 6
    .line 7
    iput p4, p0, Lf2/L$z$a;->k:I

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
.method public final a(LF4/c;)V
    .locals 6

    .line 1
    const-string v0, "$this$defaultAct"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Le/g;->u2:I

    .line 7
    .line 8
    new-instance v1, Lf2/L$z$a$a;

    .line 9
    .line 10
    iget-object v2, p0, Lf2/L$z$a;->e:Lf2/L;

    .line 11
    .line 12
    iget-object v3, p0, Lf2/L$z$a;->i:Ls1/d;

    .line 13
    .line 14
    invoke-direct {v1, v2, v3}, Lf2/L$z$a$a;-><init>(Lf2/L;Ls1/d;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0, v1}, LF4/c;->l(ILkotlin/jvm/functions/Function1;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, LF4/c;->j()Li5/d;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Lf2/L$z$a$b;

    .line 25
    .line 26
    iget-object v2, p0, Lf2/L$z$a;->e:Lf2/L;

    .line 27
    .line 28
    iget-object v3, p0, Lf2/L$z$a;->i:Ls1/d;

    .line 29
    .line 30
    invoke-direct {v1, v2, v3}, Lf2/L$z$a$b;-><init>(Lf2/L;Ls1/d;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Li5/d;->j(Lkotlin/jvm/functions/Function1;)V

    .line 34
    .line 35
    .line 36
    sget v0, Le/g;->a:I

    .line 37
    .line 38
    new-instance v1, Lf2/L$z$a$c;

    .line 39
    .line 40
    iget-object v2, p0, Lf2/L$z$a;->j:Lkotlin/jvm/internal/G;

    .line 41
    .line 42
    iget-object v3, p0, Lf2/L$z$a;->i:Ls1/d;

    .line 43
    .line 44
    iget-object v4, p0, Lf2/L$z$a;->e:Lf2/L;

    .line 45
    .line 46
    iget v5, p0, Lf2/L$z$a;->k:I

    .line 47
    .line 48
    invoke-direct {v1, v2, v3, v4, v5}, Lf2/L$z$a$c;-><init>(Lkotlin/jvm/internal/G;Ls1/d;Lf2/L;I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v0, v1}, LF4/c;->e(ILkotlin/jvm/functions/Function1;)V

    .line 52
    .line 53
    .line 54
    sget-object v0, Lf2/L$z$a$d;->e:Lf2/L$z$a$d;

    .line 55
    .line 56
    invoke-virtual {p1, v0}, LF4/c;->d(Lkotlin/jvm/functions/Function1;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LF4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/L$z$a;->a(LF4/c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
