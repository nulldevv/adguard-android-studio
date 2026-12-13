.class public LN4/d0;
.super LN4/a0;
.source "SwipeHandlers.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0017\u0018\u00002\u00020\u0001B\u0019\u0008\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R2\u0010\u0011\u001a\u0012\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\t\u0012\u0004\u0012\u00020\n0\u00088\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000e\"\u0004\u0008\u000f\u0010\u0010R2\u0010\u0016\u001a\u0012\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\t\u0012\u0004\u0012\u00020\u00120\u00088\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010\u000c\u001a\u0004\u0008\u0014\u0010\u000e\"\u0004\u0008\u0015\u0010\u0010R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "LN4/d0;",
        "LN4/a0;",
        "LN4/Z;",
        "direction",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(LN4/Z;Landroid/content/Context;)V",
        "Lkotlin/Function1;",
        "LN4/S;",
        "",
        "h",
        "Lkotlin/jvm/functions/Function1;",
        "m",
        "()Lkotlin/jvm/functions/Function1;",
        "setBackgroundColorProvider",
        "(Lkotlin/jvm/functions/Function1;)V",
        "backgroundColorProvider",
        "LR4/h;",
        "i",
        "n",
        "setSwipeContentProvider",
        "swipeContentProvider",
        "Landroid/graphics/drawable/Drawable;",
        "j",
        "Landroid/graphics/drawable/Drawable;",
        "icon",
        "k",
        "I",
        "backgroundColor",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public h:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LN4/S<",
            "*>;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public i:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LN4/S<",
            "*>;+",
            "LR4/h;",
            ">;"
        }
    .end annotation
.end field

.field public final j:Landroid/graphics/drawable/Drawable;

.field public final k:I


# direct methods
.method public constructor <init>(LN4/Z;Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "direction"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, LN4/a0;-><init>(LN4/Z;Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    new-instance p1, LN4/d0$a;

    .line 15
    .line 16
    invoke-direct {p1, p0}, LN4/d0$a;-><init>(LN4/d0;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LN4/d0;->h:Lkotlin/jvm/functions/Function1;

    .line 20
    .line 21
    new-instance p1, LN4/d0$b;

    .line 22
    .line 23
    invoke-direct {p1, p0}, LN4/d0$b;-><init>(LN4/d0;)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, LN4/d0;->i:Lkotlin/jvm/functions/Function1;

    .line 27
    .line 28
    sget p1, Li3/b;->c0:I

    .line 29
    .line 30
    invoke-static {p2, p1}, Ly3/j;->a(Landroid/content/Context;I)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    invoke-static {p2, p1}, Landroidx/core/content/ContextCompat;->getDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, LN4/d0;->j:Landroid/graphics/drawable/Drawable;

    .line 39
    .line 40
    sget p1, Li3/b;->b0:I

    .line 41
    .line 42
    invoke-static {p2, p1}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    iput p1, p0, LN4/d0;->k:I

    .line 47
    .line 48
    return-void
.end method

.method public static final synthetic k(LN4/d0;)I
    .locals 0

    .line 1
    iget p0, p0, LN4/d0;->k:I

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic l(LN4/d0;)Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    iget-object p0, p0, LN4/d0;->j:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public m()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "LN4/S<",
            "*>;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LN4/d0;->h:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "LN4/S<",
            "*>;",
            "LR4/h;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LN4/d0;->i:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method
