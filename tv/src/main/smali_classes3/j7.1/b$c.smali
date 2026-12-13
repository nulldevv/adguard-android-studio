.class public final enum Lj7/b$c;
.super Ljava/lang/Enum;
.source "AbstractBinaryClassAnnotationLoader.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lj7/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lj7/b$c;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lu6/a;

.field private static final synthetic $VALUES:[Lj7/b$c;

.field public static final enum BACKING_FIELD:Lj7/b$c;

.field public static final enum DELEGATE_FIELD:Lj7/b$c;

.field public static final enum PROPERTY:Lj7/b$c;


# direct methods
.method private static final synthetic $values()[Lj7/b$c;
    .locals 3

    .line 1
    sget-object v0, Lj7/b$c;->PROPERTY:Lj7/b$c;

    .line 2
    .line 3
    sget-object v1, Lj7/b$c;->BACKING_FIELD:Lj7/b$c;

    .line 4
    .line 5
    sget-object v2, Lj7/b$c;->DELEGATE_FIELD:Lj7/b$c;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lj7/b$c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lj7/b$c;

    .line 2
    .line 3
    const-string v1, "PROPERTY"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lj7/b$c;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lj7/b$c;->PROPERTY:Lj7/b$c;

    .line 10
    .line 11
    new-instance v0, Lj7/b$c;

    .line 12
    .line 13
    const-string v1, "BACKING_FIELD"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lj7/b$c;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lj7/b$c;->BACKING_FIELD:Lj7/b$c;

    .line 20
    .line 21
    new-instance v0, Lj7/b$c;

    .line 22
    .line 23
    const-string v1, "DELEGATE_FIELD"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lj7/b$c;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lj7/b$c;->DELEGATE_FIELD:Lj7/b$c;

    .line 30
    .line 31
    invoke-static {}, Lj7/b$c;->$values()[Lj7/b$c;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lj7/b$c;->$VALUES:[Lj7/b$c;

    .line 36
    .line 37
    invoke-static {v0}, Lu6/b;->a([Ljava/lang/Enum;)Lu6/a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lj7/b$c;->$ENTRIES:Lu6/a;

    .line 42
    .line 43
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lj7/b$c;
    .locals 1

    .line 1
    const-class v0, Lj7/b$c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lj7/b$c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lj7/b$c;
    .locals 1

    .line 1
    sget-object v0, Lj7/b$c;->$VALUES:[Lj7/b$c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lj7/b$c;

    .line 8
    .line 9
    return-object v0
.end method
