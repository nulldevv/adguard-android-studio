.class public final Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$j;
.super Lkotlin/jvm/internal/r;
.source "LicenseOrTrialExpiredActivity.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;->Y(LI2/M$a$a;Landroid/widget/Button;Landroid/widget/Button;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/String;",
        "LN0/f;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "it",
        "LN0/f;",
        "a",
        "(Ljava/lang/String;)LN0/f;"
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


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$j;->e:Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)LN0/f;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$j;->e:Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;->P(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;)LI2/M;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, LI2/M;->k(Ljava/lang/String;)LN0/f;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$j;->a(Ljava/lang/String;)LN0/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
