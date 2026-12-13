.class public final synthetic Lp2/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/activity/result/ActivityResultCallback;


# instance fields
.field public final synthetic a:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;


# direct methods
.method public synthetic constructor <init>(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp2/a;->a:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onActivityResult(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lp2/a;->a:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 2
    .line 3
    check-cast p1, Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->a(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;Landroid/net/Uri;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
