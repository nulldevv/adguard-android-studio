.class public final Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;
.super LN4/S;
.source "AboutAppFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0008\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;",
        "LN4/S;",
        "Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;",
        "",
        "versionTitle",
        "appVersionToUpdate",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;Ljava/lang/String;Ljava/lang/String;)V",
        "g",
        "Ljava/lang/String;",
        "h",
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

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;Ljava/lang/String;Ljava/lang/String;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "versionTitle"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "appVersionToUpdate"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;->i:Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;

    .line 12
    .line 13
    sget v2, Le/g;->v2:I

    .line 14
    .line 15
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a$a;

    .line 16
    .line 17
    invoke-direct {v3, p1, p2, p3}, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget-object v5, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a$b;->e:Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a$b;

    .line 21
    .line 22
    new-instance v6, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a$c;

    .line 23
    .line 24
    invoke-direct {v6, p2, p3}, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a$c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/16 v8, 0x24

    .line 28
    .line 29
    const/4 v9, 0x0

    .line 30
    const/4 v4, 0x0

    .line 31
    const/4 v7, 0x0

    .line 32
    move-object v1, p0

    .line 33
    invoke-direct/range {v1 .. v9}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 34
    .line 35
    .line 36
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;->g:Ljava/lang/String;

    .line 37
    .line 38
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;->h:Ljava/lang/String;

    .line 39
    .line 40
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic j(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
