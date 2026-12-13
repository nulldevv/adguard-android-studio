.class public final Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT$b;
.super Lkotlin/jvm/internal/r;
.source "ConstructLEIT.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->i(Landroid/util/AttributeSet;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;",
        "it",
        "Lm6/E;",
        "a",
        "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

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
.method public final a(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lk4/b;

    .line 7
    .line 8
    invoke-direct {v0}, Lk4/b;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 12
    .line 13
    invoke-static {v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->l(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)Lp4/m;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1, p1}, Lk4/b;->a(Lp4/m;Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT$b;->a(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
