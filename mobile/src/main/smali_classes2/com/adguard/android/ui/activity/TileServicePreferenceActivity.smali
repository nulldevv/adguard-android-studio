.class public final Lcom/adguard/android/ui/activity/TileServicePreferenceActivity;
.super LN1/t;
.source "TileServicePreferenceActivity.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/activity/TileServicePreferenceActivity$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000 \u000c2\u00020\u0001:\u0001\rB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0003R\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adguard/android/ui/activity/TileServicePreferenceActivity;",
        "LN1/t;",
        "<init>",
        "()V",
        "Le7/E;",
        "N",
        "La1/a;",
        "v",
        "Le7/g;",
        "O",
        "()La1/a;",
        "settingsManager",
        "w",
        "a",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final w:Lcom/adguard/android/ui/activity/TileServicePreferenceActivity$a;

.field public static final x:LC3/n;


# instance fields
.field public final v:Le7/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/activity/TileServicePreferenceActivity$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/TileServicePreferenceActivity$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/activity/TileServicePreferenceActivity;->w:Lcom/adguard/android/ui/activity/TileServicePreferenceActivity$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Lcom/adguard/android/ui/activity/TileServicePreferenceActivity;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/adguard/android/ui/activity/TileServicePreferenceActivity;->x:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const-string v0, "tile-routing-activity"

    .line 2
    .line 3
    invoke-direct {p0, v0}, LN1/t;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 7
    .line 8
    new-instance v0, Lcom/adguard/android/ui/activity/TileServicePreferenceActivity$b;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/TileServicePreferenceActivity$b;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/adguard/android/ui/activity/TileServicePreferenceActivity;->v:Le7/g;

    .line 19
    .line 20
    return-void
.end method

.method private final O()La1/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/TileServicePreferenceActivity;->v:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, La1/a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public N()V
    .locals 20

    .line 1
    invoke-direct/range {p0 .. p0}, Lcom/adguard/android/ui/activity/TileServicePreferenceActivity;->O()La1/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, La1/a;->r7()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lcom/adguard/android/ui/activity/TileServicePreferenceActivity;->x:LC3/n;

    .line 12
    .line 13
    const-string v1, "The application is not configured, navigate to splash activity"

    .line 14
    .line 15
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    sget-object v2, Lg5/k;->a:Lg5/k;

    .line 19
    .line 20
    const/16 v9, 0x3c

    .line 21
    .line 22
    const/4 v10, 0x0

    .line 23
    const-class v4, Lcom/adguard/android/ui/activity/SplashActivity;

    .line 24
    .line 25
    const/4 v5, 0x0

    .line 26
    const/4 v6, 0x0

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v8, 0x0

    .line 29
    move-object/from16 v3, p0

    .line 30
    .line 31
    invoke-static/range {v2 .. v10}, Lg5/k;->x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    sget-object v11, Lg5/k;->a:Lg5/k;

    .line 36
    .line 37
    const/16 v18, 0x3c

    .line 38
    .line 39
    const/16 v19, 0x0

    .line 40
    .line 41
    const-class v13, Lcom/adguard/android/ui/activity/MainActivity;

    .line 42
    .line 43
    const/4 v14, 0x0

    .line 44
    const/4 v15, 0x0

    .line 45
    const/16 v16, 0x0

    .line 46
    .line 47
    const/16 v17, 0x0

    .line 48
    .line 49
    move-object/from16 v12, p0

    .line 50
    .line 51
    invoke-static/range {v11 .. v19}, Lg5/k;->x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->finish()V

    .line 55
    .line 56
    .line 57
    return-void
.end method
