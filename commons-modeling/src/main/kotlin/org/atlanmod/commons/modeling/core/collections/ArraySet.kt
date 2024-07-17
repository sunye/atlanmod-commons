package org.atlanmod.commons.modeling.core.collections

import org.atlanmod.commons.modeling.core.OCLAny;

class ArraySet<E: OCLAny<E>>(values: Array<E>) : Set<E>,
    ArrayCollection<Set<E>, E>(values){

}