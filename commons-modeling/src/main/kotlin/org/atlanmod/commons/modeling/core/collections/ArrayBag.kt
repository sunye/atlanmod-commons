package org.atlanmod.commons.modeling.core.collections

import org.atlanmod.commons.modeling.core.OCLAny

class ArrayBag<E: OCLAny<E>>(values : Array<E>): Bag<E>,
    ArrayCollection<Bag<E>, E>(values) {

}