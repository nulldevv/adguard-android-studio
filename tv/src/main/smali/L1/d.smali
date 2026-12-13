.class public final synthetic LL1/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LL1/d;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 5
    .line 6
    iput p2, p0, LL1/d;->i:I

    .line 7
    .line 8
    iput p3, p0, LL1/d;->j:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LL1/d;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 2
    .line 3
    iget v1, p0, LL1/d;->i:I

    .line 4
    .line 5
    iget v2, p0, LL1/d;->j:I

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistAddItemFragment;->s(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;II)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
