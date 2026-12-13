.class public final synthetic Ll2/l0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

.field public final synthetic i:Z

.field public final synthetic j:LH/w;

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ZLH/w;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll2/l0;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 5
    .line 6
    iput-boolean p2, p0, Ll2/l0;->i:Z

    .line 7
    .line 8
    iput-object p3, p0, Ll2/l0;->j:LH/w;

    .line 9
    .line 10
    iput p4, p0, Ll2/l0;->k:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ll2/l0;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 2
    .line 3
    iget-boolean v1, p0, Ll2/l0;->i:Z

    .line 4
    .line 5
    iget-object v2, p0, Ll2/l0;->j:LH/w;

    .line 6
    .line 7
    iget v3, p0, Ll2/l0;->k:I

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g$a;->a(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ZLH/w;ILandroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
