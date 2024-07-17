package org.atlanmod.commons.modeling.core.collections

import org.atlanmod.commons.modeling.core.OCLAny

interface OrderedSet<T : OCLAny<T>> : OCLCollection<OrderedSet<T>, T>
