.class public final Lf2/L$x$c$d;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L$x$c;->a(LF4/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LE4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LE4/b;",
        "Le7/E;",
        "a",
        "(LE4/b;)V"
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

.field public final synthetic i:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Landroid/widget/ImageView;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Landroid/graphics/drawable/Drawable;

.field public final synthetic m:Ls1/d;


# direct methods
.method public constructor <init>(Lf2/L;Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/internal/G;Landroid/graphics/drawable/Drawable;Ls1/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf2/L;",
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/internal/G<",
            "Landroid/widget/ImageView;",
            ">;",
            "Landroid/graphics/drawable/Drawable;",
            "Ls1/d;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lf2/L$x$c$d;->e:Lf2/L;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$x$c$d;->i:Lkotlin/jvm/internal/G;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/L$x$c$d;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lf2/L$x$c$d;->k:Lkotlin/jvm/internal/G;

    .line 8
    .line 9
    iput-object p5, p0, Lf2/L$x$c$d;->l:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    iput-object p6, p0, Lf2/L$x$c$d;->m:Ls1/d;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(LE4/b;)V
    .locals 8

    .line 1
    const-string v0, "$this$buttons"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lf2/L$x$c$d$a;

    .line 7
    .line 8
    iget-object v2, p0, Lf2/L$x$c$d;->e:Lf2/L;

    .line 9
    .line 10
    iget-object v3, p0, Lf2/L$x$c$d;->i:Lkotlin/jvm/internal/G;

    .line 11
    .line 12
    iget-object v4, p0, Lf2/L$x$c$d;->j:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v5, p0, Lf2/L$x$c$d;->k:Lkotlin/jvm/internal/G;

    .line 15
    .line 16
    iget-object v6, p0, Lf2/L$x$c$d;->l:Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    iget-object v7, p0, Lf2/L$x$c$d;->m:Ls1/d;

    .line 19
    .line 20
    move-object v1, v0

    .line 21
    invoke-direct/range {v1 .. v7}, Lf2/L$x$c$d$a;-><init>(Lf2/L;Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/internal/G;Landroid/graphics/drawable/Drawable;Ls1/d;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, LE4/b;->q(Lkotlin/jvm/functions/Function1;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LE4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/L$x$c$d;->a(LE4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
