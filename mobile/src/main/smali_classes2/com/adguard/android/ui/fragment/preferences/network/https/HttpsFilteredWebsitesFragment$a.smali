.class public final synthetic Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$a;
.super Lkotlin/jvm/internal/n;
.source "HttpsFilteredWebsitesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Lkotlin/jvm/functions/Function2<",
        "Ljava/lang/Integer;",
        "Landroid/os/Bundle;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 7

    .line 1
    const-string v5, "navigate(ILandroid/os/Bundle;)V"

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    const/4 v1, 0x2

    .line 5
    const-class v3, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;

    .line 6
    .line 7
    const-string v4, "navigate"

    .line 8
    .line 9
    move-object v0, p0

    .line 10
    move-object v2, p1

    .line 11
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/n;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final b(ILandroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlin/jvm/internal/d;->receiver:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;

    .line 4
    .line 5
    invoke-static {v0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->E(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;ILandroid/os/Bundle;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    check-cast p2, Landroid/os/Bundle;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$a;->b(ILandroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    sget-object p1, Le7/E;->a:Le7/E;

    .line 13
    .line 14
    return-object p1
.end method
