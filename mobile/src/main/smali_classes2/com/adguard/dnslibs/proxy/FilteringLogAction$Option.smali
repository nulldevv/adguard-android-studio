.class public final enum Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;
.super Ljava/lang/Enum;
.source "FilteringLogAction.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/dnslibs/proxy/FilteringLogAction;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Option"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;

.field public static final enum DNSTYPE:Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;

.field public static final enum IMPORTANT:Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;


# instance fields
.field final value:I


# direct methods
.method private static synthetic $values()[Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;->IMPORTANT:Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;->DNSTYPE:Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;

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
    new-instance v0, Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;

    .line 2
    .line 3
    const-string v1, "IMPORTANT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;->IMPORTANT:Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;

    .line 11
    .line 12
    new-instance v0, Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;

    .line 13
    .line 14
    const-string v1, "DNSTYPE"

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;->DNSTYPE:Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;

    .line 21
    .line 22
    invoke-static {}, Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;->$values()[Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;->$VALUES:[Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;

    .line 27
    .line 28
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
    iput p3, p0, Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static fromValues(I)Ljava/util/EnumSet;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/EnumSet<",
            "Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;->values()[Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    array-length v2, v1

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v2, :cond_1

    .line 14
    .line 15
    aget-object v4, v1, v3

    .line 16
    .line 17
    iget v5, v4, Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;->value:I

    .line 18
    .line 19
    and-int/2addr v5, p0

    .line 20
    if-eqz v5, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0, v4}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;->$VALUES:[Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/dnslibs/proxy/FilteringLogAction$Option;

    .line 8
    .line 9
    return-object v0
.end method
