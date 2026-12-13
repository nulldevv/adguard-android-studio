.class public final Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e;
.super LN4/S;
.source "SecurityCertificateFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B9\u0012\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0001\u0010\u0005\u001a\u00020\u0003\u0012\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u000e\u001a\u0004\u0008\u0012\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u000e\u001a\u0004\u0008\u0013\u0010\u0010\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e;",
        "LN4/S;",
        "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;",
        "",
        "title",
        "summary",
        "buttonText",
        "Lkotlin/Function1;",
        "Landroid/view/View;",
        "Le7/E;",
        "onButtonClick",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IIILkotlin/jvm/functions/Function1;)V",
        "g",
        "I",
        "k",
        "()I",
        "h",
        "j",
        "i",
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
.field public final g:I

.field public final h:I

.field public final i:I

.field public final synthetic j:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IIILkotlin/jvm/functions/Function1;)V
    .locals 10
    .param p1    # Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(III",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/view/View;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "onButtonClick"

    .line 2
    .line 3
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e;->j:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;

    .line 7
    .line 8
    sget v2, Le/g;->U2:I

    .line 9
    .line 10
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e$a;

    .line 11
    .line 12
    invoke-direct {v3, p2, p3, p4, p5}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e$a;-><init>(IIILkotlin/jvm/functions/Function1;)V

    .line 13
    .line 14
    .line 15
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e$b;

    .line 16
    .line 17
    invoke-direct {v5, p2}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e$b;-><init>(I)V

    .line 18
    .line 19
    .line 20
    new-instance v6, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e$c;

    .line 21
    .line 22
    invoke-direct {v6, p3, p4}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e$c;-><init>(II)V

    .line 23
    .line 24
    .line 25
    const/16 v8, 0x24

    .line 26
    .line 27
    const/4 v9, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v7, 0x0

    .line 30
    move-object v1, p0

    .line 31
    invoke-direct/range {v1 .. v9}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 32
    .line 33
    .line 34
    iput p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e;->g:I

    .line 35
    .line 36
    iput p3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e;->h:I

    .line 37
    .line 38
    iput p4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e;->i:I

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final i()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public final j()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e;->h:I

    .line 2
    .line 3
    return v0
.end method

.method public final k()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e;->g:I

    .line 2
    .line 3
    return v0
.end method
