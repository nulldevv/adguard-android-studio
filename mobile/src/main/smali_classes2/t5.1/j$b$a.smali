.class public final Lt5/j$b$a;
.super Lkotlin/jvm/internal/r;
.source "DivSwitchWrapper.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lt5/j$b;->a(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)Lt5/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/content/res/TypedArray;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroid/content/res/TypedArray;",
        "Le7/E;",
        "a",
        "(Landroid/content/res/TypedArray;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/internal/E;

.field public final synthetic i:Lkotlin/jvm/internal/E;

.field public final synthetic j:Lkotlin/jvm/internal/E;

.field public final synthetic k:Lkotlin/jvm/internal/E;

.field public final synthetic l:Lkotlin/jvm/internal/E;

.field public final synthetic m:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/E;",
            "Lkotlin/jvm/internal/E;",
            "Lkotlin/jvm/internal/E;",
            "Lkotlin/jvm/internal/E;",
            "Lkotlin/jvm/internal/E;",
            "Lkotlin/jvm/internal/G<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt5/j$b$a;->e:Lkotlin/jvm/internal/E;

    .line 2
    .line 3
    iput-object p2, p0, Lt5/j$b$a;->i:Lkotlin/jvm/internal/E;

    .line 4
    .line 5
    iput-object p3, p0, Lt5/j$b$a;->j:Lkotlin/jvm/internal/E;

    .line 6
    .line 7
    iput-object p4, p0, Lt5/j$b$a;->k:Lkotlin/jvm/internal/E;

    .line 8
    .line 9
    iput-object p5, p0, Lt5/j$b$a;->l:Lkotlin/jvm/internal/E;

    .line 10
    .line 11
    iput-object p6, p0, Lt5/j$b$a;->m:Lkotlin/jvm/internal/G;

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
.method public final a(Landroid/content/res/TypedArray;)V
    .locals 3

    .line 1
    const-string v0, "$this$useStyledAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lt5/j$b$a;->e:Lkotlin/jvm/internal/E;

    .line 7
    .line 8
    sget v1, Li3/j;->t1:I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iput v1, v0, Lkotlin/jvm/internal/E;->e:I

    .line 16
    .line 17
    iget-object v0, p0, Lt5/j$b$a;->i:Lkotlin/jvm/internal/E;

    .line 18
    .line 19
    sget v1, Li3/j;->u1:I

    .line 20
    .line 21
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    iput v1, v0, Lkotlin/jvm/internal/E;->e:I

    .line 26
    .line 27
    iget-object v0, p0, Lt5/j$b$a;->j:Lkotlin/jvm/internal/E;

    .line 28
    .line 29
    sget v1, Li3/j;->s1:I

    .line 30
    .line 31
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    iput v1, v0, Lkotlin/jvm/internal/E;->e:I

    .line 36
    .line 37
    iget-object v0, p0, Lt5/j$b$a;->k:Lkotlin/jvm/internal/E;

    .line 38
    .line 39
    sget v1, Li3/j;->r1:I

    .line 40
    .line 41
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    iput v1, v0, Lkotlin/jvm/internal/E;->e:I

    .line 46
    .line 47
    iget-object v0, p0, Lt5/j$b$a;->l:Lkotlin/jvm/internal/E;

    .line 48
    .line 49
    sget v1, Li3/j;->w1:I

    .line 50
    .line 51
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    iput v1, v0, Lkotlin/jvm/internal/E;->e:I

    .line 56
    .line 57
    iget-object v0, p0, Lt5/j$b$a;->m:Lkotlin/jvm/internal/G;

    .line 58
    .line 59
    sget v1, Li3/j;->v1:I

    .line 60
    .line 61
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iput-object p1, v0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 66
    .line 67
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/content/res/TypedArray;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lt5/j$b$a;->a(Landroid/content/res/TypedArray;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
