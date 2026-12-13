.class public final LD2/j;
.super LT4/a;
.source "ThemeSymbiote.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LD2/j$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J!\u0010\r\u001a\u00020\u000c2\u0006\u0010\t\u001a\u00020\u00082\u0008\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u000f*\u00020\u00122\u0008\u0008\u0001\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "LD2/j;",
        "LT4/a;",
        "Lm3/e;",
        "bus",
        "LD2/a;",
        "themeResolver",
        "<init>",
        "(Lm3/e;LD2/a;)V",
        "LT4/d;",
        "activity",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "LT4/a$b;",
        "e",
        "(LT4/d;Landroid/os/Bundle;)LT4/a$b;",
        "Le7/E;",
        "g",
        "(LT4/d;)V",
        "Landroid/app/Activity;",
        "",
        "themeId",
        "i",
        "(Landroid/app/Activity;I)V",
        "a",
        "Lm3/e;",
        "b",
        "LD2/a;",
        "c",
        "I",
        "d",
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
.field public static final d:LD2/j$a;

.field public static final e:LC3/a;


# instance fields
.field public final a:Lm3/e;

.field public final b:LD2/a;

.field public c:I
    .annotation build Landroidx/annotation/StyleRes;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LD2/j$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LD2/j$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LD2/j;->d:LD2/j$a;

    .line 8
    .line 9
    new-instance v0, LC3/a;

    .line 10
    .line 11
    sget-object v1, LC3/q;->a:LC3/q;

    .line 12
    .line 13
    const-class v2, LD2/j;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LC3/a;-><init>(LC3/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, LD2/j;->e:LC3/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Lm3/e;LD2/a;)V
    .locals 1

    .line 1
    const-string v0, "bus"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "themeResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, LT4/a;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LD2/j;->a:Lm3/e;

    .line 15
    .line 16
    iput-object p2, p0, LD2/j;->b:LD2/a;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic h(LD2/j;)I
    .locals 0

    .line 1
    iget p0, p0, LD2/j;->c:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public e(LT4/d;Landroid/os/Bundle;)LT4/a$b;
    .locals 1

    .line 1
    const-string p2, "activity"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, LD2/j;->b:LD2/a;

    .line 7
    .line 8
    invoke-interface {p2}, LD2/a;->a()LD2/f;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p2}, LD2/f;->b()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iput v0, p0, LD2/j;->c:I

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AppCompatActivity;->setTheme(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2}, LD2/f;->b()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-static {p1, v0}, LD2/k;->a(Landroid/content/Context;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2}, LD2/f;->a()Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-static {}, Lcom/google/android/material/color/DynamicColors;->isDynamicColorAvailable()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    new-instance v0, Lcom/google/android/material/color/DynamicColorsOptions$Builder;

    .line 41
    .line 42
    invoke-direct {v0}, Lcom/google/android/material/color/DynamicColorsOptions$Builder;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2}, LD2/f;->a()Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    invoke-virtual {v0, p2}, Lcom/google/android/material/color/DynamicColorsOptions$Builder;->setThemeOverlay(I)Lcom/google/android/material/color/DynamicColorsOptions$Builder;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {p2}, Lcom/google/android/material/color/DynamicColorsOptions$Builder;->build()Lcom/google/android/material/color/DynamicColorsOptions;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    const-string v0, "build(...)"

    .line 62
    .line 63
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p1, p2}, Lcom/google/android/material/color/DynamicColors;->applyToActivityIfAvailable(Landroid/app/Activity;Lcom/google/android/material/color/DynamicColorsOptions;)V

    .line 67
    .line 68
    .line 69
    :cond_0
    sget-object p1, LT4/a$b$b;->a:LT4/a$b$b;

    .line 70
    .line 71
    return-object p1
.end method

.method public g(LT4/d;)V
    .locals 3

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LD2/j;->b:LD2/a;

    .line 7
    .line 8
    invoke-interface {v0}, LD2/a;->a()LD2/f;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, LD2/f;->b()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v1, p0, LD2/j;->c:I

    .line 17
    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    sget-object v1, LD2/j;->e:LC3/a;

    .line 21
    .line 22
    new-instance v2, LD2/j$b;

    .line 23
    .line 24
    invoke-direct {v2, v0, p0, p1}, LD2/j$b;-><init>(ILD2/j;LT4/d;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v2}, LC3/a;->o(Lt7/a;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1, v0}, LD2/j;->i(Landroid/app/Activity;I)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    sget-object v0, LD2/j;->e:LC3/a;

    .line 35
    .line 36
    sget-object v1, LD2/j$c;->e:LD2/j$c;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, LC3/a;->o(Lt7/a;)V

    .line 39
    .line 40
    .line 41
    :goto_0
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    const-string v0, "need_send_event"

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    const/4 v0, 0x1

    .line 54
    if-ne p1, v0, :cond_1

    .line 55
    .line 56
    iget-object p1, p0, LD2/j;->a:Lm3/e;

    .line 57
    .line 58
    sget-object v0, LD2/i;->a:LD2/i;

    .line 59
    .line 60
    const-class v1, LD2/i;

    .line 61
    .line 62
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-interface {p1, v1, v0}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    return-void
.end method

.method public final i(Landroid/app/Activity;I)V
    .locals 0
    .param p2    # I
        .annotation build Landroidx/annotation/StyleRes;
        .end annotation
    .end param

    .line 1
    invoke-static {p1, p2}, LD2/k;->a(Landroid/content/Context;I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/app/Activity;->recreate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
