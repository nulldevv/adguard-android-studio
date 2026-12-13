.class public final enum Lcom/adguard/android/storage/UpdateChannel;
.super Ljava/lang/Enum;
.source "UpdateChannel.kt"

# interfaces
.implements Lx5/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/storage/UpdateChannel$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/android/storage/UpdateChannel;",
        ">;",
        "Lx5/e;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000e\u0008\u0086\u0081\u0002\u0018\u0000 \u000f2\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000fB\u0019\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\t\u001a\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u000c\u001a\u0004\u0008\r\u0010\u000ej\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adguard/android/storage/UpdateChannel;",
        "",
        "Lx5/e;",
        "",
        "code",
        "",
        "channelName",
        "<init>",
        "(Ljava/lang/String;IILjava/lang/String;)V",
        "I",
        "getCode",
        "()I",
        "Ljava/lang/String;",
        "getChannelName",
        "()Ljava/lang/String;",
        "Companion",
        "Release",
        "Beta",
        "Nightly",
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
.field private static final synthetic $ENTRIES:Lm7/a;

.field private static final synthetic $VALUES:[Lcom/adguard/android/storage/UpdateChannel;

.field public static final enum Beta:Lcom/adguard/android/storage/UpdateChannel;

.field public static final Companion:Lcom/adguard/android/storage/UpdateChannel$Companion;

.field public static final enum Nightly:Lcom/adguard/android/storage/UpdateChannel;

.field public static final enum Release:Lcom/adguard/android/storage/UpdateChannel;


# instance fields
.field private final channelName:Ljava/lang/String;

.field private final code:I


# direct methods
.method private static final synthetic $values()[Lcom/adguard/android/storage/UpdateChannel;
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/android/storage/UpdateChannel;->Release:Lcom/adguard/android/storage/UpdateChannel;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/storage/UpdateChannel;->Beta:Lcom/adguard/android/storage/UpdateChannel;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/storage/UpdateChannel;->Nightly:Lcom/adguard/android/storage/UpdateChannel;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/adguard/android/storage/UpdateChannel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/adguard/android/storage/UpdateChannel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "release"

    .line 5
    .line 6
    const-string v3, "Release"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v1, v2}, Lcom/adguard/android/storage/UpdateChannel;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/adguard/android/storage/UpdateChannel;->Release:Lcom/adguard/android/storage/UpdateChannel;

    .line 12
    .line 13
    new-instance v0, Lcom/adguard/android/storage/UpdateChannel;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "beta"

    .line 17
    .line 18
    const-string v3, "Beta"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v1, v2}, Lcom/adguard/android/storage/UpdateChannel;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/adguard/android/storage/UpdateChannel;->Beta:Lcom/adguard/android/storage/UpdateChannel;

    .line 24
    .line 25
    new-instance v0, Lcom/adguard/android/storage/UpdateChannel;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "nightly"

    .line 29
    .line 30
    const-string v3, "Nightly"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v1, v2}, Lcom/adguard/android/storage/UpdateChannel;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/adguard/android/storage/UpdateChannel;->Nightly:Lcom/adguard/android/storage/UpdateChannel;

    .line 36
    .line 37
    invoke-static {}, Lcom/adguard/android/storage/UpdateChannel;->$values()[Lcom/adguard/android/storage/UpdateChannel;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/adguard/android/storage/UpdateChannel;->$VALUES:[Lcom/adguard/android/storage/UpdateChannel;

    .line 42
    .line 43
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lcom/adguard/android/storage/UpdateChannel;->$ENTRIES:Lm7/a;

    .line 48
    .line 49
    new-instance v0, Lcom/adguard/android/storage/UpdateChannel$Companion;

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-direct {v0, v1}, Lcom/adguard/android/storage/UpdateChannel$Companion;-><init>(Lkotlin/jvm/internal/h;)V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lcom/adguard/android/storage/UpdateChannel;->Companion:Lcom/adguard/android/storage/UpdateChannel$Companion;

    .line 56
    .line 57
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/adguard/android/storage/UpdateChannel;->code:I

    .line 5
    .line 6
    iput-object p4, p0, Lcom/adguard/android/storage/UpdateChannel;->channelName:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "Lcom/adguard/android/storage/UpdateChannel;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/storage/UpdateChannel;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/android/storage/UpdateChannel;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/android/storage/UpdateChannel;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/android/storage/UpdateChannel;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/android/storage/UpdateChannel;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/storage/UpdateChannel;->$VALUES:[Lcom/adguard/android/storage/UpdateChannel;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/android/storage/UpdateChannel;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getChannelName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/storage/UpdateChannel;->channelName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/storage/UpdateChannel;->code:I

    .line 2
    .line 3
    return v0
.end method
