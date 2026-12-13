.class public final enum Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;
.super Ljava/lang/Enum;
.source "TvDialogAboutFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0002\u0008\u000b\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\u0008\u0002\u0012\u0008\u0008\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0007\u001a\u0004\u0008\n\u0010\tj\u0002\u0008\u000bj\u0002\u0008\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;",
        "",
        "",
        "resId",
        "titleId",
        "<init>",
        "(Ljava/lang/String;III)V",
        "I",
        "getResId",
        "()I",
        "getTitleId",
        "Eula",
        "PrivacyPolicy",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lu6/a;

.field private static final synthetic $VALUES:[Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;

.field public static final enum Eula:Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;

.field public static final enum PrivacyPolicy:Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;


# instance fields
.field private final resId:I

.field private final titleId:I


# direct methods
.method private static final synthetic $values()[Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;->Eula:Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;->PrivacyPolicy:Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;

    .line 2
    .line 3
    sget v1, Le/i;->a:I

    .line 4
    .line 5
    sget v2, Le/j;->I2:I

    .line 6
    .line 7
    const-string v3, "Eula"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v3, v4, v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;-><init>(Ljava/lang/String;III)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;->Eula:Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;

    .line 14
    .line 15
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;

    .line 16
    .line 17
    sget v1, Le/i;->c:I

    .line 18
    .line 19
    sget v2, Le/j;->J2:I

    .line 20
    .line 21
    const-string v3, "PrivacyPolicy"

    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    invoke-direct {v0, v3, v4, v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;-><init>(Ljava/lang/String;III)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;->PrivacyPolicy:Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;

    .line 28
    .line 29
    invoke-static {}, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;->$values()[Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;->$VALUES:[Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;

    .line 34
    .line 35
    invoke-static {v0}, Lu6/b;->a([Ljava/lang/Enum;)Lu6/a;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;->$ENTRIES:Lu6/a;

    .line 40
    .line 41
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;III)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/RawRes;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;->resId:I

    .line 5
    .line 6
    iput p4, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;->titleId:I

    .line 7
    .line 8
    return-void
.end method

.method public static getEntries()Lu6/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lu6/a<",
            "Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;->$ENTRIES:Lu6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;->$VALUES:[Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getResId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;->resId:I

    .line 2
    .line 3
    return v0
.end method

.method public final getTitleId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;->titleId:I

    .line 2
    .line 3
    return v0
.end method
