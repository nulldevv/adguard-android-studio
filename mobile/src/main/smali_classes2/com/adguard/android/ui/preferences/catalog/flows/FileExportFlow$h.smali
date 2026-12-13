.class public final Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$h;
.super Lkotlin/jvm/internal/r;
.source "FileExportFlow.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->t(ZLjava/lang/String;Landroid/net/Uri;)V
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
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "a",
        "()Le7/E;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/net/Uri;

.field public final synthetic i:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/net/Uri;Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$h;->e:Landroid/net/Uri;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$h;->i:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$h;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$h;->k:Landroid/view/View;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()Le7/E;
    .locals 11

    .line 1
    iget-object v2, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$h;->e:Landroid/net/Uri;

    .line 2
    .line 3
    if-eqz v2, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$h;->i:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$h;->j:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$h;->k:Landroid/view/View;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->d(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)Landroidx/fragment/app/Fragment;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-static {v0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->d(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)Landroidx/fragment/app/Fragment;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    invoke-static {v0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->e(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)Lp2/b;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    invoke-virtual {v6}, Lp2/b;->i()I

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    const/4 v7, 0x0

    .line 28
    new-array v7, v7, [Ljava/lang/Object;

    .line 29
    .line 30
    const/4 v9, 0x4

    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v8, 0x0

    .line 33
    invoke-static/range {v5 .. v10}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    invoke-static {v0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->e(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)Lp2/b;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Lp2/b;->h()I

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    move-object v0, v3

    .line 46
    move-object v3, v5

    .line 47
    move v5, v6

    .line 48
    invoke-static/range {v0 .. v5}, Lg/h;->b(Landroidx/fragment/app/Fragment;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Landroid/view/View;I)V

    .line 49
    .line 50
    .line 51
    sget-object v0, Le7/E;->a:Le7/E;

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    const/4 v0, 0x0

    .line 55
    :goto_0
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$h;->a()Le7/E;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
