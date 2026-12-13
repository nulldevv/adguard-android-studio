.class public final Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b;
.super LN4/v;
.source "DeveloperToolsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/v<",
        "Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B-\u0012\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b;",
        "LN4/v;",
        "Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;",
        "",
        "title",
        "Lcom/adguard/android/storage/LogLevel;",
        "logLevel",
        "Lkotlin/Function1;",
        "Landroid/view/View;",
        "Le7/E;",
        "payload",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ILcom/adguard/android/storage/LogLevel;Lkotlin/jvm/functions/Function1;)V",
        "g",
        "I",
        "getTitle",
        "()I",
        "h",
        "Lcom/adguard/android/storage/LogLevel;",
        "i",
        "()Lcom/adguard/android/storage/LogLevel;",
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
.field public final g:I

.field public final h:Lcom/adguard/android/storage/LogLevel;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ILcom/adguard/android/storage/LogLevel;Lkotlin/jvm/functions/Function1;)V
    .locals 9
    .param p1    # Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/adguard/android/storage/LogLevel;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/view/View;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "logLevel"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "payload"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b;->i:Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;

    .line 12
    .line 13
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b$a;

    .line 14
    .line 15
    invoke-direct {v2, p2, p1, p3, p4}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b$a;-><init>(ILcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;Lcom/adguard/android/storage/LogLevel;Lkotlin/jvm/functions/Function1;)V

    .line 16
    .line 17
    .line 18
    sget-object v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b$b;->e:Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b$b;

    .line 19
    .line 20
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b$c;

    .line 21
    .line 22
    invoke-direct {v5, p3}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b$c;-><init>(Lcom/adguard/android/storage/LogLevel;)V

    .line 23
    .line 24
    .line 25
    const/16 v7, 0x12

    .line 26
    .line 27
    const/4 v8, 0x0

    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v6, 0x0

    .line 30
    move-object v1, p0

    .line 31
    invoke-direct/range {v1 .. v8}, LN4/v;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 32
    .line 33
    .line 34
    iput p2, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b;->g:I

    .line 35
    .line 36
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b;->h:Lcom/adguard/android/storage/LogLevel;

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final i()Lcom/adguard/android/storage/LogLevel;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b;->h:Lcom/adguard/android/storage/LogLevel;

    .line 2
    .line 3
    return-object v0
.end method
