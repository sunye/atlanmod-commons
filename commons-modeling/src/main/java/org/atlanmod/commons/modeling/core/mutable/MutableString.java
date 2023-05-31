package org.atlanmod.commons.modeling.core.mutable;

import org.atlanmod.commons.Guards;
import org.atlanmod.commons.modeling.core.types.PrimitiveType;

import javax.annotation.Nonnull;

public class MutableString implements Mutable<String>, PrimitiveType {

    private String value;

    @Override
    public String get() {
        return value;
    }

    @Override
    public void set(@Nonnull String newValue) {
        Guards.checkThat(newValue).isNotNull();

        value = newValue;
    }
}
