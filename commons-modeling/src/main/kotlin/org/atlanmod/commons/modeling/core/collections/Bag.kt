package org.atlanmod.commons.modeling.core.collections

import org.atlanmod.commons.modeling.core.OCLAny

interface Bag<T : OCLAny<T>> : OCLCollection<Bag<T>, T>
