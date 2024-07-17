package org.atlanmod.commons.modeling.core

import org.atlanmod.commons.modeling.core.collections.Set;

interface OCLType {

    fun <E : OCLAny<E>>allInstances(): Set<E>;
}