.class public final enum Lb1/a$b;
.super Ljava/lang/Enum;
.source "WebmasterIdSupporter.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb1/a$b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lb1/a$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000f\u0008\u0082\u0081\u0002\u0018\u0000 \u00112\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\'\u0008\u0002\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\n\u001a\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\r\u001a\u0004\u0008\u0010\u0010\u000fj\u0002\u0008\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lb1/a$b;",
        "",
        "",
        "",
        "webmasterIds",
        "",
        "adGuardVpnPromotionAllowed",
        "cryptoPaymentAllowed",
        "<init>",
        "(Ljava/lang/String;ILjava/util/Set;ZZ)V",
        "Ljava/util/Set;",
        "getWebmasterIds",
        "()Ljava/util/Set;",
        "Z",
        "getAdGuardVpnPromotionAllowed",
        "()Z",
        "getCryptoPaymentAllowed",
        "Companion",
        "a",
        "HuaweiAppGallery",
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

.field private static final synthetic $VALUES:[Lb1/a$b;

.field public static final Companion:Lb1/a$b$a;

.field public static final enum HuaweiAppGallery:Lb1/a$b;


# instance fields
.field private final adGuardVpnPromotionAllowed:Z

.field private final cryptoPaymentAllowed:Z

.field private final webmasterIds:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private static final synthetic $values()[Lb1/a$b;
    .locals 1

    .line 1
    sget-object v0, Lb1/a$b;->HuaweiAppGallery:Lb1/a$b;

    .line 2
    .line 3
    filled-new-array {v0}, [Lb1/a$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v6, Lb1/a$b;

    .line 2
    .line 3
    const-string v0, "29687"

    .line 4
    .line 5
    invoke-static {v0}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    const-string v1, "HuaweiAppGallery"

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    move-object v0, v6

    .line 15
    invoke-direct/range {v0 .. v5}, Lb1/a$b;-><init>(Ljava/lang/String;ILjava/util/Set;ZZ)V

    .line 16
    .line 17
    .line 18
    sput-object v6, Lb1/a$b;->HuaweiAppGallery:Lb1/a$b;

    .line 19
    .line 20
    invoke-static {}, Lb1/a$b;->$values()[Lb1/a$b;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Lb1/a$b;->$VALUES:[Lb1/a$b;

    .line 25
    .line 26
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lb1/a$b;->$ENTRIES:Lm7/a;

    .line 31
    .line 32
    new-instance v0, Lb1/a$b$a;

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-direct {v0, v1}, Lb1/a$b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 36
    .line 37
    .line 38
    sput-object v0, Lb1/a$b;->Companion:Lb1/a$b$a;

    .line 39
    .line 40
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/util/Set;ZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;ZZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lb1/a$b;->webmasterIds:Ljava/util/Set;

    .line 5
    .line 6
    iput-boolean p4, p0, Lb1/a$b;->adGuardVpnPromotionAllowed:Z

    .line 7
    .line 8
    iput-boolean p5, p0, Lb1/a$b;->cryptoPaymentAllowed:Z

    .line 9
    .line 10
    return-void
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "Lb1/a$b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lb1/a$b;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lb1/a$b;
    .locals 1

    .line 1
    const-class v0, Lb1/a$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lb1/a$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lb1/a$b;
    .locals 1

    .line 1
    sget-object v0, Lb1/a$b;->$VALUES:[Lb1/a$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lb1/a$b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getAdGuardVpnPromotionAllowed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb1/a$b;->adGuardVpnPromotionAllowed:Z

    .line 2
    .line 3
    return v0
.end method

.method public final getCryptoPaymentAllowed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb1/a$b;->cryptoPaymentAllowed:Z

    .line 2
    .line 3
    return v0
.end method

.method public final getWebmasterIds()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb1/a$b;->webmasterIds:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method
