.class public final synthetic Le2/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le2/e;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 5
    .line 6
    iput p2, p0, Le2/e;->i:I

    .line 7
    .line 8
    iput p3, p0, Le2/e;->j:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Le2/e;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    iget v1, p0, Le2/e;->i:I

    .line 4
    .line 5
    iget v2, p0, Le2/e;->j:I

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->C(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;II)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
