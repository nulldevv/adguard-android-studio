.class public final Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B;
.super Lkotlin/jvm/internal/r;
.source "AboutLicenseFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->h1(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/b;",
        "Le7/E;",
        "b",
        "(LC4/b;)V"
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


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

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

.method public static synthetic a(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lz/e;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B;->c(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lz/e;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lz/e;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$resetLicenseDialogPage"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "it"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->N(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)LI2/b;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->t0()Lz/e;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p2, p1, p0}, LM5/a;->b(LJ3/k;LJ3/k;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final b(LC4/b;)V
    .locals 3

    .line 1
    const-string v0, "$this$defaultDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lz/e;->ResetLicenseDialog:Lz/e;

    .line 7
    .line 8
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget v2, Le/l;->v:I

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Li5/d;->h(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sget v2, Le/l;->u:I

    .line 22
    .line 23
    invoke-virtual {v1, v2}, LC4/f;->g(I)V

    .line 24
    .line 25
    .line 26
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B$a;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    .line 29
    .line 30
    invoke-direct {v1, v2, v0}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lz/e;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v1}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    .line 37
    .line 38
    new-instance v2, LW1/k;

    .line 39
    .line 40
    invoke-direct {v2, v1, v0}, LW1/k;-><init>(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lz/e;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v2}, LC4/a;->x(Ly4/d$f;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B;->b(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
