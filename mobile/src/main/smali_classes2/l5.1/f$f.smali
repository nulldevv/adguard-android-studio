.class public final Ll5/f$f;
.super Ljava/lang/Object;
.source "SwitchState.kt"

# interfaces
.implements Ll5/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll5/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c6\n\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0010\u0010\u0008\u001a\u00020\u0007H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001a\u0010\r\u001a\u00020\u000c2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\nH\u00d6\u0003\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\u000c8\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\u00138\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u000f\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u000c8\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0010\u001a\u0004\u0008\u0019\u0010\u0012R\u001a\u0010\u001b\u001a\u00020\u000c8\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u0010\u001a\u0004\u0008\u0018\u0010\u0012R\u001a\u0010!\u001a\u00020\u001c8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 \u00a8\u0006\""
    }
    d2 = {
        "Ll5/f$f;",
        "Ll5/f;",
        "<init>",
        "()V",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "b",
        "Z",
        "isChecked",
        "()Z",
        "Ll5/a;",
        "c",
        "Ll5/a;",
        "()Ll5/a;",
        "compositionSlot",
        "d",
        "e",
        "isAnimated",
        "suppressesListener",
        "Ll5/g;",
        "f",
        "Ll5/g;",
        "a",
        "()Ll5/g;",
        "talkbackSlot",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final a:Ll5/f$f;

.field public static final b:Z

.field public static final c:Ll5/a;

.field public static final d:Z

.field public static final e:Z

.field public static final f:Ll5/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ll5/f$f;

    .line 2
    .line 3
    invoke-direct {v0}, Ll5/f$f;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ll5/f$f;->a:Ll5/f$f;

    .line 7
    .line 8
    sget-object v0, Ll5/a;->Pause:Ll5/a;

    .line 9
    .line 10
    sput-object v0, Ll5/f$f;->c:Ll5/a;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    sput-boolean v0, Ll5/f$f;->d:Z

    .line 14
    .line 15
    sput-boolean v0, Ll5/f$f;->e:Z

    .line 16
    .line 17
    sget-object v0, Ll5/g;->Paused:Ll5/g;

    .line 18
    .line 19
    sput-object v0, Ll5/f$f;->f:Ll5/g;

    .line 20
    .line 21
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


# virtual methods
.method public a()Ll5/g;
    .locals 1

    .line 1
    sget-object v0, Ll5/f$f;->f:Ll5/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Ll5/a;
    .locals 1

    .line 1
    sget-object v0, Ll5/f$f;->c:Ll5/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Ll5/f;
    .locals 1

    .line 1
    invoke-static {p0}, Ll5/f$a;->a(Ll5/f;)Ll5/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d()Z
    .locals 1

    .line 1
    sget-boolean v0, Ll5/f$f;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public e()Z
    .locals 1

    .line 1
    sget-boolean v0, Ll5/f$f;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of p1, p1, Ll5/f$f;

    .line 6
    .line 7
    if-nez p1, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    return v0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    const v0, 0x571ba900

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public isChecked()Z
    .locals 1

    .line 1
    sget-boolean v0, Ll5/f$f;->b:Z

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "PausedAnimated"

    .line 2
    .line 3
    return-object v0
.end method
