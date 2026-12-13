.class public final Lo2/v;
.super Ljava/lang/Object;
.source "GeneralSettingActions.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo2/v$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0008\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JI\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u000e\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J5\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00082\u0006\u0010\u0015\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u001a*\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001c\u00a8\u0006\u001f"
    }
    d2 = {
        "Lo2/v;",
        "",
        "<init>",
        "()V",
        "Lo2/z0;",
        "host",
        "Lcom/adguard/android/storage/Theme;",
        "currentTheme",
        "",
        "currentHighContrast",
        "Lm3/e;",
        "bus",
        "Landroid/view/View;",
        "sourceView",
        "Lkotlin/Function1;",
        "Le7/E;",
        "onThemeApplied",
        "h",
        "(Lo2/z0;Lcom/adguard/android/storage/Theme;ZLm3/e;Landroid/view/View;Lkotlin/jvm/functions/Function1;)V",
        "theme",
        "previousHighContrast",
        "highContrast",
        "g",
        "(Lo2/z0;Lm3/e;Lcom/adguard/android/storage/Theme;ZZ)V",
        "f",
        "(Lo2/z0;)V",
        "",
        "e",
        "(Lcom/adguard/android/storage/Theme;)I",
        "d",
        "c",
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
.field public static final a:Lo2/v;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lo2/v;

    .line 2
    .line 3
    invoke-direct {v0}, Lo2/v;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lo2/v;->a:Lo2/v;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic a(Lo2/v;Lcom/adguard/android/storage/Theme;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lo2/v;->c(Lcom/adguard/android/storage/Theme;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic b(Lo2/v;Lcom/adguard/android/storage/Theme;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lo2/v;->d(Lcom/adguard/android/storage/Theme;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public final c(Lcom/adguard/android/storage/Theme;)I
    .locals 3

    .line 1
    sget-object v0, Lo2/v$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    const/4 v1, 0x1

    .line 11
    if-eq p1, v1, :cond_3

    .line 12
    .line 13
    const/4 v2, 0x3

    .line 14
    if-eq p1, v0, :cond_2

    .line 15
    .line 16
    if-eq p1, v2, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    move v0, v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p1, Le7/l;

    .line 24
    .line 25
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 26
    .line 27
    .line 28
    throw p1

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    move v0, v2

    .line 32
    :cond_3
    :goto_0
    return v0
.end method

.method public final d(Lcom/adguard/android/storage/Theme;)I
    .locals 1

    .line 1
    sget-object v0, Lo2/v$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    sget p1, Le/l;->w4:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, Le7/l;

    .line 25
    .line 26
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    sget p1, Le/l;->u4:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const/4 p1, 0x0

    .line 34
    :goto_0
    return p1
.end method

.method public final e(Lcom/adguard/android/storage/Theme;)I
    .locals 1

    .line 1
    const-string v0, "theme"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lo2/v$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_3

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_2

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    sget p1, Le/l;->v4:I

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance p1, Le7/l;

    .line 30
    .line 31
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 32
    .line 33
    .line 34
    throw p1

    .line 35
    :cond_1
    sget p1, Le/l;->t4:I

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    sget p1, Le/l;->r4:I

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_3
    sget p1, Le/l;->s4:I

    .line 42
    .line 43
    :goto_0
    return p1
.end method

.method public final f(Lo2/z0;)V
    .locals 4

    .line 1
    const-string v0, "host"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lo2/z0;->k()Landroid/app/Activity;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    sget-object v1, Lg5/k;->a:Lg5/k;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    new-array v2, v2, [Le7/n;

    .line 17
    .line 18
    new-instance v3, Lo2/v$b;

    .line 19
    .line 20
    invoke-direct {v3, p1}, Lo2/v$b;-><init>(Lo2/z0;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, v0, v2, v3}, Lg5/k;->o(Landroid/content/Context;[Le7/n;Lt7/a;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final g(Lo2/z0;Lm3/e;Lcom/adguard/android/storage/Theme;ZZ)V
    .locals 11

    .line 1
    const-string v0, "host"

    .line 2
    .line 3
    move-object v1, p1

    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "bus"

    .line 8
    .line 9
    move-object v6, p2

    .line 10
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v0, "theme"

    .line 14
    .line 15
    move-object v4, p3

    .line 16
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1}, Lo2/z0;->k()Landroid/app/Activity;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    sget-object v0, LN1/e;->SlideWithLine:LN1/e;

    .line 26
    .line 27
    filled-new-array {v0}, [LN1/e;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Lf7/V;->e([Ljava/lang/Object;)Ljava/util/HashSet;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    const/16 v9, 0x40

    .line 36
    .line 37
    const/4 v10, 0x0

    .line 38
    const/4 v8, 0x0

    .line 39
    move-object v2, p3

    .line 40
    move/from16 v3, p5

    .line 41
    .line 42
    move-object v4, p3

    .line 43
    move v5, p4

    .line 44
    move-object v6, p2

    .line 45
    invoke-static/range {v1 .. v10}, LD2/c;->c(Landroid/app/Activity;Lcom/adguard/android/storage/Theme;ZLcom/adguard/android/storage/Theme;ZLm3/e;Ljava/util/HashSet;Lt7/a;ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    :cond_0
    return-void
.end method

.method public final h(Lo2/z0;Lcom/adguard/android/storage/Theme;ZLm3/e;Landroid/view/View;Lkotlin/jvm/functions/Function1;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo2/z0;",
            "Lcom/adguard/android/storage/Theme;",
            "Z",
            "Lm3/e;",
            "Landroid/view/View;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/adguard/android/storage/Theme;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "host"

    .line 2
    .line 3
    move-object v6, p1

    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "currentTheme"

    .line 8
    .line 9
    move-object v2, p2

    .line 10
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v0, "bus"

    .line 14
    .line 15
    move-object/from16 v9, p4

    .line 16
    .line 17
    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "sourceView"

    .line 21
    .line 22
    move-object/from16 v10, p5

    .line 23
    .line 24
    invoke-static {v10, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v0, "onThemeApplied"

    .line 28
    .line 29
    move-object/from16 v4, p6

    .line 30
    .line 31
    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p1}, Lo2/z0;->k()Landroid/app/Activity;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-nez v0, :cond_0

    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    new-instance v3, Lkotlin/jvm/internal/G;

    .line 42
    .line 43
    invoke-direct {v3}, Lkotlin/jvm/internal/G;-><init>()V

    .line 44
    .line 45
    .line 46
    new-instance v11, Lo2/v$c;

    .line 47
    .line 48
    move-object v1, v11

    .line 49
    move-object v2, p2

    .line 50
    move-object/from16 v4, p6

    .line 51
    .line 52
    move-object/from16 v5, p5

    .line 53
    .line 54
    move-object v6, p1

    .line 55
    move-object v7, v0

    .line 56
    move v8, p3

    .line 57
    move-object/from16 v9, p4

    .line 58
    .line 59
    invoke-direct/range {v1 .. v9}, Lo2/v$c;-><init>(Lcom/adguard/android/storage/Theme;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;Landroid/view/View;Lo2/z0;Landroid/app/Activity;ZLm3/e;)V

    .line 60
    .line 61
    .line 62
    const/4 v6, 0x4

    .line 63
    const/4 v7, 0x0

    .line 64
    const-string v2, "Choose a color theme"

    .line 65
    .line 66
    const/4 v3, 0x0

    .line 67
    move-object v1, v0

    .line 68
    move-object/from16 v4, p5

    .line 69
    .line 70
    move-object v5, v11

    .line 71
    invoke-static/range {v1 .. v7}, LC4/l;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 72
    .line 73
    .line 74
    return-void
.end method
