.class public final Lf2/L$s;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L;->J1(Landroid/view/View;Ls1/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LM4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LM4/e;",
        "Le7/E;",
        "a",
        "(LM4/e;)V"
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

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Lf2/L;

.field public final synthetic k:Landroidx/fragment/app/FragmentActivity;

.field public final synthetic l:Ls1/d;


# direct methods
.method public constructor <init>(Ljava/util/List;Landroid/view/View;Lf2/L;Landroidx/fragment/app/FragmentActivity;Ls1/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Ls1/c;",
            ">;",
            "Landroid/view/View;",
            "Lf2/L;",
            "Landroidx/fragment/app/FragmentActivity;",
            "Ls1/d;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lf2/L$s;->e:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$s;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/L$s;->j:Lf2/L;

    .line 6
    .line 7
    iput-object p4, p0, Lf2/L$s;->k:Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    iput-object p5, p0, Lf2/L$s;->l:Ls1/d;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LM4/e;)V
    .locals 4

    .line 1
    const-string v0, "$this$popupRecycler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lf2/L$s;->e:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    xor-int/lit8 v0, v0, 0x1

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    new-instance v0, Lf2/L$s$a;

    .line 17
    .line 18
    iget-object v1, p0, Lf2/L$s;->i:Landroid/view/View;

    .line 19
    .line 20
    iget-object v2, p0, Lf2/L$s;->j:Lf2/L;

    .line 21
    .line 22
    iget-object v3, p0, Lf2/L$s;->e:Ljava/util/List;

    .line 23
    .line 24
    invoke-direct {v0, v1, p1, v2, v3}, Lf2/L$s$a;-><init>(Landroid/view/View;LM4/e;Lf2/L;Ljava/util/List;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, LM4/e;->c(Lkotlin/jvm/functions/Function1;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    new-instance v0, Lf2/L$s$b;

    .line 31
    .line 32
    iget-object v1, p0, Lf2/L$s;->i:Landroid/view/View;

    .line 33
    .line 34
    iget-object v2, p0, Lf2/L$s;->j:Lf2/L;

    .line 35
    .line 36
    iget-object v3, p0, Lf2/L$s;->k:Landroidx/fragment/app/FragmentActivity;

    .line 37
    .line 38
    invoke-direct {v0, v1, p1, v2, v3}, Lf2/L$s$b;-><init>(Landroid/view/View;LM4/e;Lf2/L;Landroidx/fragment/app/FragmentActivity;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v0}, LM4/e;->c(Lkotlin/jvm/functions/Function1;)V

    .line 42
    .line 43
    .line 44
    new-instance v0, Lf2/L$s$c;

    .line 45
    .line 46
    iget-object v1, p0, Lf2/L$s;->i:Landroid/view/View;

    .line 47
    .line 48
    iget-object v2, p0, Lf2/L$s;->j:Lf2/L;

    .line 49
    .line 50
    iget-object v3, p0, Lf2/L$s;->l:Ls1/d;

    .line 51
    .line 52
    invoke-direct {v0, v1, p1, v2, v3}, Lf2/L$s$c;-><init>(Landroid/view/View;LM4/e;Lf2/L;Ls1/d;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0}, LM4/e;->c(Lkotlin/jvm/functions/Function1;)V

    .line 56
    .line 57
    .line 58
    new-instance v0, Lf2/L$s$d;

    .line 59
    .line 60
    iget-object v1, p0, Lf2/L$s;->i:Landroid/view/View;

    .line 61
    .line 62
    iget-object v2, p0, Lf2/L$s;->j:Lf2/L;

    .line 63
    .line 64
    invoke-direct {v0, v1, p1, v2}, Lf2/L$s$d;-><init>(Landroid/view/View;LM4/e;Lf2/L;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v0}, LM4/e;->c(Lkotlin/jvm/functions/Function1;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/L$s;->a(LM4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
