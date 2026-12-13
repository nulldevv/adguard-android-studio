.class public final LS1/f;
.super LQ3/a;
.source "ThemeSymbiote.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS1/f$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J!\u0010\r\u001a\u00020\u000c2\u0006\u0010\t\u001a\u00020\u00082\u0008\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u000f*\u00020\u00122\u0008\u0008\u0001\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "LS1/f;",
        "LQ3/a;",
        "Lp2/e;",
        "bus",
        "LS1/a;",
        "themeResolver",
        "<init>",
        "(Lp2/e;LS1/a;)V",
        "LQ3/d;",
        "activity",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "LQ3/a$b;",
        "e",
        "(LQ3/d;Landroid/os/Bundle;)LQ3/a$b;",
        "Lm6/E;",
        "g",
        "(LQ3/d;)V",
        "Landroid/app/Activity;",
        "",
        "themeId",
        "i",
        "(Landroid/app/Activity;I)V",
        "a",
        "Lp2/e;",
        "b",
        "LS1/a;",
        "c",
        "I",
        "d",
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
.field public static final d:LS1/f$a;

.field public static final e:LF2/a;


# instance fields
.field public final a:Lp2/e;

.field public final b:LS1/a;

.field public c:I
    .annotation build Landroidx/annotation/StyleRes;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LS1/f$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LS1/f$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LS1/f;->d:LS1/f$a;

    .line 8
    .line 9
    new-instance v0, LF2/a;

    .line 10
    .line 11
    sget-object v1, LF2/q;->a:LF2/q;

    .line 12
    .line 13
    const-class v2, LS1/f;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LF2/a;-><init>(LF2/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, LS1/f;->e:LF2/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Lp2/e;LS1/a;)V
    .locals 1

    .line 1
    const-string v0, "bus"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "themeResolver"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, LQ3/a;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LS1/f;->a:Lp2/e;

    .line 16
    .line 17
    iput-object p2, p0, LS1/f;->b:LS1/a;

    .line 18
    .line 19
    return-void
.end method

.method public static final synthetic h(LS1/f;)I
    .locals 0

    .line 1
    iget p0, p0, LS1/f;->c:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public e(LQ3/d;Landroid/os/Bundle;)LQ3/a$b;
    .locals 1

    .line 1
    const-string p2, "activity"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, LS1/f;->b:LS1/a;

    .line 7
    .line 8
    invoke-interface {p2}, LS1/a;->a()LS1/b;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p2}, LS1/b;->b()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iput v0, p0, LS1/f;->c:I

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AppCompatActivity;->setTheme(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2}, LS1/b;->b()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-static {p1, v0}, LS1/g;->a(Landroid/content/Context;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2}, LS1/b;->a()Ljava/lang/Integer;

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
    invoke-virtual {p2}, LS1/b;->a()Ljava/lang/Integer;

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
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p1, p2}, Lcom/google/android/material/color/DynamicColors;->applyToActivityIfAvailable(Landroid/app/Activity;Lcom/google/android/material/color/DynamicColorsOptions;)V

    .line 67
    .line 68
    .line 69
    :cond_0
    sget-object p1, LQ3/a$b$b;->a:LQ3/a$b$b;

    .line 70
    .line 71
    return-object p1
.end method

.method public g(LQ3/d;)V
    .locals 3

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS1/f;->b:LS1/a;

    .line 7
    .line 8
    invoke-interface {v0}, LS1/a;->a()LS1/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, LS1/b;->b()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v1, p0, LS1/f;->c:I

    .line 17
    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    sget-object v1, LS1/f;->e:LF2/a;

    .line 21
    .line 22
    new-instance v2, LS1/f$b;

    .line 23
    .line 24
    invoke-direct {v2, v0, p0, p1}, LS1/f$b;-><init>(ILS1/f;LQ3/d;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v2}, LF2/a;->v(LB6/a;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1, v0}, LS1/f;->i(Landroid/app/Activity;I)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    sget-object v0, LS1/f;->e:LF2/a;

    .line 35
    .line 36
    sget-object v1, LS1/f$c;->e:LS1/f$c;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, LF2/a;->v(LB6/a;)V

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
    iget-object p1, p0, LS1/f;->a:Lp2/e;

    .line 57
    .line 58
    sget-object v0, LS1/e;->a:LS1/e;

    .line 59
    .line 60
    const-class v1, LS1/e;

    .line 61
    .line 62
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-interface {p1, v1, v0}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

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
    invoke-static {p1, p2}, LS1/g;->a(Landroid/content/Context;I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/app/Activity;->recreate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
