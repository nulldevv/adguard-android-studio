.class public final Lcom/adguard/mobile/multikit/common/ui/extension/p$a;
.super Lkotlin/jvm/internal/r;
.source "TypedArrayExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/extension/p;->e(Landroid/content/res/TypedArray;I)Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Integer;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "code",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;",
        "a",
        "(I)Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:Lcom/adguard/mobile/multikit/common/ui/extension/p$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/extension/p$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/adguard/mobile/multikit/common/ui/extension/p$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/extension/p$a;->e:Lcom/adguard/mobile/multikit/common/ui/extension/p$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a(I)Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->Companion:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-static {v0, p1, v1, v2, v1}, Lt4/e$a;->ofOrNull$default(Lt4/e$a;ILjava/lang/String;ILjava/lang/Object;)Lt4/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->None:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 14
    .line 15
    :cond_0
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
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/extension/p$a;->a(I)Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
