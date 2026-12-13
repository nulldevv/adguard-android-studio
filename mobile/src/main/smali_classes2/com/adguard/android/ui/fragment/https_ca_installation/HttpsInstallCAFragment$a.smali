.class public final Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;
.super LN4/S;
.source "HttpsInstallCAFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000c\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u001a\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;",
        "LN4/S;",
        "LI2/I$a;",
        "tooltipType",
        "",
        "expanded",
        "Lkotlin/Function0;",
        "Le7/E;",
        "onHeaderClick",
        "",
        "settingsLabelIdentifier",
        "<init>",
        "(LI2/I$a;ZLt7/a;Ljava/lang/String;)V",
        "g",
        "LI2/I$a;",
        "h",
        "Z",
        "i",
        "Lt7/a;",
        "j",
        "Ljava/lang/String;",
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
.field public final g:LI2/I$a;

.field public final h:Z

.field public final i:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final j:Ljava/lang/String;


# direct methods
.method public constructor <init>(LI2/I$a;ZLt7/a;Ljava/lang/String;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/I$a;",
            "Z",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "tooltipType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onHeaderClick"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "settingsLabelIdentifier"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget v2, Le/g;->O2:I

    .line 17
    .line 18
    new-instance v3, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a$a;

    .line 19
    .line 20
    invoke-direct {v3, p4, p2, p3, p1}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a$a;-><init>(Ljava/lang/String;ZLt7/a;LI2/I$a;)V

    .line 21
    .line 22
    .line 23
    sget-object v5, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a$b;->e:Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a$b;

    .line 24
    .line 25
    new-instance v6, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a$c;

    .line 26
    .line 27
    invoke-direct {v6, p1, p2}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a$c;-><init>(LI2/I$a;Z)V

    .line 28
    .line 29
    .line 30
    const/16 v8, 0x24

    .line 31
    .line 32
    const/4 v9, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v7, 0x0

    .line 35
    move-object v1, p0

    .line 36
    invoke-direct/range {v1 .. v9}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;->g:LI2/I$a;

    .line 40
    .line 41
    iput-boolean p2, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;->h:Z

    .line 42
    .line 43
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;->i:Lt7/a;

    .line 44
    .line 45
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;->j:Ljava/lang/String;

    .line 46
    .line 47
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;->h:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic j(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;)LI2/I$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;->g:LI2/I$a;

    .line 2
    .line 3
    return-object p0
.end method
