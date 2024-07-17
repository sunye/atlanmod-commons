package org.atlanmod.commons.modeling.core.collections

import org.atlanmod.commons.modeling.core.OCLAny

class ArraySequence<E: OCLAny<E>>(values: Array<E>): Sequence<E>,
    ArrayCollection<Sequence<E>, E>(values) {

}