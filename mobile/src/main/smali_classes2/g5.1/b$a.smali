.class public final enum Lg5/b$a;
.super Ljava/lang/Enum;
.source "FileManagerWrapper.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg5/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg5/b$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lg5/b$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000e\u0008\u0086\u0081\u0002\u0018\u0000 \u000e2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0008\u001a\u0004\u0008\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rj\u0002\u0008\u0010j\u0002\u0008\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lg5/b$a;",
        "",
        "",
        "requestCode",
        "",
        "manifestValue",
        "<init>",
        "(Ljava/lang/String;IILjava/lang/String;)V",
        "I",
        "getRequestCode$common_release",
        "()I",
        "Ljava/lang/String;",
        "getManifestValue$common_release",
        "()Ljava/lang/String;",
        "Companion",
        "a",
        "READ",
        "WRITE",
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
.field private static final synthetic $ENTRIES:Lm7/a;

.field private static final synthetic $VALUES:[Lg5/b$a;

.field public static final Companion:Lg5/b$a$a;

.field public static final enum READ:Lg5/b$a;

.field public static final enum WRITE:Lg5/b$a;


# instance fields
.field private final manifestValue:Ljava/lang/String;

.field private final requestCode:I


# direct methods
.method private static final synthetic $values()[Lg5/b$a;
    .locals 2

    .line 1
    sget-object v0, Lg5/b$a;->READ:Lg5/b$a;

    .line 2
    .line 3
    sget-object v1, Lg5/b$a;->WRITE:Lg5/b$a;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Lg5/b$a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lg5/b$a;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const-string v2, "android.permission.READ_EXTERNAL_STORAGE"

    .line 5
    .line 6
    const-string v3, "READ"

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    invoke-direct {v0, v3, v4, v1, v2}, Lg5/b$a;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lg5/b$a;->READ:Lg5/b$a;

    .line 13
    .line 14
    new-instance v0, Lg5/b$a;

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    const-string v2, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 18
    .line 19
    const-string v3, "WRITE"

    .line 20
    .line 21
    invoke-direct {v0, v3, v1, v1, v2}, Lg5/b$a;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 22
    .line 23
    .line 24
    sput-object v0, Lg5/b$a;->WRITE:Lg5/b$a;

    .line 25
    .line 26
    invoke-static {}, Lg5/b$a;->$values()[Lg5/b$a;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lg5/b$a;->$VALUES:[Lg5/b$a;

    .line 31
    .line 32
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sput-object v0, Lg5/b$a;->$ENTRIES:Lm7/a;

    .line 37
    .line 38
    new-instance v0, Lg5/b$a$a;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-direct {v0, v1}, Lg5/b$a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 42
    .line 43
    .line 44
    sput-object v0, Lg5/b$a;->Companion:Lg5/b$a$a;

    .line 45
    .line 46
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
    iput p3, p0, Lg5/b$a;->requestCode:I

    .line 5
    .line 6
    iput-object p4, p0, Lg5/b$a;->manifestValue:Ljava/lang/String;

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
            "Lg5/b$a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lg5/b$a;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lg5/b$a;
    .locals 1

    .line 1
    const-class v0, Lg5/b$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lg5/b$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lg5/b$a;
    .locals 1

    .line 1
    sget-object v0, Lg5/b$a;->$VALUES:[Lg5/b$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lg5/b$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getManifestValue$common_release()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lg5/b$a;->manifestValue:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getRequestCode$common_release()I
    .locals 1

    .line 1
    iget v0, p0, Lg5/b$a;->requestCode:I

    .line 2
    .line 3
    return v0
.end method
