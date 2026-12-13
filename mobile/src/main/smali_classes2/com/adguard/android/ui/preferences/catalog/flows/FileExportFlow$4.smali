.class public final Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$4;
.super Ljava/lang/Object;
.source "FileExportFlow.kt"

# interfaces
.implements Landroidx/lifecycle/DefaultLifecycleObserver;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;-><init>(Landroidx/fragment/app/Fragment;Lp2/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/adguard/android/ui/preferences/catalog/flows/FileExportFlow$4",
        "Landroidx/lifecycle/DefaultLifecycleObserver;",
        "Landroidx/lifecycle/LifecycleOwner;",
        "owner",
        "Le7/E;",
        "onDestroy",
        "(Landroidx/lifecycle/LifecycleOwner;)V",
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
.field public final synthetic e:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$4;->e:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDestroy(Landroidx/lifecycle/LifecycleOwner;)V
    .locals 4

    .line 1
    const-string v0, "owner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$4;->e:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->c(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)Lm3/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$4;->e:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->g(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)Ljava/util/ArrayList;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x2

    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-static {p1, v0, v3, v1, v2}, Lm3/e$a;->c(Lm3/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
