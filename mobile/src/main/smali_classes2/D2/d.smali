.class public final LD2/d;
.super Ljava/lang/Object;
.source "MobileThemeResolver.kt"

# interfaces
.implements LD2/a;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0008\u0002\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000cR\u001a\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "LD2/d;",
        "LD2/a;",
        "La1/a;",
        "settingsManager",
        "Lkotlin/Function0;",
        "",
        "isSystemDarkTheme",
        "<init>",
        "(La1/a;Lt7/a;)V",
        "LD2/f;",
        "a",
        "()LD2/f;",
        "La1/a;",
        "b",
        "Lt7/a;",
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
.field public final a:La1/a;

.field public final b:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(La1/a;Lt7/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La1/a;",
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    const-string v0, "settingsManager"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "isSystemDarkTheme"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LD2/d;->a:La1/a;

    .line 3
    iput-object p2, p0, LD2/d;->b:Lt7/a;

    return-void
.end method

.method public synthetic constructor <init>(La1/a;Lt7/a;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 4
    sget-object p2, LD2/d$a;->e:LD2/d$a;

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2}, LD2/d;-><init>(La1/a;Lt7/a;)V

    return-void
.end method


# virtual methods
.method public a()LD2/f;
    .locals 4

    .line 1
    iget-object v0, p0, LD2/d;->a:La1/a;

    .line 2
    .line 3
    invoke-interface {v0}, La1/a;->e()Lcom/adguard/android/storage/Theme;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LD2/f;

    .line 8
    .line 9
    iget-object v2, p0, LD2/d;->a:La1/a;

    .line 10
    .line 11
    invoke-interface {v2}, La1/a;->J3()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    iget-object v3, p0, LD2/d;->b:Lt7/a;

    .line 16
    .line 17
    invoke-static {v0, v2, v3}, LD2/e;->c(Lcom/adguard/android/storage/Theme;ZLt7/a;)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    iget-object v3, p0, LD2/d;->b:Lt7/a;

    .line 22
    .line 23
    invoke-static {v0, v3}, LD2/e;->a(Lcom/adguard/android/storage/Theme;Lt7/a;)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-direct {v1, v2, v0}, LD2/f;-><init>(ILjava/lang/Integer;)V

    .line 28
    .line 29
    .line 30
    return-object v1
.end method
