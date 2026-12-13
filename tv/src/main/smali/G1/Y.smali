.class public final synthetic LG1/Y;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:Landroid/net/Uri;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;

.field public final synthetic j:Landroidx/fragment/app/FragmentActivity;


# direct methods
.method public synthetic constructor <init>(Landroid/net/Uri;Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroidx/fragment/app/FragmentActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG1/Y;->e:Landroid/net/Uri;

    .line 5
    .line 6
    iput-object p2, p0, LG1/Y;->i:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;

    .line 7
    .line 8
    iput-object p3, p0, LG1/Y;->j:Landroidx/fragment/app/FragmentActivity;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, LG1/Y;->e:Landroid/net/Uri;

    .line 2
    .line 3
    iget-object v1, p0, LG1/Y;->i:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;

    .line 4
    .line 5
    iget-object v2, p0, LG1/Y;->j:Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$l;->b(Landroid/net/Uri;Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroidx/fragment/app/FragmentActivity;Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
