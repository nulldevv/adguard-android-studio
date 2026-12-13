.class public final Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a;
.super LN4/y;
.source "DefaultSearchEngineFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/y<",
        "Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u001a\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a;",
        "LN4/y;",
        "Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment;",
        "Lcom/adguard/android/model/private_browser/SearchEngine;",
        "searchEngine",
        "LC5/a;",
        "",
        "selected",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment;Lcom/adguard/android/model/private_browser/SearchEngine;LC5/a;)V",
        "g",
        "Lcom/adguard/android/model/private_browser/SearchEngine;",
        "h",
        "LC5/a;",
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
.field public final g:Lcom/adguard/android/model/private_browser/SearchEngine;

.field public final h:LC5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment;Lcom/adguard/android/model/private_browser/SearchEngine;LC5/a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/model/private_browser/SearchEngine;",
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "searchEngine"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selected"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a;->i:Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment;

    .line 12
    .line 13
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a$a;

    .line 14
    .line 15
    invoke-direct {v2, p2, p3, p1}, Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a$a;-><init>(Lcom/adguard/android/model/private_browser/SearchEngine;LC5/a;Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment;)V

    .line 16
    .line 17
    .line 18
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a$b;

    .line 19
    .line 20
    invoke-direct {v4, p2}, Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a$b;-><init>(Lcom/adguard/android/model/private_browser/SearchEngine;)V

    .line 21
    .line 22
    .line 23
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a$c;

    .line 24
    .line 25
    invoke-direct {v5, p3}, Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a$c;-><init>(LC5/a;)V

    .line 26
    .line 27
    .line 28
    const/16 v7, 0x12

    .line 29
    .line 30
    const/4 v8, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v6, 0x0

    .line 33
    move-object v1, p0

    .line 34
    invoke-direct/range {v1 .. v8}, LN4/y;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 35
    .line 36
    .line 37
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a;->g:Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 38
    .line 39
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a;->h:LC5/a;

    .line 40
    .line 41
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a;)Lcom/adguard/android/model/private_browser/SearchEngine;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a;->g:Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic j(Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a;)LC5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a;->h:LC5/a;

    .line 2
    .line 3
    return-object p0
.end method
