.class public final Lf2/L$x$c;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L$x;->b(LC4/h;)V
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
.field public final synthetic e:Landroid/graphics/drawable/Drawable;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Landroidx/fragment/app/FragmentActivity;

.field public final synthetic l:Lf2/L;

.field public final synthetic m:Ls1/d;


# direct methods
.method public constructor <init>(Landroid/graphics/drawable/Drawable;Ljava/lang/String;Lkotlin/jvm/internal/G;Landroidx/fragment/app/FragmentActivity;Lf2/L;Ls1/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/internal/G<",
            "Landroid/view/View;",
            ">;",
            "Landroidx/fragment/app/FragmentActivity;",
            "Lf2/L;",
            "Ls1/d;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lf2/L$x$c;->e:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$x$c;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/L$x$c;->j:Lkotlin/jvm/internal/G;

    .line 6
    .line 7
    iput-object p4, p0, Lf2/L$x$c;->k:Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    iput-object p5, p0, Lf2/L$x$c;->l:Lf2/L;

    .line 10
    .line 11
    iput-object p6, p0, Lf2/L$x$c;->m:Ls1/d;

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
.method public final a(LF4/c;)V
    .locals 11

    .line 1
    const-string v0, "$this$defaultAct"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/jvm/internal/G;

    .line 7
    .line 8
    invoke-direct {v0}, Lkotlin/jvm/internal/G;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v8, Lkotlin/jvm/internal/G;

    .line 12
    .line 13
    invoke-direct {v8}, Lkotlin/jvm/internal/G;-><init>()V

    .line 14
    .line 15
    .line 16
    sget v1, Le/g;->u2:I

    .line 17
    .line 18
    new-instance v2, Lf2/L$x$c$a;

    .line 19
    .line 20
    iget-object v3, p0, Lf2/L$x$c;->e:Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    invoke-direct {v2, v0, v3}, Lf2/L$x$c$a;-><init>(Lkotlin/jvm/internal/G;Landroid/graphics/drawable/Drawable;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v1, v2}, LF4/c;->l(ILkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, LF4/c;->j()Li5/d;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    sget v2, Le/l;->Hz:I

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Li5/d;->h(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, LF4/c;->h()LC4/f;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    new-instance v2, Lf2/L$x$c$b;

    .line 42
    .line 43
    iget-object v3, p0, Lf2/L$x$c;->i:Ljava/lang/String;

    .line 44
    .line 45
    invoke-direct {v2, v3}, Lf2/L$x$c$b;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v2}, LC4/f;->i(Lkotlin/jvm/functions/Function1;)V

    .line 49
    .line 50
    .line 51
    sget v9, Le/g;->j:I

    .line 52
    .line 53
    new-instance v10, Lf2/L$x$c$c;

    .line 54
    .line 55
    iget-object v3, p0, Lf2/L$x$c;->i:Ljava/lang/String;

    .line 56
    .line 57
    iget-object v4, p0, Lf2/L$x$c;->j:Lkotlin/jvm/internal/G;

    .line 58
    .line 59
    iget-object v6, p0, Lf2/L$x$c;->e:Landroid/graphics/drawable/Drawable;

    .line 60
    .line 61
    iget-object v7, p0, Lf2/L$x$c;->k:Landroidx/fragment/app/FragmentActivity;

    .line 62
    .line 63
    move-object v1, v10

    .line 64
    move-object v2, v8

    .line 65
    move-object v5, v0

    .line 66
    invoke-direct/range {v1 .. v7}, Lf2/L$x$c$c;-><init>(Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Landroid/graphics/drawable/Drawable;Landroidx/fragment/app/FragmentActivity;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v9, v10}, LF4/c;->e(ILkotlin/jvm/functions/Function1;)V

    .line 70
    .line 71
    .line 72
    new-instance v9, Lf2/L$x$c$d;

    .line 73
    .line 74
    iget-object v2, p0, Lf2/L$x$c;->l:Lf2/L;

    .line 75
    .line 76
    iget-object v4, p0, Lf2/L$x$c;->i:Ljava/lang/String;

    .line 77
    .line 78
    iget-object v6, p0, Lf2/L$x$c;->e:Landroid/graphics/drawable/Drawable;

    .line 79
    .line 80
    iget-object v7, p0, Lf2/L$x$c;->m:Ls1/d;

    .line 81
    .line 82
    move-object v1, v9

    .line 83
    move-object v3, v8

    .line 84
    invoke-direct/range {v1 .. v7}, Lf2/L$x$c$d;-><init>(Lf2/L;Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/internal/G;Landroid/graphics/drawable/Drawable;Ls1/d;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, v9}, LF4/c;->d(Lkotlin/jvm/functions/Function1;)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LF4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/L$x$c;->a(LF4/c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
