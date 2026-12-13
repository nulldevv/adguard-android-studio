.class public final Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;
.super LN4/y;
.source "AppLanguageFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/y<",
        "Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0011\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0019\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;",
        "LN4/y;",
        "Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;",
        "",
        "languageCode",
        "",
        "languageTitleId",
        "LJ2/a$a;",
        "configuration",
        "",
        "selected",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;Ljava/lang/String;ILJ2/a$a;Z)V",
        "g",
        "Ljava/lang/String;",
        "j",
        "()Ljava/lang/String;",
        "h",
        "I",
        "k",
        "()I",
        "i",
        "LJ2/a$a;",
        "getConfiguration",
        "()LJ2/a$a;",
        "Z",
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

.field public final h:I

.field public final i:LJ2/a$a;

.field public final j:Z

.field public final synthetic k:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;Ljava/lang/String;ILJ2/a$a;Z)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I",
            "LJ2/a$a;",
            "Z)V"
        }
    .end annotation

    .line 1
    const-string v0, "languageCode"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "configuration"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;->k:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;

    .line 12
    .line 13
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;

    .line 14
    .line 15
    move-object v1, v0

    .line 16
    move-object v2, p2

    .line 17
    move-object v3, p4

    .line 18
    move-object v4, p1

    .line 19
    move v5, p3

    .line 20
    move v6, p5

    .line 21
    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;-><init>(Ljava/lang/String;LJ2/a$a;Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;IZ)V

    .line 22
    .line 23
    .line 24
    sget-object v4, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$b;->e:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$b;

    .line 25
    .line 26
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$c;

    .line 27
    .line 28
    invoke-direct {v5, p2, p3, p5}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$c;-><init>(Ljava/lang/String;IZ)V

    .line 29
    .line 30
    .line 31
    const/16 v7, 0x12

    .line 32
    .line 33
    const/4 v8, 0x0

    .line 34
    const/4 v3, 0x0

    .line 35
    const/4 v6, 0x0

    .line 36
    move-object v1, p0

    .line 37
    move-object v2, v0

    .line 38
    invoke-direct/range {v1 .. v8}, LN4/y;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 39
    .line 40
    .line 41
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;->g:Ljava/lang/String;

    .line 42
    .line 43
    iput p3, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;->h:I

    .line 44
    .line 45
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;->i:LJ2/a$a;

    .line 46
    .line 47
    iput-boolean p5, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;->j:Z

    .line 48
    .line 49
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;->j:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public final j()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;->h:I

    .line 2
    .line 3
    return v0
.end method
