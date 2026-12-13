.class public final Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b;
.super Lkotlin/jvm/internal/r;
.source "SecurityCertificateFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a;->a(LF4/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LE4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LE4/b;",
        "Le7/E;",
        "a",
        "(LE4/b;)V"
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

.field public final synthetic i:I

.field public final synthetic j:I

.field public final synthetic k:Z

.field public final synthetic l:I

.field public final synthetic m:Lkotlin/jvm/internal/D;

.field public final synthetic n:Lkotlin/jvm/internal/D;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IIZILkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;

    .line 2
    .line 3
    iput p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b;->i:I

    .line 4
    .line 5
    iput p3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b;->j:I

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b;->k:Z

    .line 8
    .line 9
    iput p5, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b;->l:I

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b;->m:Lkotlin/jvm/internal/D;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b;->n:Lkotlin/jvm/internal/D;

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a(LE4/b;)V
    .locals 9

    .line 1
    const-string v0, "$this$buttons"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;

    .line 9
    .line 10
    iget v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b;->i:I

    .line 11
    .line 12
    iget v4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b;->j:I

    .line 13
    .line 14
    iget-boolean v5, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b;->k:Z

    .line 15
    .line 16
    iget v6, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b;->l:I

    .line 17
    .line 18
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b;->m:Lkotlin/jvm/internal/D;

    .line 19
    .line 20
    iget-object v8, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b;->n:Lkotlin/jvm/internal/D;

    .line 21
    .line 22
    move-object v1, v0

    .line 23
    invoke-direct/range {v1 .. v8}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IIZILkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, LE4/b;->m(Lkotlin/jvm/functions/Function1;)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LE4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b;->a(LE4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
