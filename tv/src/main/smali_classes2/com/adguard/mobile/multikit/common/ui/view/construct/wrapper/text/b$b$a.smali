.class public final Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b$b$a;
.super Lkotlin/jvm/internal/r;
.source "MiddleTextBlockWrapper.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b$b;->a(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroid/content/res/TypedArray;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;",
        "a",
        "(Landroid/content/res/TypedArray;)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/content/Context;

.field public final synthetic i:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Integer;",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:LB6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB6/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;LB6/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Landroid/view/View;",
            ">;",
            "LB6/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b$b$a;->e:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b$b$a;->i:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b$b$a;->j:LB6/a;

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


# virtual methods
.method public final a(Landroid/content/res/TypedArray;)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;
    .locals 7

    .line 1
    const-string v0, "$this$useStyledAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 7
    .line 8
    iget-object v3, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b$b$a;->e:Landroid/content/Context;

    .line 9
    .line 10
    iget-object v4, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b$b$a;->i:Lkotlin/jvm/functions/Function1;

    .line 11
    .line 12
    iget-object v5, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b$b$a;->j:LB6/a;

    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v1, v0

    .line 16
    move-object v2, p1

    .line 17
    invoke-direct/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;-><init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;LB6/a;Lkotlin/jvm/internal/h;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/content/res/TypedArray;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b$b$a;->a(Landroid/content/res/TypedArray;)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
