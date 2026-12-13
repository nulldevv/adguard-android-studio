.class public abstract Lo2/w0;
.super Ljava/lang/Object;
.source "SettingConfirmationRequest.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo2/w0$a;,
        Lo2/w0$b;,
        Lo2/w0$c;,
        Lo2/w0$d;,
        Lo2/w0$e;,
        Lo2/w0$f;,
        Lo2/w0$g;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00086\u0018\u00002\u00020\u0001:\u0007\u0007\t\n\u000b\u000c\r\u000eB\t\u0008\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u0082\u0001\u0007\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lo2/w0;",
        "",
        "<init>",
        "()V",
        "Lo2/z0;",
        "host",
        "Le7/E;",
        "a",
        "(Lo2/z0;)V",
        "b",
        "c",
        "d",
        "e",
        "f",
        "g",
        "Lo2/w0$a;",
        "Lo2/w0$b;",
        "Lo2/w0$c;",
        "Lo2/w0$d;",
        "Lo2/w0$e;",
        "Lo2/w0$f;",
        "Lo2/w0$g;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lo2/w0;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lo2/z0;)V
    .locals 3

    .line 1
    const-string v0, "host"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 7
    .line 8
    const-class v1, Lo2/x0;

    .line 9
    .line 10
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v0, v1, v2}, Lv3/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lo2/x0;

    .line 20
    .line 21
    invoke-virtual {v0, p0, p1}, Lo2/x0;->j(Lo2/w0;Lo2/z0;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
