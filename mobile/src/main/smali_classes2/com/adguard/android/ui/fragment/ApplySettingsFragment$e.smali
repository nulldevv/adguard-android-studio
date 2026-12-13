.class public final Lcom/adguard/android/ui/fragment/ApplySettingsFragment$e;
.super LN4/S;
.source "ApplySettingsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/ApplySettingsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Enum<",
        "TE;>;>",
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/ApplySettingsFragment$e<",
        "TE;>;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0082\u0004\u0018\u0000*\u000e\u0008\u0000\u0010\u0002*\u0008\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0012\u000e\u0012\u000c\u0012\u0004\u0012\u00028\u00000\u0000R\u00020\u00040\u0003BU\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t\u0012\u0008\u0008\u0001\u0010\r\u001a\u00020\u000c\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\t\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/ApplySettingsFragment$e;",
        "",
        "E",
        "LN4/S;",
        "Lcom/adguard/android/ui/fragment/ApplySettingsFragment;",
        "Lkotlin/Function0;",
        "selectedItem",
        "",
        "items",
        "Lkotlin/Function1;",
        "",
        "getTitle",
        "",
        "dialogTitle",
        "Le7/E;",
        "selectItem",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lt7/a;Ljava/util/List;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function1;)V",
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
.field public final synthetic g:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lt7/a;Ljava/util/List;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function1;)V
    .locals 12
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "+TE;>;",
            "Ljava/util/List<",
            "+TE;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TE;",
            "Ljava/lang/String;",
            ">;I",
            "Lkotlin/jvm/functions/Function1<",
            "-TE;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "selectedItem"

    .line 2
    .line 3
    move-object v3, p2

    .line 4
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "items"

    .line 8
    .line 9
    move-object v5, p3

    .line 10
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v0, "getTitle"

    .line 14
    .line 15
    move-object/from16 v2, p4

    .line 16
    .line 17
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "selectItem"

    .line 21
    .line 22
    move-object/from16 v7, p6

    .line 23
    .line 24
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    move-object v0, p0

    .line 28
    move-object v4, p1

    .line 29
    iput-object v4, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$e;->g:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    .line 30
    .line 31
    sget v8, Le/g;->K2:I

    .line 32
    .line 33
    new-instance v9, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$e$a;

    .line 34
    .line 35
    move-object v1, v9

    .line 36
    move/from16 v6, p5

    .line 37
    .line 38
    invoke-direct/range {v1 .. v7}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$e$a;-><init>(Lkotlin/jvm/functions/Function1;Lt7/a;Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Ljava/util/List;ILkotlin/jvm/functions/Function1;)V

    .line 39
    .line 40
    .line 41
    const/16 v10, 0x3c

    .line 42
    .line 43
    const/4 v11, 0x0

    .line 44
    const/4 v4, 0x0

    .line 45
    const/4 v5, 0x0

    .line 46
    const/4 v6, 0x0

    .line 47
    const/4 v7, 0x0

    .line 48
    move-object v1, p0

    .line 49
    move v2, v8

    .line 50
    move-object v3, v9

    .line 51
    move v8, v10

    .line 52
    move-object v9, v11

    .line 53
    invoke-direct/range {v1 .. v9}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method
