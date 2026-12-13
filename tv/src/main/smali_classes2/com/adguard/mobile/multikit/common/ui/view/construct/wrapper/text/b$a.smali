.class public final synthetic Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b$a;
.super Lkotlin/jvm/internal/a;
.source "MiddleTextBlockWrapper.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;-><init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;LB6/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/a;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Integer;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 7

    .line 1
    const-string v5, "ofOrNull(ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/utils/Countable;"

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    const-class v3, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity$Companion;

    .line 6
    .line 7
    const-string v4, "ofOrNull"

    .line 8
    .line 9
    move-object v0, p0

    .line 10
    move-object v2, p1

    .line 11
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/a;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(I)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity;
    .locals 3

    .line 1
    iget-object v0, p0, Lkotlin/jvm/internal/a;->e:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity$Companion;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x2

    .line 7
    invoke-static {v0, p1, v1, v2, v1}, Lt4/e$a;->ofOrNull$default(Lt4/e$a;ILjava/lang/String;ILjava/lang/Object;)Lt4/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity;

    .line 12
    .line 13
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b$a;->a(I)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
