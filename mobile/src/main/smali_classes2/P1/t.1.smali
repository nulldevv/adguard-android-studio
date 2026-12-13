.class public final synthetic LP1/t;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/HomeFragment;

.field public final synthetic i:Z

.field public final synthetic j:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment;ZLandroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP1/t;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 5
    .line 6
    iput-boolean p2, p0, LP1/t;->i:Z

    .line 7
    .line 8
    iput-object p3, p0, LP1/t;->j:Landroid/content/Context;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, LP1/t;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 2
    .line 3
    iget-boolean v1, p0, LP1/t;->i:Z

    .line 4
    .line 5
    iget-object v2, p0, LP1/t;->j:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$f$a;->b(Lcom/adguard/android/ui/fragment/HomeFragment;ZLandroid/content/Context;Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
