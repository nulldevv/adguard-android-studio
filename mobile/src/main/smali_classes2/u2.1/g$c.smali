.class public final Lu2/g$c;
.super Lkotlin/jvm/internal/r;
.source "RelatedToAnnoyanceFiltersConsentExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu2/g;->e(Lu2/f;LC5/c;Ljava/util/List;Ljava/lang/String;Lp0/a;Landroid/view/View;Lt7/a;Lt7/a;Lt7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/b;",
        "Le7/E;",
        "b",
        "(LC4/b;)V"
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
            "Lp1/d;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Lp0/a;

.field public final synthetic k:Lkotlin/jvm/internal/D;

.field public final synthetic l:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic m:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic n:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/lang/String;Lp0/a;Lkotlin/jvm/internal/D;Lt7/a;Lt7/a;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lp1/d;",
            ">;",
            "Ljava/lang/String;",
            "Lp0/a;",
            "Lkotlin/jvm/internal/D;",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lu2/g$c;->e:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lu2/g$c;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lu2/g$c;->j:Lp0/a;

    .line 6
    .line 7
    iput-object p4, p0, Lu2/g$c;->k:Lkotlin/jvm/internal/D;

    .line 8
    .line 9
    iput-object p5, p0, Lu2/g$c;->l:Lt7/a;

    .line 10
    .line 11
    iput-object p6, p0, Lu2/g$c;->m:Lt7/a;

    .line 12
    .line 13
    iput-object p7, p0, Lu2/g$c;->n:Lt7/a;

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic a(Lkotlin/jvm/internal/D;Lt7/a;Lt7/a;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lu2/g$c;->c(Lkotlin/jvm/internal/D;Lt7/a;Lt7/a;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lkotlin/jvm/internal/D;Lt7/a;Lt7/a;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "$approved"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$onDeclined"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$onDismiss"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "it"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-boolean p0, p0, Lkotlin/jvm/internal/D;->e:Z

    .line 22
    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    invoke-interface {p1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    :cond_0
    invoke-interface {p2}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final b(LC4/b;)V
    .locals 5

    .line 1
    const-string v0, "$this$defaultDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->F1:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    sget v0, Le/g;->p:I

    .line 16
    .line 17
    new-instance v1, Lu2/g$c$a;

    .line 18
    .line 19
    iget-object v2, p0, Lu2/g$c;->e:Ljava/util/List;

    .line 20
    .line 21
    iget-object v3, p0, Lu2/g$c;->i:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v4, p0, Lu2/g$c;->j:Lp0/a;

    .line 24
    .line 25
    invoke-direct {v1, v2, v3, v4}, Lu2/g$c$a;-><init>(Ljava/util/List;Ljava/lang/String;Lp0/a;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v0, v1}, LC4/b;->C(ILkotlin/jvm/functions/Function1;)V

    .line 29
    .line 30
    .line 31
    new-instance v0, Lu2/g$c$b;

    .line 32
    .line 33
    iget-object v1, p0, Lu2/g$c;->k:Lkotlin/jvm/internal/D;

    .line 34
    .line 35
    iget-object v2, p0, Lu2/g$c;->l:Lt7/a;

    .line 36
    .line 37
    invoke-direct {v0, v1, v2}, Lu2/g$c$b;-><init>(Lkotlin/jvm/internal/D;Lt7/a;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lu2/g$c;->k:Lkotlin/jvm/internal/D;

    .line 44
    .line 45
    iget-object v1, p0, Lu2/g$c;->m:Lt7/a;

    .line 46
    .line 47
    iget-object v2, p0, Lu2/g$c;->n:Lt7/a;

    .line 48
    .line 49
    new-instance v3, Lu2/h;

    .line 50
    .line 51
    invoke-direct {v3, v0, v1, v2}, Lu2/h;-><init>(Lkotlin/jvm/internal/D;Lt7/a;Lt7/a;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v3}, LC4/a;->w(Ly4/d$c;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lu2/g$c;->b(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
