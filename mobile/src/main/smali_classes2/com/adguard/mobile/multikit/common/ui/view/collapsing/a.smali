.class public final Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;
.super Ljava/lang/Object;
.source "CollapsingViewOrchestrator.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J_\u0010\u0010\u001a\u00020\u000f2\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00062\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u000b0\t2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u000b0\t\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\u000f2\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;",
        "",
        "<init>",
        "()V",
        "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;",
        "collapsingView",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "expandedSearchView",
        "collapsedSearchView",
        "",
        "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;",
        "",
        "",
        "expandedViewsStrategies",
        "collapsedViewsStrategies",
        "Le7/E;",
        "a",
        "(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/util/Map;Ljava/util/Map;)V",
        "Landroid/text/Editable;",
        "targetText",
        "sourceText",
        "b",
        "(Landroid/text/Editable;Landroid/text/Editable;)V",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final a:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/util/Map;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            "Ljava/util/Map<",
            "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;",
            "+",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;>;",
            "Ljava/util/Map<",
            "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;",
            "+",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "expandedViewsStrategies"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "collapsedViewsStrategies"

    .line 7
    .line 8
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$d;

    .line 12
    .line 13
    invoke-direct {v0, p2}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$d;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V

    .line 14
    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    new-instance v1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$a;

    .line 19
    .line 20
    invoke-direct {v1, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setEndIconClickListener(Lt7/a;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    if-eqz p3, :cond_1

    .line 27
    .line 28
    new-instance v1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$b;

    .line 29
    .line 30
    invoke-direct {v1, p3, p2}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$b;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p3, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setEndIconClickListener(Lt7/a;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    if-eqz p1, :cond_2

    .line 37
    .line 38
    new-instance v1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;

    .line 39
    .line 40
    invoke-direct {v1, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a$c;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->j(Lkotlin/jvm/functions/Function2;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, p5, p4}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i(Ljava/util/Map;Ljava/util/Map;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    if-eqz p3, :cond_3

    .line 50
    .line 51
    invoke-virtual {p3, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->k(Landroid/text/TextWatcher;)V

    .line 52
    .line 53
    .line 54
    :cond_3
    return-void
.end method

.method public final b(Landroid/text/Editable;Landroid/text/Editable;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {p2}, Landroid/text/Selection;->getSelectionEnd(Ljava/lang/CharSequence;)I

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    if-ltz p2, :cond_1

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-static {p2, v0}, Lz7/l;->f(II)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    invoke-static {p1, p2}, Landroid/text/Selection;->setSelection(Landroid/text/Spannable;I)V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method
