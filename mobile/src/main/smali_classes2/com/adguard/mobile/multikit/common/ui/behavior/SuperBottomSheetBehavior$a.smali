.class public final Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$a;
.super Lkotlin/jvm/internal/r;
.source "SuperBottomSheetBehavior.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LC3/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u0004\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u0000\"\u0008\u0008\u0002\u0010\u0003*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Landroid/view/View;",
        "V",
        "P",
        "C",
        "LC3/a;",
        "a",
        "()LC3/a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$a;->e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a()LC3/a;
    .locals 3

    .line 1
    new-instance v0, LC3/a;

    .line 2
    .line 3
    sget-object v1, LC3/q;->a:LC3/q;

    .line 4
    .line 5
    const-class v2, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 6
    .line 7
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v1, v2}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, LC3/a;-><init>(LC3/n;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$a;->a()LC3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
