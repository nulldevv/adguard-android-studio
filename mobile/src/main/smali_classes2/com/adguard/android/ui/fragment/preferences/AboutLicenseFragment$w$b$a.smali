.class public final Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b$a;
.super Lkotlin/jvm/internal/r;
.source "AboutLicenseFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b;->a(LL4/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

.field public final synthetic i:Landroid/widget/ImageView;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b$a;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b$a;->i:Landroid/widget/ImageView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b$a;->j:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 10

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b$a;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->N(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)LI2/b;

    move-result-object v0

    sget-object v1, Lz/d;->ManageLicenseClick:Lz/d;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b$a;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    invoke-virtual {v2}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->t0()Lz/e;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 3
    sget-object v3, Lg5/k;->a:Lg5/k;

    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b$a;->i:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    const-string v0, "getContext(...)"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b$a;->j:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;

    invoke-virtual {v0}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;->a()Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_0

    return-void

    .line 6
    :cond_0
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$w$b$a;->i:Landroid/widget/ImageView;

    const/16 v8, 0x8

    const/4 v9, 0x0

    const/4 v7, 0x0

    .line 7
    invoke-static/range {v3 .. v9}, Lg5/k;->F(Lg5/k;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V

    return-void
.end method
