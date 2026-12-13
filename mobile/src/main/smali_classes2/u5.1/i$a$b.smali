.class public final Lu5/i$a$b;
.super Lkotlin/jvm/internal/r;
.source "EndDivImageWrapper.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu5/i$a;->a(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)Lu5/i;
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
        "Lu5/i;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroid/content/res/TypedArray;",
        "Lu5/i;",
        "a",
        "(Landroid/content/res/TypedArray;)Lu5/i;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lu5/g;

.field public final synthetic i:Landroid/content/Context;

.field public final synthetic j:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Integer;",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lu5/g;Landroid/content/Context;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu5/g;",
            "Landroid/content/Context;",
            "Lkotlin/jvm/internal/G<",
            "Landroid/graphics/drawable/Drawable;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Landroid/view/View;",
            ">;",
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lu5/i$a$b;->e:Lu5/g;

    .line 2
    .line 3
    iput-object p2, p0, Lu5/i$a$b;->i:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lu5/i$a$b;->j:Lkotlin/jvm/internal/G;

    .line 6
    .line 7
    iput-object p4, p0, Lu5/i$a$b;->k:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    iput-object p5, p0, Lu5/i$a$b;->l:Lt7/a;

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
.method public final a(Landroid/content/res/TypedArray;)Lu5/i;
    .locals 11

    .line 1
    const-string v0, "$this$useStyledAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lu5/i;

    .line 7
    .line 8
    iget-object v2, p0, Lu5/i$a$b;->e:Lu5/g;

    .line 9
    .line 10
    sget v1, Li3/j;->f1:I

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-virtual {p1, v1, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    sget v1, Li3/j;->e1:I

    .line 18
    .line 19
    invoke-virtual {p1, v1, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    sget v1, Li3/j;->d1:I

    .line 24
    .line 25
    invoke-virtual {p1, v1, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    sget v1, Li3/j;->c1:I

    .line 30
    .line 31
    iget-object v7, p0, Lu5/i$a$b;->i:Landroid/content/Context;

    .line 32
    .line 33
    invoke-static {p1, v1, v7, v3}, Lcom/adguard/mobile/multikit/common/ui/extension/o;->a(Landroid/content/res/TypedArray;ILandroid/content/Context;I)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iget-object v1, p0, Lu5/i$a$b;->j:Lkotlin/jvm/internal/G;

    .line 38
    .line 39
    iget-object v1, v1, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 40
    .line 41
    move-object v7, v1

    .line 42
    check-cast v7, Landroid/graphics/drawable/Drawable;

    .line 43
    .line 44
    iget-object v8, p0, Lu5/i$a$b;->k:Lkotlin/jvm/functions/Function1;

    .line 45
    .line 46
    iget-object v9, p0, Lu5/i$a$b;->l:Lt7/a;

    .line 47
    .line 48
    const/4 v10, 0x0

    .line 49
    move-object v1, v0

    .line 50
    move v3, v4

    .line 51
    move v4, v5

    .line 52
    move v5, v6

    .line 53
    move v6, p1

    .line 54
    invoke-direct/range {v1 .. v10}, Lu5/i;-><init>(Lu5/g;IIIILandroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lt7/a;Lkotlin/jvm/internal/h;)V

    .line 55
    .line 56
    .line 57
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/content/res/TypedArray;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lu5/i$a$b;->a(Landroid/content/res/TypedArray;)Lu5/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
