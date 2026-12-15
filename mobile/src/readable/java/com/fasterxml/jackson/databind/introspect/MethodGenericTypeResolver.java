package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.introspect.TypeResolutionContext$Basic;
import com.fasterxml.jackson.databind.type.TypeBindings;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Objects;

final class MethodGenericTypeResolver {
    public MethodGenericTypeResolver() {
    }

    public static TypeBindings bindMethodTypeParameters(Method method, JavaType javaType, TypeResolutionContext typeResolutionContext) {
        TypeVariable[] typeParameters = method.getTypeParameters();
        if (typeParameters.length != 0 && !javaType.getBindings().isEmpty()) {
            Type genericReturnType = method.getGenericReturnType();
            if (!(genericReturnType instanceof ParameterizedType)) {
                return null;
            } else {
                ParameterizedType parameterizedType = (ParameterizedType)genericReturnType;
                if (!Objects.equals(javaType.getRawClass(), parameterizedType.getRawType())) {
                    return null;
                } else {
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    ArrayList arrayList = new ArrayList(typeParameters.length);
                    ArrayList arrayList2 = new ArrayList(typeParameters.length);

                    for (int index = 0; index < actualTypeArguments.length; index++) {
                        TypeVariable typeVariable = maybeGetTypeVariable(actualTypeArguments[index]);
                        if (typeVariable != null) {
                            String name = typeVariable.getName();
                            if (name == null) {
                                return null;
                            }

                            JavaType bindings = javaType.getBindings().getBoundType(index);
                            if (bindings == null) {
                                return null;
                            }

                            TypeVariable typeVariable2 = findByName(typeParameters, name);
                            if (typeVariable2 == null) {
                                return null;
                            }

                            if (pessimisticallyValidateBounds(typeResolutionContext, bindings, typeVariable2.getBounds())) {
                                int number = arrayList.indexOf(name);
                                if (number != -1) {
                                    JavaType javaType2 = (JavaType)arrayList2.get(number);
                                    if (!bindings.equals(javaType2)) {
                                        boolean flag = javaType2.isTypeOrSubTypeOf(bindings.getRawClass());
                                        boolean flag2 = bindings.isTypeOrSubTypeOf(javaType2.getRawClass());
                                        if (!flag && !flag2) {
                                            return null;
                                        }

                                        if (flag ^ flag2 && flag2) {
                                            arrayList2.set(number, bindings);
                                        }
                                    }
                                } else {
                                    arrayList.add(name);
                                    arrayList2.add(bindings);
                                }
                            }
                        }
                    }

                    return arrayList.isEmpty() ? null : TypeBindings.create(arrayList, arrayList2);
                }
            }
        } else {
            return null;
        }
    }

    private static TypeVariable findByName(TypeVariable[] values, String text) {
        if (values != null && text != null) {
            for (TypeVariable typeVariable : values) {
                if (text.equals(typeVariable.getName())) {
                    return typeVariable;
                }
            }
        }

        return null;
    }

    private static ParameterizedType maybeGetParameterizedType(Type type) {
        if (type instanceof ParameterizedType) {
            return (ParameterizedType)type;
        } else {
            if (type instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType)type;
                if (wildcardType.getLowerBounds().length != 0) {
                    return null;
                }

                Type[] upperBounds = wildcardType.getUpperBounds();
                if (upperBounds.length == 1) {
                    return maybeGetParameterizedType(upperBounds[0]);
                }
            }

            return null;
        }
    }

    private static TypeVariable maybeGetTypeVariable(Type type) {
        if (type instanceof TypeVariable) {
            return (TypeVariable)type;
        } else {
            if (type instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType)type;
                if (wildcardType.getLowerBounds().length != 0) {
                    return null;
                }

                Type[] upperBounds = wildcardType.getUpperBounds();
                if (upperBounds.length == 1) {
                    return maybeGetTypeVariable(upperBounds[0]);
                }
            }

            return null;
        }
    }

    public static TypeResolutionContext narrowMethodTypeParameters(Method method, JavaType javaType, TypeFactory typeFactory, TypeResolutionContext typeResolutionContext) {
        TypeBindings typeBindings = bindMethodTypeParameters(method, javaType, (TypeResolutionContext)typeResolutionContext);
        if (typeBindings != null) {
            typeResolutionContext = new TypeResolutionContext$Basic(typeFactory, typeBindings);
        }

        return (TypeResolutionContext)typeResolutionContext;
    }

    private static boolean pessimisticallyValidateBound(TypeResolutionContext typeResolutionContext, JavaType javaType, Type type) {
        if (!javaType.isTypeOrSubTypeOf(typeResolutionContext.resolveType(type).getRawClass())) {
            return false;
        } else {
            ParameterizedType parameterizedType = maybeGetParameterizedType(type);
            if (parameterizedType != null && Objects.equals(javaType.getRawClass(), parameterizedType.getRawType())) {
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                TypeBindings bindings = javaType.getBindings();
                if (bindings.size() != actualTypeArguments.length) {
                    return false;
                }

                for (int index = 0; index < bindings.size(); index++) {
                    if (!pessimisticallyValidateBound(typeResolutionContext, bindings.getBoundType(index), actualTypeArguments[index])) {
                        return false;
                    }
                }
            }

            return true;
        }
    }

    private static boolean pessimisticallyValidateBounds(TypeResolutionContext typeResolutionContext, JavaType javaType, Type[] values) {
        int number = values.length;

        for (int index = 0; index < number; index++) {
            if (!pessimisticallyValidateBound(typeResolutionContext, javaType, values[index])) {
                return false;
            }
        }

        return true;
    }
}
