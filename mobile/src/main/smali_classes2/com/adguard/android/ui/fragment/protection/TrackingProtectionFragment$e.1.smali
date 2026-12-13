.class public final Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;
.super LN4/x;
.source "TrackingProtectionFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/x<",
        "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001BW\u0012\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0001\u0010\u0005\u001a\u00020\u0003\u0012\u0016\u0010\u0008\u001a\u000c\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001bR\u0017\u0010\u000c\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001e\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;",
        "LN4/x;",
        "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;",
        "",
        "title",
        "summary",
        "",
        "",
        "summaryParameters",
        "",
        "checked",
        "LX4/a;",
        "colorStrategy",
        "Lkotlin/Function1;",
        "Le7/E;",
        "onCheckedChanged",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;II[Ljava/lang/String;ZLX4/a;Lkotlin/jvm/functions/Function1;)V",
        "g",
        "I",
        "k",
        "()I",
        "setTitle",
        "(I)V",
        "h",
        "Z",
        "i",
        "()Z",
        "LX4/a;",
        "j",
        "()LX4/a;",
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
.field public g:I

.field public final h:Z

.field public final i:LX4/a;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;II[Ljava/lang/String;ZLX4/a;Lkotlin/jvm/functions/Function1;)V
    .locals 13
    .param p1    # Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II[",
            "Ljava/lang/String;",
            "Z",
            "LX4/a;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object v8, p0

    .line 2
    move v9, p2

    .line 3
    move/from16 v10, p5

    .line 4
    .line 5
    move-object/from16 v11, p6

    .line 6
    .line 7
    const-string v0, "summaryParameters"

    .line 8
    .line 9
    move-object/from16 v3, p4

    .line 10
    .line 11
    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "colorStrategy"

    .line 15
    .line 16
    invoke-static {v11, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "onCheckedChanged"

    .line 20
    .line 21
    move-object/from16 v5, p7

    .line 22
    .line 23
    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    move-object v0, p1

    .line 27
    iput-object v0, v8, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;->j:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;

    .line 28
    .line 29
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e$a;

    .line 30
    .line 31
    move-object v0, v7

    .line 32
    move v1, p2

    .line 33
    move/from16 v2, p3

    .line 34
    .line 35
    move/from16 v4, p5

    .line 36
    .line 37
    move-object/from16 v6, p6

    .line 38
    .line 39
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e$a;-><init>(II[Ljava/lang/String;ZLkotlin/jvm/functions/Function1;LX4/a;)V

    .line 40
    .line 41
    .line 42
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e$b;

    .line 43
    .line 44
    invoke-direct {v3, p2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e$b;-><init>(I)V

    .line 45
    .line 46
    .line 47
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e$c;

    .line 48
    .line 49
    invoke-direct {v4, v10, v11}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e$c;-><init>(ZLX4/a;)V

    .line 50
    .line 51
    .line 52
    const/16 v6, 0x12

    .line 53
    .line 54
    const/4 v12, 0x0

    .line 55
    const/4 v2, 0x0

    .line 56
    const/4 v5, 0x0

    .line 57
    move-object v0, p0

    .line 58
    move-object v1, v7

    .line 59
    move-object v7, v12

    .line 60
    invoke-direct/range {v0 .. v7}, LN4/x;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 61
    .line 62
    .line 63
    iput v9, v8, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;->g:I

    .line 64
    .line 65
    iput-boolean v10, v8, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;->h:Z

    .line 66
    .line 67
    iput-object v11, v8, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;->i:LX4/a;

    .line 68
    .line 69
    return-void
.end method


# virtual methods
.method public final i()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public final j()LX4/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;->i:LX4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;->g:I

    .line 2
    .line 3
    return v0
.end method
