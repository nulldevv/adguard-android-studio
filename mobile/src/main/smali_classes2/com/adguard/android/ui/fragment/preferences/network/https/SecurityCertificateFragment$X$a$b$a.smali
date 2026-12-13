.class public final Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;
.super Lkotlin/jvm/internal/r;
.source "SecurityCertificateFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b;->a(LE4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LE4/i;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LE4/i;",
        "Le7/E;",
        "b",
        "(LE4/i;)V"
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
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;

    .line 2
    .line 3
    iput p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;->i:I

    .line 4
    .line 5
    iput p3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;->j:I

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;->k:Z

    .line 8
    .line 9
    iput p5, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;->l:I

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;->m:Lkotlin/jvm/internal/D;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;->n:Lkotlin/jvm/internal/D;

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

.method public static synthetic a(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IIZILkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Ly4/p;LD4/j;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;->c(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IIZILkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Ly4/p;LD4/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IIZILkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Ly4/p;LD4/j;)V
    .locals 14

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    move-object v10, p0

    .line 4
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "$personalCertDeleted"

    .line 8
    .line 9
    move-object/from16 v8, p5

    .line 10
    .line 11
    invoke-static {v8, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "$intermediateCertDeleted"

    .line 15
    .line 16
    move-object/from16 v9, p6

    .line 17
    .line 18
    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "dialog"

    .line 22
    .line 23
    move-object/from16 v11, p7

    .line 24
    .line 25
    invoke-static {v11, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v0, "preloader"

    .line 29
    .line 30
    move-object/from16 v1, p8

    .line 31
    .line 32
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-interface/range {p8 .. p8}, LD4/j;->start()V

    .line 36
    .line 37
    .line 38
    sget-object v0, LJ/q;->Personal:LJ/q;

    .line 39
    .line 40
    new-instance v12, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$a;

    .line 41
    .line 42
    move-object v1, v12

    .line 43
    move-object v2, p0

    .line 44
    move-object/from16 v3, p7

    .line 45
    .line 46
    move v4, p1

    .line 47
    move/from16 v5, p2

    .line 48
    .line 49
    move/from16 v6, p3

    .line 50
    .line 51
    move/from16 v7, p4

    .line 52
    .line 53
    invoke-direct/range {v1 .. v7}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;Ly4/p;IIZI)V

    .line 54
    .line 55
    .line 56
    new-instance v13, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b;

    .line 57
    .line 58
    move-object v1, v13

    .line 59
    move-object/from16 v2, p5

    .line 60
    .line 61
    move-object v3, p0

    .line 62
    move-object/from16 v4, p7

    .line 63
    .line 64
    move v5, p1

    .line 65
    move/from16 v6, p2

    .line 66
    .line 67
    move/from16 v7, p3

    .line 68
    .line 69
    move-object/from16 v8, p6

    .line 70
    .line 71
    move/from16 v9, p4

    .line 72
    .line 73
    invoke-direct/range {v1 .. v9}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a$b;-><init>(Lkotlin/jvm/internal/D;Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;Ly4/p;IIZLkotlin/jvm/internal/D;I)V

    .line 74
    .line 75
    .line 76
    move-object v1, p0

    .line 77
    move-object v2, v0

    .line 78
    move-object/from16 v3, p7

    .line 79
    .line 80
    move v4, p1

    .line 81
    move-object v5, v12

    .line 82
    move-object v6, v13

    .line 83
    invoke-static/range {v1 .. v6}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;->g0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LJ/q;Ly4/p;ILt7/a;Lt7/a;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method


# virtual methods
.method public final b(LE4/i;)V
    .locals 10

    .line 1
    const-string v0, "$this$negative"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LE4/i;->c()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->Cr:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;

    .line 16
    .line 17
    iget v4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;->i:I

    .line 18
    .line 19
    iget v5, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;->j:I

    .line 20
    .line 21
    iget-boolean v6, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;->k:Z

    .line 22
    .line 23
    iget v7, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;->l:I

    .line 24
    .line 25
    iget-object v8, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;->m:Lkotlin/jvm/internal/D;

    .line 26
    .line 27
    iget-object v9, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;->n:Lkotlin/jvm/internal/D;

    .line 28
    .line 29
    new-instance v0, LZ1/D;

    .line 30
    .line 31
    move-object v2, v0

    .line 32
    invoke-direct/range {v2 .. v9}, LZ1/D;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IIZILkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, LE4/i;->d(Ly4/d$b;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LE4/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$X$a$b$a;->b(LE4/i;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
