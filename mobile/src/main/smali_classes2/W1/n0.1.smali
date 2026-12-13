.class public final synthetic LW1/n0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW1/n0;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;

    .line 5
    .line 6
    iput-object p2, p0, LW1/n0;->i:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, LW1/n0;->j:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, LW1/n0;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;

    .line 2
    .line 3
    iget-object v1, p0, LW1/n0;->i:Ljava/lang/String;

    .line 4
    .line 5
    iget v2, p0, LW1/n0;->j:I

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;->D(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;Ljava/lang/String;ILandroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
