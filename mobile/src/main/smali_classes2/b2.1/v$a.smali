.class public final Lb2/v$a;
.super Lkotlin/jvm/internal/r;
.source "RelatedToHttpsFilteringExtension.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/v;->b(Lb2/s;Landroid/app/Activity;Landroid/view/View;Lt7/a;Lt7/a;)V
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
        "c",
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
.field public final synthetic e:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lt7/a;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb2/v$a;->e:Lt7/a;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/v$a;->i:Lt7/a;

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

.method public static synthetic a(Lt7/a;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lb2/v$a;->d(Lt7/a;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lt7/a;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lb2/v$a;->e(Lt7/a;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final d(Lt7/a;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-interface {p0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static final e(Lt7/a;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-interface {p0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method


# virtual methods
.method public final c(LC4/b;)V
    .locals 3

    .line 1
    const-string v0, "$this$defaultDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Le/g;->F:I

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-static {p1, v0, v1, v2, v1}, LC4/b;->E(LC4/b;ILkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget v1, Le/l;->Gb:I

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget v1, Le/l;->Fb:I

    .line 27
    .line 28
    invoke-virtual {v0, v1}, LC4/f;->g(I)V

    .line 29
    .line 30
    .line 31
    sget-object v0, Lb2/v$a$a;->e:Lb2/v$a$a;

    .line 32
    .line 33
    invoke-virtual {p1, v0}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lb2/v$a;->e:Lt7/a;

    .line 37
    .line 38
    new-instance v1, Lb2/t;

    .line 39
    .line 40
    invoke-direct {v1, v0}, Lb2/t;-><init>(Lt7/a;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v1}, LC4/a;->x(Ly4/d$f;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lb2/v$a;->i:Lt7/a;

    .line 47
    .line 48
    new-instance v1, Lb2/u;

    .line 49
    .line 50
    invoke-direct {v1, v0}, Lb2/u;-><init>(Lt7/a;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v1}, LC4/a;->w(Ly4/d$c;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/v$a;->c(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
