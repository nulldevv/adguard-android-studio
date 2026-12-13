.class public final Lf2/L$y$a;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L$y;->a(LC4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LD4/s<",
        "Ly4/b;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LD4/s;",
        "Ly4/b;",
        "Le7/E;",
        "b",
        "(LD4/s;)V"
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


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/lang/String;Lf2/L;)V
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
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lf2/L$y$a;->e:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$y$a;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/L$y$a;->j:Lf2/L;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Ljava/util/List;Ljava/lang/String;Lf2/L;Landroid/view/View;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lf2/L$y$a;->c(Ljava/util/List;Ljava/lang/String;Lf2/L;Landroid/view/View;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Ljava/util/List;Ljava/lang/String;Lf2/L;Landroid/view/View;Ly4/b;)V
    .locals 2

    .line 1
    const-string v0, "$otherBrowserList"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "this$0"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "view"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "dialog"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    instance-of v0, p3, Landroidx/recyclerview/widget/RecyclerView;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    check-cast p3, Landroidx/recyclerview/widget/RecyclerView;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object p3, v1

    .line 30
    :goto_0
    if-nez p3, :cond_1

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    new-instance v0, Lf2/L$y$a$a;

    .line 34
    .line 35
    invoke-direct {v0, p0, p1, p2, p4}, Lf2/L$y$a$a;-><init>(Ljava/util/List;Ljava/lang/String;Lf2/L;Ly4/b;)V

    .line 36
    .line 37
    .line 38
    const/4 p0, 0x2

    .line 39
    invoke-static {p3, v1, v0, p0, v1}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 40
    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final b(LD4/s;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD4/s<",
            "Ly4/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "$this$customView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p1, v0}, LD4/s;->c(Z)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lf2/L$y$a;->e:Ljava/util/List;

    .line 11
    .line 12
    iget-object v1, p0, Lf2/L$y$a;->i:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v2, p0, Lf2/L$y$a;->j:Lf2/L;

    .line 15
    .line 16
    new-instance v3, Lf2/e0;

    .line 17
    .line 18
    invoke-direct {v3, v0, v1, v2}, Lf2/e0;-><init>(Ljava/util/List;Ljava/lang/String;Lf2/L;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v3}, LD4/s;->a(LD4/i;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/s;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/L$y$a;->b(LD4/s;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
