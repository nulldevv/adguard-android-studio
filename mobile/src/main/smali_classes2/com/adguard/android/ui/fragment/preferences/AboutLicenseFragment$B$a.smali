.class public final Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B$a;
.super Lkotlin/jvm/internal/r;
.source "AboutLicenseFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B;->b(LC4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LD4/g;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LD4/g;",
        "Le7/E;",
        "a",
        "(LD4/g;)V"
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

.field public final synthetic i:Lz/e;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lz/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B$a;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B$a;->i:Lz/e;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(LD4/g;)V
    .locals 3

    .line 1
    const-string v0, "$this$buttons"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p1, v0}, LD4/g;->w(Z)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B$a$a;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B$a;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B$a;->i:Lz/e;

    .line 15
    .line 16
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B$a$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lz/e;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, LD4/g;->m(Lkotlin/jvm/functions/Function1;)Z

    .line 20
    .line 21
    .line 22
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B$a$b;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B$a$b;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, LD4/g;->o(Lkotlin/jvm/functions/Function1;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$B$a;->a(LD4/g;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
