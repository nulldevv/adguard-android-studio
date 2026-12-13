.class public final synthetic LP1/t0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:Landroidx/fragment/app/FragmentActivity;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/HomeFragment;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/FragmentActivity;Lcom/adguard/android/ui/fragment/HomeFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP1/t0;->e:Landroidx/fragment/app/FragmentActivity;

    .line 5
    .line 6
    iput-object p2, p0, LP1/t0;->i:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, LP1/t0;->e:Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    iget-object v1, p0, LP1/t0;->i:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$I$a$a;->b(Landroidx/fragment/app/FragmentActivity;Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
