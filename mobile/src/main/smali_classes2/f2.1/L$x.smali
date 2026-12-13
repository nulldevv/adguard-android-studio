.class public final Lf2/L$x;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L;->O1(Ls1/d;Landroid/view/View;)V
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
.field public final synthetic e:Landroidx/fragment/app/FragmentActivity;

.field public final synthetic i:Lf2/L;

.field public final synthetic j:Landroid/graphics/drawable/Drawable;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic m:Ls1/d;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/FragmentActivity;Lf2/L;Landroid/graphics/drawable/Drawable;Ljava/lang/String;Lkotlin/jvm/internal/G;Ls1/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/fragment/app/FragmentActivity;",
            "Lf2/L;",
            "Landroid/graphics/drawable/Drawable;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/internal/G<",
            "Landroid/view/View;",
            ">;",
            "Ls1/d;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lf2/L$x;->e:Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$x;->i:Lf2/L;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/L$x;->j:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    iput-object p4, p0, Lf2/L$x;->k:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lf2/L$x;->l:Lkotlin/jvm/internal/G;

    .line 10
    .line 11
    iput-object p6, p0, Lf2/L$x;->m:Ls1/d;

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

.method public static synthetic a(Lf2/L;Lkotlin/jvm/internal/G;Ly4/p;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lf2/L$x;->c(Lf2/L;Lkotlin/jvm/internal/G;Ly4/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lf2/L;Lkotlin/jvm/internal/G;Ly4/p;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$shortcutNameInput"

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
    .locals 11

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
    sget-object v2, Lk3/b;->Companion:Lk3/b$a;

    .line 15
    .line 16
    invoke-virtual {v2}, Lk3/b$a;->c()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const-string v3, "Xiaomi"

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    new-instance v2, Lf2/L$x$a;

    .line 25
    .line 26
    iget-object v4, p0, Lf2/L$x;->i:Lf2/L;

    .line 27
    .line 28
    invoke-direct {v2, v4, v0, v1}, Lf2/L$x$a;-><init>(Lf2/L;II)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v2}, LC4/h;->j(Lkotlin/jvm/functions/Function1;)V

    .line 32
    .line 33
    .line 34
    iget-object v2, p0, Lf2/L$x;->e:Landroidx/fragment/app/FragmentActivity;

    .line 35
    .line 36
    new-instance v4, Lf2/L$x$b;

    .line 37
    .line 38
    iget-object v5, p0, Lf2/L$x;->i:Lf2/L;

    .line 39
    .line 40
    invoke-direct {v4, v5}, Lf2/L$x$b;-><init>(Lf2/L;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v2, v1, v4}, Lv2/q;->b(Landroid/app/Activity;ILt7/a;)Lkotlin/jvm/functions/Function1;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {p1, v0, v3, v2}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    new-instance v0, Lf2/L$x$c;

    .line 51
    .line 52
    iget-object v5, p0, Lf2/L$x;->j:Landroid/graphics/drawable/Drawable;

    .line 53
    .line 54
    iget-object v6, p0, Lf2/L$x;->k:Ljava/lang/String;

    .line 55
    .line 56
    iget-object v7, p0, Lf2/L$x;->l:Lkotlin/jvm/internal/G;

    .line 57
    .line 58
    iget-object v8, p0, Lf2/L$x;->e:Landroidx/fragment/app/FragmentActivity;

    .line 59
    .line 60
    iget-object v9, p0, Lf2/L$x;->i:Lf2/L;

    .line 61
    .line 62
    iget-object v10, p0, Lf2/L$x;->m:Ls1/d;

    .line 63
    .line 64
    move-object v4, v0

    .line 65
    invoke-direct/range {v4 .. v10}, Lf2/L$x$c;-><init>(Landroid/graphics/drawable/Drawable;Ljava/lang/String;Lkotlin/jvm/internal/G;Landroidx/fragment/app/FragmentActivity;Lf2/L;Ls1/d;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v1, v3, v0}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lf2/L$x;->i:Lf2/L;

    .line 72
    .line 73
    iget-object v1, p0, Lf2/L$x;->l:Lkotlin/jvm/internal/G;

    .line 74
    .line 75
    new-instance v2, Lf2/a0;

    .line 76
    .line 77
    invoke-direct {v2, v0, v1}, Lf2/a0;-><init>(Lf2/L;Lkotlin/jvm/internal/G;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v2}, LC4/h;->i(Ly4/d$f;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/L$x;->b(LC4/h;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
