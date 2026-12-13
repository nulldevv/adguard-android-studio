.class public final enum Lcom/adguard/android/storage/Theme;
.super Ljava/lang/Enum;
.source "Theme.kt"

# interfaces
.implements Lx5/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/storage/Theme$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/android/storage/Theme;",
        ">;",
        "Lx5/e;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u000b\u0008\u0086\u0081\u0002\u0018\u0000 \u000e2\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u00022\u00020\u0003:\u0001\u000eB\u0011\u0008\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rj\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adguard/android/storage/Theme;",
        "",
        "Lx5/e;",
        "",
        "",
        "code",
        "<init>",
        "(Ljava/lang/String;II)V",
        "",
        "getName",
        "()Ljava/lang/String;",
        "I",
        "getCode",
        "()I",
        "Companion",
        "System",
        "Light",
        "Dark",
        "SystemDynamic",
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

.field private static final synthetic $VALUES:[Lcom/adguard/android/storage/Theme;

.field public static final Companion:Lcom/adguard/android/storage/Theme$Companion;

.field public static final enum Dark:Lcom/adguard/android/storage/Theme;

.field public static final enum Light:Lcom/adguard/android/storage/Theme;

.field public static final enum System:Lcom/adguard/android/storage/Theme;

.field public static final enum SystemDynamic:Lcom/adguard/android/storage/Theme;


# instance fields
.field private final code:I


# direct methods
.method private static final synthetic $values()[Lcom/adguard/android/storage/Theme;
    .locals 4

    .line 1
    sget-object v0, Lcom/adguard/android/storage/Theme;->System:Lcom/adguard/android/storage/Theme;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/storage/Theme;->Light:Lcom/adguard/android/storage/Theme;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/storage/Theme;->Dark:Lcom/adguard/android/storage/Theme;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/android/storage/Theme;->SystemDynamic:Lcom/adguard/android/storage/Theme;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/adguard/android/storage/Theme;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/storage/Theme;

    .line 2
    .line 3
    const-string v1, "System"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/android/storage/Theme;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/android/storage/Theme;->System:Lcom/adguard/android/storage/Theme;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/android/storage/Theme;

    .line 12
    .line 13
    const-string v1, "Light"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/android/storage/Theme;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/adguard/android/storage/Theme;->Light:Lcom/adguard/android/storage/Theme;

    .line 20
    .line 21
    new-instance v0, Lcom/adguard/android/storage/Theme;

    .line 22
    .line 23
    const-string v1, "Dark"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/android/storage/Theme;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/adguard/android/storage/Theme;->Dark:Lcom/adguard/android/storage/Theme;

    .line 30
    .line 31
    new-instance v0, Lcom/adguard/android/storage/Theme;

    .line 32
    .line 33
    const-string v1, "SystemDynamic"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/android/storage/Theme;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/adguard/android/storage/Theme;->SystemDynamic:Lcom/adguard/android/storage/Theme;

    .line 40
    .line 41
    invoke-static {}, Lcom/adguard/android/storage/Theme;->$values()[Lcom/adguard/android/storage/Theme;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/adguard/android/storage/Theme;->$VALUES:[Lcom/adguard/android/storage/Theme;

    .line 46
    .line 47
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lcom/adguard/android/storage/Theme;->$ENTRIES:Lm7/a;

    .line 52
    .line 53
    new-instance v0, Lcom/adguard/android/storage/Theme$Companion;

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-direct {v0, v1}, Lcom/adguard/android/storage/Theme$Companion;-><init>(Lkotlin/jvm/internal/h;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/adguard/android/storage/Theme;->Companion:Lcom/adguard/android/storage/Theme$Companion;

    .line 60
    .line 61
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
    iput p3, p0, Lcom/adguard/android/storage/Theme;->code:I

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
            "Lcom/adguard/android/storage/Theme;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/storage/Theme;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/android/storage/Theme;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/android/storage/Theme;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/android/storage/Theme;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/android/storage/Theme;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/storage/Theme;->$VALUES:[Lcom/adguard/android/storage/Theme;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/android/storage/Theme;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/storage/Theme;->code:I

    .line 2
    .line 3
    return v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
