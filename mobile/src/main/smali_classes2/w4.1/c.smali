.class public final Lw4/c;
.super Ljava/lang/Object;
.source "ChartPackager.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0010\u0004\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001as\u0010\r\u001a\u00020\u000b\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u0000\"\u0014\u0008\u0002\u0010\u0004*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00072$\u0010\u000c\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "",
        "X",
        "Y",
        "Lm5/a;",
        "P",
        "Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;",
        "view",
        "Landroid/view/ViewGroup;",
        "parent",
        "Lkotlin/Function1;",
        "Lw4/b;",
        "Le7/E;",
        "block",
        "a",
        "(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V",
        "common_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static final a(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<X:",
            "Ljava/lang/Number;",
            "Y:",
            "Ljava/lang/Number;",
            "P:",
            "Lm5/a<",
            "TX;TY;>;>(",
            "Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;",
            "Landroid/view/ViewGroup;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lw4/b<",
            "TX;TY;TP;>;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "block"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lw4/b;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lw4/b;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lw4/b;->d()V

    .line 20
    .line 21
    .line 22
    sget-object p2, Le7/E;->a:Le7/E;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 25
    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    new-instance p2, Ln5/a;

    .line 30
    .line 31
    new-instance v0, Lw4/c$a;

    .line 32
    .line 33
    invoke-direct {v0, p1}, Lw4/c$a;-><init>(Landroid/view/ViewGroup;)V

    .line 34
    .line 35
    .line 36
    new-instance v1, Lw4/c$b;

    .line 37
    .line 38
    invoke-direct {v1, p1}, Lw4/c$b;-><init>(Landroid/view/ViewGroup;)V

    .line 39
    .line 40
    .line 41
    invoke-direct {p2, p0, v0, v1}, Ln5/a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;Lt7/a;Lt7/a;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method public static synthetic b(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2}, Lw4/c;->a(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
