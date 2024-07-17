package org.atlanmod.commons.modeling.core.types

import org.atlanmod.commons.modeling.core.attribute.MutableAttribute

abstract class MutableNumber<YOURSELF : MutableNumber<YOURSELF, T>, T : Number> : Number(), PrimitiveType,
    MutableAttribute<T>, Comparable<YOURSELF>
