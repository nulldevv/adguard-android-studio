.class public final Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$f;
.super Lkotlin/jvm/internal/r;
.source "LicenseOrTrialExpiredActivity.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;->r(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/M$a;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LI2/M$a;",
        "configuration",
        "Le7/E;",
        "a",
        "(LI2/M$a;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;

.field public final synthetic i:Landroid/widget/Button;

.field public final synthetic j:Landroid/widget/Button;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;Landroid/widget/Button;Landroid/widget/Button;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$f;->e:Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$f;->i:Landroid/widget/Button;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$f;->j:Landroid/widget/Button;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LI2/M$a;)V
    .locals 4

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LI2/M$a$a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$f;->e:Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;

    .line 11
    .line 12
    check-cast p1, LI2/M$a$a;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$f;->i:Landroid/widget/Button;

    .line 15
    .line 16
    const-string v2, "$positiveButton"

    .line 17
    .line 18
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$f;->j:Landroid/widget/Button;

    .line 22
    .line 23
    const-string v3, "$alreadyPurchasedButton"

    .line 24
    .line 25
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v0, p1, v1, v2}, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;->R(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;LI2/M$a$a;Landroid/widget/Button;Landroid/widget/Button;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    instance-of p1, p1, LI2/M$a$b;

    .line 33
    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    iget-object p1, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$f;->e:Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;->T()Lz/e;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v1, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$f$a;

    .line 43
    .line 44
    iget-object v2, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$f;->e:Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;

    .line 45
    .line 46
    invoke-direct {v1, v2}, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$f$a;-><init>(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;)V

    .line 47
    .line 48
    .line 49
    invoke-static {p1, p1, v0, v1}, Lw2/i;->b(Lw2/d;Landroid/app/Activity;Lz/e;Lt7/a;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/M$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$f;->a(LI2/M$a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
