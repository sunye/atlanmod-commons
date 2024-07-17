package org.atlanmod.commons.modeling.core.collections

import org.atlanmod.commons.modeling.core.OCLAny

class ArrayOrderedSet<E: OCLAny<E>>(values : Array<E>) :
    OrderedSet<E>, ArrayCollection<OrderedSet<E>, E>(values) {
}