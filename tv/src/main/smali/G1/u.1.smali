.class public final synthetic LG1/u;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnKeyListener;


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

.field public final synthetic i:LL3/v$a;


# direct methods
.method public synthetic constructor <init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;LL3/v$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG1/u;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    .line 5
    .line 6
    iput-object p2, p0, LG1/u;->i:LL3/v$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onKey(Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, LG1/u;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    .line 2
    .line 3
    iget-object v1, p0, LG1/u;->i:LL3/v$a;

    .line 4
    .line 5
    invoke-static {v0, v1, p1, p2, p3}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->a(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;LL3/v$a;Landroid/view/View;ILandroid/view/KeyEvent;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
