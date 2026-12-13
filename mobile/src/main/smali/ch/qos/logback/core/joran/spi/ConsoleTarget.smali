.class public final enum Lch/qos/logback/core/joran/spi/ConsoleTarget;
.super Ljava/lang/Enum;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lch/qos/logback/core/joran/spi/ConsoleTarget;",
        ">;"
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lch/qos/logback/core/joran/spi/ConsoleTarget;

.field public static final enum SystemErr:Lch/qos/logback/core/joran/spi/ConsoleTarget;

.field public static final enum SystemOut:Lch/qos/logback/core/joran/spi/ConsoleTarget;


# instance fields
.field private final name:Ljava/lang/String;

.field private final stream:Ljava/io/OutputStream;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lch/qos/logback/core/joran/spi/ConsoleTarget;

    .line 2
    .line 3
    new-instance v1, Lch/qos/logback/core/joran/spi/ConsoleTarget$1;

    .line 4
    .line 5
    invoke-direct {v1}, Lch/qos/logback/core/joran/spi/ConsoleTarget$1;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "SystemOut"

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    const-string v4, "System.out"

    .line 12
    .line 13
    invoke-direct {v0, v2, v3, v4, v1}, Lch/qos/logback/core/joran/spi/ConsoleTarget;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/io/OutputStream;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lch/qos/logback/core/joran/spi/ConsoleTarget;->SystemOut:Lch/qos/logback/core/joran/spi/ConsoleTarget;

    .line 17
    .line 18
    new-instance v1, Lch/qos/logback/core/joran/spi/ConsoleTarget;

    .line 19
    .line 20
    new-instance v2, Lch/qos/logback/core/joran/spi/ConsoleTarget$2;

    .line 21
    .line 22
    invoke-direct {v2}, Lch/qos/logback/core/joran/spi/ConsoleTarget$2;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v3, "SystemErr"

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    const-string v5, "System.err"

    .line 29
    .line 30
    invoke-direct {v1, v3, v4, v5, v2}, Lch/qos/logback/core/joran/spi/ConsoleTarget;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/io/OutputStream;)V

    .line 31
    .line 32
    .line 33
    sput-object v1, Lch/qos/logback/core/joran/spi/ConsoleTarget;->SystemErr:Lch/qos/logback/core/joran/spi/ConsoleTarget;

    .line 34
    .line 35
    filled-new-array {v0, v1}, [Lch/qos/logback/core/joran/spi/ConsoleTarget;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Lch/qos/logback/core/joran/spi/ConsoleTarget;->$VALUES:[Lch/qos/logback/core/joran/spi/ConsoleTarget;

    .line 40
    .line 41
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/io/OutputStream;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/io/OutputStream;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lch/qos/logback/core/joran/spi/ConsoleTarget;->name:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p4, p0, Lch/qos/logback/core/joran/spi/ConsoleTarget;->stream:Ljava/io/OutputStream;

    .line 7
    .line 8
    return-void
.end method

.method public static findByName(Ljava/lang/String;)Lch/qos/logback/core/joran/spi/ConsoleTarget;
    .locals 5

    .line 1
    invoke-static {}, Lch/qos/logback/core/joran/spi/ConsoleTarget;->values()[Lch/qos/logback/core/joran/spi/ConsoleTarget;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    iget-object v4, v3, Lch/qos/logback/core/joran/spi/ConsoleTarget;->name:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v4, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    return-object v3

    .line 20
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lch/qos/logback/core/joran/spi/ConsoleTarget;
    .locals 1

    .line 1
    const-class v0, Lch/qos/logback/core/joran/spi/ConsoleTarget;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lch/qos/logback/core/joran/spi/ConsoleTarget;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lch/qos/logback/core/joran/spi/ConsoleTarget;
    .locals 1

    .line 1
    sget-object v0, Lch/qos/logback/core/joran/spi/ConsoleTarget;->$VALUES:[Lch/qos/logback/core/joran/spi/ConsoleTarget;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lch/qos/logback/core/joran/spi/ConsoleTarget;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lch/qos/logback/core/joran/spi/ConsoleTarget;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/ConsoleTarget;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStream()Ljava/io/OutputStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/ConsoleTarget;->stream:Ljava/io/OutputStream;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/joran/spi/ConsoleTarget;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
