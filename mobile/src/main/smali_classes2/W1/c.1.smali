.class public final synthetic LW1/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic e:Landroid/widget/LinearLayout;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Landroid/widget/TextView;

.field public final synthetic k:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/LinearLayout;Ljava/lang/String;Landroid/widget/TextView;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW1/c;->e:Landroid/widget/LinearLayout;

    .line 5
    .line 6
    iput-object p2, p0, LW1/c;->i:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LW1/c;->j:Landroid/widget/TextView;

    .line 9
    .line 10
    iput-object p4, p0, LW1/c;->k:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 6

    .line 1
    iget-object v0, p0, LW1/c;->e:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    iget-object v1, p0, LW1/c;->i:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, LW1/c;->j:Landroid/widget/TextView;

    .line 6
    .line 7
    iget-object v3, p0, LW1/c;->k:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    .line 8
    .line 9
    move-object v4, p1

    .line 10
    move-object v5, p2

    .line 11
    invoke-static/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->H(Landroid/widget/LinearLayout;Ljava/lang/String;Landroid/widget/TextView;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method
