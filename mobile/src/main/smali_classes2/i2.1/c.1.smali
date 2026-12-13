.class public final synthetic Li2/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:Z

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(ZLcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Li2/c;->e:Z

    .line 5
    .line 6
    iput-object p2, p0, Li2/c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 7
    .line 8
    iput p3, p0, Li2/c;->j:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Li2/c;->e:Z

    .line 2
    .line 3
    iget-object v1, p0, Li2/c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 4
    .line 5
    iget v2, p0, Li2/c;->j:I

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b$a;->a(ZLcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILandroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
