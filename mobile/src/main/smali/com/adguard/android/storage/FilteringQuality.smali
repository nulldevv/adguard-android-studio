.class public final enum Lcom/adguard/android/storage/FilteringQuality;
.super Ljava/lang/Enum;
.source "FilteringQuality.kt"

# interfaces
.implements Lx5/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/storage/FilteringQuality$Companion;,
        Lcom/adguard/android/storage/FilteringQuality$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/android/storage/FilteringQuality;",
        ">;",
        "Lx5/e;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\t\u0008\u0086\u0081\u0002\u0018\u0000 \r2\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\rB\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\n\u001a\u0004\u0008\u000b\u0010\u000cj\u0002\u0008\u000ej\u0002\u0008\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/adguard/android/storage/FilteringQuality;",
        "",
        "Lx5/e;",
        "",
        "code",
        "<init>",
        "(Ljava/lang/String;II)V",
        "",
        "toString",
        "()Ljava/lang/String;",
        "I",
        "getCode",
        "()I",
        "Companion",
        "Simple",
        "Full",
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

.field private static final synthetic $VALUES:[Lcom/adguard/android/storage/FilteringQuality;

.field public static final Companion:Lcom/adguard/android/storage/FilteringQuality$Companion;

.field public static final enum Full:Lcom/adguard/android/storage/FilteringQuality;

.field public static final enum Simple:Lcom/adguard/android/storage/FilteringQuality;


# instance fields
.field private final code:I


# direct methods
.method private static final synthetic $values()[Lcom/adguard/android/storage/FilteringQuality;
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/android/storage/FilteringQuality;->Simple:Lcom/adguard/android/storage/FilteringQuality;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/storage/FilteringQuality;->Full:Lcom/adguard/android/storage/FilteringQuality;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Lcom/adguard/android/storage/FilteringQuality;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/adguard/android/storage/FilteringQuality;

    .line 2
    .line 3
    const-string v1, "Simple"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/android/storage/FilteringQuality;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/android/storage/FilteringQuality;->Simple:Lcom/adguard/android/storage/FilteringQuality;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/android/storage/FilteringQuality;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    const/4 v2, 0x2

    .line 15
    const-string v3, "Full"

    .line 16
    .line 17
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/android/storage/FilteringQuality;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/adguard/android/storage/FilteringQuality;->Full:Lcom/adguard/android/storage/FilteringQuality;

    .line 21
    .line 22
    invoke-static {}, Lcom/adguard/android/storage/FilteringQuality;->$values()[Lcom/adguard/android/storage/FilteringQuality;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lcom/adguard/android/storage/FilteringQuality;->$VALUES:[Lcom/adguard/android/storage/FilteringQuality;

    .line 27
    .line 28
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sput-object v0, Lcom/adguard/android/storage/FilteringQuality;->$ENTRIES:Lm7/a;

    .line 33
    .line 34
    new-instance v0, Lcom/adguard/android/storage/FilteringQuality$Companion;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-direct {v0, v1}, Lcom/adguard/android/storage/FilteringQuality$Companion;-><init>(Lkotlin/jvm/internal/h;)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/adguard/android/storage/FilteringQuality;->Companion:Lcom/adguard/android/storage/FilteringQuality$Companion;

    .line 41
    .line 42
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/adguard/android/storage/FilteringQuality;->code:I

    .line 5
    .line 6
    return-void
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "Lcom/adguard/android/storage/FilteringQuality;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/storage/FilteringQuality;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/android/storage/FilteringQuality;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/android/storage/FilteringQuality;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/android/storage/FilteringQuality;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/android/storage/FilteringQuality;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/storage/FilteringQuality;->$VALUES:[Lcom/adguard/android/storage/FilteringQuality;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/android/storage/FilteringQuality;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/storage/FilteringQuality;->code:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/android/storage/FilteringQuality$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const-string v0, "High-quality"

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v0, Le7/l;

    .line 19
    .line 20
    invoke-direct {v0}, Le7/l;-><init>()V

    .line 21
    .line 22
    .line 23
    throw v0

    .line 24
    :cond_1
    const-string v0, "Simplified"

    .line 25
    .line 26
    :goto_0
    return-object v0
.end method
