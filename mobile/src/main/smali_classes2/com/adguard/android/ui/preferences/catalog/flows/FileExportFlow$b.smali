.class public final synthetic Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$b;
.super Lkotlin/jvm/internal/n;
.source "FileExportFlow.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;-><init>(Landroidx/fragment/app/Fragment;Lp2/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Lt7/o<",
        "Ljava/lang/Boolean;",
        "Ljava/lang/String;",
        "Landroid/net/Uri;",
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
    const-string v5, "handleResult(ZLjava/lang/String;Landroid/net/Uri;)V"

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    const/4 v1, 0x3

    .line 5
    const-class v3, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 6
    .line 7
    const-string v4, "handleResult"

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
.method public final b(ZLjava/lang/String;Landroid/net/Uri;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlin/jvm/internal/d;->receiver:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 4
    .line 5
    invoke-static {v0, p1, p2, p3}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->i(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;ZLjava/lang/String;Landroid/net/Uri;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    check-cast p2, Ljava/lang/String;

    .line 8
    .line 9
    check-cast p3, Landroid/net/Uri;

    .line 10
    .line 11
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$b;->b(ZLjava/lang/String;Landroid/net/Uri;)V

    .line 12
    .line 13
    .line 14
    sget-object p1, Le7/E;->a:Le7/E;

    .line 15
    .line 16
    return-object p1
.end method
