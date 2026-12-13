.class public final Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView$a;
.super Lkotlin/jvm/internal/r;
.source "ChartView.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->i(Landroid/util/AttributeSet;II)V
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
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/res/TypedArray;)V
    .locals 5

    .line 1
    const-string v0, "$this$useStyledAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;

    .line 7
    .line 8
    sget v1, Li3/j;->C:I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->e(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;I)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;

    .line 19
    .line 20
    sget v1, Li3/j;->D:I

    .line 21
    .line 22
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->c(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;I)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;

    .line 30
    .line 31
    sget v1, Li3/j;->F:I

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    const-string v4, "getContext(...)"

    .line 38
    .line 39
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p1, v1, v3, v2}, Lcom/adguard/mobile/multikit/common/ui/extension/o;->a(Landroid/content/res/TypedArray;ILandroid/content/Context;I)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->b(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;I)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;

    .line 50
    .line 51
    sget v1, Li3/j;->G:I

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->d(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;F)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;

    .line 62
    .line 63
    sget v1, Li3/j;->E:I

    .line 64
    .line 65
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    invoke-static {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->a(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;F)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/content/res/TypedArray;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView$a;->a(Landroid/content/res/TypedArray;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
