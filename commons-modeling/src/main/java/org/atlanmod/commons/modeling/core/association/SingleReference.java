/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.modeling.core.association;

import org.atlanmod.commons.modeling.core.Any;
import org.atlanmod.commons.modeling.core.property.SingleProperty;

public interface SingleReference<TARGET extends Any<TARGET>>
        extends Reference<TARGET>, SingleProperty<TARGET> {

    void set(TARGET value);

    TARGET get();

    void basicSet(TARGET target);

    void basicUnset();
}
