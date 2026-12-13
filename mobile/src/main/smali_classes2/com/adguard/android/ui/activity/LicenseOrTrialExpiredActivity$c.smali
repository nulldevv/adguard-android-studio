.class public final Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;
.super Ljava/lang/Object;
.source "LicenseOrTrialExpiredActivity.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0082\u0004\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0001\u0010\u0008\u001a\u00020\u0004\u0012\u0008\u0008\u0001\u0010\t\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0008\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0011R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0011\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;",
        "",
        "Lcom/google/android/material/card/MaterialCardView;",
        "view",
        "",
        "nameStatistic",
        "",
        "valueStatistic",
        "color",
        "drawable",
        "<init>",
        "(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;Lcom/google/android/material/card/MaterialCardView;ILjava/lang/String;II)V",
        "Le7/E;",
        "a",
        "()V",
        "Lcom/google/android/material/card/MaterialCardView;",
        "b",
        "I",
        "c",
        "Ljava/lang/String;",
        "d",
        "e",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lcom/google/android/material/card/MaterialCardView;

.field public final b:I

.field public final c:Ljava/lang/String;

.field public final d:I

.field public final e:I

.field public final synthetic f:Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;Lcom/google/android/material/card/MaterialCardView;ILjava/lang/String;II)V
    .locals 1
    .param p2    # Lcom/google/android/material/card/MaterialCardView;
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/material/card/MaterialCardView;",
            "I",
            "Ljava/lang/String;",
            "II)V"
        }
    .end annotation

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "valueStatistic"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;->f:Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;->a:Lcom/google/android/material/card/MaterialCardView;

    .line 17
    .line 18
    iput p3, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;->b:I

    .line 19
    .line 20
    iput-object p4, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;->c:Ljava/lang/String;

    .line 21
    .line 22
    iput p5, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;->d:I

    .line 23
    .line 24
    iput p6, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;->e:I

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;->a:Lcom/google/android/material/card/MaterialCardView;

    .line 2
    .line 3
    sget v1, Le/f;->B6:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/widget/TextView;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;->c:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;->f:Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;

    .line 17
    .line 18
    iget v2, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;->d:I

    .line 19
    .line 20
    invoke-static {v1, v2}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;->a:Lcom/google/android/material/card/MaterialCardView;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-virtual {v0, v1}, Lcom/google/android/material/card/MaterialCardView;->setClickable(Z)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;->a:Lcom/google/android/material/card/MaterialCardView;

    .line 34
    .line 35
    sget v1, Le/f;->m9:I

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroid/widget/TextView;

    .line 42
    .line 43
    iget-object v1, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;->f:Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;

    .line 44
    .line 45
    iget v2, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;->b:I

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;->a:Lcom/google/android/material/card/MaterialCardView;

    .line 55
    .line 56
    sget v1, Le/f;->X5:I

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroid/widget/ImageView;

    .line 63
    .line 64
    iget-object v1, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;->a:Lcom/google/android/material/card/MaterialCardView;

    .line 65
    .line 66
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iget v2, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;->e:I

    .line 71
    .line 72
    invoke-static {v1, v2}, Landroidx/core/content/ContextCompat;->getDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method
