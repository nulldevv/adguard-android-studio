.class public final Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b;
.super Lkotlin/jvm/internal/r;
.source "AboutLicenseFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w;->a(LL4/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LL4/c;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LL4/c;",
        "Le7/E;",
        "a",
        "(LL4/c;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

.field public final synthetic j:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b;->i:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b;->j:Landroid/widget/ImageView;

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
.method public final a(LL4/c;)V
    .locals 4

    .line 1
    const-string v0, "$this$item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;->b()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;->a()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    invoke-virtual {p1, v0}, LL4/c;->h(Z)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b$a;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b;->i:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    .line 31
    .line 32
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b;->j:Landroid/widget/ImageView;

    .line 33
    .line 34
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;

    .line 35
    .line 36
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, LL4/c;->f(Lt7/a;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LL4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b;->a(LL4/c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
