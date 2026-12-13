.class public final Lf2/L$z;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L;->Q1(Ls1/d;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/h;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/h;",
        "Le7/E;",
        "b",
        "(LC4/h;)V"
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


# direct methods
.method public constructor <init>(Lf2/L;Ls1/d;Lkotlin/jvm/internal/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf2/L;",
            "Ls1/d;",
            "Lkotlin/jvm/internal/G<",
            "Landroid/view/View;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lf2/L$z;->e:Lf2/L;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$z;->i:Ls1/d;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/L$z;->j:Lkotlin/jvm/internal/G;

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

.method public static synthetic a(Lf2/L;Lkotlin/jvm/internal/G;Ly4/p;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lf2/L$z;->c(Lf2/L;Lkotlin/jvm/internal/G;Ly4/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final c(Lf2/L;Lkotlin/jvm/internal/G;Ly4/p;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$connectionView"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "it"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p1, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p1, Landroid/view/View;

    .line 19
    .line 20
    invoke-static {p0, p1}, Lf2/L;->D0(Lf2/L;Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final b(LC4/h;)V
    .locals 6

    .line 1
    const-string v0, "$this$sceneDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC4/h;->e()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p1}, LC4/h;->e()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    new-instance v2, Lf2/L$z$a;

    .line 15
    .line 16
    iget-object v3, p0, Lf2/L$z;->e:Lf2/L;

    .line 17
    .line 18
    iget-object v4, p0, Lf2/L$z;->i:Ls1/d;

    .line 19
    .line 20
    iget-object v5, p0, Lf2/L$z;->j:Lkotlin/jvm/internal/G;

    .line 21
    .line 22
    invoke-direct {v2, v3, v4, v5, v1}, Lf2/L$z$a;-><init>(Lf2/L;Ls1/d;Lkotlin/jvm/internal/G;I)V

    .line 23
    .line 24
    .line 25
    const-string v3, "Website security"

    .line 26
    .line 27
    invoke-virtual {p1, v0, v3, v2}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Lf2/L$z$b;

    .line 31
    .line 32
    iget-object v2, p0, Lf2/L$z;->i:Ls1/d;

    .line 33
    .line 34
    invoke-direct {v0, v2}, Lf2/L$z$b;-><init>(Ls1/d;)V

    .line 35
    .line 36
    .line 37
    const-string v2, "HTTPS CA"

    .line 38
    .line 39
    invoke-virtual {p1, v1, v2, v0}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lf2/L$z;->e:Lf2/L;

    .line 43
    .line 44
    iget-object v1, p0, Lf2/L$z;->j:Lkotlin/jvm/internal/G;

    .line 45
    .line 46
    new-instance v2, Lf2/h0;

    .line 47
    .line 48
    invoke-direct {v2, v0, v1}, Lf2/h0;-><init>(Lf2/L;Lkotlin/jvm/internal/G;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v2}, LC4/h;->i(Ly4/d$f;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/L$z;->b(LC4/h;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
