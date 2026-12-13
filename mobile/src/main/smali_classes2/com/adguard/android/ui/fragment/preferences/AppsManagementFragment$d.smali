.class public final Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d;
.super LN4/v;
.source "AppsManagementFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/v<",
        "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\u0010\n\u001a\u000c\u0012\u0008\u0012\u00060\tR\u00020\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u000e\u001a\u0004\u0008\u0012\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R!\u0010\n\u001a\u000c\u0012\u0008\u0012\u00060\tR\u00020\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d;",
        "LN4/v;",
        "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;",
        "",
        "name",
        "packageName",
        "",
        "uid",
        "LC5/b;",
        "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$f;",
        "appGroupHolder",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Ljava/lang/String;Ljava/lang/String;ILC5/b;)V",
        "g",
        "Ljava/lang/String;",
        "getName",
        "()Ljava/lang/String;",
        "h",
        "i",
        "I",
        "getUid",
        "()I",
        "j",
        "LC5/b;",
        "getAppGroupHolder",
        "()LC5/b;",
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
.field public final g:Ljava/lang/String;

.field public final h:Ljava/lang/String;

.field public final i:I

.field public final j:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$f;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Ljava/lang/String;Ljava/lang/String;ILC5/b;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "I",
            "LC5/b<",
            "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "packageName"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "appGroupHolder"

    .line 12
    .line 13
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d;->k:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 17
    .line 18
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d$a;

    .line 19
    .line 20
    invoke-direct {v2, p2, p1, p3}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d$a;-><init>(Ljava/lang/String;Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d$b;

    .line 24
    .line 25
    move-object v3, v0

    .line 26
    move-object v4, p1

    .line 27
    move-object v5, p2

    .line 28
    move-object v6, p3

    .line 29
    move v7, p4

    .line 30
    move-object v8, p5

    .line 31
    invoke-direct/range {v3 .. v8}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d$b;-><init>(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Ljava/lang/String;Ljava/lang/String;ILC5/b;)V

    .line 32
    .line 33
    .line 34
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d$c;

    .line 35
    .line 36
    invoke-direct {v4, p3}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d$c;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const/16 v7, 0x18

    .line 40
    .line 41
    const/4 v8, 0x0

    .line 42
    const/4 v5, 0x0

    .line 43
    const/4 v6, 0x0

    .line 44
    move-object v1, p0

    .line 45
    invoke-direct/range {v1 .. v8}, LN4/v;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 46
    .line 47
    .line 48
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d;->g:Ljava/lang/String;

    .line 49
    .line 50
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d;->h:Ljava/lang/String;

    .line 51
    .line 52
    iput p4, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d;->i:I

    .line 53
    .line 54
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d;->j:LC5/b;

    .line 55
    .line 56
    return-void
.end method


# virtual methods
.method public final i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
