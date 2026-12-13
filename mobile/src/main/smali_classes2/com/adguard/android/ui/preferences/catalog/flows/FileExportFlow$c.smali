.class public final Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$c;
.super Lkotlin/jvm/internal/r;
.source "FileExportFlow.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;-><init>(Landroidx/fragment/app/Fragment;Lp2/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/lifecycle/LifecycleOwner;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Landroidx/lifecycle/LifecycleOwner;",
        "kotlin.jvm.PlatformType",
        "owner",
        "Le7/E;",
        "invoke",
        "(Landroidx/lifecycle/LifecycleOwner;)V",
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
.field public final synthetic e:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$c;->e:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroidx/lifecycle/LifecycleOwner;

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$c;->invoke(Landroidx/lifecycle/LifecycleOwner;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Landroidx/lifecycle/LifecycleOwner;)V
    .locals 3

    if-nez p1, :cond_0

    .line 2
    iget-object p1, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$c;->e:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    invoke-static {p1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->b(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)V

    return-void

    .line 3
    :cond_0
    iget-object p1, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$c;->e:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    invoke-static {p1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->f(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;

    move-result-object p1

    if-nez p1, :cond_1

    return-void

    .line 4
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$c;->e:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->j(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;)V

    .line 5
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$c;->e:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    invoke-virtual {p1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;->b()Z

    move-result v1

    invoke-virtual {p1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;->c()Landroid/net/Uri;

    move-result-object p1

    invoke-static {v0, v1, v2, p1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->k(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;ZLjava/lang/String;Landroid/net/Uri;)V

    return-void
.end method
