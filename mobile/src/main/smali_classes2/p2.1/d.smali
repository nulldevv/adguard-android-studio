.class public final Lp2/d;
.super Ljava/lang/Object;
.source "SettingFlowsImpl.kt"

# interfaces
.implements Lp2/c;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\nR\u001a\u0010\r\u001a\u00020\u00068\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u0008\u001a\u0004\u0008\u000c\u0010\nR\u001a\u0010\u0011\u001a\u00020\u000e8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u000f\u001a\u0004\u0008\u0007\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Lp2/d;",
        "Lp2/c;",
        "Landroidx/fragment/app/Fragment;",
        "fragment",
        "<init>",
        "(Landroidx/fragment/app/Fragment;)V",
        "Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;",
        "a",
        "Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;",
        "b",
        "()Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;",
        "databaseExport",
        "c",
        "logsExport",
        "Lo2/b;",
        "Lo2/b;",
        "()Lo2/b;",
        "rowProgress",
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
.field public final a:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

.field public final b:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

.field public final c:Lo2/b;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/Fragment;)V
    .locals 2

    .line 1
    const-string v0, "fragment"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 10
    .line 11
    sget-object v1, Lp2/b$a;->i:Lp2/b$a;

    .line 12
    .line 13
    invoke-direct {v0, p1, v1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;-><init>(Landroidx/fragment/app/Fragment;Lp2/b;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lp2/d;->a:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 19
    .line 20
    sget-object v1, Lp2/b$b;->i:Lp2/b$b;

    .line 21
    .line 22
    invoke-direct {v0, p1, v1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;-><init>(Landroidx/fragment/app/Fragment;Lp2/b;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lp2/d;->b:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 26
    .line 27
    new-instance p1, Lo2/b;

    .line 28
    .line 29
    invoke-direct {p1}, Lo2/b;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lp2/d;->c:Lo2/b;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public a()Lo2/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lp2/d;->c:Lo2/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;
    .locals 1

    .line 1
    iget-object v0, p0, Lp2/d;->a:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;
    .locals 1

    .line 1
    iget-object v0, p0, Lp2/d;->b:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 2
    .line 3
    return-object v0
.end method
