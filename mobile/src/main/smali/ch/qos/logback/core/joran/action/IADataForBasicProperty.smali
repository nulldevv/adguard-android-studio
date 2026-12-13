.class Lch/qos/logback/core/joran/action/IADataForBasicProperty;
.super Ljava/lang/Object;


# instance fields
.field final aggregationType:Lch/qos/logback/core/util/AggregationType;

.field inError:Z

.field final parentBean:Lch/qos/logback/core/joran/util/PropertySetter;

.field final propertyName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lch/qos/logback/core/joran/util/PropertySetter;Lch/qos/logback/core/util/AggregationType;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lch/qos/logback/core/joran/action/IADataForBasicProperty;->parentBean:Lch/qos/logback/core/joran/util/PropertySetter;

    .line 5
    .line 6
    iput-object p2, p0, Lch/qos/logback/core/joran/action/IADataForBasicProperty;->aggregationType:Lch/qos/logback/core/util/AggregationType;

    .line 7
    .line 8
    iput-object p3, p0, Lch/qos/logback/core/joran/action/IADataForBasicProperty;->propertyName:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method
