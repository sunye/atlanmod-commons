package org.atlanmod.commons.modeling.core.types;

import org.atlanmod.commons.modeling.core.attribute.MutableAttribute;

public abstract class MutableNumber<YOURSELF extends MutableNumber, T extends Number> extends Number
        implements PrimitiveType, MutableAttribute<T>, Comparable<YOURSELF> {
}
