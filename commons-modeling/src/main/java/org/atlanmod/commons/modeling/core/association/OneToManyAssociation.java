/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.modeling.core.association;

import org.atlanmod.commons.modeling.core.Any;

public interface OneToManyAssociation<CONTAINER extends Any<CONTAINER>, TARGET extends Any<TARGET>> extends MultipleReference<TARGET> {

    void basicAdd(TARGET reference);

    void basicRemove(TARGET reference);

    ManyToOneAssociation<TARGET, CONTAINER> oppositeReferenceFor(TARGET value);
}
