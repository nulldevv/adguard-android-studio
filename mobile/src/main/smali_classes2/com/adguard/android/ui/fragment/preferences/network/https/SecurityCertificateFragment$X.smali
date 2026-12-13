.class public final Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X;
.super Lkotlin/jvm/internal/r;
.source "SecurityCertificateFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;->f1(ZLandroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/h;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/h;",
        "Le7/E;",
        "a",
        "(LC4/h;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;

.field public final synthetic i:Z

.field public final synthetic j:Lkotlin/jvm/internal/D;

.field public final synthetic k:Lkotlin/jvm/internal/D;

.field public final synthetic l:Landroidx/fragment/app/FragmentActivity;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;ZLkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Landroidx/fragment/app/FragmentActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X;->j:Lkotlin/jvm/internal/D;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X;->k:Lkotlin/jvm/internal/D;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X;->l:Landroidx/fragment/app/FragmentActivity;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LC4/h;)V
    .locals 13

    .line 1
    const-string v0, "$this$sceneDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC4/h;->e()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p1}, LC4/h;->e()I

    .line 11
    .line 12
    .line 13
    move-result v9

    .line 14
    invoke-virtual {p1}, LC4/h;->e()I

    .line 15
    .line 16
    .line 17
    move-result v10

    .line 18
    invoke-virtual {p1}, LC4/h;->e()I

    .line 19
    .line 20
    .line 21
    move-result v11

    .line 22
    new-instance v12, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;

    .line 25
    .line 26
    iget-boolean v5, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X;->i:Z

    .line 27
    .line 28
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X;->j:Lkotlin/jvm/internal/D;

    .line 29
    .line 30
    iget-object v8, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X;->k:Lkotlin/jvm/internal/D;

    .line 31
    .line 32
    move-object v1, v12

    .line 33
    move v3, v9

    .line 34
    move v4, v10

    .line 35
    move v6, v11

    .line 36
    invoke-direct/range {v1 .. v8}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IIZILkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;)V

    .line 37
    .line 38
    .line 39
    const-string v1, "Remove CA from legacy root initial dialog"

    .line 40
    .line 41
    invoke-virtual {p1, v0, v1, v12}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 42
    .line 43
    .line 44
    const-string v0, "Failed to remove CA"

    .line 45
    .line 46
    sget-object v1, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$b;

    .line 47
    .line 48
    invoke-virtual {p1, v9, v0, v1}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 49
    .line 50
    .line 51
    const-string v0, "CA successfully removed"

    .line 52
    .line 53
    sget-object v1, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$c;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$c;

    .line 54
    .line 55
    invoke-virtual {p1, v11, v0, v1}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 56
    .line 57
    .line 58
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$d;

    .line 59
    .line 60
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X;->l:Landroidx/fragment/app/FragmentActivity;

    .line 61
    .line 62
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;

    .line 63
    .line 64
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$d;-><init>(Landroidx/fragment/app/FragmentActivity;Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)V

    .line 65
    .line 66
    .line 67
    const-string v1, "remove CA from user store"

    .line 68
    .line 69
    invoke-virtual {p1, v10, v1, v0}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X;->a(LC4/h;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
