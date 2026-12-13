.class public final Lt1/O;
.super Ljava/lang/Object;
.source "PrivateBrowserSettingsStorageImpl.kt"

# interfaces
.implements Lt1/N;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0011\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007R.\u0010\u000f\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\n\u0010\u000c\"\u0004\u0008\r\u0010\u000eR.\u0010\u0013\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u000b\u001a\u0004\u0008\u0011\u0010\u000c\"\u0004\u0008\u0012\u0010\u000eR.\u0010\u0016\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010\u000b\u001a\u0004\u0008\u0006\u0010\u000c\"\u0004\u0008\u0015\u0010\u000eR.\u0010\u0019\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0017\u0010\u000b\u001a\u0004\u0008\u0014\u0010\u000c\"\u0004\u0008\u0018\u0010\u000eR.\u0010 \u001a\u0004\u0018\u00010\u001a2\u0008\u0010\t\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001d\"\u0004\u0008\u001e\u0010\u001fR.\u0010\"\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001c\u0010\u000b\u001a\u0004\u0008\u0017\u0010\u000c\"\u0004\u0008!\u0010\u000eR(\u0010\'\u001a\u0004\u0018\u00010#2\u0008\u0010\t\u001a\u0004\u0018\u00010#8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0010\u0010$\"\u0004\u0008%\u0010&\u00a8\u0006("
    }
    d2 = {
        "Lt1/O;",
        "Lt1/N;",
        "Lr3/b;",
        "prefsAdapter",
        "<init>",
        "(Lr3/b;)V",
        "a",
        "Lr3/b;",
        "",
        "value",
        "b",
        "Ljava/lang/Boolean;",
        "()Ljava/lang/Boolean;",
        "setBrowserDefaultDialogWasShown",
        "(Ljava/lang/Boolean;)V",
        "browserDefaultDialogWasShown",
        "c",
        "f",
        "setSearchSuggestionsEnabled",
        "searchSuggestionsEnabled",
        "d",
        "setEnabledSearchSuggestionsDialogWasShown",
        "enabledSearchSuggestionsDialogWasShown",
        "e",
        "setCreateShortcutDialogWasShown",
        "createShortcutDialogWasShown",
        "",
        "Ljava/lang/Integer;",
        "g",
        "()Ljava/lang/Integer;",
        "setCountOfOpeningPrivateBrowser",
        "(Ljava/lang/Integer;)V",
        "countOfOpeningPrivateBrowser",
        "setCanShowCreateShortcutXiaomiDialog",
        "canShowCreateShortcutXiaomiDialog",
        "Lcom/adguard/android/model/private_browser/SearchEngine;",
        "()Lcom/adguard/android/model/private_browser/SearchEngine;",
        "setSearchEngine",
        "(Lcom/adguard/android/model/private_browser/SearchEngine;)V",
        "searchEngine",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lr3/b;

.field public b:Ljava/lang/Boolean;

.field public c:Ljava/lang/Boolean;

.field public d:Ljava/lang/Boolean;

.field public e:Ljava/lang/Boolean;

.field public f:Ljava/lang/Integer;

.field public g:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Lr3/b;)V
    .locals 1

    .line 1
    const-string v0, "prefsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lt1/O;->a:Lr3/b;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/O;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->EnabledSearchSuggestionsDialogWasShown:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/O;->d:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public b()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/O;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->BrowserDefaultDialogWasShown:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/O;->b:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public c()Lcom/adguard/android/model/private_browser/SearchEngine;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/O;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->SearchEngine:Lo1/p;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/model/private_browser/SearchEngine;->Companion:Lcom/adguard/android/model/private_browser/SearchEngine$Companion;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->j(Lh3/c;Lt4/e$a;)Lt4/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 12
    .line 13
    return-object v0
.end method

.method public d()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/O;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->CreateShortcutDialogWasShown:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/O;->e:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public e()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/O;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->CanShowCreateShortcutXiaomiDialog:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/O;->g:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public f()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/O;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->SearchSuggestionsEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/O;->c:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public g()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/O;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->CountOfOpeningPrivateBrowser:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/O;->f:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->p(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
