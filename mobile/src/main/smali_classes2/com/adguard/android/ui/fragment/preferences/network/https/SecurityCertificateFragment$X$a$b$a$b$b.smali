.class public final Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;
.super Lkotlin/jvm/internal/r;
.source "SecurityCertificateFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b;->invoke()V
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
.field public final synthetic e:Lkotlin/jvm/internal/D;

.field public final synthetic i:Z

.field public final synthetic j:Ly4/p;

.field public final synthetic k:I

.field public final synthetic l:Lkotlin/jvm/internal/D;

.field public final synthetic m:I

.field public final synthetic n:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/D;ZLy4/p;ILkotlin/jvm/internal/D;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;->e:Lkotlin/jvm/internal/D;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;->j:Ly4/p;

    .line 6
    .line 7
    iput p4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;->k:I

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;->l:Lkotlin/jvm/internal/D;

    .line 10
    .line 11
    iput p6, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;->m:I

    .line 12
    .line 13
    iput p7, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;->n:I

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;->e:Lkotlin/jvm/internal/D;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lkotlin/jvm/internal/D;->e:Z

    .line 3
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;->i:Z

    if-eqz v0, :cond_0

    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;->j:Ly4/p;

    iget v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;->k:I

    invoke-interface {v0, v1}, Ly4/p;->e(I)V

    goto :goto_1

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;->l:Lkotlin/jvm/internal/D;

    iget-boolean v0, v0, Lkotlin/jvm/internal/D;->e:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;->j:Ly4/p;

    iget v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;->m:I

    :goto_0
    invoke-interface {v0, v1}, Ly4/p;->e(I)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;->j:Ly4/p;

    iget v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b$b;->n:I

    goto :goto_0

    :goto_1
    return-void
.end method
